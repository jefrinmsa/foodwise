from flask import Flask, request, jsonify
import joblib
import pandas as pd
import numpy as np

app = Flask(__name__)

# Load the trained model
try:
    model = joblib.load('model.pkl')
    print("Model loaded successfully.")
except Exception as e:
    print(f"Error loading model: {e}")
    model = None

# Helper to map menu type string to integer
def map_menu_type(menu_str):
    mapping = {'veg': 0, 'non-veg': 1, 'special': 2}
    return mapping.get(menu_str.lower(), 0) # default to veg if unknown

@app.route('/predict', methods=['POST'])
def predict():
    if model is None:
        return jsonify({"error": "Model not available"}), 500
        
    try:
        data = request.get_json()
        
        # Extract features
        day_of_week = int(data.get('day_of_week', 1))
        is_holiday = int(data.get('is_holiday', False))
        is_exam_day = int(data.get('is_exam_day', False))
        menu_type = map_menu_type(data.get('menu_type', 'veg'))
        historical_avg = int(data.get('historical_avg_attendance', 0))
        prev_waste = float(data.get('previous_waste_percentage', 0.0))
        
        # Prepare input for model
        input_data = pd.DataFrame([[
            day_of_week, is_holiday, is_exam_day, menu_type, 
            historical_avg, prev_waste
        ]], columns=[
            'day_of_week', 'is_holiday', 'is_exam_day', 'menu_type', 
            'historical_avg_attendance', 'previous_waste_percentage'
        ])
        
        # Predict
        predicted_meals = model.predict(input_data)[0]
        
        # Ensure it's a realistic integer number of meals
        predicted_meals = int(round(predicted_meals))
        if predicted_meals <= 0:
            predicted_meals = 10 # Fallback minimum
            
        return jsonify({
            "predicted_meals": predicted_meals
        })
        
    except Exception as e:
        return jsonify({"error": str(e)}), 400

if __name__ == '__main__':
    from waitress import serve
    serve(app, host="0.0.0.0", port=5000)

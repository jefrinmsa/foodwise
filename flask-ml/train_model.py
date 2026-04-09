import pandas as pd
import numpy as np
from sklearn.ensemble import RandomForestRegressor
from sklearn.model_selection import train_test_split
import joblib

# Generate synthetic historical data for training
def generate_data(num_samples=1000):
    np.random.seed(42)
    
    data = []
    for _ in range(num_samples):
        day_of_week = np.random.randint(1, 8) # 1 (Mon) to 7 (Sun)
        is_holiday = int(np.random.choice([0, 1], p=[0.9, 0.1]))
        is_exam_day = int(np.random.choice([0, 1], p=[0.9, 0.1]))
        
        # menu_type mapping: 0=veg, 1=non-veg, 2=special
        menu_type = np.random.randint(0, 3) 
        
        historical_avg_attendance = np.random.randint(150, 250)
        previous_waste_percentage = round(np.random.uniform(5.0, 20.0), 2)
        
        # Logic to generate actual attendance (target variable)
        base_attendance = historical_avg_attendance
        if is_holiday:
            base_attendance *= 0.6  # fewer students
        if is_exam_day:
            base_attendance *= 1.1  # more students
            
        if day_of_week in [6, 7]: # weekend
            base_attendance *= 0.8
            
        if menu_type == 1: # non-veg
            base_attendance *= 1.15
        elif menu_type == 2: # special
            base_attendance *= 1.25
            
        # Waste penalty (if previous waste was high, they might cook less or fewer people might show up if quality was bad)
        if previous_waste_percentage > 15:
            base_attendance *= 0.95
            
        # Add some noise
        noise = np.random.randint(-15, 15)
        actual_attendance = int(base_attendance + noise)
        
        # Ensure it doesn't drop below 0
        actual_attendance = max(10, actual_attendance)
        
        data.append([
            day_of_week, is_holiday, is_exam_day, menu_type, 
            historical_avg_attendance, previous_waste_percentage, 
            actual_attendance
        ])
        
    df = pd.DataFrame(data, columns=[
        'day_of_week', 'is_holiday', 'is_exam_day', 'menu_type',
        'historical_avg_attendance', 'previous_waste_percentage',
        'actual_attendance'
    ])
    return df

print("Generating synthetic data...")
df = generate_data()

print("Training Random Forest model...")
X = df[['day_of_week', 'is_holiday', 'is_exam_day', 'menu_type', 
        'historical_avg_attendance', 'previous_waste_percentage']]
y = df['actual_attendance']

X_train, X_test, y_train, y_test = train_test_split(X, y, test_size=0.2, random_state=42)

model = RandomForestRegressor(n_estimators=100, random_state=42)
model.fit(X_train, y_train)

score = model.score(X_test, y_test)
print(f"Model trained successfully. R^2 Score on test set: {score:.2f}")

# Save the model
model_filename = 'model.pkl'
joblib.dump(model, model_filename)
print(f"Model saved to {model_filename}")

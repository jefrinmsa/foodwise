import os
import re

dirs = [r"src\main\java\com\hostel\foodwaste\model", r"src\main\java\com\hostel\foodwaste\dto"]

for d in dirs:
    if not os.path.exists(d): continue
    for f in os.listdir(d):
        if f.endswith(".java"):
            path = os.path.join(d, f)
            with open(path, "r", encoding="utf-8") as file:
                content = file.read()
            
            if "@Data" not in content:
                continue # Already processed
                
            # extract fields
            fields = re.findall(r'private\s+([A-Za-z0-9_<>]+)\s+([A-Za-z0-9_]+)\s*(?:=.*?)?;', content)
            
            methods = "\n"
            for t, n in fields:
                CapN = n[0].upper() + n[1:]
                methods += f"    public {t} get{CapN}() {{ return {n}; }}\n"
                methods += f"    public void set{CapN}({t} {n}) {{ this.{n} = {n}; }}\n"
                
            # Quick constructor for empty
            methods += f"    public {f[:-5]}() {{}}\n"
                
            content = content.replace("@Data\n", "")
            content = content.replace("@NoArgsConstructor\n", "")
            content = content.replace("@AllArgsConstructor\n", "")
            content = content.replace("@Data", "")
            content = content.replace("@NoArgsConstructor", "")
            content = content.replace("@AllArgsConstructor", "")
            content = content.replace("import lombok.Data;\n", "")
            content = content.replace("import lombok.NoArgsConstructor;\n", "")
            content = content.replace("import lombok.AllArgsConstructor;\n", "")
            
            # Insert methods before last brace
            last_brace_idx = content.rfind('}')
            if last_brace_idx != -1:
                content = content[:last_brace_idx] + methods + "}\n"
            
            with open(path, "w", encoding="utf-8") as file:
                file.write(content)

print("Lombok removed and getters/setters added!")

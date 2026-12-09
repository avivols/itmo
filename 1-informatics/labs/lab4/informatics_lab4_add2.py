# Author = Avilova Arina Andreevna
# Group = P3130
# Date = 17.12.2025

import hcl2
import configparser

with open("/Users/orina/Desktop/itmo/informatics/labs/lab4/schedule.hcl", "r", encoding="utf-8") as f:
    data = hcl2.load(f)  #analysing content of .hcl and converting to python object

config = configparser.ConfigParser() #creating a python ini file object 
config.optionxform = str  #keeping register

config["Schedule"] = {} #root section

#creatiing sctructure of ini file
#days of week
for i, day in enumerate(data["schedule"], start=1):
    day_section = f"Day_{i}"
    config[day_section] = {
        "date": day["date"],
        "day_of_week": day["day_of_week"]
    }

    #classes
    for j, cls in enumerate(day["classes"], start=1):
        class_section = f"Day_{i}_Class_{j}"
        config[class_section] = cls


output_file = "/Users/orina/Desktop/itmo/informatics/labs/lab4/schedule_add2.ini"
with open(output_file, "w", encoding="utf-8") as f:
    config.write(f, space_around_delimiters=True)


with open(output_file, "r", encoding="utf-8") as f:
    ini_content = f.read()

print(ini_content)


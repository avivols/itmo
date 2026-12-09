# Author = Avilova Arina Andreevna
# Group = P3130
# Date = 28.11.2025

import polars as pl

table = pl.read_excel("/Users/orina/Desktop/итмо/информатика/лабы/ЛР№5/Informatics_Lab5.xlsx", columns=range(25))
table=table.slice(1,12).select([table.columns[i] for i in range(len(table.columns)) if i not in [3, 5]])
table=table.select([table.columns[i] for i in range(len(table.columns)) if i not in [8, 13, 18]])
table.columns=[
    "Переменная",
    "Выражение",
    "Значение",
    "", 
    "15", 
    "14", 
    "13", 
    "12", 
    "11", 
    "10", 
    "9", 
    "8", 
    "7", 
    "6", 
    "5", 
    "4", 
    "3", 
    "2", 
    "1", 
    "0"
]

with pl.Config(tbl_rows=-1, tbl_cols=-1):
    print(table)

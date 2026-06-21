import pandas as pd
import numpy as np

df=pd.DataFrame({
    'CustomerID': [1,2,2,3,5],
    'Age': [25, np.nan, 30,22,40],
    'Salary': [50000, 60000, np.nan, 45000, 30000],
    'Category': ['Electronics', 'Home', 'Electronics', 'Electronics', 'Home'],
    'Price': [100, 200, 150, 300, 400]
})

print (df)
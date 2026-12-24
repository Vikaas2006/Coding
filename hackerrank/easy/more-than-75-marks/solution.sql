SELECT Name
FROM STUDENTS
WHERE Marks > 75
ORDER BY RIGHT(Name, 3), ID ASC;
/*
1. WHERE Marks > 75 filters students scoring above 75.
2. RIGHT(Name, 3) extracts the last 3 characters.
3. ORDER BY sorts by last 3 characters (ASC by default).
4. ID ASC sorts students with matching endings by ID.
*/

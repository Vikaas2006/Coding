# Higher Than 75 Marks

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Query the *Name* of any student in **STUDENTS** who scored higher than $75$ *Marks*. Order your output by the *last three characters* of each name. If two or more students both have names ending in the same last three characters (i.e.: Bobby, Robby, etc.), secondary sort them by ascending *ID*.

**Input Format**

The **STUDENTS** table is described as follows:
<img src="https://s3.amazonaws.com/hr-challenge-images/12896/1443815243-94b941f556-1.png" />
The *Name* column only contains uppercase (`A`-`Z`) and lowercase (`a`-`z`) letters.

**Constraints**

 

**Output Format**

## Solution

**Language:** SQL  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-24T09:20:18.749Z  

```sql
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

```

---

[View on HackerRank](https://www.hackerrank.com/challenges/more-than-75-marks/problem)
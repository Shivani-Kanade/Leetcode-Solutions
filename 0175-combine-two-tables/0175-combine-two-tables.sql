# Write your MySQL query statement below
Select p.firstName , p.lastName , A.city , A.state 
From Person P 
Left Join Address A Using (personId)
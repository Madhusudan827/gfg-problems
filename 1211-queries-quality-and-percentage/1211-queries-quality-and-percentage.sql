select query_name,
 round (Avg(CASE 
     WHEN position<=500  THEN rating/position END),2)  as Quality ,
 round(Count(
    Case 
    When rating<3  THEN 1 end)*100/count(rating),2) as poor_query_percentage


from queries group by
query_name;


-- Synced seamlessly with LeetHub Pro
-- Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
-- Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna
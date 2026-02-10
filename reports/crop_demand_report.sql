-- Seasonal Crop Availability and Buyer Demand Report
-- This query joins crops, seasons, crop_health, harvest, and supply_requests 
-- to provide a comprehensive look at what's available vs what's requested.

SELECT 
    s.name AS Season,
    c.crop_name AS Crop,
    c.expected_quantity AS Expected_Kg,
    h.actual_quantity AS Harvested_Kg,
    ch.status AS Health_Status,
    b.name AS Buyer_Name,
    sr.requested_quantity AS Requested_Kg,
    sr.status AS Request_Status
FROM crops c
JOIN seasons s ON c.season_id = s.id
LEFT JOIN crop_health ch ON c.id = ch.crop_id
LEFT JOIN harvest h ON c.id = h.crop_id
LEFT JOIN supply_requests sr ON h.id = sr.harvest_id
LEFT JOIN buyers b ON sr.buyer_id = b.id
ORDER BY s.name, c.crop_name;

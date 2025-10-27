INSERT INTO flights(code,name,source,destination,travel_date,departure_time,arrival_time,economy_seats,business_seats,economy_fare,business_fare) VALUES
('CD455','CloudAir 455','DEL','GAU', (CURRENT_DATE + INTERVAL '1 day'), '12:33','14:33',120,20,5000,12000),
('IC548','IndiCloud 548','DEL','BOM', (CURRENT_DATE + INTERVAL '1 day'), '09:00','11:00',120,20,4500,11000),
('IC7896','IndiCloud 7896','GAU','DEL', (CURRENT_DATE + INTERVAL '1 day'), '15:00','17:00',120,20,5200,12500);
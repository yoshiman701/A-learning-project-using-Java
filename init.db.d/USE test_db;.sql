USE test_db;

-- select * from sys.databases;
-- select * from sys.objects where type = 'U';
-- SELECT * FROM product;
-- SELECT * FROM VehicleInfo;
-- SELECT * FROM Vehicle;
-- SELECT id, name, password, auth FROM users;
-- SELECT * FROM UserInfo;
-- SELECT * FROM information_schema.tables WHERE table_name = 'product';
-- SELECT * FROM information_schema.tables WHERE table_name = 'user';
-- SELECT * FROM information_schema.tables WHERE table_name = 'users';
-- SELECT CodeID, DisplayName FROM CodeMaster WHERE CodeType = 'A'
-- SELECT CustomerInfo.customer_name_kana,CustomerInfo.customer_name_kanji,CustomerInfo.customer_adress,VehicleInfo.vehicle_id,VehicleInfo.vehicle_name,VehicleInfo.maker_name FROM VehicleInfo INNER JOIN CustomerInfo ON CustomerInfo.customer_id = VehicleInfo.customer_id

-- DROP TABLE IF EXISTS UserInfo;
-- DROP TABLE IF EXISTS CustomerInfo;
-- DROP TABLE IF EXISTS VehicleInfo;
select v1_0.vehicle_id,v1_0.maker_name,v1_0.update_date,v1_0.vehicle_name from vehicleinfo v1_0 where v1_0.vehicle_id=1

IF NOT EXISTS(SELECT * FROM sys.databases WHERE name = 'test_db')
BEGIN
    CREATE DATABASE test_db;
END
GO

USE test_db;
GO

IF EXISTS (SELECT * FROM sys.tables WHERE name = 'VehicleInfo' AND type = 'U')
BEGIN
    DROP TABLE VehicleInfo
END
GO
-- テーブルが存在しない場合のみ作成
IF NOT EXISTS (SELECT * FROM sys.tables WHERE name = 'VehicleInfo' AND type = 'U')
BEGIN
    CREATE TABLE VehicleInfo (
        [vehicle_id] INT NOT NULL IDENTITY(1,1) PRIMARY KEY
        , [vehicle_name] NVARCHAR(20)
        , [maker_name] NVARCHAR(20)
        , [customer_id] INT
        , [update_date] DATETIME2 NOT NULL DEFAULT (CAST(SYSDATETIME() AT TIME ZONE 'UTC' AT TIME ZONE 'Tokyo Standard Time' AS DATETIME))
    );
    -- 新規登録時にregister_date,update_dateに日時を挿入
    ALTER TABLE VehicleInfo ADD register_date DATETIME DEFAULT (CAST(SYSDATETIME() AT TIME ZONE 'UTC' AT TIME ZONE 'Tokyo Standard Time' AS DATETIME));
END
GO

BEGIN
    INSERT INTO VehicleInfo (vehicle_name, maker_name, customer_id) VALUES(N'アイシス', N'トヨタ', 1);
    INSERT INTO VehicleInfo (vehicle_name, maker_name, customer_id) VALUES(N'アクア', N'トヨタ', 2);
    INSERT INTO VehicleInfo (vehicle_name, maker_name, customer_id) VALUES(N'アルト', N'スズキ', 3);
    INSERT INTO VehicleInfo (vehicle_name, maker_name, customer_id) VALUES(N'ミラリース', N'ダイハツ', 3);
END
GO

-- トリガーにより更新時に自動で日付が入る
CREATE OR ALTER TRIGGER UpdateTimestampTrigger_UserInfo
ON UserInfo
AFTER UPDATE
AS
BEGIN
    UPDATE UserInfo
    SET update_date = GETDATE()
	WHERE id IN (SELECT id FROM inserted)
END
GO

CREATE OR ALTER TRIGGER UpdateTimestampTrigger_CustomerInfo
ON CustomerInfo
AFTER UPDATE
AS
BEGIN
    UPDATE CustomerInfo
    SET update_date = GETDATE()
	WHERE customer_id IN (SELECT customer_id FROM inserted)
END
GO

CREATE OR ALTER TRIGGER UpdateTimestampTrigger_VehicleInfo
ON VehicleInfo
AFTER UPDATE
AS
BEGIN
    UPDATE VehicleInfo
    SET update_date = GETDATE()
	WHERE vehicle_id IN (SELECT vehicle_id FROM inserted)
END
GO

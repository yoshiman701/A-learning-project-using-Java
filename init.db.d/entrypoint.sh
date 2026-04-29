#!/bin/bash
set -e

echo "Starting SQL Server..."

# SQL Server起動（バックグラウンド）
/opt/mssql/bin/sqlservr &

# 起動待ち
echo "Waiting for SQL Server to be ready..."
for i in {1..30}; do
    /opt/mssql-tools/bin/sqlcmd -S localhost -U sa -P "Passw0rd" -C -Q "SELECT 1" && break
    echo "Waiting..."
    sleep 1
done

echo "SQL Server is ready."

# init.sql 実行
echo "Running init.sql..."
/opt/mssql-tools/bin/sqlcmd -S localhost -U sa -P "Passw0rd" -C -i /docker-initdb.d/init.sql

echo "Initialization complete."

# コンテナを終了させない（重要）
wait

FROM mcr.microsoft.com/mssql/server:2022-latest

USER root

RUN ACCEPT_EULA=Y apt-get update && \
    ACCEPT_EULA=Y apt-get install -y mssql-tools unixodbc-dev && \
    echo 'export PATH="$PATH:/opt/mssql-tools/bin"' >> ~/.bashrc

# SQL Serverの設定を変更してリモート接続を許可
# まず、sqlcmdを使ってSQL Serverに接続し、設定を変更します
# 例として、saユーザのパスワードを設定し、リモート接続を有効にします

# 環境変数にSAパスワードを設定（適宜変更してください）
ENV SA_PASSWORD=Passw0rd

# SQL Server起動後にリモート接続を有効にするスクリプトを作成
# RUN /bin/bash -c " \
#     /opt/mssql/bin/sqlservr & \
#     sleep 30 && \
#     /opt/mssql-tools/bin/sqlcmd -S localhost -U sa -P $SA_PASSWORD -Q \"\
#         ALTER LOGIN sa ENABLE;\" && \
#     /opt/mssql-tools/bin/sqlcmd -S localhost -U sa -P $SA_PASSWORD -Q \"\
#         EXEC sp_configure 'remote access', 1; RECONFIGURE;\" && \
#         EXEC sp_configure 'show advanced options', 1; RECONFIGURE;\" \
#     && pkill sqlservr"
# RUN /bin/bash -c " \
#     /opt/mssql/bin/sqlservr & \
#     sleep 30 && \
#     /opt/mssql-tools/bin/sqlcmd -S localhost,1433 -U sa -P $SA_PASSWORD -Q \"\
#         ALTER LOGIN sa ENABLE;\" && \
#     /opt/mssql-tools/bin/sqlcmd -S localhost,1433 -U sa -P $SA_PASSWORD -Q \"\
#         EXEC sp_configure 'remote access', 1; RECONFIGURE;\" && \
#     /opt/mssql-tools/bin/sqlcmd -S localhost,1433 -U sa -P $SA_PASSWORD -Q \"\
#         EXEC sp_configure 'show advanced options', 1; RECONFIGURE;\" && \
#     pkill sqlservr"
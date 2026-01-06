@echo off
echo Fixing database configurations for all services...

REM Fix product-service
powershell -Command "(Get-Content 'microservices\product-service\src\main\resources\application.properties') -replace 'localhost:3306', 'localhost:3307' -replace 'password=Vanipriya@5', 'password=root' | Set-Content 'microservices\product-service\src\main\resources\application.properties'"

REM Fix order-service
powershell -Command "(Get-Content 'microservices\order-service\src\main\resources\application.properties') -replace 'localhost:3306', 'localhost:3307' -replace 'password=Vanipriya@5', 'password=root' | Set-Content 'microservices\order-service\src\main\resources\application.properties'"

REM Fix payment-service
powershell -Command "(Get-Content 'microservices\payment-service\src\main\resources\application.properties') -replace 'localhost:3306', 'localhost:3307' -replace 'password=Vanipriya@5', 'password=root' | Set-Content 'microservices\payment-service\src\main\resources\application.properties'"

REM Fix delivery-service
powershell -Command "(Get-Content 'microservices\delivery-service\src\main\resources\application.properties') -replace 'localhost:3306', 'localhost:3307' -replace 'password=Vanipriya@5', 'password=root' | Set-Content 'microservices\delivery-service\src\main\resources\application.properties'"

REM Fix admin-service
powershell -Command "(Get-Content 'microservices\admin-service\src\main\resources\application.properties') -replace 'localhost:3306', 'localhost:3307' -replace 'password=Vanipriya@5', 'password=root' | Set-Content 'microservices\admin-service\src\main\resources\application.properties'"

echo Database configurations fixed!
echo Now restart your services.
pause
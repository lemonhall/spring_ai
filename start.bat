@echo off
echo =================================================
echo    Spring AI 演示项目启动脚本
echo =================================================
echo.

echo 检查Java环境...
java -version >nul 2>&1
if %errorlevel% neq 0 (
    echo 错误: 未找到Java环境，请安装Java 17或更高版本
    echo 下载地址: https://adoptium.net/
    pause
    exit /b 1
)

echo Java环境检查通过！

echo.
echo 检查Maven环境...
mvn -version >nul 2>&1
if %errorlevel% neq 0 (
    echo 警告: 未找到Maven，请安装Maven 3.6或更高版本
    echo 下载地址: https://maven.apache.org/download.cgi
    echo.
    echo 或者您也可以使用IDE（如IntelliJ IDEA或Eclipse）导入项目
    pause
    exit /b 1
)

echo Maven环境检查通过！

echo.
echo 正在启动Spring AI演示项目...
echo 请稍候，首次启动可能需要下载依赖包...
echo.

mvn spring-boot:run

echo.
echo 项目已停止运行
pause
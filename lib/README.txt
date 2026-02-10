REQUIRED LIBRARIES
==================

This application requires external libraries to connect to MySQL and generate PDF reports.
Please download the following JAR files and place them in this 'lib' folder:

1. MySQL Connector/J (JDBC Driver)
   - Filename: mysql-connector-j-8.x.x.jar
   - Download: https://dev.mysql.com/downloads/connector/j/

2. JasperReports Library (and dependencies)
   - Filename: jasperreports-6.x.x.jar
   - Dependencies (usually found in the JasperReports distribution 'lib' folder):
     - commons-beanutils-x.x.x.jar
     - commons-collections-x.x.x.jar
     - commons-digester-x.x.x.jar
     - commons-logging-x.x.x.jar
     - itext-2.1.7.js1.jar (or similar PDF library)
   - Download: https://community.jaspersoft.com/project/jasperreports-library

Once you have placed these JAR files here, run 'compile.bat' to build the project.

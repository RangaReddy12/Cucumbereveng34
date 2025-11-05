@tag
Feature:
As Admin user i want to login and verify Modules
@validdata
Scenario:
Login with valid data
Given i want to launch url "http://orangehrm.qedgetech.com/" in a browser
When i enter user as "Admin"
And i enter password as "Qedge123!@#"
And i click login button
Then i verify login succcess
When i close browser
@Multipedata
Scenario Outline:
as admin user i want test login with multiple data
Given i want to launch url "http://orangehrm.qedgetech.com/" in a browser
When i enter user as "<username>"
And i enter password as "<password>"
And i click login button
Then i verify login succcess
When i close browser
Examples:
|username|password|
|Admin|Qedge123!@#|
|Admin|Qedge123|
||Qedge123!@#|
|Admin||
|||
|Admin|Qedge123!@#|
|ranga|Qedge123!@#|
|Admin|Qedge123!@#|
@addemp
Scenario Outline:
As admin user i want to add employees with multiple data
Given i want to launch url "http://orangehrm.qedgetech.com/" in a browser
When i enter user as "Admin"
And i enter password as "Qedge123!@#"
And i click login button
Then i verify login succcess
When user navigate to add employee page
When user enter fname as "<Firstname>"
When user enter mname as "<Middlename>"
When user enter lname as "<Lastname>"
When capture Employee id
When user clicm save button
Then verify employee id in table
When i close browser
Examples:
|Firstname|Middlename|Lastname|
|Akhi1|selenium123|manual178|
|Akhi134|selenium1|manual561|
|Akhi1t6|selenium145|manual1|
|Akhi145|selenium134|manual341|
|Akhi123|selenium145|manual145|
|Akhi134|selenium1344|manual134|



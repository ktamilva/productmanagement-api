1.Create Folder(D:\ThoughtSuite\Source\Android\ProductManagement\api)
2.Navigate to the folder in command prompt
3.composer create-project laravel/laravel ##NameofProject##
4.cd ##folderCreated##
5.php -S localhost:8000 -t public
6.Open Browser, Check http://localhost:8000/
7.Create Model for each table
	php artisan make:model ##tableName##
8.Create Controller for each table
9.Update Route for each method of controllers

Deploy in heroku
Add source to github
Create App with PHP framework(build pack heroku/php)
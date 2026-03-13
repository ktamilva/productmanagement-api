<?php

use Illuminate\Http\Request;
use Illuminate\Support\Facades\Route;
use App\Http\Controllers\AreaController;
use App\Http\Controllers\BrandController;
use App\Http\Controllers\ColorController;
use App\Http\Controllers\ClientController;
use App\Http\Controllers\EmployeeController;
use App\Http\Controllers\AppUsersController;
use App\Http\Controllers\InventoryHistoryController;
use App\Http\Controllers\OrderHistoryController;
use App\Http\Controllers\PaymentHistoryController;
use App\Http\Controllers\ProductController;
use App\Http\Controllers\ProductPriceController;
use App\Http\Controllers\ProductStockController;
use App\Http\Controllers\StockController;
use App\Http\Controllers\WarehouseController;
/*
|--------------------------------------------------------------------------
| API Routes
|--------------------------------------------------------------------------
|
| Here is where you can register API routes for your application. These
| routes are loaded by the RouteServiceProvider within a group which
| is assigned the "api" middleware group. Enjoy building your API!
|
*/

Route::middleware('auth:sanctum')->get('/user', function (Request $request) {
    return $request->user();
});

Route::get('/area/getAll', [AreaController::class, 'getAll']);
Route::get('/area/get/{id}', [AreaController::class, 'get']);
Route::post('/area/insert', [AreaController::class, 'insert']);
Route::post('/area/update', [AreaController::class, 'update']);
Route::post('/area/delete', [AreaController::class, 'delete']);

Route::get('/brand/getAll', [BrandController::class, 'getAll']);
Route::get('/brand/get/{id}', [BrandController::class, 'get']);
Route::post('/brand/insert', [BrandController::class, 'insert']);
Route::post('/brand/update', [BrandController::class, 'update']);
Route::post('/brand/delete', [BrandController::class, 'delete']);

Route::get('/color/ping', [ColorController::class, 'ping']);
Route::get('/color/getAll', [ColorController::class, 'getAll']);
Route::get('/color/get/{id}', [ColorController::class, 'get']);
Route::post('/color/insert', [ColorController::class, 'insert']);
Route::post('/color/update', [ColorController::class, 'update']);
Route::post('/color/delete', [ColorController::class, 'delete']);

Route::get('/client/getAll', [ClientController::class, 'getAll']);
Route::get('/client/get/{id}', [ClientController::class, 'get']);
Route::post('/client/insert', [ClientController::class, 'insert']);
Route::post('/client/update', [ClientController::class, 'update']);
Route::post('/client/delete', [ClientController::class, 'delete']);

Route::get('/employee/getAll', [EmployeeController::class, 'getAll']);
Route::get('/employee/get/{id}', [EmployeeController::class, 'get']);
Route::post('/employee/insert', [EmployeeController::class, 'insert']);
Route::post('/employee/update', [EmployeeController::class, 'update']);
Route::post('/employee/delete', [EmployeeController::class, 'delete']);

Route::get('/inventoryHistory/getAll', [InventoryHistoryController::class, 'getAll']);
Route::get('/inventoryHistory/get/{id}', [InventoryHistoryController::class, 'get']);
Route::post('/inventoryHistory/insert', [InventoryHistoryController::class, 'insert']);
Route::post('/inventoryHistory/update', [InventoryHistoryController::class, 'update']);
Route::post('/inventoryHistory/delete', [InventoryHistoryController::class, 'delete']);

Route::get('/orderHistory/getAll', [OrderHistoryController::class, 'getAll']);
Route::get('/orderHistory/get/{id}', [OrderHistoryController::class, 'get']);
Route::post('/orderHistory/insert', [OrderHistoryController::class, 'insert']);
Route::post('/orderHistory/update', [OrderHistoryController::class, 'update']);
Route::post('/orderHistory/delete', [OrderHistoryController::class, 'delete']);

Route::get('/paymentHistory/getAll', [PaymentHistoryController::class, 'getAll']);
Route::get('/paymentHistory/get/{id}', [PaymentHistoryController::class, 'get']);
Route::post('/paymentHistory/insert', [PaymentHistoryController::class, 'insert']);
Route::post('/paymentHistory/update', [PaymentHistoryController::class, 'update']);
Route::post('/paymentHistory/delete', [PaymentHistoryController::class, 'delete']);

Route::get('/product/getAll', [ProductController::class, 'getAll']);
Route::get('/product/get/{id}', [ProductController::class, 'get']);
Route::post('/product/insert', [ProductController::class, 'insert']);
Route::post('/product/update', [ProductController::class, 'update']);
Route::post('/product/delete', [ProductController::class, 'delete']);

Route::get('/productPrice/getAll', [ProductPriceController::class, 'getAll']);
Route::get('/productPrice/get/{productId}/{warehouseId}', [ProductPriceController::class, 'get']);
Route::post('/productPrice/insert', [ProductPriceController::class, 'insert']);
Route::post('/productPrice/update', [ProductPriceController::class, 'update']);
Route::post('/productPrice/delete', [ProductPriceController::class, 'delete']);
Route::get('/productPrice/getProductsByProductIdAndWareHouseId/{productId}/{warehouseId}', [ProductPriceController::class, 'get']);
Route::get('/productPrice/getProductsByWareHouseId/{warehouseId}', [ProductPriceController::class, 'getProductsByWareHouseId']);
Route::get('/productPrice/getAllProductsWithPrice/{warehouseId}', [ProductPriceController::class, 'getAllProductsWithPrice']);


Route::get('/productStock/getAll', [ProductStockController::class, 'getAll']);
Route::get('/productStock/get/{id}', [ProductStockController::class, 'get']);
Route::post('/productStock/insert', [ProductStockController::class, 'insert']);
Route::post('/productStock/update', [ProductStockController::class, 'update']);
Route::post('/productStock/delete', [ProductStockController::class, 'delete']);

Route::get('/stock/getAll', [StockController::class, 'getAll']);
Route::get('/stock/getAllProductsWithStock/{warehouseId}', [StockController::class, 'getAllProductsWithStock']);
Route::get('/stock/get/{productId}/{warehouseId}', [StockController::class, 'get']);
Route::post('/stock/insert', [StockController::class, 'insert']);
Route::post('/stock/update', [StockController::class, 'update']);
Route::post('/stock/delete', [StockController::class, 'delete']);

Route::get('/appUser/getAll', [AppUsersController::class, 'getAll']);
Route::get('/appUser/get/{id}', [AppUsersController::class, 'get']);
Route::post('/appUser/insert', [AppUsersController::class, 'insert']);
Route::post('/appUser/update', [AppUsersController::class, 'update']);
Route::post('/appUser/delete', [AppUsersController::class, 'delete']);
Route::post('/login', [AppUsersController::class, 'login']);

Route::get('/warehouse/getAll', [WarehouseController::class, 'getAll']);
Route::get('/warehouse/get/{id}', [WarehouseController::class, 'get']);
Route::post('/warehouse/insert', [WarehouseController::class, 'insert']);
Route::post('/warehouse/update', [WarehouseController::class, 'update']);
Route::post('/warehouse/delete', [WarehouseController::class, 'delete']);

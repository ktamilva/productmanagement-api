<?php
namespace App\Http\Controllers;

use Illuminate\Foundation\Auth\Access\AuthorizesRequests;
use Illuminate\Foundation\Bus\DispatchesJobs;
use Illuminate\Foundation\Validation\ValidatesRequests;
use App\Http\Controllers\Controller;
use App\Models\Stock;
use Illuminate\Http\Request;
use Illuminate\Support\Facades\DB;

class StockController extends Controller
{
  public function getAll(){
      return Stock::all();
  }


  public function getAllProductsWithStock($warehouseId){

      return DB::table('product')
      ->join('brandMaster','brandMaster.Id','=','product.brandId')
      ->join('colorMaster','colorMaster.Id','=','product.colorId')
      ->leftJoin('stock',
      function($join) use ($warehouseId){
        $join->on('stock.productId','=','product.Id');
        $join->on('stock.warehouseId','=', DB::Raw($warehouseId));
      })
      ->select('product.Id as id',
      'product.name as productName',
      'brandMaster.name as brandName',
      'colorMaster.Name as colorName',
      'product.details as productDetails',
      'product.productId as productId',
       DB::Raw('ifnull(stock.remainingStockQuantity,0) as remainingStockQuantity'))
      ->get();
  }

  public function get($productId, $warehouseId){
    $stock = Stock::where('productId', $productId)->where('warehouseId', $warehouseId)->first();
    if($stock==null)
        return response('Not found', 404);
    return $stock;
  }

  public function insert(Request $request){
    $newstock= new Stock;

    $newstock->productId=$request->productId;
    $newstock->warehouseId=$request->warehouseId;
    $newstock->remainingStockQuantity=$request->remainingStockQuantity;

    $newstock->save();
    return $newstock;
  }

  public function update(Request $request){
      $stock = Stock::where('productId', $request->productId)->where('warehouseId', $request->warehouseId)->first();

      $stock->remainingStockQuantity=$request->remainingStockQuantity;

      $stock->save();
      return $stock;
    }

  public function reduceStock(Request $request){
    $stock = Stock::where('productId', $request->productId)->where('warehouseId', $request->warehouseId)->first();

    $stock->remainingStockQuantity=$stock->remainingStockQuantity - $request->remainingStockQuantity;

    $stock->save();

    return $stock;
  }


    public function delete(Request $request){
          $stock=Stock::where('id', $request->id)->first();

          if($stock==null)
              return response('Not found', 404);

          $stock->delete();
    }

    
    public function notificationList(){
      return DB::table('stock')
      ->join('product','product.Id','=','stock.productId')
      ->join('warehouseMaster','warehouseMaster.Id','=','stock.warehouseId')
      ->select('product.Id as productId',
      'product.name as productName',
      'warehouseMaster.name as warehouseName',
       DB::Raw('ifnull(stock.remainingStockQuantity,0) as remainingStockQuantity'))
       ->where('stock.remainingStockQuantity', '<', DB::raw('100'))
      ->get();
    }
}

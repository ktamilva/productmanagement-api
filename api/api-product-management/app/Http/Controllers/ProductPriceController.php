<?php
namespace App\Http\Controllers;

use Illuminate\Foundation\Auth\Access\AuthorizesRequests;
use Illuminate\Foundation\Bus\DispatchesJobs;
use Illuminate\Foundation\Validation\ValidatesRequests;
use App\Http\Controllers\Controller;
use App\Models\ProductPrice;
use Illuminate\Http\Request;
use Illuminate\Support\Facades\DB;

class ProductPriceController extends Controller
{
  public function getAll(){
      return ProductPrice::all();
  }
    
  public function getAllProductsWithPrice($warehouseId){

      return DB::table('product')
      ->join('brandMaster','brandMaster.Id','=','product.brandId')
      ->join('colorMaster','colorMaster.Id','=','product.colorId')
      ->leftJoin('productPrice',
      function($join) use ($warehouseId){
        $join->on('productPrice.productId','=','product.Id');
        $join->on('productPrice.warehouseId','=', DB::Raw($warehouseId));
      })
      ->select('product.Id as id',
      'product.name as productName',
      'brandMaster.name as brandName',
      'colorMaster.Name as colorName',
      'product.details as productDetails',
      'product.productId as productId',
       DB::Raw('ifnull(productPrice.productPrice,0) as productPrice'),
       DB::Raw('ifnull(productPrice.standardPrice,0) as standardPrice'))
      ->get();
  }

  public function get($productId, $warehouseId){
    $productPrice = ProductPrice::where('productId', $productId)->where('warehouseId', $warehouseId)->first();
    if($productPrice==null)
        return response('Not found', 404);
    return $productPrice;
  }

  public function insert(Request $request){
    $newproductPrice= new ProductPrice;

    $newproductPrice->productId=$request->productId;
    $newproductPrice->warehouseId=$request->warehouseId;
    $newproductPrice->range=$request->range;
    $newproductPrice->productPrice=$request->productPrice;
    $newproductPrice->discount=$request->discount;
    $newproductPrice->standardPrice=$request->standardPrice;

    $newproductPrice->save();
    return $newproductPrice;
  }

  public function update(Request $request){
      $productPrice = ProductPrice::where('productId', $request->productId)->where('warehouseId', $request->warehouseId)->first();

      $productPrice->range=$request->range;
      $productPrice->productPrice=$request->productPrice;
      $productPrice->discount=$request->discount;
      $productPrice->standardPrice=$request->standardPrice;


      $productPrice->save();
      return $productPrice;
    }


    public function delete(Request $request){
          $productPrice=ProductPrice::where('id', $request->id)->first();

          if($productPrice==null)
              return response('Not found', 404);

          $productPrice->delete();
    }


    public function getProductsByWareHouseId($warehouseId){
      return getAllProductsWithPrice($warehouseId);
    }
}

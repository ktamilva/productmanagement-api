<?php
namespace App\Http\Controllers;

use Illuminate\Foundation\Auth\Access\AuthorizesRequests;
use Illuminate\Foundation\Bus\DispatchesJobs;
use Illuminate\Foundation\Validation\ValidatesRequests;
use App\Http\Controllers\Controller;
use App\Models\ProductStock;
use Illuminate\Http\Request;

class ProductStockController extends Controller
{
  public function getAll(){
      return ProductStock::all();
  }

  public function get($id){
    $productStock = ProductStock::where('id', $id)->first();
    if($productStock==null)
        return response('Not found', 404);
    return $productStock;
  }

  public function insert(Request $request){
    $newproductStock= new ProductStock;

    $newproductStock->name=$request->name;

    $newproductStock->isActive=$request->isActive==null ? "1" : $request->isActive;

    $newproductStock->save();
    return $newproductStock;
  }

  public function update(Request $request){
      $productStock = ProductStock::where('id', $request->id)->first();

      $productStock->name=$request->name;

      $productStock->isActive=$request->isActive==null ? "1" : $request->isActive;

      $productStock->save();
      return $productStock;
    }


    public function delete(Request $request){
          $productStock=ProductStock::where('id', $request->id)->first();

          if($productStock==null)
              return response('Not found', 404);

          $productStock->delete();
    }
}

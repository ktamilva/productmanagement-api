<?php
namespace App\Http\Controllers;

use Illuminate\Foundation\Auth\Access\AuthorizesRequests;
use Illuminate\Foundation\Bus\DispatchesJobs;
use Illuminate\Foundation\Validation\ValidatesRequests;
use App\Http\Controllers\Controller;
use App\Models\Product;
use App\Models\AppResponse;
use Illuminate\Http\Request;

class ProductController extends Controller
{
  public function getAll(){
      return Product::all();
  }

  public function get($id){
    $product = Product::where('id', $id)->first();
    if($product==null)
        return response('Not found', 404);
    return $product;
  }

  public function insert(Request $request){
    $newproduct= new Product;

    $newproduct->name=$request->name;
    $newproduct->details=$request->details;
    $newproduct->productId=$request->productId;
    $newproduct->colorId=$request->colorId;
    $newproduct->brandId=$request->brandId;
    $newproduct->remarks=$request->remarks;

    $newproduct->save();
    return $newproduct;
  }

  public function update(Request $request){
      $product = Product::where('id', $request->id)->first();

      $product->name=$request->name;      
      $product->details=$request->details;
      $product->productId=$request->productId;
      $product->colorId=$request->colorId;
      $product->brandId=$request->brandId;
      $product->remarks=$request->remarks;


      $product->save();
      return $product;
    }


    public function delete(Request $request){
          $product=Product::where('id', $request->id)->first();

          if($product==null)
              return response('Not found', 404);

          $product->delete();
          return response()->json(new AppResponse("Success",""));
    }
}

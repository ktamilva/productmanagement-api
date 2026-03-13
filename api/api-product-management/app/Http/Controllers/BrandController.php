<?php
namespace App\Http\Controllers;

use Illuminate\Foundation\Auth\Access\AuthorizesRequests;
use Illuminate\Foundation\Bus\DispatchesJobs;
use Illuminate\Foundation\Validation\ValidatesRequests;
use App\Http\Controllers\Controller;
use App\Models\Brand;
use Illuminate\Http\Request;

class BrandController extends Controller
{
  public function getAll(){
      return Brand::all();
  }

  public function get($id){
    $brand = Brand::where('id', $id)->first();
    if($brand==null)
        return response('Not found', 404);
    return $brand;
  }

  public function insert(Request $request){
    $newbrand= new brand;

    $newbrand->name=$request->name;

    $newbrand->isActive=$request->isActive==null ? "1" : $request->isActive;

    $newbrand->save();
  }

  public function update(Request $request){
      $brand = Brand::where('id', $request->id)->first();

      $brand->name=$request->name;

      $brand->isActive=$request->isActive==null ? "1" : $request->isActive;

      $brand->save();
    }


    public function delete(Request $request){
          $brand=Brand::where('id', $request->id)->first();

          if($brand==null)
              return response('Not found', 404);

          $brand->delete();
    }
}

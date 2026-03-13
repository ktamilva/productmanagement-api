<?php
namespace App\Http\Controllers;

use Illuminate\Foundation\Auth\Access\AuthorizesRequests;
use Illuminate\Foundation\Bus\DispatchesJobs;
use Illuminate\Foundation\Validation\ValidatesRequests;
use App\Http\Controllers\Controller;
use App\Models\Warehouse;
use Illuminate\Http\Request;

class WarehouseController extends Controller
{
  public function getAll(){
      return Warehouse::all();
  }

  public function get($id){
    $warehouse = Warehouse::where('id', $id)->first();
    if($warehouse==null)
        return response('Not found', 404);
    return $warehouse;
  }

  public function insert(Request $request){
    $newwarehouse= new Warehouse;

    $newwarehouse->name=$request->name;

    $newwarehouse->isActive=$request->isActive==null ? "1" : $request->isActive;

    $newwarehouse->save();
  }

  public function update(Request $request){
      $warehouse = Warehouse::where('id', $request->id)->first();

      $warehouse->name=$request->name;

      $warehouse->isActive=$request->isActive==null ? "1" : $request->isActive;

      $warehouse->save();
    }


    public function delete(Request $request){
          $warehouse=Warehouse::where('id', $request->id)->first();

          if($warehouse==null)
              return response('Not found', 404);

          $warehouse->delete();
    }
}

<?php
namespace App\Http\Controllers;

use Illuminate\Foundation\Auth\Access\AuthorizesRequests;
use Illuminate\Foundation\Bus\DispatchesJobs;
use Illuminate\Foundation\Validation\ValidatesRequests;
use App\Http\Controllers\Controller;
use App\Models\Area;
use Illuminate\Http\Request;

class AreaController extends Controller
{
  public function getAll(){
      return Area::all();
  }

  public function get($id){
    $area = Area::where('id', $id)->first();
    if($area==null)
        return response('Not found', 404);
    return $area;
  }

  public function insert(Request $request){
    $newarea= new Area;

    $newarea->name=$request->name;

    $newarea->isActive=$request->isActive==null ? "1" : $request->isActive;

    $newarea->save();
  }

  public function update(Request $request){
      $area = Area::where('id', $request->id)->first();

      $area->name=$request->name;

      $area->isActive=$request->isActive==null ? "1" : $request->isActive;

      $area->save();
    }


    public function delete(Request $request){
          $area=Area::where('id', $request->id)->first();

          if($area==null)
              return response('Not found', 404);

          $area->delete();
    }
}

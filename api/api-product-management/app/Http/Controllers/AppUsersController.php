<?php
namespace App\Http\Controllers;

use Illuminate\Foundation\Auth\Access\AuthorizesRequests;
use Illuminate\Foundation\Bus\DispatchesJobs;
use Illuminate\Foundation\Validation\ValidatesRequests;
use App\Http\Controllers\Controller;
use App\Models\AppUsers;
use Illuminate\Http\Request;

class AppUsersController extends Controller
{
  public function getAll(){
      return AppUsers::all();
  }

  public function get($id){
    $appUsers = AppUsers::where('id', $id)->first();
    if($appUsers==null)
        return response('Not found', 404);
    return $appUsers;
  }

  public function insert(Request $request){
    $newappUsers= new AppUsers;

    $newappUsers->name=$request->name;
    $newappUsers->userName=$request->userName;
    $newappUsers->password=$request->password;
    $newappUsers->role=$request->role;
    $newappUsers->location=$request->location;
    $newappUsers->areaId=$request->areaId;
    $newappUsers->warehouseid=$request->warehouseId;

    $newappUsers->save();
  }

  public function update(Request $request){
      $appUsers = AppUsers::where('id', $request->id)->first();

      $appUsers->name=$request->name;
      $appUsers->userName=$request->userName;
      $appUsers->password=$request->password;
      $appUsers->role=$request->role;
      $appUsers->location=$request->location;
      $appUsers->areaId=$request->areaId;
      $appUsers->warehouseid=$request->warehouseId;

      $appUsers->save();
    }


    public function delete(Request $request){
          $appUsers=AppUsers::where('id', $request->id)->first();

          if($appUsers==null)
              return response('Not found', 404);

          $appUsers->delete();
    }


      public function login(Request $request){
          $appUsers = AppUsers::where('userName', $request->userName)->where('password', $request->password)->first();

          if($appUsers==null)
              return response('Unauthorized', 401);

          return $appUsers;
        }
}

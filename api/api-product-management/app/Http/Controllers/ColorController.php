<?php
namespace App\Http\Controllers;

use Illuminate\Foundation\Auth\Access\AuthorizesRequests;
use Illuminate\Foundation\Bus\DispatchesJobs;
use Illuminate\Foundation\Validation\ValidatesRequests;
use App\Http\Controllers\Controller;
use App\Models\Color;
use Illuminate\Http\Request;

class ColorController extends Controller
{

  public function ping(){
      return 'test ping';
  }

  public function getAll(){
      return Color::all();
  }

  public function get($id){
    $color = Color::where('id', $id)->first();
    if($color==null)
        return response('Not found', 404);
    return $color;
  }

  public function insert(Request $request){
    $newcolor= new Color;

    $newcolor->name=$request->name;

    $newcolor->isActive=$request->isActive==null ? "1" : $request->isActive;

    $newcolor->save();
  }

  public function update(Request $request){
      $color = Color::where('id', $request->id)->first();

      $color->name=$request->name;

      $color->isActive=$request->isActive==null ? "1" : $request->isActive;

      $color->save();
    }


    public function delete(Request $request){
          $color=Color::where('id', $request->id)->first();

          if($color==null)
              return response('Not found', 404);

          $color->delete();
    }
}

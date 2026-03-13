<?php
namespace App\Http\Controllers;

use Illuminate\Foundation\Auth\Access\AuthorizesRequests;
use Illuminate\Foundation\Bus\DispatchesJobs;
use Illuminate\Foundation\Validation\ValidatesRequests;
use App\Http\Controllers\Controller;
use App\Models\InventoryHistory;
use Illuminate\Http\Request;
use App\Models\AppResponse;
use DateTime;

class InventoryHistoryController extends Controller
{
  public function getAll(){
      return InventoryHistory::all();
  }

  public function get($id){
    $inventoryHistory = InventoryHistory::where('productId', $id)->first();
    if($inventoryHistory==null)
        return response('Not found', 404);
    return $inventoryHistory;
  }

  public function insert(Request $request){
    $newinventoryHistory= new InventoryHistory;

    $newinventoryHistory->productId=$request->productId;
    $newinventoryHistory->incomingStock=$request->incomingStock;
    $newinventoryHistory->outgoingStock=$request->outgoingStock;
    $newinventoryHistory->incomingStockDate=DateTime::createFromFormat('m-d-Y',  $request->incomingStockDate);
    $newinventoryHistory->warehouseId=$request->warehouseId;

    $newinventoryHistory->save();
    $newinventoryHistory->incomingStockDate=null;
    return $newinventoryHistory;
  }

  public function update(Request $request){
      $inventoryHistory = InventoryHistory::where('id', $request->id)->first();

      $inventoryHistory->productid=$request->productid;
      $inventoryHistory->incomingStock=$request->incomingStock;
      $inventoryHistory->outgoingStock=$request->outgoingStock;
      $inventoryHistory->incomingStockDate=$request->incomingStockDate;
      $inventoryHistory->warehouseId=$request->warehouseid;

      $inventoryHistory->save();
      $inventoryHistory->incomingStockDate=null;
      return $inventoryHistory;
    }


    public function delete(Request $request){
          $inventoryHistory=InventoryHistory::where('id', $request->id)->first();

          if($inventoryHistory==null)
              return response('Not found', 404);

          $inventoryHistory->delete();
    }

    public function notifyAdmin(Request $request){
      return response()->json(new AppResponse("Success",""));
    }

}

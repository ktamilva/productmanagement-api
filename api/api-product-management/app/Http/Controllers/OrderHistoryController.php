<?php
namespace App\Http\Controllers;

use Illuminate\Foundation\Auth\Access\AuthorizesRequests;
use Illuminate\Foundation\Bus\DispatchesJobs;
use Illuminate\Foundation\Validation\ValidatesRequests;
use App\Http\Controllers\Controller;
use App\Models\OrderHistory;
use App\Models\AppResponse;
use Illuminate\Http\Request;
use Illuminate\Support\Facades\DB;

class OrderHistoryController extends Controller
{
  public function getAll(){
    return DB::table('orderHistory')
    ->join('product','product.Id','=','orderHistory.productId')
    ->join('warehouseMaster','warehouseMaster.Id','=','orderHistory.warehouseId')
    ->select('product.Id as productId',
    'product.name as productName',
    'warehouseMaster.name as warehouseName',
    'orderHistory.quantity',
    'orderHistory.createdBy',
    'orderHistory.created_at as createdOn')     
    ->get();
  }

  public function get($id){
    $orderHistory = OrderHistory::where('productid', $id)->first();
    if($orderHistory==null)
        return response('Not found', 404);
    return $orderHistory;
  }

  public function insert(Request $request){
    $neworderHistory= new OrderHistory;

    $neworderHistory->productId=$request->productId;
    $neworderHistory->quantity=$request->quantity;
    $neworderHistory->createdBy=$request->createdBy;
    $neworderHistory->warehouseId=$request->warehouseId;
    $neworderHistory->save();

    return $neworderHistory;
  }

  public function update(Request $request){
      $orderHistory = OrderHistory::where('id', $request->id)->first();

      $orderHistory->productId=$request->productId;
      $orderHistory->quantity=$request->quantity;
      $orderHistory->save();

      return $orderHistory;
    }


    public function delete(Request $request){
          $orderHistory=OrderHistory::where('id', $request->id)->first();

          if($orderHistory==null)
              return response('Not found', 404);

          $orderHistory->delete();
    }

    public function sendOrderToAdmin(Request $request){
      return response()->json(new AppResponse("Success",""));
    }
}

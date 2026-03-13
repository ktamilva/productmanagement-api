<?php
namespace App\Http\Controllers;

use Illuminate\Foundation\Auth\Access\AuthorizesRequests;
use Illuminate\Foundation\Bus\DispatchesJobs;
use Illuminate\Foundation\Validation\ValidatesRequests;
use App\Http\Controllers\Controller;
use App\Models\Client;
use App\Models\AppResponse;
use Illuminate\Http\Request;

class ClientController extends Controller
{
  public function getAll(){
      return Client::all();
  }

  public function get($id){
    $client = Client::where('id', $id)->first();
    if($client==null)
        return response('Not found', 404);
    return $client;
  }

  public function insert(Request $request){
    $newclient= new Client;

    $newclient->name=$request->name;
    $newclient->address=$request->address;
    $newclient->areaid=$request->areaId;
    $newclient->customerid=$request->customerId;
    $newclient->creditLimit=$request->creditLimit;
    $newclient->remarks=$request->remarks;
    $newclient->paymentBalance=$request->paymentBalance;

    $newclient->save();
    return $newclient;
  }

  public function update(Request $request){
      $client = Client::where('id', $request->id)->first();

      $client->name=$request->name;
      $client->address=$request->address;
      $client->areaid=$request->areaId;
      $client->customerid=$request->customerId;
      $client->creditLimit=$request->creditLimit;
      $client->remarks=$request->remarks;
      $client->paymentBalance=$request->paymentBalance;
      $client->save();

      return $client;
    }


    public function delete(Request $request){
          $client=Client::where('id', $request->id)->first();

          if($client==null)
              return response('Not found', 404);

          $client->delete();
          return response()->json(new AppResponse("Success",""));
    }
}

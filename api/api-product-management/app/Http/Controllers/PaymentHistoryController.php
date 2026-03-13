<?php
namespace App\Http\Controllers;

use Illuminate\Foundation\Auth\Access\AuthorizesRequests;
use Illuminate\Foundation\Bus\DispatchesJobs;
use Illuminate\Foundation\Validation\ValidatesRequests;
use App\Http\Controllers\Controller;
use App\Models\PaymentHistory;
use Illuminate\Http\Request;

class PaymentHistoryController extends Controller
{
  public function getAll(){
      return PaymentHistory::all();
  }

  public function get($id){
    $paymentHistory = PaymentHistory::where('id', $id)->first();
    if($paymentHistory==null)
        return response('Not found', 404);
    return $paymentHistory;
  }

  public function insert(Request $request){
    $newpaymentHistory= new PaymentHistory;

    $newpaymentHistory->clientId=$request->clientId;
    $newpaymentHistory->amountPaid=$request->amountPaid;
    $newpaymentHistory->paymentMode=$request->paymentMode;
    $newpaymentHistory->referenceNumber=$request->referenceNumber;
    $newpaymentHistory->paymentCollectedBy=$request->paymentCollectedBy;

    $newpaymentHistory->save();
    return $newpaymentHistory;
  }

  public function update(Request $request){
      $paymentHistory = PaymentHistory::where('id', $request->id)->first();

      $paymentHistory->clientId=$request->clientId;
      $paymentHistory->amountPaid=$request->amountPaid;
      $paymentHistory->paymentMode=$request->paymentMode;
      $paymentHistory->referenceNumber=$request->referenceNumber;
      $paymentHistory->paymentCollectedBy=$request->paymentCollectedBy;

      $paymentHistory->save();
      return $paymentHistory;
    }


    public function delete(Request $request){
          $paymentHistory=PaymentHistory::where('id', $request->id)->first();

          if($paymentHistory==null)
              return response('Not found', 404);

          $paymentHistory->delete();
    }
}

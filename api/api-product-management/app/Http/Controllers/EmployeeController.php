<?php
namespace App\Http\Controllers;

use Illuminate\Foundation\Auth\Access\AuthorizesRequests;
use Illuminate\Foundation\Bus\DispatchesJobs;
use Illuminate\Foundation\Validation\ValidatesRequests;
use App\Http\Controllers\Controller;
use App\Models\Employee;
use App\Models\AppResponse;
use Illuminate\Http\Request;

class EmployeeController extends Controller
{
  public function getAll(){
      return Employee::all();
  }

  public function get($id){
    $employee = Employee::where('id', $id)->first();
    if($employee==null)
        return response('Not found', 404);
    return $employee;
  }

  public function insert(Request $request){
    $newemployee= new Employee;

    $newemployee->name=$request->name;
    $newemployee->address=$request->address;
    $newemployee->areaid=$request->areaId;
    $newemployee->employeeid=$request->employeeId;
    $newemployee->idProof=$request->idProof;
    $newemployee->bankDetails=$request->bankDetails;

    $newemployee->save();
    return $newemployee;
  }

  public function update(Request $request){
      $employee = Employee::where('id', $request->id)->first();

      $employee->name=$request->name;
      $employee->address=$request->address;
      $employee->areaid=$request->areaId;
      $employee->employeeid=$request->employeeId;
      $employee->idProof=$request->idProof;
      $employee->bankDetails=$request->bankDetails;

      $employee->save();
      return $employee;
    }


    public function delete(Request $request){
          $employee=Employee::where('id', $request->id)->first();

          if($employee==null)
              return response('Not found', 404);

          $employee->delete();

          return response()->json(new AppResponse("Success",""));
    }
}

package com.example.productmanagement.repository;

import android.widget.ArrayAdapter;
import android.widget.Toast;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

import com.example.productmanagement.application.ProductManagementApplication;
import com.example.productmanagement.datamodel.AppResponse;
import com.example.productmanagement.datamodel.Client;
import com.example.productmanagement.datamodel.Employee;
import com.example.productmanagement.service.EmployeeApi;
import com.example.productmanagement.service.RetrofitService;
import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;

import java.io.IOException;
import java.sql.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class EmployeeRepository {
    private static EmployeeRepository employeeRepository;

    public static EmployeeRepository getInstance(){
        if (employeeRepository == null){
            employeeRepository = new EmployeeRepository();
        }
        return employeeRepository;
    }

    private EmployeeApi employeeApi;

    public EmployeeRepository(){
        employeeApi = RetrofitService.createService(EmployeeApi.class);
    }

    public MutableLiveData<List<Employee>> getEmployeeList() {

        MutableLiveData<List<Employee>> employeeListData = new MutableLiveData<>();
        Call<JsonArray> _getEmployeelist=employeeApi.getEmployeeList();

        _getEmployeelist.enqueue(new Callback<JsonArray>() {
            @Override
            public void onResponse(Call<JsonArray> call,
                                   Response<JsonArray> response) {

                if (response.isSuccessful()){
                    List<Employee> employeeResponse = Arrays.asList(new Gson().fromJson(response.body().toString(), Employee[].class));
                    employeeListData.setValue(employeeResponse);
                }

            }

            @Override
            public void onFailure(Call<JsonArray> call, Throwable t) {
                if(t instanceof IOException){
                    ProductManagementApplication.isNetworkAvailable();
                }
                employeeListData.setValue(null);
            }

        });
        return employeeListData;
    }


    public MutableLiveData<Employee> getEmployee(int employeeID){
        final MutableLiveData<Employee> employeeData = new MutableLiveData<>();
        Call<JsonObject> _getEmployee=employeeApi.getEmployee(employeeID);
        _getEmployee.enqueue(new Callback<JsonObject>() {
            @Override
            public void onResponse(Call<JsonObject> call,
                                   Response<JsonObject> response) {
                if (response.isSuccessful()){
                    //LOGD(TAG, "onResponse 0: " + response.body().toString());
                    Employee employeeResponse = new Gson().fromJson(response.body().toString(), Employee.class);

                    employeeData.setValue(employeeResponse);
                }
            }

            @Override
            public void onFailure(Call<JsonObject> call, Throwable t) {
                if(t instanceof IOException){
                    ProductManagementApplication.isNetworkAvailable();
                }
                employeeData.setValue(null);
            }
        });
        return employeeData;
    }

    public MutableLiveData<Employee> insertEmployee(Employee employee){
        final MutableLiveData<Employee> employeeData = new MutableLiveData<>();
        Call<JsonObject> _getEmployee=employeeApi.insertEmployee(new Gson().fromJson(employee.toString(), JsonObject.class));
        _getEmployee.enqueue(new Callback<JsonObject>() {
            @Override
            public void onResponse(Call<JsonObject> call,
                                   Response<JsonObject> response) {
                if (response.isSuccessful()){
                    //LOGD(TAG, "onResponse 0: " + response.body().toString());
                    Employee employeeResponse = new Gson().fromJson(response.body().toString(), Employee.class);

                    employeeData.setValue(employeeResponse);
                }
            }

            @Override
            public void onFailure(Call<JsonObject> call, Throwable t) {
                if(t instanceof IOException){
                    ProductManagementApplication.isNetworkAvailable();
                }
                employeeData.setValue(null);
            }
        });
        return employeeData;
    }

    public MutableLiveData<Employee> updateEmployee(Employee employee){
        final MutableLiveData<Employee> employeeData = new MutableLiveData<>();
        Call<JsonObject> _getEmployee=employeeApi.updateEmployee(new Gson().fromJson(employee.toString(), JsonObject.class));
        _getEmployee.enqueue(new Callback<JsonObject>() {
            @Override
            public void onResponse(Call<JsonObject> call,
                                   Response<JsonObject> response) {
                if (response.isSuccessful()){
                    //LOGD(TAG, "onResponse 0: " + response.body().toString());
                    Employee employeeResponse = new Gson().fromJson(response.body().toString(), Employee.class);

                    employeeData.setValue(employeeResponse);
                }
            }

            @Override
            public void onFailure(Call<JsonObject> call, Throwable t) {
                if(t instanceof IOException){
                    ProductManagementApplication.isNetworkAvailable();
                }
                employeeData.setValue(null);
            }
        });
        return employeeData;
    }

    public MutableLiveData<AppResponse> deleteEmployee(int employeeId){
        Employee employee=new Employee();
        employee.setId(employeeId);
        final MutableLiveData<AppResponse> employeeData = new MutableLiveData<>();
        Call<JsonObject> deleteEmployee=employeeApi.deleteEmployee(new Gson().fromJson(employee.toString(), JsonObject.class));
        deleteEmployee.enqueue(new Callback<JsonObject>() {
            @Override
            public void onResponse(Call<JsonObject> call,
                                   Response<JsonObject> response) {
                if (response.isSuccessful()){
                    //LOGD(TAG, "onResponse 0: " + response.body().toString());
                    AppResponse appResponse = new Gson().fromJson(response.body().toString(), AppResponse.class);

                    employeeData.setValue(appResponse);
                }
            }

            @Override
            public void onFailure(Call<JsonObject> call, Throwable t) {
                if(t instanceof IOException){
                    ProductManagementApplication.isNetworkAvailable();
                }
                employeeData.setValue(null);
            }
        });
        return employeeData;
    }
}

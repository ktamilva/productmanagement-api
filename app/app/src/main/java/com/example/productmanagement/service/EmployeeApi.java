package com.example.productmanagement.service;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;

import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Path;
import retrofit2.http.Query;

public interface EmployeeApi {
    @GET("employee/getAll")
    Call<JsonArray> getEmployeeList();

    @GET("employee/get/{id}")
    Call<JsonObject> getEmployee(@Path("id") int employeeId);

    @POST("employee/insert")
    Call<JsonObject> insertEmployee(@Body JsonObject employee);

    @POST("employee/update")
    Call<JsonObject> updateEmployee(@Body JsonObject employee);

    @POST("employee/delete")
    Call<JsonObject> deleteEmployee(@Body JsonObject employee);
}

package com.example.productmanagement.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.example.productmanagement.datamodel.AppResponse;
import com.example.productmanagement.datamodel.Client;
import com.example.productmanagement.datamodel.Employee;
import com.example.productmanagement.repository.EmployeeRepository;

import java.util.List;

public class EmployeeViewModel extends ViewModel {
    //private MutableLiveData<List<Employee>> mutableLiveData;
    private EmployeeRepository employeeRepository;

    public void init(){
//        if (mutableLiveData != null){
//            return;
//        }
        employeeRepository = EmployeeRepository.getInstance();
    }

    public LiveData<List<Employee>> getEmployeeList() {
        return employeeRepository.getEmployeeList();
    }


    public LiveData<Employee> get(int employeeID){
        return employeeRepository.getEmployee(employeeID);
    }

    public LiveData<Employee> insertEmployee(Employee employee){
        return employeeRepository.insertEmployee(employee);
    }

    public LiveData<Employee> updateEmployee(Employee employee){
        return employeeRepository.updateEmployee(employee);
    }

    public LiveData<AppResponse> deleteEmployee(int employeeId){
        return employeeRepository.deleteEmployee(employeeId);
    }
}

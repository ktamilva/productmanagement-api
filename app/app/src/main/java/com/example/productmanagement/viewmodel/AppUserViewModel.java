package com.example.productmanagement.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.example.productmanagement.datamodel.AppUser;
import com.example.productmanagement.repository.AppUserRepository;

import java.util.List;

public class AppUserViewModel extends ViewModel {
    private AppUserRepository appUserRepository;

    public void init(){
        appUserRepository = AppUserRepository.getInstance();
    }


    public LiveData<AppUser> get(int appUserID){
        return appUserRepository.getAppUser(appUserID);
    }

    public LiveData<AppUser> login(String userName, String password){
        return appUserRepository.login(userName,password);
    }

    public void insertAppUser(AppUser appUser){
        appUserRepository.insertAppUser(appUser);
    }

    public void updateAppUser(AppUser appUser){
        appUserRepository.updateAppUser(appUser);
    }

    public void deleteAppUser(int appUserId){
        appUserRepository.deleteAppUser(appUserId);
    }
}

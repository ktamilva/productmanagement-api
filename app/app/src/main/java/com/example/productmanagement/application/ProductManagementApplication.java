package com.example.productmanagement.application;

import android.app.Application;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatDelegate;

public class ProductManagementApplication extends Application {
    private static ProductManagementApplication instance;
    private static Context appContext;

    public static ProductManagementApplication getInstance() {
        return instance;
    }

    public static Context getAppContext() {
        return appContext;
    }

    public void setAppContext(Context mAppContext) {
        this.appContext = mAppContext;
    }

    @Override
    public void onCreate() {
        super.onCreate();
        instance = this;

        this.setAppContext(getApplicationContext());
        AppCompatDelegate.setCompatVectorFromResourcesEnabled(true);
    }

    public String getLoggedInUsername() {
        return loggedInUsername;
    }

    public void setLoggedInUsername(String loggedInUsername) {
        this.loggedInUsername = loggedInUsername;
    }

    private String loggedInUsername;
    private String userRole;

    public int getLoggedInUserId() {
        return loggedInUserId;
    }

    public void setLoggedInUserId(int loggedInUserId) {
        this.loggedInUserId = loggedInUserId;
    }

    private int loggedInUserId;

    public String getuserRole() {
        return this.userRole;
    }

    public void setuserRole(String _userRole) {
        this.userRole = _userRole;
    }

    public static boolean isNetworkAvailable(){
        ConnectivityManager cm = (ConnectivityManager)getInstance().getSystemService(Context.CONNECTIVITY_SERVICE);
        NetworkInfo networkInfo = cm.getActiveNetworkInfo();
        if(networkInfo != null && networkInfo.isConnected()){
            //Toast.makeText(getInstance().getApplicationContext(), "Network is available", Toast.LENGTH_LONG).show();
        } else {
            Toast.makeText(getInstance().getApplicationContext(), "Please check your internet connection", Toast.LENGTH_LONG).show();
        }
        return true;
    }
    public static void showMessage(String message){
        Toast.makeText(getInstance().getApplicationContext(), message, Toast.LENGTH_LONG).show();
    }
}
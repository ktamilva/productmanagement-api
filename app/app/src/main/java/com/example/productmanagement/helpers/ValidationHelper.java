package com.example.productmanagement.helpers;

import android.text.Editable;

import androidx.annotation.Nullable;

public class ValidationHelper {
    public static boolean IsValueEnteredInTextBox(String text){
        return !text.equalsIgnoreCase("");
    }
}

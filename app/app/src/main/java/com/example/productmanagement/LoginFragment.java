package com.example.productmanagement;


import android.os.Bundle;
import android.text.Editable;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProviders;

import com.example.productmanagement.R;
import com.example.productmanagement.application.ProductManagementApplication;
import com.example.productmanagement.application.ProductManagementConstants;
import com.example.productmanagement.viewmodel.AppUserViewModel;
import com.example.productmanagement.viewmodel.ProductPriceViewModel;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;

/**
 * Fragment representing the login screen for Product Management.
 */
public class LoginFragment extends Fragment {
    private TextInputEditText passwordEditText;
    private TextInputEditText userNameEditText;
    private TextInputLayout passwordTextInput;
    private TextInputLayout userNameTextInput;

    AppUserViewModel appUserViewModel;

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        appUserViewModel = ViewModelProviders.of(getActivity()).get(AppUserViewModel.class);
        appUserViewModel.init();

    }

    @Override
    public View onCreateView(
            @NonNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View view = inflater.inflate(R.layout.prodmgmt_login_fragment, container, false);

        passwordTextInput = view.findViewById(R.id.password_text_input);
        passwordEditText = view.findViewById(R.id.password_edit_text);
        userNameEditText = view.findViewById(R.id.username_text_edit);
        userNameTextInput = view.findViewById(R.id.username_text_input);

        MaterialButton nextButton = view.findViewById(R.id.next_button);

        nextButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (!isPasswordValid(passwordEditText.getText())) {
                    passwordTextInput.setError(getString(R.string.prodmgmt_error_password));
                } else {
                    String userName= userNameEditText.getText().toString();
                    String password= passwordEditText.getText().toString();

                    appUserViewModel.login(userName,password).observe(getViewLifecycleOwner(),appUser -> {
                        if(appUser==null){
                            passwordTextInput.setError(getString(R.string.prodmgmt_invalid_credentials));
                            return;
                        }
                        else{
                            ProductManagementApplication.getInstance().setuserRole(appUser.getRole());
                            ProductManagementApplication.getInstance().setLoggedInUserId(appUser.getId());
                            ProductManagementApplication.getInstance().setLoggedInUsername(appUser.getName());
                            passwordTextInput.setError(null);
                            ((NavigationHost) getActivity()).navigateTo(new DashboardFragment(), false); // Navigate to the next Fragment
                        }
                    });

                }
            }
        });

        passwordEditText.setOnKeyListener(new View.OnKeyListener() {
            @Override
            public boolean onKey(View view, int i, KeyEvent keyEvent) {
                if (isPasswordValid(passwordEditText.getText())) {
                    passwordTextInput.setError(null); //Clear the error
                }
                return false;
            }
        });
        return view;
    }

    private boolean isPasswordValid(@Nullable Editable text) {
        return text != null;
    }


}

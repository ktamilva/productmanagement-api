package com.example.productmanagement;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.AutoCompleteTextView;
import android.widget.EditText;
import android.widget.ImageButton;

import androidx.activity.OnBackPressedCallback;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProviders;

import com.example.productmanagement.adapters.AutoCompleteCustomArrayAdapter;
import com.example.productmanagement.application.ProductManagementApplication;
import com.example.productmanagement.datamodel.Area;
import com.example.productmanagement.datamodel.Employee;
import com.example.productmanagement.datamodel.Area;
import com.example.productmanagement.datamodel.Employee;
import com.example.productmanagement.helpers.ValidationHelper;
import com.example.productmanagement.viewmodel.AreaViewModel;
import com.example.productmanagement.viewmodel.ClientViewModel;
import com.example.productmanagement.viewmodel.EmployeeViewModel;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputLayout;

import java.util.ArrayList;
import java.util.List;


public class EmployeeAddFragment extends Fragment {
    ImageButton backArrow;

    String selectedAreaId="";
    MaterialButton btnSaveEmployee;
    MaterialButton btnResetEmployee;

    EditText editTextEmployeeName;
    EditText editTextEmployeeAddress;
    AutoCompleteTextView autoCompleteEmployeeArea;
    EditText editTextEmployeeId;
    EditText editTextEmployeeIdProof;
    EditText editTextBankDetails;

    TextInputLayout employeeNameInput;
    TextInputLayout employeeAddressInput;
    TextInputLayout employeeAreaInput;
    TextInputLayout employeeIdInput;
    TextInputLayout employeeIdProofInput;
    TextInputLayout employeeBankDetailsInput;
    EmployeeViewModel employeeViewModel;
    AreaViewModel areaViewModel;

    int employeeId=0;
    public EmployeeAddFragment(){
        super();
    }

    public EmployeeAddFragment(int employeeId){
        super();
        this.employeeId=employeeId;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setHasOptionsMenu(true);
        // This callback will only be called when MyFragment is at least Started.
        OnBackPressedCallback callback = new OnBackPressedCallback(true /* enabled by default */) {
            @Override
            public void handleOnBackPressed() {
                backArrow.callOnClick();
            }
        };
        requireActivity().getOnBackPressedDispatcher().addCallback(this, callback);
    }

    @Override
    public View onCreateView(
            @NonNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        // Inflate the layout for this fragment with the ProductGrid theme
        View view = inflater.inflate(R.layout.prodmgmt_employee_add, container, false);

        backArrow= view.findViewById(R.id.back_arrow);
        backArrow.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    ((NavigationHost) getActivity()).navigateTo(new EmployeeListFragment(), false);
                }
        });

        employeeViewModel = ViewModelProviders.of(this).get(EmployeeViewModel.class);
        employeeViewModel.init();

        areaViewModel = ViewModelProviders.of(this).get(AreaViewModel.class);
        areaViewModel.init();

        btnSaveEmployee= view.findViewById(R.id.btnSaveEmployee);
        btnResetEmployee= view.findViewById(R.id.btnResetEmployee);


        editTextEmployeeName = view.findViewById(R.id.employeeName_editText);
        editTextEmployeeAddress = view.findViewById(R.id.employeeAddress_editText);
        autoCompleteEmployeeArea = view.findViewById(R.id.employeeArea_dropdown);
        editTextEmployeeId = view.findViewById(R.id.employeeId_editText);
        editTextEmployeeIdProof = view.findViewById(R.id.employeeIdProof_editText);
        editTextBankDetails = view.findViewById(R.id.employeeBankDetails_editText);

        //auto complete Area dropdown
        areaViewModel.getAreaList().observe(getViewLifecycleOwner(),areaList->{
            if(areaList!=null) {
                List<AutoCompleteObject> autoCompleteObjectList = new ArrayList<AutoCompleteObject>();
                for (Area area : areaList) {
                    AutoCompleteObject autoCompleteObject = new AutoCompleteObject();
                    autoCompleteObject.setId(String.valueOf(area.getId()));
                    autoCompleteObject.setName(area.getName());
                    autoCompleteObjectList.add(autoCompleteObject);
                }
                AutoCompleteCustomArrayAdapter areaArrayAdapter = new AutoCompleteCustomArrayAdapter(getContext(), R.layout.prodmgmt_autocomplete, autoCompleteObjectList);
                autoCompleteEmployeeArea.setAdapter(areaArrayAdapter);
            }
        });

        autoCompleteEmployeeArea.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View arg1, int position, long arg3) {
                Object item = parent.getItemAtPosition(position);
                if (item instanceof AutoCompleteObject){
                    AutoCompleteObject area=(AutoCompleteObject) item;
                    selectedAreaId=area.getId();
                }
            }
        });

        //fill values on edit mode
        if(employeeId!=0){
            employeeViewModel.get(employeeId).observe(getViewLifecycleOwner(),employee -> {
                if(employee!=null) {
                    editTextEmployeeName.setText(employee.getName());
                    editTextEmployeeAddress.setText(employee.getAddress());
                    editTextEmployeeId.setText(employee.getEmployeeId());
                    editTextEmployeeIdProof.setText(employee.getIdProof());
                    editTextBankDetails.setText(employee.getBankDetails());
                    selectedAreaId = String.valueOf(employee.getAreaId());
                    areaViewModel.get(employee.getAreaId()).observe(getViewLifecycleOwner(), area -> {
                        if(area!=null) {
                            autoCompleteEmployeeArea.setText(area.getName());
                        }
                    });
                }
            });

        }

        employeeNameInput = view.findViewById(R.id.employeeName);
        employeeAddressInput = view.findViewById(R.id.employeeAddress);
        employeeAreaInput = view.findViewById(R.id.employeeArea);
        employeeIdInput = view.findViewById(R.id.employeeId);
        employeeIdProofInput = view.findViewById(R.id.employeeIdProof);
        employeeBankDetailsInput = view.findViewById(R.id.employeeBankDetails);


        btnResetEmployee.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                editTextEmployeeName.setText("");
                editTextEmployeeAddress.setText("");
                autoCompleteEmployeeArea.setText("");
                editTextEmployeeId.setText("");
                editTextEmployeeIdProof.setText("");
                editTextBankDetails.setText("");
            }
        });


        btnSaveEmployee.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                boolean validationFailed=false;
                if (!ValidationHelper.IsValueEnteredInTextBox(editTextEmployeeName.getText().toString())) {
                    employeeNameInput.setError("Please enter Employee Name");
                    validationFailed=true;
                }
                else{
                    employeeNameInput.setError(null);
                }

                if (!ValidationHelper.IsValueEnteredInTextBox(editTextEmployeeAddress.getText().toString())) {
                    employeeAddressInput.setError("Please enter Employee Address");
                    validationFailed=true;
                }
                else{
                    employeeAddressInput.setError(null);
                }


                if (!ValidationHelper.IsValueEnteredInTextBox(editTextEmployeeId.getText().toString())) {
                    employeeIdInput.setError("Please enter Employee ID");
                    validationFailed=true;
                }
                else{
                    employeeIdInput.setError(null);
                }

                if (!ValidationHelper.IsValueEnteredInTextBox(editTextEmployeeIdProof.getText().toString())) {
                    employeeIdProofInput.setError("Please enter Employee ID Proof");
                    validationFailed=true;
                }
                else{
                    employeeIdProofInput.setError(null);
                }

                if (!ValidationHelper.IsValueEnteredInTextBox(editTextBankDetails.getText().toString())) {
                    employeeBankDetailsInput.setError("Please enter Bank Details");
                    validationFailed=true;
                }
                else{
                    employeeBankDetailsInput.setError(null);
                }


                if (selectedAreaId.equalsIgnoreCase("")) {
                    employeeAreaInput.setError("Please select area");
                    validationFailed=true;
                }
                else{
                    employeeAreaInput.setError(null);
                }

                if(!validationFailed) {
                    if(employeeId==0) {
                        Employee employee = new Employee();
                        employee.setName(editTextEmployeeName.getText().toString());
                        employee.setAddress(editTextEmployeeAddress.getText().toString());
                        employee.setAreaId(Integer.parseInt(selectedAreaId));
                        employee.setEmployeeId(editTextEmployeeId.getText().toString());
                        employee.setIdProof(editTextEmployeeIdProof.getText().toString());
                        employee.setBankDetails(editTextBankDetails.getText().toString());
                        employeeViewModel.insertEmployee(employee).observe(getViewLifecycleOwner(),employee1 -> {
                            if(employee1!=null){
                                ProductManagementApplication.showMessage("Data saved successfully");
                                ((NavigationHost) getActivity()).navigateTo(new EmployeeListFragment(), false); // Navigate to the next Fragment
                            }
                        });
                    }
                    else{
                        Employee employee = new Employee();
                        employee.setId(employeeId);
                        employee.setName(editTextEmployeeName.getText().toString());
                        employee.setAddress(editTextEmployeeAddress.getText().toString());
                        employee.setAreaId(Integer.parseInt(selectedAreaId));
                        employee.setEmployeeId(editTextEmployeeId.getText().toString());
                        employee.setIdProof(editTextEmployeeIdProof.getText().toString());
                        employee.setBankDetails(editTextBankDetails.getText().toString());
                        employeeViewModel.updateEmployee(employee).observe(getViewLifecycleOwner(),employee1 -> {
                            if(employee1!=null){
                                ProductManagementApplication.showMessage("Data saved successfully");
                                ((NavigationHost) getActivity()).navigateTo(new EmployeeListFragment(), false); // Navigate to the next Fragment
                            }
                        });
                    }
                }
            }
        });


        return view;
    }

    @Override
    public void onCreateOptionsMenu(Menu menu, MenuInflater menuInflater) {
        menuInflater.inflate(R.menu.prodmgmt_toolbar_menu, menu);
        super.onCreateOptionsMenu(menu, menuInflater);
    }
}

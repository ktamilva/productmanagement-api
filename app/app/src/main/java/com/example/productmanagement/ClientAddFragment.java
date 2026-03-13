package com.example.productmanagement;

import android.content.Context;
import android.graphics.Color;
import android.os.Build;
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
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.OnBackPressedCallback;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProviders;

import com.example.productmanagement.adapters.AutoCompleteCustomArrayAdapter;
import com.example.productmanagement.application.ProductManagementApplication;
import com.example.productmanagement.datamodel.Area;
import com.example.productmanagement.datamodel.Client;
import com.example.productmanagement.helpers.ValidationHelper;
import com.example.productmanagement.viewmodel.AreaViewModel;
import com.example.productmanagement.viewmodel.ClientViewModel;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputLayout;

import java.util.ArrayList;
import java.util.List;


public class ClientAddFragment extends Fragment {
    ImageButton backArrow;

    String selectedAreaId="";
    MaterialButton btnSaveClient;
    MaterialButton btnResetClient;

    EditText editTextClientName;
    EditText editTextClientAddress;
    AutoCompleteTextView autoCompleteClientArea;
    EditText editTextClientId;
    EditText editTextClientCreditLimit;
    EditText editTextClientRemarks;

    TextInputLayout clientNameInput;
    TextInputLayout clientAddressInput;
    TextInputLayout clientAreaInput;
    TextInputLayout clientIdInput;
    TextInputLayout clientCreditLimitInput;
    TextInputLayout clientRemarksInput;
    ClientViewModel clientViewModel;
    AreaViewModel areaViewModel;

    int clientId=0;
    public ClientAddFragment(){
        super();
    }

    public ClientAddFragment(int clientId){
        super();
        this.clientId=clientId;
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
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        clientViewModel = ViewModelProviders.of(this).get(ClientViewModel.class);
        clientViewModel.init();

        areaViewModel = ViewModelProviders.of(this).get(AreaViewModel.class);
        areaViewModel.init();


        //auto complete Area dropdown
        areaViewModel.getAreaList().observe(getViewLifecycleOwner(),areaList->{
            if(areaList!=null){
                List<AutoCompleteObject> autoCompleteObjectList=new ArrayList<AutoCompleteObject>();
                for(Area area:areaList){
                    AutoCompleteObject autoCompleteObject= new AutoCompleteObject();
                    autoCompleteObject.setId(String.valueOf(area.getId()));
                    autoCompleteObject.setName(area.getName());
                    autoCompleteObjectList.add(autoCompleteObject);
                }
                AutoCompleteCustomArrayAdapter areaArrayAdapter=new AutoCompleteCustomArrayAdapter(getContext(),R.layout.prodmgmt_autocomplete,autoCompleteObjectList);
                autoCompleteClientArea.setAdapter(areaArrayAdapter);
            }
        });


        //fill values on edit mode
        if(clientId!=0){
            clientViewModel.get(clientId).observe(getViewLifecycleOwner(),client -> {
                if(client!=null) {
                    editTextClientName.setText(client.getName());
                    editTextClientAddress.setText(client.getAddress());
                    editTextClientId.setText(client.getCustomerId());
                    editTextClientCreditLimit.setText(String.valueOf(client.getCreditLimit()));
                    editTextClientRemarks.setText(client.getRemarks());
                    selectedAreaId = String.valueOf(client.getAreaId());
                    areaViewModel.get(client.getAreaId()).observe(getViewLifecycleOwner(), area -> {
                        if(area!=null){
                            autoCompleteClientArea.setText(area.getName());
                        }
                    });
                }
            });

        }

    }

    @Override
    public View onCreateView(
            @NonNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        // Inflate the layout for this fragment with the ProductGrid theme
        View view = inflater.inflate(R.layout.prodmgmt_client_add, container, false);
        Context mContext= this.getContext();

        backArrow= view.findViewById(R.id.back_arrow);
        backArrow.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    ((NavigationHost) getActivity()).navigateTo(new ClientListFragment(), false);
                }
        });

        btnSaveClient= view.findViewById(R.id.btnSaveClient);
        btnResetClient= view.findViewById(R.id.btnResetClient);

        editTextClientName = view.findViewById(R.id.clientName_editText);
        editTextClientAddress = view.findViewById(R.id.clientAddress_editText);
        autoCompleteClientArea = view.findViewById(R.id.clientArea_dropdown);
        editTextClientId = view.findViewById(R.id.clientId_editText);
        editTextClientCreditLimit = view.findViewById(R.id.clientCreditLimit_editText);
        editTextClientRemarks = view.findViewById(R.id.clientRemarks_editText);




        autoCompleteClientArea.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View arg1, int position, long arg3) {
                Object item = parent.getItemAtPosition(position);
                if (item instanceof AutoCompleteObject){
                    AutoCompleteObject area=(AutoCompleteObject) item;
                    selectedAreaId=area.getId();
                }
            }
        });

        clientNameInput = view.findViewById(R.id.clientName);
        clientAddressInput = view.findViewById(R.id.clientAddress);
        clientAreaInput = view.findViewById(R.id.clientArea);
        clientIdInput = view.findViewById(R.id.clientId);
        clientCreditLimitInput = view.findViewById(R.id.clientCreditLimit);
        clientRemarksInput = view.findViewById(R.id.clientRemarks);


        btnResetClient.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                editTextClientName.setText("");
                editTextClientAddress.setText("");
                autoCompleteClientArea.setText("");
                editTextClientId.setText("");
                editTextClientCreditLimit.setText("");
                editTextClientRemarks.setText("");
            }
        });


        btnSaveClient.setOnClickListener(new View.OnClickListener() {
            @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
            @Override
            public void onClick(View view) {
                boolean validationFailed=false;
                if (!ValidationHelper.IsValueEnteredInTextBox(editTextClientName.getText().toString())) {
                    clientNameInput.setError("Please enter Client Name");
                    validationFailed=true;
                }
                else{
                    clientNameInput.setError(null);
                }

                if (!ValidationHelper.IsValueEnteredInTextBox(editTextClientAddress.getText().toString())) {
                    clientAddressInput.setError("Please enter Client Address");
                    validationFailed=true;
                }
                else{
                    clientAddressInput.setError(null);
                }


                if (!ValidationHelper.IsValueEnteredInTextBox(editTextClientId.getText().toString())) {
                    clientIdInput.setError("Please enter Customer ID");
                    validationFailed=true;
                }
                else{
                    clientIdInput.setError(null);
                }

                if (!ValidationHelper.IsValueEnteredInTextBox(editTextClientCreditLimit.getText().toString())) {
                    clientCreditLimitInput.setError("Please enter Credit Limit");
                    validationFailed=true;
                }
                else{
                    clientCreditLimitInput.setError(null);
                }

                if (!ValidationHelper.IsValueEnteredInTextBox(editTextClientRemarks.getText().toString())) {
                    clientRemarksInput.setError("Please enter Remarks");
                    validationFailed=true;
                }
                else{
                    clientRemarksInput.setError(null);
                }


                if (selectedAreaId.equalsIgnoreCase("")) {
                    clientAreaInput.setError("Please select area");
                    validationFailed=true;
                }
                else{
                    clientAreaInput.setError(null);
                }

                if(!validationFailed) {
                    if(clientId==0) {
                        Client client = new Client();
                        client.setName(editTextClientName.getText().toString());
                        client.setAddress(editTextClientAddress.getText().toString());
                        client.setAreaId(Integer.parseInt(selectedAreaId));
                        client.setCustomerId(editTextClientId.getText().toString());
                        client.setCreditLimit(Double.parseDouble(editTextClientCreditLimit.getText().toString()));
                        client.setRemarks(editTextClientRemarks.getText().toString());
                        clientViewModel.insertClient(client).observe(getViewLifecycleOwner(),client1 -> {
                            if(client1!=null){
                                ProductManagementApplication.showMessage("Data saved successfully");
                                ((NavigationHost) getActivity()).navigateTo(new ClientListFragment(), false); // Navigate to the next Fragment
                            }
                        });
                    }
                    else{
                        clientViewModel.get(clientId).observe(getViewLifecycleOwner(),client -> {
                            client.setName(editTextClientName.getText().toString());
                            client.setAddress(editTextClientAddress.getText().toString());
                            client.setAreaId(Integer.parseInt(selectedAreaId));
                            client.setCustomerId(editTextClientId.getText().toString());
                            client.setCreditLimit(Double.parseDouble(editTextClientCreditLimit.getText().toString()));
                            client.setRemarks(editTextClientRemarks.getText().toString());
                            clientViewModel.updateClient(client).observe(getViewLifecycleOwner(),client1 -> {
                                if(client1!=null){
                                    ProductManagementApplication.showMessage("Data saved successfully");
                                   ((NavigationHost) getActivity()).navigateTo(new ClientListFragment(), false); // Navigate to the next Fragment
                                }
                            });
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

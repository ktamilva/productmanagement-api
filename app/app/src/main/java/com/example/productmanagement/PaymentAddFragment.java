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
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProviders;

import com.example.productmanagement.adapters.AutoCompleteCustomArrayAdapter;
import com.example.productmanagement.application.ProductManagementApplication;
import com.example.productmanagement.application.ProductManagementConstants;
import com.example.productmanagement.datamodel.Client;
import com.example.productmanagement.datamodel.PaymentHistory;
import com.example.productmanagement.helpers.ValidationHelper;
import com.example.productmanagement.viewmodel.BrandViewModel;
import com.example.productmanagement.viewmodel.ClientViewModel;
import com.example.productmanagement.viewmodel.PaymentHistoryViewModel;
import com.example.productmanagement.viewmodel.ProductViewModel;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputLayout;

import java.util.ArrayList;
import java.util.List;


public class PaymentAddFragment extends Fragment {
    ImageButton backArrow;

    String selectedClientId="";
    String selectedPaymentModeId="";
    MaterialButton btnSavePayment;
    MaterialButton btnResetPayment;

    EditText editTextOutstandingAmount;
    EditText editTextChequeNo;
    EditText editTextPaymentReceived;
    AutoCompleteTextView autoCompleteClient;
    AutoCompleteTextView autoCompletePaymentMode;

    TextInputLayout clientNameInput;
    TextInputLayout chequeNoInput;
    TextInputLayout paymentReceivedInput;
    TextInputLayout outstandingAmountInput;
    TextInputLayout paymentModeInput;
    ClientViewModel clientViewModel;
    PaymentHistoryViewModel paymentHistoryViewModel;

    public PaymentAddFragment(){
        super();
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

        clientViewModel = ViewModelProviders.of(getActivity()).get(ClientViewModel.class);
        clientViewModel.init();

        paymentHistoryViewModel = ViewModelProviders.of(getActivity()).get(PaymentHistoryViewModel.class);
        paymentHistoryViewModel.init();


        clientViewModel.getClientList().observe(getViewLifecycleOwner(),clients -> {
            if(clients!=null){
                List<AutoCompleteObject> autoCompleteObjectClientList=new ArrayList<AutoCompleteObject>();
                for(Client client:clients){
                    AutoCompleteObject autoCompleteObject= new AutoCompleteObject();
                    autoCompleteObject.setId(String.valueOf(client.getId()));
                    autoCompleteObject.setName(client.getName());
                    autoCompleteObjectClientList.add(autoCompleteObject);
                }

                AutoCompleteCustomArrayAdapter clientArrayAdapter=new AutoCompleteCustomArrayAdapter(getContext(),R.layout.prodmgmt_autocomplete,autoCompleteObjectClientList);
                autoCompleteClient.setAdapter(clientArrayAdapter);

            }
        });

    }

    @Override
    public View onCreateView(
            @NonNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        // Inflate the layout for this fragment with the ProductGrid theme
        View view = inflater.inflate(R.layout.prodmgmt_payment_add, container, false);


        backArrow= view.findViewById(R.id.back_arrow);
        backArrow.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    ((NavigationHost) getActivity()).navigateTo(new DashboardFragment(), false);
                }
        });

        btnSavePayment= view.findViewById(R.id.btnSavePayment);
        btnResetPayment= view.findViewById(R.id.btnResetPayment);

        editTextOutstandingAmount = view.findViewById(R.id.outstandingAmount_editText);
        editTextChequeNo = view.findViewById(R.id.chequeNo_editText);
        editTextPaymentReceived = view.findViewById(R.id.paymentReceived_editText);
        autoCompletePaymentMode = view.findViewById(R.id.paymentMode_dropdown);
        autoCompleteClient = view.findViewById(R.id.clientName_dropdown);


        List<AutoCompleteObject> autoCompleteObjectPaymentModeList=new ArrayList<AutoCompleteObject>();
        AutoCompleteObject autoCompleteObjectPaymentMode0= new AutoCompleteObject();
        autoCompleteObjectPaymentMode0.setId(ProductManagementConstants.PaymentModes.PAYMENT_MODE_CASH.toString());
        autoCompleteObjectPaymentMode0.setName(ProductManagementConstants.PaymentModes.PAYMENT_MODE_CASH.toString());
        autoCompleteObjectPaymentModeList.add(autoCompleteObjectPaymentMode0);

        AutoCompleteObject autoCompleteObjectPaymentMode1= new AutoCompleteObject();
        autoCompleteObjectPaymentMode1.setId(ProductManagementConstants.PaymentModes.PAYMENT_MODE_CHEQUE.toString());
        autoCompleteObjectPaymentMode1.setName(ProductManagementConstants.PaymentModes.PAYMENT_MODE_CHEQUE.toString());
        autoCompleteObjectPaymentModeList.add(autoCompleteObjectPaymentMode1);

        AutoCompleteObject autoCompleteObjectPaymentMode2= new AutoCompleteObject();
        autoCompleteObjectPaymentMode2.setId(ProductManagementConstants.PaymentModes.PAYMENT_MODE_NETBANKING.toString());
        autoCompleteObjectPaymentMode2.setName(ProductManagementConstants.PaymentModes.PAYMENT_MODE_NETBANKING.toString());
        autoCompleteObjectPaymentModeList.add(autoCompleteObjectPaymentMode2);

        AutoCompleteCustomArrayAdapter paymentModeArrayAdapter=new AutoCompleteCustomArrayAdapter(getContext(),R.layout.prodmgmt_autocomplete,autoCompleteObjectPaymentModeList);
        autoCompletePaymentMode.setAdapter(paymentModeArrayAdapter);

        autoCompleteClient.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View arg1, int position, long arg3) {
                Object item = parent.getItemAtPosition(position);
                if (item instanceof AutoCompleteObject){
                    AutoCompleteObject client=(AutoCompleteObject) item;
                    selectedClientId=client.getId();
                }
            }
        });

        autoCompletePaymentMode.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View arg1, int position, long arg3) {
                Object item = parent.getItemAtPosition(position);
                if (item instanceof AutoCompleteObject){
                    AutoCompleteObject paymentMode=(AutoCompleteObject) item;
                    selectedPaymentModeId=paymentMode.getId();
                }
            }
        });

        clientNameInput = view.findViewById(R.id.clientName);
        chequeNoInput = view.findViewById(R.id.chequeNo);
        paymentReceivedInput = view.findViewById(R.id.paymentReceived);
        outstandingAmountInput = view.findViewById(R.id.outstandingAmount);
        paymentModeInput = view.findViewById(R.id.paymentMode);


        btnResetPayment.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                editTextChequeNo.setText("");
                editTextPaymentReceived.setText("");
                editTextOutstandingAmount.setText("");
                autoCompletePaymentMode.setText("");
                autoCompleteClient.setText("");
            }
        });

        btnSavePayment.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                boolean validationFailed=false;
                if (selectedPaymentModeId.equalsIgnoreCase(ProductManagementConstants.PaymentModes.PAYMENT_MODE_CHEQUE) && !ValidationHelper.IsValueEnteredInTextBox(editTextChequeNo.getText().toString())) {
                    chequeNoInput.setError("Please enter Cheque No");
                    validationFailed=true;
                }
                else{
                    chequeNoInput.setError(null);
                }

                if (!ValidationHelper.IsValueEnteredInTextBox(editTextPaymentReceived.getText().toString())) {
                    paymentReceivedInput.setError("Please enter Payment Received");
                    validationFailed=true;
                }
                else{
                    paymentReceivedInput.setError(null);
                }


                if (!ValidationHelper.IsValueEnteredInTextBox(editTextOutstandingAmount.getText().toString())) {
                    outstandingAmountInput.setError("Please enter Outstanding amount");
                    validationFailed=true;
                }
                else{
                    outstandingAmountInput.setError(null);
                }

                if (selectedClientId.equalsIgnoreCase("")) {
                    clientNameInput.setError("Please select Client");
                    validationFailed=true;
                }
                else{
                    clientNameInput.setError(null);
                }

                if (selectedPaymentModeId.equalsIgnoreCase("")) {
                    paymentModeInput.setError("Please select Payment mode");
                    validationFailed=true;
                }
                else{
                    paymentModeInput.setError(null);
                }

                if(!validationFailed) {
                    clientViewModel.get(Integer.parseInt(selectedClientId)).observe(getViewLifecycleOwner(),client -> {
                        if(client!=null){
                            client.setPaymentBalance(Double.parseDouble(editTextOutstandingAmount.getText().toString()));
                            PaymentHistory paymentHistory=new PaymentHistory();
                            paymentHistory.setClientId(Integer.parseInt(selectedClientId));
                            paymentHistory.setPaymentMode(selectedPaymentModeId);
                            paymentHistory.setAmountPaid(Double.parseDouble(editTextPaymentReceived.getText().toString()));
                            paymentHistory.setReferenceNumber(editTextChequeNo.getText().toString());
                            paymentHistory.setPaymentCollectedBy(ProductManagementApplication.getInstance().getLoggedInUserId());
                            paymentHistoryViewModel.insertPaymentHistory(paymentHistory).observe(getViewLifecycleOwner(),paymentHistory1 -> {
                                if(paymentHistory1!=null){
                                    clientViewModel.updateClient(client).observe(getViewLifecycleOwner(),client1 -> {
                                        if(client1!=null){
                                            ProductManagementApplication.showMessage("Data saved successfully");
                                            ((NavigationHost) getActivity()).navigateTo(new DashboardFragment(), false); // Navigate to the next Fragment
                                        }
                                    });
                                }
                            });
                        }
                    });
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

package com.example.productmanagement;

import android.app.DatePickerDialog;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.AutoCompleteTextView;
import android.widget.DatePicker;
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
import com.example.productmanagement.datamodel.Brand;
import com.example.productmanagement.datamodel.Color;
import com.example.productmanagement.datamodel.InventoryHistory;
import com.example.productmanagement.datamodel.Product;
import com.example.productmanagement.datamodel.Stock;
import com.example.productmanagement.datamodel.Warehouse;
import com.example.productmanagement.helpers.ValidationHelper;
import com.example.productmanagement.viewmodel.BrandViewModel;
import com.example.productmanagement.viewmodel.ColorViewModel;
import com.example.productmanagement.viewmodel.InventoryHistoryViewModel;
import com.example.productmanagement.viewmodel.ProductViewModel;
import com.example.productmanagement.viewmodel.StockViewModel;
import com.example.productmanagement.viewmodel.WarehouseViewModel;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputLayout;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;


public class UpdateInventoryByAdminFragment extends Fragment {
    ImageButton backArrow;

    MaterialButton btnUpdateInventory;
    MaterialButton btnResetInventory;

    EditText editTextProductName;
    EditText editTextProductBrand;
    EditText editTextProductColor;
    AutoCompleteTextView autoCompleteProductWarehouse;
    EditText editTextProductExistingStock;
    EditText editTextProductIncomingStock;
    EditText editTextProductIncomingStockDate;
    EditText editTextProductTotalStock;
    EditText editTextProductOutgoingStock;

    TextInputLayout productWarehouseInput;
    TextInputLayout productIncomingStockInput;
    TextInputLayout productOutgoingStockInput;
    TextInputLayout productIncomingStockDateInput;

    private int mYear, mMonth, mDay, mHour, mMinute;
    int productId=0;
    String selectedWarehouseId="";
    Context mContext;
    StockViewModel stockViewModel;
    WarehouseViewModel warehouseViewModel;
    ProductViewModel productViewModel;
    BrandViewModel brandViewModel;
    ColorViewModel colorViewModel;
    InventoryHistoryViewModel inventoryHistoryViewModel;

    public UpdateInventoryByAdminFragment(){
        super();
    }

    public UpdateInventoryByAdminFragment(int productId, String _selectedWarehouseId){
        super();
        this.productId=productId;
        this.selectedWarehouseId=_selectedWarehouseId;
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
        stockViewModel = ViewModelProviders.of(getActivity()).get(StockViewModel.class);
        stockViewModel.init();

        productViewModel = ViewModelProviders.of(getActivity()).get(ProductViewModel.class);
        productViewModel.init();

        brandViewModel = ViewModelProviders.of(getActivity()).get(BrandViewModel.class);
        brandViewModel.init();

        colorViewModel = ViewModelProviders.of(getActivity()).get(ColorViewModel.class);
        colorViewModel.init();


        warehouseViewModel = ViewModelProviders.of(getActivity()).get(WarehouseViewModel.class);
        warehouseViewModel.init();

        inventoryHistoryViewModel = ViewModelProviders.of(getActivity()).get(InventoryHistoryViewModel.class);
        inventoryHistoryViewModel.init();


        if(!selectedWarehouseId.equalsIgnoreCase("")){
            editTextProductExistingStock.setText("0");
            stockViewModel.get(this.productId,Integer.parseInt(this.selectedWarehouseId)).observe(getViewLifecycleOwner(),stock -> {
                if(stock!=null){
                    editTextProductExistingStock.setText(String.valueOf(stock.getRemainingStockQuantity()));
                }
            });

            warehouseViewModel.get(Integer.parseInt(selectedWarehouseId)).observe(getViewLifecycleOwner(),warehouse -> {
                if(warehouse!=null){
                    autoCompleteProductWarehouse.setText(warehouse.getName());
                    autoCompleteProductWarehouse.setEnabled(false);
                }
            });
        }
        else{
            warehouseViewModel.getWarehouseList().observe(getViewLifecycleOwner(),warehouses -> {
                if(warehouses!=null){
                    List<AutoCompleteObject> autoCompleteObjectList=new ArrayList<AutoCompleteObject>();
                    for(Warehouse warehouse:warehouses){
                        AutoCompleteObject autoCompleteObject= new AutoCompleteObject();
                        autoCompleteObject.setId(String.valueOf(warehouse.getId()));
                        autoCompleteObject.setName(warehouse.getName());
                        autoCompleteObjectList.add(autoCompleteObject);
                    }
                    AutoCompleteCustomArrayAdapter areaArrayAdapter=new AutoCompleteCustomArrayAdapter(getContext(),R.layout.prodmgmt_autocomplete,autoCompleteObjectList);
                    autoCompleteProductWarehouse.setAdapter(areaArrayAdapter);
                }
            });


        }

        //fill values on edit mode
        if(productId!=0){
            productViewModel.get(productId).observe(getViewLifecycleOwner(),product -> {
                if(product!=null){
                    editTextProductName.setText(product.getName());
                    brandViewModel.get(product.getBrandId()).observe(getViewLifecycleOwner(),brand -> {
                        if(brand!=null){
                            editTextProductBrand.setText(brand.getName());
                        }
                    });
                    colorViewModel.get(product.getColorId()).observe(getViewLifecycleOwner(),color -> {
                        if(color!=null){
                            editTextProductColor.setText(color.getName());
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
        View view = inflater.inflate(R.layout.prodmgmt_product_update_inventory_admin, container, false);

        mContext=this.getContext();

        backArrow= view.findViewById(R.id.back_arrow);
        backArrow.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    ((NavigationHost) getActivity()).navigateTo(new ProductListFragment(ProductManagementConstants.DashboardActions.INVENTORY_MANAGEMENT_ADMIN), false);
                }
        });

        btnUpdateInventory= view.findViewById(R.id.btnUpdateInventory);
        btnResetInventory= view.findViewById(R.id.btnResetInventory);

        editTextProductName = view.findViewById(R.id.productName_editText);
        editTextProductBrand = view.findViewById(R.id.productBrand_editText);
        editTextProductColor = view.findViewById(R.id.productColor_editText);
        autoCompleteProductWarehouse = view.findViewById(R.id.productWarehouse_dropdown);
        editTextProductExistingStock = view.findViewById(R.id.productExistingStock_editText);
        editTextProductIncomingStock = view.findViewById(R.id.productIncomingStock_editText);
        editTextProductOutgoingStock = view.findViewById(R.id.productOutgoingStock_editText);
        editTextProductIncomingStockDate = view.findViewById(R.id.productIncomingStockDate_editText);
        editTextProductTotalStock = view.findViewById(R.id.productTotalStock_editText);



        autoCompleteProductWarehouse.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View arg1, int position, long arg3) {
                Object item = parent.getItemAtPosition(position);
                if (item instanceof AutoCompleteObject){
                    AutoCompleteObject warehouse=(AutoCompleteObject) item;
                    selectedWarehouseId=warehouse.getId();

                    stockViewModel.get(productId,Integer.parseInt(selectedWarehouseId)).observe(getViewLifecycleOwner(),stock -> {
                        if(stock==null){
                            editTextProductExistingStock.setText("0");
                        }
                        else{
                            editTextProductExistingStock.setText(String.valueOf(stock.getRemainingStockQuantity()));
                        }
                    });

                }
            }
        });

        final Calendar myCalendar = Calendar.getInstance();

        editTextProductIncomingStockDate.setOnClickListener(new View.OnClickListener() {

            @Override
            public void onClick(View v) {
                final Calendar c = Calendar.getInstance();
                mYear = c.get(Calendar.YEAR);
                mMonth = c.get(Calendar.MONTH);
                mDay = c.get(Calendar.DAY_OF_MONTH);


                DatePickerDialog datePickerDialog = new DatePickerDialog(mContext,
                        new DatePickerDialog.OnDateSetListener() {

                            @Override
                            public void onDateSet(DatePicker view, int year,
                                                  int monthOfYear, int dayOfMonth) {

                                editTextProductIncomingStockDate.setText(dayOfMonth + "-" + (monthOfYear + 1) + "-" + year);

                            }
                        }, mYear, mMonth, mDay);
                datePickerDialog.show();
            }
        });

        editTextProductIncomingStock.setOnFocusChangeListener(new View.OnFocusChangeListener() {
            @Override
            public void onFocusChange(View view, boolean b) {
                int existingStock=0,incomingStock=0,outgoingStock=0;
                if(!editTextProductExistingStock.getText().toString().equalsIgnoreCase("")){
                    existingStock= Integer.parseInt(editTextProductExistingStock.getText().toString());
                }
                if(!editTextProductIncomingStock.getText().toString().equalsIgnoreCase("")){
                    incomingStock= Integer.parseInt(editTextProductIncomingStock.getText().toString());
                }
                if(!editTextProductOutgoingStock.getText().toString().equalsIgnoreCase("")){
                    outgoingStock= Integer.parseInt(editTextProductOutgoingStock.getText().toString());
                }
                editTextProductTotalStock.setText(String.valueOf(existingStock+incomingStock-outgoingStock));
            }
        });


        editTextProductOutgoingStock.setOnFocusChangeListener(new View.OnFocusChangeListener() {
            @Override
            public void onFocusChange(View view, boolean b) {
                int existingStock=0,incomingStock=0,outgoingStock=0;
                if(!editTextProductExistingStock.getText().toString().equalsIgnoreCase("")){
                    existingStock= Integer.parseInt(editTextProductExistingStock.getText().toString());
                }
                if(!editTextProductIncomingStock.getText().toString().equalsIgnoreCase("")){
                    incomingStock= Integer.parseInt(editTextProductIncomingStock.getText().toString());
                }
                if(!editTextProductOutgoingStock.getText().toString().equalsIgnoreCase("")){
                    outgoingStock= Integer.parseInt(editTextProductOutgoingStock.getText().toString());
                }
                editTextProductTotalStock.setText(String.valueOf(existingStock+incomingStock-outgoingStock));
            }
        });

        productWarehouseInput = view.findViewById(R.id.productWarehouse);
        productIncomingStockInput = view.findViewById(R.id.productIncomingStock);
        productOutgoingStockInput = view.findViewById(R.id.productOutgoingStock);
        productIncomingStockDateInput = view.findViewById(R.id.productIncomingStockDate);

        btnResetInventory.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                editTextProductIncomingStock.setText("");
                editTextProductIncomingStockDate.setText("");
                editTextProductExistingStock.setText("");
                editTextProductTotalStock.setText("");
                autoCompleteProductWarehouse.setText("");
            }
        });

        btnUpdateInventory.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                boolean validationFailed=false;
                if (selectedWarehouseId.equalsIgnoreCase("")) {
                    productWarehouseInput.setError("Please select Warehouse");
                    validationFailed=true;
                }
                else{
                    productWarehouseInput.setError(null);
                }

                if (!ValidationHelper.IsValueEnteredInTextBox(editTextProductIncomingStock.getText().toString())) {
                    productIncomingStockInput.setError("Please enter Product Incoming Stock");
                    validationFailed=true;
                }
                else{
                    productIncomingStockInput.setError(null);
                }


                if (!ValidationHelper.IsValueEnteredInTextBox(editTextProductOutgoingStock.getText().toString())) {
                    productOutgoingStockInput.setError("Please enter Product Outgoing Stock");
                    validationFailed=true;
                }
                else{
                    productOutgoingStockInput.setError(null);
                }


                if (!ValidationHelper.IsValueEnteredInTextBox(editTextProductIncomingStockDate.getText().toString())) {
                    productIncomingStockDateInput.setError("Please enter Product Incoming Stock Date");
                    validationFailed=true;
                }
                else{
                    productIncomingStockDateInput.setError(null);
                }

                if(!validationFailed) {
                    if(productId!=0){
                        InventoryHistory inventoryHistory=new InventoryHistory();
                        inventoryHistory.setProductId(productId);
                        inventoryHistory.setIncomingStock(Integer.parseInt(editTextProductIncomingStock.getText().toString()));
                        inventoryHistory.setOutgoingStock(Integer.parseInt(editTextProductOutgoingStock.getText().toString()));
                        inventoryHistory.setIncomingStockDate(editTextProductIncomingStockDate.getText().toString());
                        inventoryHistory.setWarehouseId(Integer.parseInt(selectedWarehouseId));

                        stockViewModel.get(productId,Integer.parseInt(selectedWarehouseId)).observe(getViewLifecycleOwner(),stock -> {
                            if(stock==null){
                                Stock newStock=new Stock();
                                newStock.setProductId(productId);
                                newStock.setWarehouseId(Integer.parseInt(selectedWarehouseId));
                                newStock.setRemainingStockQuantity(Integer.parseInt(editTextProductTotalStock.getText().toString()));
                                stockViewModel.insertStock(newStock).observe(getViewLifecycleOwner(),stock1 -> {
                                    if(stock1!=null){
                                        inventoryHistoryViewModel.insertInventoryHistory(inventoryHistory).observe(getViewLifecycleOwner(), inventoryHistory1 -> {
                                            if(inventoryHistory1!=null){
                                                ProductManagementApplication.showMessage("Data saved successfully");
                                                ((NavigationHost) getActivity()).navigateTo(new ProductListFragment(ProductManagementConstants.DashboardActions.INVENTORY_MANAGEMENT_ADMIN), false); // Navigate to the next Fragment
                                            }
                                        });
                                    }
                                });
                            }
                            else{
                                stock.setRemainingStockQuantity(Integer.parseInt(editTextProductTotalStock.getText().toString()));
                                stockViewModel.updateStock(stock).observe(getViewLifecycleOwner(),stock1 -> {
                                    if(stock1!=null){
                                        inventoryHistoryViewModel.insertInventoryHistory(inventoryHistory).observe(getViewLifecycleOwner(), inventoryHistory1 -> {
                                            if(inventoryHistory1!=null){
                                                ProductManagementApplication.showMessage("Data saved successfully");
                                                ((NavigationHost) getActivity()).navigateTo(new ProductListFragment(ProductManagementConstants.DashboardActions.INVENTORY_MANAGEMENT_ADMIN), false); // Navigate to the next Fragment
                                            }
                                        });
                                    }
                                });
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

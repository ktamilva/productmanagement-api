package com.example.productmanagement;

import android.content.Context;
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
import com.example.productmanagement.datamodel.InventoryNotification;
import com.example.productmanagement.datamodel.Warehouse;
import com.example.productmanagement.helpers.ValidationHelper;
import com.example.productmanagement.viewmodel.BrandViewModel;
import com.example.productmanagement.viewmodel.ColorViewModel;
import com.example.productmanagement.viewmodel.InventoryHistoryViewModel;
import com.example.productmanagement.viewmodel.ProductViewModel;
import com.example.productmanagement.viewmodel.WarehouseViewModel;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputLayout;

import java.util.ArrayList;
import java.util.List;


public class UpdateInventoryBySalesPersonFragment extends Fragment {
    ImageButton backArrow;

    MaterialButton btnUpdateInventory;
    MaterialButton btnResetInventory;

    EditText editTextProductName;
    EditText editTextProductBrand;
    EditText editTextProductColor;
    AutoCompleteTextView autoCompleteProductWarehouse;
    EditText editTextProductStockAvailability;
    EditText editTextProductRemarks;

    TextInputLayout productWarehouseInput;
    TextInputLayout productStockAvailabilityInput;
    TextInputLayout productRemarksInput;

    int productId=0;
    String selectedWarehouseId="";
    Context mContext;
    WarehouseViewModel warehouseViewModel;
    ProductViewModel productViewModel;
    BrandViewModel brandViewModel;
    ColorViewModel colorViewModel;
    InventoryHistoryViewModel inventoryHistoryViewModel;

    public UpdateInventoryBySalesPersonFragment(){
        super();
    }

    public UpdateInventoryBySalesPersonFragment(int productId){
        super();
        this.productId=productId;
    }


    public UpdateInventoryBySalesPersonFragment(int productId, String _selectedWarehouseId){
        super();
        this.productId=productId;
        this.selectedWarehouseId=_selectedWarehouseId;
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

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

        warehouseViewModel.getWarehouseList().observe(getViewLifecycleOwner(),warehouses -> {
            if(warehouses!=null) {
                List<AutoCompleteObject> autoCompleteObjectList = new ArrayList<AutoCompleteObject>();
                for (Warehouse warehouse : warehouses) {
                    AutoCompleteObject autoCompleteObject = new AutoCompleteObject();
                    autoCompleteObject.setId(String.valueOf(warehouse.getId()));
                    autoCompleteObject.setName(warehouse.getName());
                    autoCompleteObjectList.add(autoCompleteObject);
                }
                AutoCompleteCustomArrayAdapter areaArrayAdapter = new AutoCompleteCustomArrayAdapter(getContext(), R.layout.prodmgmt_autocomplete, autoCompleteObjectList);
                autoCompleteProductWarehouse.setAdapter(areaArrayAdapter);
            }
        });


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
        View view = inflater.inflate(R.layout.prodmgmt_product_update_inventory_salesperson, container, false);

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
        editTextProductStockAvailability = view.findViewById(R.id.productStockAvailability_editText);
        editTextProductRemarks = view.findViewById(R.id.productRemarks_editText);


        autoCompleteProductWarehouse.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View arg1, int position, long arg3) {
                Object item = parent.getItemAtPosition(position);
                if (item instanceof AutoCompleteObject){
                    AutoCompleteObject warehouse=(AutoCompleteObject) item;
                    selectedWarehouseId=warehouse.getId();
                }
            }
        });


        productWarehouseInput = view.findViewById(R.id.productWarehouse);
        productStockAvailabilityInput = view.findViewById(R.id.productStockAvailability);
        productRemarksInput = view.findViewById(R.id.productRemarks);

        btnResetInventory.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                editTextProductRemarks.setText("");
                editTextProductStockAvailability.setText("");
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

                if (!ValidationHelper.IsValueEnteredInTextBox(editTextProductStockAvailability.getText().toString())) {
                    productStockAvailabilityInput.setError("Please enter Stock Availability");
                    validationFailed=true;
                }
                else{
                    productStockAvailabilityInput.setError(null);
                }


                if (!ValidationHelper.IsValueEnteredInTextBox(editTextProductRemarks.getText().toString())) {
                    productRemarksInput.setError("Please enter Remarks");
                    validationFailed=true;
                }
                else{
                    productRemarksInput.setError(null);
                }

                if(!validationFailed) {
                    if(productId!=0){
                        InventoryNotification inventoryNotification=new InventoryNotification();
                        inventoryNotification.setProductName(editTextProductName.getText().toString());
                        inventoryNotification.setBrandName(editTextProductBrand.getText().toString());
                        inventoryNotification.setColorName(editTextProductColor.getText().toString());
                        inventoryNotification.setWarehouseName(autoCompleteProductWarehouse.getText().toString());
                        inventoryNotification.setStockAvailability(Integer.parseInt(editTextProductStockAvailability.getText().toString()));
                        inventoryNotification.setRemarks(editTextProductRemarks.getText().toString());
                        inventoryHistoryViewModel.notifyAdmin(inventoryNotification).observe(getViewLifecycleOwner(),appResponse -> {
                            ProductManagementApplication.showMessage("Email notification sent to Admin successfully");
                            ((NavigationHost) getActivity()).navigateTo(new ProductListFragment(ProductManagementConstants.DashboardActions.INVENTORY_MANAGEMENT_ADMIN), false); // Navigate to the next Fragment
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

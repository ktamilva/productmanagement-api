package com.example.productmanagement;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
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
import com.example.productmanagement.datamodel.Brand;
import com.example.productmanagement.datamodel.Color;
import com.example.productmanagement.datamodel.Product;
import com.example.productmanagement.datamodel.ProductPrice;
import com.example.productmanagement.datamodel.Warehouse;
import com.example.productmanagement.helpers.ValidationHelper;
import com.example.productmanagement.viewmodel.BrandViewModel;
import com.example.productmanagement.viewmodel.ColorViewModel;
import com.example.productmanagement.viewmodel.ProductPriceViewModel;
import com.example.productmanagement.viewmodel.ProductViewModel;
import com.example.productmanagement.viewmodel.StockViewModel;
import com.example.productmanagement.viewmodel.WarehouseViewModel;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputLayout;

import java.util.ArrayList;
import java.util.List;


public class UpdateProductPriceFragment extends Fragment {
    ImageButton backArrow;

    String selectedWarehouseId="";
    MaterialButton btnSaveProductPrice;
    MaterialButton btnResetProductPrice;

    EditText editTextProductName;
    EditText editTextProductBrand;
    EditText editTextProductColor;
    AutoCompleteTextView autoCompleteProductWarehouse;
    EditText editTextProductRange;
    EditText editTextProductPrice;
    EditText editTextProductDiscount;
    EditText editTextProductStandardPrice;

    TextInputLayout productWarehouseInput;
    TextInputLayout productRangeInput;
    TextInputLayout productPriceInput;
    TextInputLayout productDiscountInput;

    WarehouseViewModel warehouseViewModel;
    ProductViewModel productViewModel;
    BrandViewModel brandViewModel;
    ColorViewModel colorViewModel;
    ProductPriceViewModel productPriceViewModel;

    int productId=0;
    public UpdateProductPriceFragment(){
        super();
    }

    public UpdateProductPriceFragment(int productId,String _selectedWarehouseId){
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

        warehouseViewModel = ViewModelProviders.of(getActivity()).get(WarehouseViewModel.class);
        warehouseViewModel.init();

        productViewModel = ViewModelProviders.of(getActivity()).get(ProductViewModel.class);
        productViewModel.init();

        brandViewModel = ViewModelProviders.of(getActivity()).get(BrandViewModel.class);
        brandViewModel.init();

        colorViewModel = ViewModelProviders.of(getActivity()).get(ColorViewModel.class);
        colorViewModel.init();

        productPriceViewModel = ViewModelProviders.of(getActivity()).get(ProductPriceViewModel.class);
        productPriceViewModel.init();

        if(!selectedWarehouseId.equalsIgnoreCase("")){
            editTextProductRange.setText("");
            editTextProductDiscount.setText("");
            editTextProductPrice.setText("");
            editTextProductStandardPrice.setText("");

            productPriceViewModel.get(this.productId,Integer.parseInt(this.selectedWarehouseId)).observe(getViewLifecycleOwner(),productPrice -> {
                if(productPrice!=null){
                    editTextProductRange.setText(productPrice.getRange());
                    editTextProductDiscount.setText(String.valueOf(productPrice.getDiscount()));
                    editTextProductPrice.setText(String.valueOf(productPrice.getProductPrice()));
                    editTextProductStandardPrice.setText(String.valueOf(productPrice.getStandardPrice()));
                }
            });

            warehouseViewModel.get(Integer.parseInt(selectedWarehouseId)).observe(getViewLifecycleOwner(),warehouse -> {
                if(warehouse!=null){
                    autoCompleteProductWarehouse.setText(warehouse.getName());
                    autoCompleteProductWarehouse.setEnabled(false);
                }

            });
        }
        else {
            warehouseViewModel.getWarehouseList().observe(getViewLifecycleOwner(), warehouses -> {
                if(warehouses!=null){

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
        View view = inflater.inflate(R.layout.prodmgmt_product_update_price, container, false);

        backArrow= view.findViewById(R.id.back_arrow);
        backArrow.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    ((NavigationHost) getActivity()).navigateTo(new ProductListFragment(ProductManagementConstants.DashboardActions.PRICE_LIST_UPDATE), false);
                }
        });

        btnSaveProductPrice= view.findViewById(R.id.btnUpdatePrice);
        btnResetProductPrice= view.findViewById(R.id.btnResetPrice);

        editTextProductName = view.findViewById(R.id.productName_editText);
        editTextProductBrand = view.findViewById(R.id.productBrand_editText);
        editTextProductColor = view.findViewById(R.id.productColor_editText);
        autoCompleteProductWarehouse = view.findViewById(R.id.productWarehouse_dropdown);
        editTextProductRange = view.findViewById(R.id.productRange_editText);
        editTextProductPrice = view.findViewById(R.id.productPrice_editText);
        editTextProductDiscount = view.findViewById(R.id.productDiscount_editText);
        editTextProductStandardPrice = view.findViewById(R.id.productStandardPrice_editText);

        editTextProductPrice.addTextChangedListener(new TextWatcher() {

            public void afterTextChanged(Editable s) {

                if(!editTextProductDiscount.getText().toString().equalsIgnoreCase("") && !editTextProductPrice.getText().toString().equalsIgnoreCase("")){
                    Double price=Double.parseDouble(editTextProductPrice.getText().toString());
                    Double discount=Double.parseDouble(editTextProductDiscount.getText().toString());
                    Double discountApplied=((price*discount)/100);
                    Double standardPrice=price-discountApplied;
                    editTextProductStandardPrice.setText(String.valueOf(standardPrice));
                }

            }

            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            public void onTextChanged(CharSequence s, int start, int before, int count) {}
        });


        editTextProductDiscount.addTextChangedListener(new TextWatcher() {

            public void afterTextChanged(Editable s) {

                if(!editTextProductDiscount.getText().toString().equalsIgnoreCase("") && !editTextProductPrice.getText().toString().equalsIgnoreCase("")){
                    Double price=Double.parseDouble(editTextProductPrice.getText().toString());
                    Double discount=Double.parseDouble(editTextProductDiscount.getText().toString());
                    Double discountApplied=((price*discount)/100);
                    Double standardPrice=price-discountApplied;
                    editTextProductStandardPrice.setText(String.valueOf(standardPrice));
                }
            }

            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            public void onTextChanged(CharSequence s, int start, int before, int count) {}
        });



        autoCompleteProductWarehouse.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View arg1, int position, long arg3) {
                Object item = parent.getItemAtPosition(position);
                if (item instanceof AutoCompleteObject){
                    AutoCompleteObject warehouse=(AutoCompleteObject) item;
                    selectedWarehouseId=warehouse.getId();

                    editTextProductRange.setText("");
                    editTextProductDiscount.setText("");
                    editTextProductPrice.setText("");
                    editTextProductStandardPrice.setText("");

                    productPriceViewModel.get(productId,Integer.parseInt(selectedWarehouseId)).observe(getViewLifecycleOwner(),productPrice -> {
                        if(productPrice!=null){
                            editTextProductRange.setText(productPrice.getRange());
                            editTextProductDiscount.setText(String.valueOf(productPrice.getDiscount()));
                            editTextProductPrice.setText(String.valueOf(productPrice.getProductPrice()));
                            editTextProductStandardPrice.setText(String.valueOf(productPrice.getStandardPrice()));
                        }
                    });
                }
            }
        });


        productWarehouseInput = view.findViewById(R.id.productWarehouse);
        productRangeInput = view.findViewById(R.id.productRange);
        productPriceInput = view.findViewById(R.id.productPrice);
        productDiscountInput = view.findViewById(R.id.productDiscount);


        btnResetProductPrice.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                editTextProductRange.setText("");
                editTextProductPrice.setText("");
                editTextProductDiscount.setText("");
                editTextProductStandardPrice.setText("");
                autoCompleteProductWarehouse.setText("");
            }
        });


        btnSaveProductPrice.setOnClickListener(new View.OnClickListener() {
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

                if (!ValidationHelper.IsValueEnteredInTextBox(editTextProductRange.getText().toString())) {
                    productRangeInput.setError("Please enter Product Range");
                    validationFailed=true;
                }
                else{
                    productRangeInput.setError(null);
                }


                if (!ValidationHelper.IsValueEnteredInTextBox(editTextProductDiscount.getText().toString())) {
                    productDiscountInput.setError("Please enter Product Price Discount");
                    validationFailed=true;
                }
                else{
                    productDiscountInput.setError(null);
                }

                if (!ValidationHelper.IsValueEnteredInTextBox(editTextProductPrice.getText().toString())) {
                    productPriceInput.setError("Please enter Product Price");
                    validationFailed=true;
                }
                else{
                    productPriceInput.setError(null);
                }

                if(!validationFailed) {
                    productPriceViewModel.get(productId,Integer.parseInt(selectedWarehouseId)).observe(getViewLifecycleOwner(),productPrice -> {
                        if (productPrice == null) {
                            productPrice=new ProductPrice();
                            productPrice.setProductId(productId);
                            productPrice.setWarehouseId(Integer.parseInt(selectedWarehouseId));
                            productPrice.setRange(editTextProductRange.getText().toString());
                            productPrice.setDiscount(Double.parseDouble(editTextProductDiscount.getText().toString()));
                            productPrice.setProductPrice(Double.parseDouble(editTextProductPrice.getText().toString()));
                            productPrice.setStandardPrice(Double.parseDouble(editTextProductStandardPrice.getText().toString()));
                            productPriceViewModel.insertProductPrice(productPrice).observe(getViewLifecycleOwner(),productPrice1 -> {
                                if(productPrice1!=null){
                                    ProductManagementApplication.showMessage("Data saved successfully");
                                    ((NavigationHost) getActivity()).navigateTo(new ProductListFragment(ProductManagementConstants.DashboardActions.PRICE_LIST_UPDATE), false); // Navigate to the next Fragment
                                }
                            });
                        }
                        else{
                            productPrice.setRange(editTextProductRange.getText().toString());
                            productPrice.setDiscount(Double.parseDouble(editTextProductDiscount.getText().toString()));
                            productPrice.setProductPrice(Double.parseDouble(editTextProductPrice.getText().toString()));
                            productPrice.setStandardPrice(Double.parseDouble(editTextProductStandardPrice.getText().toString()));
                            productPriceViewModel.updateProductPrice(productPrice).observe(getViewLifecycleOwner(),productPrice1 -> {
                                if(productPrice1!=null) {
                                    ProductManagementApplication.showMessage("Data saved successfully");
                                    ((NavigationHost) getActivity()).navigateTo(new ProductListFragment(ProductManagementConstants.DashboardActions.PRICE_LIST_UPDATE), false); // Navigate to the next Fragment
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

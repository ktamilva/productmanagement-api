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
import com.example.productmanagement.datamodel.Brand;
import com.example.productmanagement.datamodel.Color;
import com.example.productmanagement.datamodel.Product;
import com.example.productmanagement.helpers.ValidationHelper;
import com.example.productmanagement.viewmodel.BrandViewModel;
import com.example.productmanagement.viewmodel.ColorViewModel;
import com.example.productmanagement.viewmodel.ProductViewModel;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputLayout;

import java.util.ArrayList;
import java.util.List;


public class ProductAddFragment extends Fragment {
    ImageButton backArrow;

    String selectedBrandId="";
    String selectedColorId="";
    MaterialButton btnSaveProduct;
    MaterialButton btnResetProduct;

    EditText editTextProductName;
    EditText editTextProductDetails;
    EditText editTextProductId;
    AutoCompleteTextView autoCompleteProductBrand;
    AutoCompleteTextView autoCompleteProductColor;
    EditText editTextProductRemarks;

    TextInputLayout productNameInput;
    TextInputLayout productDetailsInput;
    TextInputLayout productIdInput;
    TextInputLayout productBrandInput;
    TextInputLayout productColorInput;
    TextInputLayout productRemarksInput;
    BrandViewModel brandViewModel;
    ColorViewModel colorViewModel;
    ProductViewModel productViewModel;

    int productId=0;
    public ProductAddFragment(){
        super();
    }

    public ProductAddFragment(int productId){
        super();
        this.productId=productId;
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

        brandViewModel.getBrandList().observe(getViewLifecycleOwner(),brands -> {
            if(brands!=null){
                List<AutoCompleteObject> autoCompleteObjectBrandList=new ArrayList<AutoCompleteObject>();
                for(Brand brand:brands){
                    AutoCompleteObject autoCompleteObject= new AutoCompleteObject();
                    autoCompleteObject.setId(String.valueOf(brand.getId()));
                    autoCompleteObject.setName(brand.getName());
                    autoCompleteObjectBrandList.add(autoCompleteObject);
                }
                AutoCompleteCustomArrayAdapter brandArrayAdapter=new AutoCompleteCustomArrayAdapter(getContext(),R.layout.prodmgmt_autocomplete,autoCompleteObjectBrandList);
                autoCompleteProductBrand.setAdapter(brandArrayAdapter);
            }
        });

        colorViewModel.getColorList().observe(getViewLifecycleOwner(),colors -> {
            if(colors!=null){
                List<AutoCompleteObject> autoCompleteObjectColorList=new ArrayList<AutoCompleteObject>();
                for(Color color:colors){
                    AutoCompleteObject autoCompleteObject= new AutoCompleteObject();
                    autoCompleteObject.setId(String.valueOf(color.getId()));
                    autoCompleteObject.setName(color.getName());
                    autoCompleteObjectColorList.add(autoCompleteObject);
                }
                AutoCompleteCustomArrayAdapter areaArrayAdapter=new AutoCompleteCustomArrayAdapter(getContext(),R.layout.prodmgmt_autocomplete,autoCompleteObjectColorList);
                autoCompleteProductColor.setAdapter(areaArrayAdapter);
            }
        });


        //fill values on edit mode
        if(productId!=0){
            productViewModel.get(productId).observe(getViewLifecycleOwner(),product -> {
                if(product!=null) {
                    editTextProductName.setText(product.getName());
                    editTextProductDetails.setText(product.getDetails());
                    editTextProductId.setText(product.getProductId());
                    selectedBrandId = String.valueOf(product.getBrandId());
                    selectedColorId = String.valueOf(product.getColorId());
                    editTextProductRemarks.setText(product.getRemarks());
                    brandViewModel.get(product.getBrandId()).observe(getViewLifecycleOwner(), brand -> {
                        if(brand!=null){
                            autoCompleteProductBrand.setText(brand.getName());
                        }
                    });
                    colorViewModel.get(product.getColorId()).observe(getViewLifecycleOwner(), color -> {
                        if(color!=null){
                            autoCompleteProductColor.setText(color.getName());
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
        View view = inflater.inflate(R.layout.prodmgmt_product_add, container, false);


        backArrow= view.findViewById(R.id.back_arrow);
        backArrow.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    ((NavigationHost) getActivity()).navigateTo(new ProductListFragment(), false);
                }
        });

        btnSaveProduct= view.findViewById(R.id.btnSaveProduct);
        btnResetProduct= view.findViewById(R.id.btnResetProduct);

        editTextProductName = view.findViewById(R.id.productName_editText);
        editTextProductDetails = view.findViewById(R.id.productDetails_editText);
        editTextProductId = view.findViewById(R.id.productId_editText);
        autoCompleteProductBrand = view.findViewById(R.id.productBrand_dropdown);
        autoCompleteProductColor = view.findViewById(R.id.productColor_dropdown);
        editTextProductRemarks = view.findViewById(R.id.productRemarks_editText);

        autoCompleteProductBrand.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View arg1, int position, long arg3) {
                Object item = parent.getItemAtPosition(position);
                if (item instanceof AutoCompleteObject){
                    AutoCompleteObject brand=(AutoCompleteObject) item;
                    selectedBrandId=brand.getId();
                }
            }
        });

        autoCompleteProductColor.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View arg1, int position, long arg3) {
                Object item = parent.getItemAtPosition(position);
                if (item instanceof AutoCompleteObject){
                    AutoCompleteObject color=(AutoCompleteObject) item;
                    selectedColorId=color.getId();
                }
            }
        });


        productNameInput = view.findViewById(R.id.productName);
        productDetailsInput = view.findViewById(R.id.productDetails);
        productIdInput = view.findViewById(R.id.productId);
        productBrandInput = view.findViewById(R.id.productBrand);
        productColorInput = view.findViewById(R.id.productColor);
        productRemarksInput = view.findViewById(R.id.productRemarks);


        btnResetProduct.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                editTextProductName.setText("");
                editTextProductDetails.setText("");
                editTextProductId.setText("");
                editTextProductRemarks.setText("");
                autoCompleteProductBrand.setText("");
                autoCompleteProductColor.setText("");
            }
        });

        btnSaveProduct.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                boolean validationFailed=false;
                if (!ValidationHelper.IsValueEnteredInTextBox(editTextProductName.getText().toString())) {
                    productNameInput.setError("Please enter Product Name");
                    validationFailed=true;
                }
                else{
                    productNameInput.setError(null);
                }

                if (!ValidationHelper.IsValueEnteredInTextBox(editTextProductDetails.getText().toString())) {
                    productDetailsInput.setError("Please enter Product Details");
                    validationFailed=true;
                }
                else{
                    productDetailsInput.setError(null);
                }


                if (!ValidationHelper.IsValueEnteredInTextBox(editTextProductId.getText().toString())) {
                    productIdInput.setError("Please enter Product ID");
                    validationFailed=true;
                }
                else{
                    productIdInput.setError(null);
                }

                if (!ValidationHelper.IsValueEnteredInTextBox(editTextProductRemarks.getText().toString())) {
                    productRemarksInput.setError("Please enter Product Remarks");
                    validationFailed=true;
                }
                else{
                    productRemarksInput.setError(null);
                }

                if (selectedBrandId.equalsIgnoreCase("")) {
                    productBrandInput.setError("Please select Brand");
                    validationFailed=true;
                }
                else{
                    productBrandInput.setError(null);
                }

                if (selectedColorId.equalsIgnoreCase("")) {
                    productColorInput.setError("Please select Color");
                    validationFailed=true;
                }
                else{
                    productColorInput.setError(null);
                }

                if(!validationFailed) {
                    if(productId==0) {
                        Product product = new Product();
                        product.setName(editTextProductName.getText().toString());
                        product.setDetails(editTextProductDetails.getText().toString());
                        product.setProductId(editTextProductId.getText().toString());
                        product.setRemarks(editTextProductRemarks.getText().toString());
                        product.setBrandId(Integer.parseInt(selectedBrandId));
                        product.setColorId(Integer.parseInt(selectedColorId));
                        productViewModel.insertProduct(product).observe(getViewLifecycleOwner(),product1 -> {
                            if(product1!=null){
                                ProductManagementApplication.showMessage("Data saved successfully");
                                ((NavigationHost) getActivity()).navigateTo(new ProductListFragment(), false);
                            }
                        });
                    }
                    else{
                        productViewModel.get(productId).observe(getViewLifecycleOwner(),product -> {
                            if(product!=null){
                                product.setName(editTextProductName.getText().toString());
                                product.setDetails(editTextProductDetails.getText().toString());
                                product.setProductId(editTextProductId.getText().toString());
                                product.setRemarks(editTextProductRemarks.getText().toString());
                                product.setBrandId(Integer.parseInt(selectedBrandId));
                                product.setColorId(Integer.parseInt(selectedColorId));
                                productViewModel.updateProduct(product).observe(getViewLifecycleOwner(),product1 -> {
                                    if(product1!=null){
                                        ProductManagementApplication.showMessage("Data saved successfully");
                                        ((NavigationHost) getActivity()).navigateTo(new ProductListFragment(), false);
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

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
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProviders;

import com.example.productmanagement.adapters.AutoCompleteCustomArrayAdapter;
import com.example.productmanagement.application.ProductManagementApplication;
import com.example.productmanagement.application.ProductManagementConstants;
import com.example.productmanagement.datamodel.Brand;
import com.example.productmanagement.datamodel.Color;
import com.example.productmanagement.datamodel.CustomOrderHistory;
import com.example.productmanagement.datamodel.OrderHistory;
import com.example.productmanagement.datamodel.Product;
import com.example.productmanagement.datamodel.Warehouse;
import com.example.productmanagement.helpers.ValidationHelper;
import com.example.productmanagement.viewmodel.BrandViewModel;
import com.example.productmanagement.viewmodel.ColorViewModel;
import com.example.productmanagement.viewmodel.OrderHistoryViewModel;
import com.example.productmanagement.viewmodel.ProductViewModel;
import com.example.productmanagement.viewmodel.WarehouseViewModel;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputLayout;

import java.util.ArrayList;
import java.util.List;


public class CreateOrderBySalesPersonFragment extends Fragment {
    ImageButton backArrow;

    MaterialButton btnCreateOrder;
    MaterialButton btnResetOrder;

    EditText editTextProductName;
    EditText editTextProductBrand;
    EditText editTextProductColor;
    AutoCompleteTextView autoCompleteProductWarehouse;
    EditText editTextProductQuantity;

    TextInputLayout productWarehouseInput;
    TextInputLayout productQuantity;

    BrandViewModel brandViewModel;
    ColorViewModel colorViewModel;
    WarehouseViewModel warehouseViewModel;
    ProductViewModel productViewModel;
    OrderHistoryViewModel orderHistoryViewModel;

    int productId=0;
    String selectedWarehouseId="";
    Context mContext;

    public CreateOrderBySalesPersonFragment(){
        super();
    }

    public CreateOrderBySalesPersonFragment(int productId){
        super();
        this.productId=productId;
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
        View view = inflater.inflate(R.layout.prodmgmt_product_order_salesperson, container, false);

        mContext=this.getContext();

        productViewModel = ViewModelProviders.of(this).get(ProductViewModel.class);
        productViewModel.init();

        warehouseViewModel = ViewModelProviders.of(this).get(WarehouseViewModel.class);
        warehouseViewModel.init();

        brandViewModel = ViewModelProviders.of(getActivity()).get(BrandViewModel.class);
        brandViewModel.init();

        colorViewModel = ViewModelProviders.of(getActivity()).get(ColorViewModel.class);
        colorViewModel.init();

        orderHistoryViewModel = ViewModelProviders.of(getActivity()).get(OrderHistoryViewModel.class);
        orderHistoryViewModel.init();

        backArrow= view.findViewById(R.id.back_arrow);
        backArrow.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    ((NavigationHost) getActivity()).navigateTo(new ProductListFragment(ProductManagementConstants.DashboardActions.ADD_ORDER_BY_SALES_PERSON), false);
                }
        });

        btnCreateOrder= view.findViewById(R.id.btnCreateOrder);
        btnResetOrder= view.findViewById(R.id.btnResetOrder);

        editTextProductName = view.findViewById(R.id.productName_editText);
        editTextProductBrand = view.findViewById(R.id.productBrand_editText);
        editTextProductColor = view.findViewById(R.id.productColor_editText);
        autoCompleteProductWarehouse = view.findViewById(R.id.productWarehouse_dropdown);
        editTextProductQuantity = view.findViewById(R.id.productQuantity_editText);

        warehouseViewModel.getWarehouseList().observe(getViewLifecycleOwner(),warehouseList -> {
            if(warehouseList!=null){
                List<AutoCompleteObject> autoCompleteObjectList=new ArrayList<AutoCompleteObject>();
                for(Warehouse warehouse:warehouseList){
                    AutoCompleteObject autoCompleteObject= new AutoCompleteObject();
                    autoCompleteObject.setId(String.valueOf(warehouse.getId()));
                    autoCompleteObject.setName(warehouse.getName());
                    autoCompleteObjectList.add(autoCompleteObject);
                }
                AutoCompleteCustomArrayAdapter areaArrayAdapter=new AutoCompleteCustomArrayAdapter(getContext(),R.layout.prodmgmt_autocomplete,autoCompleteObjectList);
                autoCompleteProductWarehouse.setAdapter(areaArrayAdapter);
            }
        });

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
                    colorViewModel.get(product.getBrandId()).observe(getViewLifecycleOwner(),color -> {
                        if(color!=null){
                            editTextProductColor.setText(color.getName());
                        }
                    });
                }
            });
        }

        productWarehouseInput = view.findViewById(R.id.productWarehouse);
        productQuantity = view.findViewById(R.id.productQuantity);

        btnResetOrder.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                editTextProductQuantity.setText("");
                autoCompleteProductWarehouse.setText("");
            }
        });

        btnCreateOrder.setOnClickListener(new View.OnClickListener() {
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

                if (!ValidationHelper.IsValueEnteredInTextBox(editTextProductQuantity.getText().toString())) {
                    productQuantity.setError("Please enter Product Incoming Stock");
                    validationFailed=true;
                }
                else{
                    productQuantity.setError(null);
                }

                if(!validationFailed) {
                    if(productId!=0){
                        OrderHistory orderHistory=new OrderHistory();
                        orderHistory.setProductId(productId);
                        orderHistory.setQuantity(Integer.parseInt(editTextProductQuantity.getText().toString()));

                        CustomOrderHistory customOrderHistory=new CustomOrderHistory();
                        customOrderHistory.setCreatedBy(ProductManagementApplication.getInstance().getLoggedInUsername());
                        customOrderHistory.setWarehouseName(autoCompleteProductWarehouse.getText().toString());
                        customOrderHistory.setProductName(editTextProductName.getText().toString());
                        customOrderHistory.setQuantity(Integer.parseInt(editTextProductQuantity.getText().toString()));
                        orderHistoryViewModel.insertOrderHistory(orderHistory).observe(getViewLifecycleOwner(),orderHistory1 -> {
                            if(orderHistory1!=null){
                                orderHistoryViewModel.sendOrderToAdmin(customOrderHistory).observe(getViewLifecycleOwner(),appResponse -> {
                                    ProductManagementApplication.showMessage("Notification sent to Admin successfully");
                                    ((NavigationHost) getActivity()).navigateTo(new ProductListFragment(ProductManagementConstants.DashboardActions.ADD_ORDER_BY_SALES_PERSON), false); // Navigate to the next Fragment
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

package com.example.productmanagement;

import android.app.Activity;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.AutoCompleteTextView;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;

import androidx.activity.OnBackPressedCallback;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.widget.NestedScrollView;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.productmanagement.adapters.AutoCompleteCustomArrayAdapter;
import com.example.productmanagement.adapters.ProductListAdapter;
import com.example.productmanagement.adapters.ProductPriceListAdapter;
import com.example.productmanagement.adapters.ProductStockListAdapter;
import com.example.productmanagement.application.ProductManagementConstants;
import com.example.productmanagement.datamodel.Brand;
import com.example.productmanagement.datamodel.Color;
import com.example.productmanagement.datamodel.Warehouse;
import com.example.productmanagement.viewmodel.BrandViewModel;
import com.example.productmanagement.viewmodel.ColorViewModel;
import com.example.productmanagement.viewmodel.ProductPriceViewModel;
import com.example.productmanagement.viewmodel.ProductViewModel;
import com.example.productmanagement.viewmodel.StockViewModel;
import com.example.productmanagement.viewmodel.WarehouseViewModel;
import com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton;
import com.google.android.material.textfield.TextInputLayout;

import java.util.ArrayList;
import java.util.List;


public class ProductListFragment extends Fragment {
    ImageButton backArrow;
    ExtendedFloatingActionButton addActionButton;
    AutoCompleteTextView autoCompleteProductWarehouse;
    String defaultFragmentKey="";
    String selectedWarehouseId="";
    String selectedWarehouseName="";
    RecyclerView recyclerView;
    TextView appTitleTextView;
    ProgressBar loadProgress;

    WarehouseViewModel warehouseViewModel;
    ProductViewModel productViewModel;
    ProductPriceViewModel productPriceViewModel;
    BrandViewModel brandViewModel;
    ColorViewModel colorViewModel;
    StockViewModel stockViewModel;
    List<Brand> brandList=new ArrayList<>();
    List<Color> colorList=new ArrayList<>();
    List<Warehouse> warehouseList=new ArrayList<>();

    public ProductListFragment() {

    }
    public ProductListFragment(String _defaultFragmentKey){
        super();
        this.defaultFragmentKey=_defaultFragmentKey;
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

        stockViewModel = ViewModelProviders.of(getActivity()).get(StockViewModel.class);
        stockViewModel.init();

        productPriceViewModel = ViewModelProviders.of(getActivity()).get(ProductPriceViewModel.class);
        productPriceViewModel.init();

        if (defaultFragmentKey.equalsIgnoreCase(ProductManagementConstants.DashboardActions.INVENTORY_MANAGEMENT_ADMIN) || defaultFragmentKey.equalsIgnoreCase(ProductManagementConstants.DashboardActions.PRICE_LIST_UPDATE) ||defaultFragmentKey.equalsIgnoreCase(ProductManagementConstants.DashboardActions.VIEW_STANDARD_PRICE_LIST) || defaultFragmentKey.equalsIgnoreCase(ProductManagementConstants.DashboardActions.CREATE_INVENTORY_SALESPERSON))
        {
            loadProgress.setVisibility(View.VISIBLE);
        }
        warehouseViewModel.getWarehouseList().observe(getViewLifecycleOwner(),warehouses -> {
            if(warehouses!=null){
                this.warehouseList=warehouses;
                List<AutoCompleteObject> autoCompleteObjectList = new ArrayList<AutoCompleteObject>();
                for (Warehouse warehouse : warehouses) {
                    AutoCompleteObject autoCompleteObject = new AutoCompleteObject();
                    autoCompleteObject.setId(String.valueOf(warehouse.getId()));
                    autoCompleteObject.setName(warehouse.getName());
                    autoCompleteObjectList.add(autoCompleteObject);
                }
                loadProgress.setVisibility(View.GONE);
                AutoCompleteCustomArrayAdapter areaArrayAdapter = new AutoCompleteCustomArrayAdapter(getContext(), R.layout.prodmgmt_autocomplete, autoCompleteObjectList);
                autoCompleteProductWarehouse.setAdapter(areaArrayAdapter);
            }
        });


        if(this.defaultFragmentKey.equalsIgnoreCase("") || this.defaultFragmentKey.equalsIgnoreCase(ProductManagementConstants.DashboardActions.CREATE_ORDER_ADMIN)|| this.defaultFragmentKey.equalsIgnoreCase(ProductManagementConstants.DashboardActions.ADD_ORDER_BY_SALES_PERSON) ) {

            brandViewModel.getBrandList().observe(getViewLifecycleOwner(),brands -> {
                if(brands!=null){
                    this.brandList=brands;
                    colorViewModel.getColorList().observe(getViewLifecycleOwner(),colors -> {
                        if(colors!=null){
                            this.colorList=colors;
                            productViewModel.getProductList().observe(getViewLifecycleOwner(),products -> {
                                ProductListAdapter adapter = new ProductListAdapter((Activity) getContext(), products,brands,colors,getViewLifecycleOwner(), this.defaultFragmentKey);
                                recyclerView.setAdapter(adapter);
                            });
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
        View view = inflater.inflate(R.layout.prodmgmt_productlistview, container, false);

        loadProgress = view.findViewById(R.id.progressBar);
        backArrow = view.findViewById(R.id.back_arrow);
        backArrow.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                ((NavigationHost) getActivity()).navigateTo(new DashboardFragment(), false);
            }
        });

        addActionButton = view.findViewById(R.id.addActionButton);

        addActionButton.setVisibility(View.GONE);
        addActionButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                ((NavigationHost) getActivity()).navigateTo(new ProductAddFragment(), false);
            }
        });

        appTitleTextView= view.findViewById(R.id.appTitle);
        appTitleTextView.setText("Products");
        recyclerView = view.findViewById(R.id.recycler_view);
        recyclerView.setHasFixedSize(true);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));

        autoCompleteProductWarehouse = view.findViewById(R.id.productWarehouse_dropdown);
        TextInputLayout warehouseInput = (TextInputLayout) view.findViewById(R.id.productWarehouse);
        warehouseInput.setVisibility(View.GONE);
        autoCompleteProductWarehouse.setVisibility(View.GONE);
        loadProgress.setVisibility(View.GONE);
        if (defaultFragmentKey.equalsIgnoreCase(ProductManagementConstants.DashboardActions.INVENTORY_MANAGEMENT_ADMIN))
        {
            appTitleTextView.setText("Inventory Management");
        }
        if (defaultFragmentKey.equalsIgnoreCase(ProductManagementConstants.DashboardActions.PRICE_LIST_UPDATE))
        {
            appTitleTextView.setText("Price List Update");
        }

        if (defaultFragmentKey.equalsIgnoreCase(ProductManagementConstants.DashboardActions.CREATE_ORDER_ADMIN) || defaultFragmentKey.equalsIgnoreCase(ProductManagementConstants.DashboardActions.ADD_ORDER_BY_SALES_PERSON))
        {
            appTitleTextView.setText("Order");
        }

        if (defaultFragmentKey.equalsIgnoreCase(ProductManagementConstants.DashboardActions.VIEW_STANDARD_PRICE_LIST))
        {
            appTitleTextView.setText("Standard Price List");
        }

        if (defaultFragmentKey.equalsIgnoreCase(ProductManagementConstants.DashboardActions.CREATE_INVENTORY_SALESPERSON))
        {
            appTitleTextView.setText("Inventory");
        }

        if (defaultFragmentKey.equalsIgnoreCase(ProductManagementConstants.DashboardActions.INVENTORY_MANAGEMENT_ADMIN) || defaultFragmentKey.equalsIgnoreCase(ProductManagementConstants.DashboardActions.PRICE_LIST_UPDATE) ||defaultFragmentKey.equalsIgnoreCase(ProductManagementConstants.DashboardActions.VIEW_STANDARD_PRICE_LIST) || defaultFragmentKey.equalsIgnoreCase(ProductManagementConstants.DashboardActions.CREATE_INVENTORY_SALESPERSON))
        {
            warehouseInput.setVisibility(View.VISIBLE);
            autoCompleteProductWarehouse.setVisibility(View.VISIBLE);


        }

        autoCompleteProductWarehouse.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View arg1, int position, long arg3) {
                Object item = parent.getItemAtPosition(position);
                if (item instanceof AutoCompleteObject){
                    AutoCompleteObject selectedWarehouse=(AutoCompleteObject) item;
                    selectedWarehouseId=selectedWarehouse.getId();
                    selectedWarehouseName=selectedWarehouse.getName();

                    if(defaultFragmentKey.equalsIgnoreCase(ProductManagementConstants.DashboardActions.INVENTORY_MANAGEMENT_ADMIN)|| defaultFragmentKey.equalsIgnoreCase(ProductManagementConstants.DashboardActions.CREATE_INVENTORY_SALESPERSON) || defaultFragmentKey.equalsIgnoreCase(ProductManagementConstants.DashboardActions.ADD_ORDER_BY_SALES_PERSON)){
                        stockViewModel.getAllProductsWithStock(Integer.parseInt(selectedWarehouseId)).observe(getViewLifecycleOwner(),customProductStocks -> {
                            if(customProductStocks!=null){
                                ProductStockListAdapter adapter = new ProductStockListAdapter((Activity) getContext(),customProductStocks,defaultFragmentKey,selectedWarehouseId, selectedWarehouseName);
                                recyclerView.setAdapter(adapter);
                            }
                        });
                    }
                    else if(defaultFragmentKey.equalsIgnoreCase(ProductManagementConstants.DashboardActions.PRICE_LIST_UPDATE) || defaultFragmentKey.equalsIgnoreCase(ProductManagementConstants.DashboardActions.PRICE_LIST_UPDATE) || defaultFragmentKey.equalsIgnoreCase(ProductManagementConstants.DashboardActions.VIEW_STANDARD_PRICE_LIST)){
                        productPriceViewModel.getAllProductsWithPrice(Integer.parseInt(selectedWarehouseId)).observe(getViewLifecycleOwner(),customProductPrices -> {
                            if(customProductPrices!=null){
                                ProductPriceListAdapter adapter = new ProductPriceListAdapter((Activity) getContext(),customProductPrices,defaultFragmentKey,selectedWarehouseId, selectedWarehouseName);
                                recyclerView.setAdapter(adapter);
                            }
                        });
                    }
                }
            }
        });

        if(this.defaultFragmentKey.equalsIgnoreCase("")){
            addActionButton.setVisibility(View.VISIBLE);
        }
        return view;
    }

    @Override
    public void onCreateOptionsMenu(Menu menu, MenuInflater menuInflater) {
        menuInflater.inflate(R.menu.prodmgmt_toolbar_menu, menu);
        super.onCreateOptionsMenu(menu, menuInflater);
    }
}

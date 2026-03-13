package com.example.productmanagement.adapters;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.recyclerview.widget.RecyclerView;

import com.example.productmanagement.NavigationHost;
import com.example.productmanagement.R;
import com.example.productmanagement.UpdateInventoryByAdminFragment;
import com.example.productmanagement.UpdateInventoryBySalesPersonFragment;
import com.example.productmanagement.application.ProductManagementConstants;
import com.example.productmanagement.datamodel.CustomProductStock;
import com.example.productmanagement.viewmodel.ProductStockViewModel;

import java.util.List;

public class ProductStockListAdapter extends RecyclerView.Adapter<ProductStockListAdapter.ViewHolder> {

    private List<CustomProductStock> productStockList;
    Context mContext;
    String defaultFragmentKey="";
    String selectedWarehouseName="";
    String selectedWarehouseId="";

    public ProductStockListAdapter(Activity context, List<CustomProductStock> _productStockList) {
        this.mContext = context;
        this.productStockList = _productStockList;

        //notifyDataSetChanged();
    }
    public ProductStockListAdapter(Activity context, List<CustomProductStock> _productStockList, String _defaultFragmentKey,String _selectedWarehouseId, String _selectedWarehouseName) {
        this(context,_productStockList);
        this.defaultFragmentKey=_defaultFragmentKey;
        this.selectedWarehouseName=_selectedWarehouseName;
        this.selectedWarehouseId=_selectedWarehouseId;
    }
    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.prodmgmt_product_rowitem, parent, false);
        if(this.defaultFragmentKey.equalsIgnoreCase(ProductManagementConstants.DashboardActions.INVENTORY_MANAGEMENT_ADMIN)|| defaultFragmentKey.equalsIgnoreCase(ProductManagementConstants.DashboardActions.CREATE_INVENTORY_SALESPERSON) || defaultFragmentKey.equalsIgnoreCase(ProductManagementConstants.DashboardActions.ADD_ORDER_BY_SALES_PERSON)){
            LinearLayout warehouseAndExistingLayout = (LinearLayout) view.findViewById(R.id.WarehouseAndExistingStock);
            warehouseAndExistingLayout.setVisibility(View.VISIBLE);
        }
        return new ProductStockListAdapter.ViewHolder(view);
    }

    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    @Override
    public void onBindViewHolder(@NonNull final ViewHolder holder, int position) {
        final CustomProductStock productStock = productStockList.get(position);
        holder.productNameView.setText(productStock.getProductId() +"-"+ productStock.getProductName());
        holder.productDetailsView.setText(productStock.getProductDetails());
        holder.productBrandView.setText(productStock.getBrandName());
        holder.productColorView.setText(productStock.getColorName());
        holder.productWarehouseView.setText(selectedWarehouseName);
        holder.productExistingStockView.setText(String.valueOf(productStock.getRemainingStockQuantity()));
        final ImageButton editDeleteButtonProduct=holder.editDeleteButtonProduct;
        final String _defaultFragmentKey=this.defaultFragmentKey;
        final String _selectedWarehouseId=this.selectedWarehouseId;
        if(!_defaultFragmentKey.equalsIgnoreCase("")){
            editDeleteButtonProduct.setImageResource(R.drawable.common_icon_move_next);

            holder.editDeleteButtonProduct.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    if(_defaultFragmentKey.equalsIgnoreCase(ProductManagementConstants.DashboardActions.INVENTORY_MANAGEMENT_ADMIN)) {
                        ((NavigationHost) mContext).navigateTo(new UpdateInventoryByAdminFragment(productStock.getId(),_selectedWarehouseId), false);
                    }
                    if(_defaultFragmentKey.equalsIgnoreCase(ProductManagementConstants.DashboardActions.CREATE_INVENTORY_SALESPERSON)){
                        ((NavigationHost) mContext).navigateTo(new UpdateInventoryBySalesPersonFragment(productStock.getId(),_selectedWarehouseId), false);
                    }

                }
            });

        }

    }

    @Override
    public int getItemCount() {
        return productStockList.size();
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        TextView productNameView;
        TextView productDetailsView;
        TextView productBrandView;
        TextView productColorView;
        TextView productWarehouseView;
        TextView productExistingStockView;
        ImageButton editDeleteButtonProduct;
        public ViewHolder(@NonNull final View itemView) {
            super(itemView);

            productNameView = itemView.findViewById(R.id.product_primary_text);
            productDetailsView = itemView.findViewById(R.id.product_secondary_text);
            productBrandView = itemView.findViewById(R.id.product_brand_text);
            productColorView = itemView.findViewById(R.id.product_color_text);
            productWarehouseView = itemView.findViewById(R.id.product_warehouse_text_WarehouseAndExistingStockSection);
            productExistingStockView = itemView.findViewById(R.id.product_existingStock_text_WarehouseAndExistingStockSection);
            editDeleteButtonProduct = itemView.findViewById(R.id.editDeleteButtonProduct);

        }
    }
}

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
import com.example.productmanagement.UpdateProductPriceFragment;
import com.example.productmanagement.application.ProductManagementConstants;
import com.example.productmanagement.datamodel.CustomProductPrice;

import java.util.List;

public class ProductPriceListAdapter extends RecyclerView.Adapter<ProductPriceListAdapter.ViewHolder> {

    private List<CustomProductPrice> productPriceList;
    Context mContext;
    String defaultFragmentKey="";
    String selectedWarehouseName="";
    String selectedWarehouseId="";

    public ProductPriceListAdapter(Activity context, List<CustomProductPrice> _productPriceList) {
        this.mContext = context;
        this.productPriceList = _productPriceList;

        //notifyDataSetChanged();
    }
    public ProductPriceListAdapter(Activity context, List<CustomProductPrice> _productPriceList, String _defaultFragmentKey,String _selectedWarehouseId, String _selectedWarehouseName) {
        this(context,_productPriceList);
        this.defaultFragmentKey=_defaultFragmentKey;
        this.selectedWarehouseName=_selectedWarehouseName;
        this.selectedWarehouseId=_selectedWarehouseId;
    }
    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.prodmgmt_product_rowitem, parent, false);
        if(this.defaultFragmentKey.equalsIgnoreCase(ProductManagementConstants.DashboardActions.INVENTORY_MANAGEMENT_ADMIN)){
            LinearLayout warehouseAndExistingLayout = (LinearLayout) view.findViewById(R.id.WarehouseAndExistingStock);
            warehouseAndExistingLayout.setVisibility(View.VISIBLE);
        }
        if(this.defaultFragmentKey.equalsIgnoreCase(ProductManagementConstants.DashboardActions.PRICE_LIST_UPDATE) || defaultFragmentKey.equalsIgnoreCase(ProductManagementConstants.DashboardActions.PRICE_LIST_UPDATE) || defaultFragmentKey.equalsIgnoreCase(ProductManagementConstants.DashboardActions.VIEW_STANDARD_PRICE_LIST)){
            LinearLayout warehouseAndStandardPriceLayout = (LinearLayout) view.findViewById(R.id.WarehouseAndStandardPrice);
            warehouseAndStandardPriceLayout.setVisibility(View.VISIBLE);
        }
        if(this.defaultFragmentKey.equalsIgnoreCase(ProductManagementConstants.DashboardActions.VIEW_STANDARD_PRICE_LIST)){
            ImageButton editButton=view.findViewById(R.id.editDeleteButtonProduct);
            editButton.setVisibility(View.GONE);
        }
        return new ProductPriceListAdapter.ViewHolder(view);
    }

    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    @Override
    public void onBindViewHolder(@NonNull final ViewHolder holder, int position) {
        final CustomProductPrice productStock = productPriceList.get(position);

        holder.productNameView.setText(productStock.getProductId() +"-"+ productStock.getProductName());
        holder.productDetailsView.setText(productStock.getProductDetails());
        holder.productBrandView.setText(productStock.getBrandName());
        holder.productColorView.setText(productStock.getColorName());
        holder.productWarehouseLabelView.setVisibility(View.GONE);
        holder.productWarehouseView.setVisibility(View.GONE);
        holder.productPriceLabelView.setVisibility(View.GONE);
        holder.productPriceView.setVisibility(View.GONE);
        holder.productWarehouseView.setText(selectedWarehouseName);
        holder.productPriceView.setText(String.valueOf(productStock.getStandardPrice()));
        holder.productPriceLabelView.setVisibility(View.VISIBLE);
        holder.productPriceView.setVisibility(View.VISIBLE);
        final ImageButton editDeleteButtonProduct=holder.editDeleteButtonProduct;
        final String _defaultFragmentKey=this.defaultFragmentKey;
        if(!_defaultFragmentKey.equalsIgnoreCase("")){
            editDeleteButtonProduct.setImageResource(R.drawable.common_icon_move_next);
            holder.editDeleteButtonProduct.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    ((NavigationHost) mContext).navigateTo(new UpdateProductPriceFragment(productStock.getId(),selectedWarehouseId), false);
                }
            });

        }

    }

    @Override
    public int getItemCount() {
        return productPriceList.size();
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        TextView productNameView;
        TextView productDetailsView;
        TextView productBrandView;
        TextView productColorView;
        TextView productWarehouseLabelView;
        TextView productWarehouseView;
        TextView productPriceLabelView;
        TextView productPriceView;
        ImageButton editDeleteButtonProduct;
        public ViewHolder(@NonNull final View itemView) {
            super(itemView);

            productNameView = itemView.findViewById(R.id.product_primary_text);
            productDetailsView = itemView.findViewById(R.id.product_secondary_text);
            productBrandView = itemView.findViewById(R.id.product_brand_text);
            productColorView = itemView.findViewById(R.id.product_color_text);
            productWarehouseLabelView = itemView.findViewById(R.id.product_warehouse_label_WarehouseAndStandardPriceSection);
            productWarehouseView = itemView.findViewById(R.id.product_warehouse_text_WarehouseAndStandardPriceSection);
            productPriceLabelView = itemView.findViewById(R.id.product_standardPrice_label_WarehouseAndStandardPriceSection);
            productPriceView = itemView.findViewById(R.id.product_standardPrice_text_WarehouseAndStandardPriceSection);
            editDeleteButtonProduct = itemView.findViewById(R.id.editDeleteButtonProduct);

        }
    }
}

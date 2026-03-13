package com.example.productmanagement.adapters;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.PopupMenu;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.RecyclerView;

import com.example.productmanagement.StockNotificationListFragment;
import com.example.productmanagement.NavigationHost;
import com.example.productmanagement.R;
import com.example.productmanagement.application.ProductManagementApplication;
import com.example.productmanagement.datamodel.StockNotification;
import com.example.productmanagement.viewmodel.StockViewModel;

import java.util.List;

public class StockNotificationListAdapter extends RecyclerView.Adapter<StockNotificationListAdapter.ViewHolder> {

    private List<StockNotification> stockNotificationList;
    Context mContext;
    StockViewModel stockViewModel;
    LifecycleOwner lifecycleOwner;
    public StockNotificationListAdapter(Activity context, List<StockNotification> _stockNotificationList) {
        this.mContext = context;
        this.stockNotificationList = _stockNotificationList;

        //notifyDataSetChanged();
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.prodmgmt_stocknotification_rowitem, parent, false);

        return new StockNotificationListAdapter.ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull final ViewHolder holder, int position) {
        final StockNotification stockNotification = stockNotificationList.get(position);
        holder.stockProductNameView.setText(stockNotification.getProductName());
        holder.stockWarehouseNameView.setText(stockNotification.getWarehouseName());
        holder.stockQuantityView.setText(String.valueOf(stockNotification.getRemainingStockQuantity()));
    }

    @Override
    public int getItemCount() {
        return stockNotificationList.size();
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        TextView stockProductNameView;
        TextView stockWarehouseNameView;
        TextView stockQuantityView;

        public ViewHolder(@NonNull final View itemView) {
            super(itemView);

            stockProductNameView = itemView.findViewById(R.id.stockNotification_product_text);
            stockWarehouseNameView = itemView.findViewById(R.id.stockNotification_warehouse_text);
            stockQuantityView = itemView.findViewById(R.id.stockNotification_quantity_text);

        }
    }

    public void updateAdapter(List<StockNotification> mDataList) {
        this.stockNotificationList = mDataList;
        notifyDataSetChanged();
    }
}

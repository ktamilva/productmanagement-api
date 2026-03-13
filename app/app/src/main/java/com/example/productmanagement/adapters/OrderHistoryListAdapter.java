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

import com.example.productmanagement.OrderHistoryListFragment;
import com.example.productmanagement.NavigationHost;
import com.example.productmanagement.R;
import com.example.productmanagement.application.ProductManagementApplication;
import com.example.productmanagement.datamodel.CustomOrderHistory;
import com.example.productmanagement.datamodel.OrderHistory;
import com.example.productmanagement.viewmodel.OrderHistoryViewModel;

import java.util.ArrayList;
import java.util.List;

public class OrderHistoryListAdapter extends RecyclerView.Adapter<OrderHistoryListAdapter.ViewHolder> {

    private List<CustomOrderHistory> orderHistoryList=new ArrayList<>();
    Context mContext;
    public OrderHistoryListAdapter(Activity context, List<CustomOrderHistory> _orderHistoryList) {
        this.mContext = context;
        this.orderHistoryList = _orderHistoryList;

    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.prodmgmt_orderhistory_rowitem, parent, false);
        return new OrderHistoryListAdapter.ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull final ViewHolder holder, int position) {
        final CustomOrderHistory orderHistory = orderHistoryList.get(position);
        holder.orderHistoryProductNameView.setText(orderHistory.getProductName());
        holder.orderHistoryWarehouseNameView.setText(orderHistory.getWarehouseName());
        holder.orderHistoryQuantityView.setText(String.valueOf(orderHistory.getQuantity()));
        holder.orderHistoryOrderedByView.setText(orderHistory.getCreatedBy());
        holder.orderHistoryOrderedOnView.setText(orderHistory.getCreatedOn());
    }

    @Override
    public int getItemCount() {
        return orderHistoryList.size();
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        TextView orderHistoryProductNameView;
        TextView orderHistoryWarehouseNameView;
        TextView orderHistoryQuantityView;
        TextView orderHistoryOrderedByView;
        TextView orderHistoryOrderedOnView;

        public ViewHolder(@NonNull final View itemView) {
            super(itemView);

            orderHistoryProductNameView = itemView.findViewById(R.id.orderHistory_product_text);
            orderHistoryWarehouseNameView = itemView.findViewById(R.id.orderHistory_warehouse_text);
            orderHistoryQuantityView = itemView.findViewById(R.id.orderHistory_quantity_text);
            orderHistoryOrderedByView = itemView.findViewById(R.id.orderHistory_createdBy_text);
            orderHistoryOrderedOnView = itemView.findViewById(R.id.orderHistory_createdOn_text);

        }
    }
}

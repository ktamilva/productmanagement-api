package com.example.productmanagement;

import android.app.Activity;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;

import com.android.volley.toolbox.NetworkImageView;
import com.example.productmanagement.application.ProductManagementApplication;
import com.example.productmanagement.application.ProductManagementConstants;

public class DashboardActionViewHolder extends RecyclerView.ViewHolder {

    public ImageView actionIcon;
    public TextView actionTitle;
    private String actionFragmentKey;

    public DashboardActionViewHolder(@NonNull View itemView) {
        super(itemView);

        actionIcon = itemView.findViewById(R.id.action_icon);
        actionTitle = itemView.findViewById(R.id.action_title);

        actionIcon.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Activity current=(Activity)view.getContext();
                 ((NavigationHost) current).navigateTo(getFragment(), false);
            }
        });


        actionTitle.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Activity current=(Activity)view.getContext();
                ((NavigationHost) current).navigateTo(getFragment(), false);
            }
        });
    }

    private Fragment getFragment(){
        Fragment outFragment;
        switch (this.actionFragmentKey){
            case ProductManagementConstants.DashboardActions.EMPLOYEE_DETAILS:
                outFragment= new EmployeeListFragment();
                break;
            case ProductManagementConstants.DashboardActions.INVENTORY_MANAGEMENT_ADMIN:
                outFragment= new ProductListFragment(ProductManagementConstants.DashboardActions.INVENTORY_MANAGEMENT_ADMIN);
                break;
            case ProductManagementConstants.DashboardActions.CREATE_PRODUCT:
                outFragment= new ProductListFragment();
                break;
            case ProductManagementConstants.DashboardActions.VIEW_STANDARD_PRICE_LIST:
                outFragment= new ProductListFragment(ProductManagementConstants.DashboardActions.VIEW_STANDARD_PRICE_LIST);
                break;
            case ProductManagementConstants.DashboardActions.CREATE_INVENTORY_SALESPERSON:
                outFragment= new ProductListFragment(ProductManagementConstants.DashboardActions.CREATE_INVENTORY_SALESPERSON);
                break;
            case ProductManagementConstants.DashboardActions.PRICE_LIST_UPDATE:
                outFragment= new ProductListFragment(ProductManagementConstants.DashboardActions.PRICE_LIST_UPDATE);
                break;
            case ProductManagementConstants.DashboardActions.CREATE_CLIENT:
                outFragment= new ClientListFragment();
                break;
            case ProductManagementConstants.DashboardActions.ADD_BALANCE_PAYMENT:
                outFragment= new PaymentAddFragment();
                break;
            case ProductManagementConstants.DashboardActions.VIEW_OUTSTANDING_PAYMENT:
                outFragment= new OutstandingPaymentListFragment();
                break;
            case ProductManagementConstants.DashboardActions.ADD_ORDER_BY_SALES_PERSON:
                outFragment= new ProductListFragment(ProductManagementConstants.DashboardActions.ADD_ORDER_BY_SALES_PERSON);
                break;
            case ProductManagementConstants.DashboardActions.CREATE_ORDER_ADMIN:
                outFragment= new ProductListFragment(ProductManagementConstants.DashboardActions.CREATE_ORDER_ADMIN);
                break;
            case ProductManagementConstants.DashboardActions.VIEW_ORDER_HISTORY:
                outFragment= new OrderHistoryListFragment();
                break;
            default:
                outFragment= new EmployeeListFragment();
                break;
        }
        return outFragment;
    }

    public void setActionFragmentKey(String actionFragmentKey){
        this.actionFragmentKey=actionFragmentKey;
    }
}

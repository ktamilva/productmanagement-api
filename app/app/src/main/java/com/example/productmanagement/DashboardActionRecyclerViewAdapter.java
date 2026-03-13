package com.example.productmanagement;

import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.recyclerview.widget.RecyclerView;

import com.example.productmanagement.application.ProductManagementApplication;
import com.example.productmanagement.application.ProductManagementConstants;
import com.example.productmanagement.network.DashboardActionEntry;
import com.example.productmanagement.network.ImageRequester;

import java.util.ArrayList;
import java.util.List;

/**
 * Adapter used to show a simple grid of dashboard_actions.
 */
public class DashboardActionRecyclerViewAdapter extends RecyclerView.Adapter<DashboardActionViewHolder> {

    private List<DashboardActionEntry> actionList;
    private ImageRequester imageRequester;

    DashboardActionRecyclerViewAdapter(List<DashboardActionEntry> actionList,String userRole) {
        List<DashboardActionEntry> actionListOfRole=new ArrayList<DashboardActionEntry>();
        for(DashboardActionEntry entry:actionList){
            if(entry.role.equalsIgnoreCase(userRole)){
                actionListOfRole.add(entry);
            }
        }
        this.actionList = actionListOfRole;
        imageRequester = ImageRequester.getInstance();
    }

    @NonNull
    @Override
    public DashboardActionViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View layoutView = LayoutInflater.from(parent.getContext()).inflate(R.layout.prodmgmt_dashboard_actions, parent, false);
        return new DashboardActionViewHolder(layoutView);
    }

    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    @Override
    public void onBindViewHolder(@NonNull DashboardActionViewHolder holder, int position) {
        if (actionList != null && position < actionList.size()) {
            DashboardActionEntry dashboardAction = actionList.get(position);
            holder.actionTitle.setText(dashboardAction.title);
            holder.actionIcon.setImageDrawable(getIcon(dashboardAction.fragmentKey));
            holder.setActionFragmentKey(dashboardAction.fragmentKey);
            //holder.actionIcon.setOnClickListener();
            //holder.productPrice.setText(product.price);
            //imageRequester.setImageFromUrl(holder.productImage, product.url);
        }
    }

    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    private Drawable getIcon(String fragmentKey){
        Drawable outDrawable;
        switch (fragmentKey){
            case ProductManagementConstants.DashboardActions.EMPLOYEE_DETAILS:
                outDrawable= ProductManagementApplication.getAppContext().getDrawable(R.drawable.dashboard_action_employee);
                break;
            case ProductManagementConstants.DashboardActions.CREATE_INVENTORY_SALESPERSON:
            case ProductManagementConstants.DashboardActions.INVENTORY_MANAGEMENT_ADMIN:
                outDrawable= ProductManagementApplication.getAppContext().getDrawable(R.drawable.dashboard_action_inventory);
                break;
            case ProductManagementConstants.DashboardActions.VIEW_STANDARD_PRICE_LIST:
            case ProductManagementConstants.DashboardActions.PRICE_LIST_UPDATE:
                outDrawable=ProductManagementApplication.getAppContext().getDrawable(R.drawable.dashboard_action_price);
                break;
            case ProductManagementConstants.DashboardActions.CREATE_PRODUCT:
                outDrawable=ProductManagementApplication.getAppContext().getDrawable(R.drawable.dashboard_action_product);
                break;
            case ProductManagementConstants.DashboardActions.ADD_ORDER_BY_SALES_PERSON:
            case ProductManagementConstants.DashboardActions.CREATE_ORDER_ADMIN:
                outDrawable=ProductManagementApplication.getAppContext().getDrawable(R.drawable.dashboard_action_createorder);
                break;
            case ProductManagementConstants.DashboardActions.VIEW_OUTSTANDING_PAYMENT:
                outDrawable=ProductManagementApplication.getAppContext().getDrawable(R.drawable.dashboard_action_payment);
                break;
            case ProductManagementConstants.DashboardActions.CREATE_CLIENT:
                outDrawable=ProductManagementApplication.getAppContext().getDrawable(R.drawable.dashboard_action_client);
                break;
            case ProductManagementConstants.DashboardActions.ADD_BALANCE_PAYMENT:
                outDrawable=ProductManagementApplication.getAppContext().getDrawable(R.drawable.dashboard_action_balance);
                break;
            case ProductManagementConstants.DashboardActions.VIEW_ORDER_HISTORY:
                outDrawable=ProductManagementApplication.getAppContext().getDrawable(R.drawable.dashboard_action_orderhistory);
                break;
            default:
                outDrawable= ProductManagementApplication.getAppContext().getDrawable(R.drawable.dashboard_action_employee);
                break;
        }
        return outDrawable;
    }

    @Override
    public int getItemCount() {
        return actionList.size();
    }
}

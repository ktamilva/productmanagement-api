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
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.RecyclerView;

import com.example.productmanagement.EmployeeAddFragment;
import com.example.productmanagement.EmployeeListFragment;
import com.example.productmanagement.NavigationHost;
import com.example.productmanagement.R;
import com.example.productmanagement.application.ProductManagementApplication;
import com.example.productmanagement.datamodel.Employee;
import com.example.productmanagement.viewmodel.EmployeeViewModel;

import java.util.ArrayList;
import java.util.List;

public class EmployeeListAdapter extends RecyclerView.Adapter<EmployeeListAdapter.ViewHolder> {

    private List<Employee> employeeList;
    Context mContext;
    EmployeeViewModel employeeViewModel;
    LifecycleOwner lifecycleOwner;
    public EmployeeListAdapter(Activity context, List<Employee> _employeeList,LifecycleOwner lifecycleOwner) {
        this.mContext = context;
        this.employeeList = _employeeList;
        this.lifecycleOwner=lifecycleOwner;

        employeeViewModel = ViewModelProviders.of((FragmentActivity) context).get(EmployeeViewModel.class);
        employeeViewModel.init();
        //notifyDataSetChanged();
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.prodmgmt_employee_rowitem, parent, false);

        return new EmployeeListAdapter.ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull final ViewHolder holder, int position) {
        final Employee employee = employeeList.get(position);
        holder.employeeNameView.setText(employee.getName());
        holder.employeeAddressView.setText(employee.getAddress());
        final ImageButton editDeleteButton=holder.editDeleteButton;
        holder.editDeleteButton.setOnClickListener(new View.OnClickListener() {

            @Override
            public void onClick(View v) {
                PopupMenu popup = new PopupMenu(v.getContext(), editDeleteButton);
                popup.getMenuInflater().inflate(R.menu.prodmgmt_popup_menu_crud, popup.getMenu());
                popup.setOnMenuItemClickListener(new PopupMenu.OnMenuItemClickListener() {
                    public boolean onMenuItemClick(MenuItem item) {
                        if(item.getItemId()==R.id.editButton) {
                            //Toast.makeText(holder.itemView.getContext(),"You Clicked Employee : " + employee.getId() +","+employee.getName(), Toast.LENGTH_SHORT).show();
                            ((NavigationHost) mContext).navigateTo(new EmployeeAddFragment(employee.getId()), false);
                        }
                        if(item.getItemId()==R.id.deleteButton) {
                                new AlertDialog.Builder(holder.itemView.getContext(),R.style.AlertDialogCustom)
                                        .setTitle("Delete Employee")
                                        .setMessage("Are you sure to delete employee?")
                                        .setPositiveButton("Yes", new DialogInterface.OnClickListener() {
                                            public void onClick(DialogInterface dialog, int which) {
                                                employeeViewModel.deleteEmployee(employee.getId()).observe(lifecycleOwner,employee1 -> {
                                                    ProductManagementApplication.showMessage("Employee was deleted successfully");
                                                    ((NavigationHost) mContext).navigateTo(new EmployeeListFragment(), false);
                                                });
                                            }
                                        }).setNegativeButton("No", new DialogInterface.OnClickListener() {
                                    public void onClick(DialogInterface dialog, int which) {
                                        // do nothing
                                    }
                                }).setIcon(android.R.drawable.ic_dialog_alert)
                                        .show();
                        }
                        return true;
                    }
                });
                popup.show();
            }
        });
    }

    @Override
    public int getItemCount() {
        return employeeList.size();
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        TextView employeeNameView;
        TextView employeeAddressView;
        ImageButton editDeleteButton;
        public ViewHolder(@NonNull final View itemView) {
            super(itemView);

            employeeNameView = itemView.findViewById(R.id.employee_primary_text);
            employeeAddressView = itemView.findViewById(R.id.employee_secondary_text);
            editDeleteButton = itemView.findViewById(R.id.editDeleteButton);

        }
    }

    public void updateAdapter(List<Employee> mDataList) {
        this.employeeList = mDataList;
        notifyDataSetChanged();
    }
}

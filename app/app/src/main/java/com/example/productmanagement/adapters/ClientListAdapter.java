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

import com.example.productmanagement.ClientAddFragment;
import com.example.productmanagement.ClientListFragment;
import com.example.productmanagement.EmployeeListFragment;
import com.example.productmanagement.NavigationHost;
import com.example.productmanagement.R;
import com.example.productmanagement.application.ProductManagementApplication;
import com.example.productmanagement.datamodel.Client;
import com.example.productmanagement.viewmodel.ClientViewModel;
import com.example.productmanagement.viewmodel.EmployeeViewModel;

import java.util.ArrayList;
import java.util.List;

public class ClientListAdapter extends RecyclerView.Adapter<ClientListAdapter.ViewHolder> {

    private List<Client> clientList=new ArrayList<>();
    Context mContext;
    ClientViewModel clientViewModel;
    LifecycleOwner lifecycleOwner;
    public ClientListAdapter(Activity context, List<Client> _clientList, LifecycleOwner lifecycleOwner) {
        this.mContext = context;
        this.clientList = _clientList;
        this.lifecycleOwner=lifecycleOwner;

        clientViewModel = ViewModelProviders.of((FragmentActivity) context).get(ClientViewModel.class);
        clientViewModel.init();
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.prodmgmt_client_rowitem, parent, false);
        return new ClientListAdapter.ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull final ViewHolder holder, int position) {
        final Client client = clientList.get(position);
        holder.clientNameView.setText(client.getName());
        holder.clientAddressView.setText(client.getAddress());
        final ImageButton editDeleteButton=holder.editDeleteButton;
        holder.editDeleteButton.setOnClickListener(new View.OnClickListener() {

            @Override
            public void onClick(View v) {
                PopupMenu popup = new PopupMenu(v.getContext(), editDeleteButton);
                popup.getMenuInflater().inflate(R.menu.prodmgmt_popup_menu_crud, popup.getMenu());
                popup.setOnMenuItemClickListener(new PopupMenu.OnMenuItemClickListener() {
                    public boolean onMenuItemClick(MenuItem item) {
                        if(item.getItemId()==R.id.editButton) {
                            //Toast.makeText(holder.itemView.getContext(),"You Clicked Client : " + client.getId() +","+client.getName(), Toast.LENGTH_SHORT).show();
                            ((NavigationHost) mContext).navigateTo(new ClientAddFragment(client.getId()), false);
                        }
                        if(item.getItemId()==R.id.deleteButton) {
                                new AlertDialog.Builder(holder.itemView.getContext(),R.style.AlertDialogCustom)
                                        .setTitle("Delete Client")
                                        .setMessage("Are you sure to delete client?")
                                        .setPositiveButton("Yes", new DialogInterface.OnClickListener() {
                                            public void onClick(DialogInterface dialog, int which) {
                                                clientViewModel.deleteClient(client.getId()).observe(lifecycleOwner,client1 -> {
                                                    ProductManagementApplication.showMessage("Client was deleted successfully");
                                                    ((NavigationHost) mContext).navigateTo(new ClientListFragment(), false);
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
        return clientList.size();
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        TextView clientNameView;
        TextView clientAddressView;
        ImageButton editDeleteButton;
        public ViewHolder(@NonNull final View itemView) {
            super(itemView);

            clientNameView = itemView.findViewById(R.id.client_primary_text);
            clientAddressView = itemView.findViewById(R.id.client_secondary_text);
            editDeleteButton = itemView.findViewById(R.id.editDeleteButtonClient);

        }
    }
}

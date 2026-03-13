package com.example.productmanagement.adapters;

import android.app.Activity;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.productmanagement.R;
import com.example.productmanagement.datamodel.Client;

import java.util.List;

public class PaymentHistoryListAdapter extends RecyclerView.Adapter<PaymentHistoryListAdapter.ViewHolder> {

    private List<Client> clientList;
    Context mContext;

    public PaymentHistoryListAdapter(Activity context, List<Client> _clientList) {
        this.mContext = context;
        this.clientList = _clientList;

        //notifyDataSetChanged();
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.prodmgmt_outstanding_payment_rowitem, parent, false);
        return new PaymentHistoryListAdapter.ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull final ViewHolder holder, int position) {
        final Client client=clientList.get(position);
        holder.clientNameView.setText(client.getName());
        holder.balanceAmountView.setText(String.valueOf(client.getPaymentBalance()));
        //holder.warehouseNameView.setText(employee.getAddress());
    }

    @Override
    public int getItemCount() {
        return clientList.size();
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        TextView clientNameView;
        TextView warehouseNameView;
        TextView balanceAmountView;
        public ViewHolder(@NonNull final View itemView) {
            super(itemView);

            clientNameView = itemView.findViewById(R.id.outstandingBalance_primary_text);
            warehouseNameView = itemView.findViewById(R.id.outstandingBalance_warehouse_text);
            balanceAmountView = itemView.findViewById(R.id.outstandingBalance_Amount_text);

        }
    }
}

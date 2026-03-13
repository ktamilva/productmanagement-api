package com.example.productmanagement;

import android.app.Activity;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;

import androidx.activity.OnBackPressedCallback;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.productmanagement.adapters.AutoCompleteCustomArrayAdapter;
import com.example.productmanagement.adapters.PaymentHistoryListAdapter;
import com.example.productmanagement.datamodel.Client;
import com.example.productmanagement.viewmodel.ClientViewModel;
import com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton;

import java.util.ArrayList;
import java.util.List;


public class OutstandingPaymentListFragment extends Fragment {
    ImageButton backArrow;
    ExtendedFloatingActionButton outstandingTotalButton;
    ClientViewModel clientViewModel;
    List<Client> clientList= new ArrayList<Client>();
    PaymentHistoryListAdapter adapter;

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
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        clientViewModel = ViewModelProviders.of(getActivity()).get(ClientViewModel.class);
        clientViewModel.init();

        clientViewModel.getClientList().observe(getViewLifecycleOwner(),clients -> {
            if(clients!=null){
                clientList.addAll(clients);
                adapter.notifyDataSetChanged();

                double totalBalance=0.0;
                for(Client client:clients){
                    totalBalance+=client.getPaymentBalance();
                }
                outstandingTotalButton.setText("Total Outstanding Payment: "+String.valueOf(totalBalance));
            }
        });

    }

    @Override
    public View onCreateView(
            @NonNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        // Inflate the layout for this fragment with the ProductGrid theme
        View view = inflater.inflate(R.layout.prodmgmt_outstanding_payment_listview, container, false);
        outstandingTotalButton=view.findViewById(R.id.outstandingTotalButton);

        backArrow= view.findViewById(R.id.back_arrow);
        backArrow.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    ((NavigationHost) getActivity()).navigateTo(new DashboardFragment(), false);
                }
        });

        // Set up the RecyclerView
        RecyclerView recyclerView = view.findViewById(R.id.recycler_view);
        recyclerView.setHasFixedSize(true);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));

        adapter = new PaymentHistoryListAdapter((Activity) getContext(),clientList);
        recyclerView.setAdapter(adapter);

        return view;
    }

    @Override
    public void onCreateOptionsMenu(Menu menu, MenuInflater menuInflater) {
        menuInflater.inflate(R.menu.prodmgmt_toolbar_menu, menu);
        super.onCreateOptionsMenu(menu, menuInflater);
    }
}

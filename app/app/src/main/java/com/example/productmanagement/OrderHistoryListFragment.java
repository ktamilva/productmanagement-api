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

import com.example.productmanagement.adapters.OrderHistoryListAdapter;
import com.example.productmanagement.datamodel.CustomOrderHistory;
import com.example.productmanagement.datamodel.OrderHistory;
import com.example.productmanagement.viewmodel.OrderHistoryViewModel;
import com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton;

import java.util.ArrayList;
import java.util.List;


public class OrderHistoryListFragment extends Fragment {
    ImageButton backArrow;

    OrderHistoryViewModel orderHistoryViewModel;
    OrderHistoryListAdapter adapter;
    List<CustomOrderHistory> orderHistoryList=new ArrayList<>();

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

        orderHistoryViewModel = ViewModelProviders.of(this).get(OrderHistoryViewModel.class);
        orderHistoryViewModel.init();

        orderHistoryViewModel.getOrderHistoryList().observe(getViewLifecycleOwner(), orderHistorys -> {
            if(orderHistorys!=null){
                orderHistoryList.addAll(orderHistorys);
            }
            adapter.notifyDataSetChanged();
        });
    }

    @Override
    public View onCreateView(
            @NonNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        // Inflate the layout for this fragment with the ProductGrid theme
        View view = inflater.inflate(R.layout.prodmgmt_orderhistorylistview, container, false);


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

        adapter = new OrderHistoryListAdapter((Activity) getContext(),orderHistoryList);
        recyclerView.setAdapter(adapter);

        return view;
    }

    @Override
    public void onCreateOptionsMenu(Menu menu, MenuInflater menuInflater) {
        menuInflater.inflate(R.menu.prodmgmt_toolbar_menu, menu);
        super.onCreateOptionsMenu(menu, menuInflater);
    }
}

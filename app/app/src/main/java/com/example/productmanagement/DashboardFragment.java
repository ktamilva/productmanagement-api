package com.example.productmanagement;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;

import androidx.activity.OnBackPressedCallback;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.productmanagement.application.ProductManagementApplication;
import com.example.productmanagement.application.ProductManagementConstants;
import com.example.productmanagement.network.DashboardActionEntry;
import com.example.productmanagement.viewmodel.StockViewModel;
import com.google.android.material.badge.BadgeDrawable;
import com.google.android.material.badge.BadgeUtils;

import java.util.List;


public class DashboardFragment extends Fragment {
    StockViewModel stockViewModel;
    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setHasOptionsMenu(true);
        // This callback will only be called when MyFragment is at least Started.
        OnBackPressedCallback callback = new OnBackPressedCallback(true /* enabled by default */) {
            @Override
            public void handleOnBackPressed() {
                ((NavigationHost) getActivity()).navigateTo(new LoginFragment(), false);
            }
        };
        requireActivity().getOnBackPressedDispatcher().addCallback(this, callback);

    }

    @Override
    public View onCreateView(
            @NonNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        // Inflate the layout for this fragment with the ProductGrid theme
        View view = inflater.inflate(R.layout.prodmgmt_dashboard, container, false);

        stockViewModel = ViewModelProviders.of(this).get(StockViewModel.class);
        stockViewModel.init();

        // Set up the toolbar
        setUpToolbar(view);

        String userRole=ProductManagementApplication.getInstance().getuserRole();

        // Set up the RecyclerView
        RecyclerView recyclerView = view.findViewById(R.id.recycler_view);
        recyclerView.setHasFixedSize(true);
        recyclerView.setLayoutManager(new GridLayoutManager(getContext(), 1, GridLayoutManager.VERTICAL, false));
        List<DashboardActionEntry> dashboardActionEntries= DashboardActionEntry.initDashboardActionEntryList(getResources());

        DashboardActionRecyclerViewAdapter adapter = new DashboardActionRecyclerViewAdapter(dashboardActionEntries,userRole);
        recyclerView.setAdapter(adapter);
        int largePadding = getResources().getDimensionPixelSize(R.dimen.prodmgmt_product_grid_spacing);
        int smallPadding = getResources().getDimensionPixelSize(R.dimen.prodmgmt_product_grid_spacing_small);
        recyclerView.addItemDecoration(new DashboardActionGridItemDecoration(largePadding, smallPadding));

        return view;
    }

    @SuppressLint("UnsafeExperimentalUsageError")
    private void setUpToolbar(View view) {
        Toolbar toolbar = view.findViewById(R.id.app_bar);
        stockViewModel.getNotificationList().observe(getViewLifecycleOwner(),stockNotifications -> {
            BadgeDrawable badgeDrawable= BadgeDrawable.create(getContext());
            badgeDrawable.setNumber(stockNotifications.size());
            BadgeUtils.attachBadgeDrawable(badgeDrawable,toolbar,R.id.notification);
        });

        AppCompatActivity activity = (AppCompatActivity) getActivity();
        if (activity != null) {
            activity.setSupportActionBar(toolbar);
        }
        //toolbar.setNavigationOnClickListener(new NavigationIconClickListener(getContext(), view.findViewById(R.id.dashboard_action_grid)));
    }

    @Override
    public void onCreateOptionsMenu(Menu menu, MenuInflater menuInflater) {
        menuInflater.inflate(R.menu.prodmgmt_toolbar_menu, menu);

        super.onCreateOptionsMenu(menu, menuInflater);
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        // Handle item selection
        switch (item.getItemId()) {
            case R.id.notification:
                ((NavigationHost) getActivity()).navigateTo(new StockNotificationListFragment(), false);
                return true;
            case R.id.logOut:
                ((NavigationHost) getActivity()).navigateTo(new LoginFragment(), false);
                return true;
            default:
                return super.onOptionsItemSelected(item);
        }
    }
}

package com.example.productmanagement.adapters;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Build;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.PopupMenu;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.RecyclerView;

import com.example.productmanagement.CreateOrderByAdminFragment;
import com.example.productmanagement.CreateOrderBySalesPersonFragment;
import com.example.productmanagement.EmployeeListFragment;
import com.example.productmanagement.NavigationHost;
import com.example.productmanagement.ProductAddFragment;
import com.example.productmanagement.ProductListFragment;
import com.example.productmanagement.R;
import com.example.productmanagement.UpdateInventoryByAdminFragment;
import com.example.productmanagement.UpdateProductPriceFragment;
import com.example.productmanagement.application.ProductManagementApplication;
import com.example.productmanagement.application.ProductManagementConstants;
import com.example.productmanagement.datamodel.Brand;
import com.example.productmanagement.datamodel.Color;
import com.example.productmanagement.datamodel.Product;
import com.example.productmanagement.viewmodel.EmployeeViewModel;
import com.example.productmanagement.viewmodel.ProductViewModel;

import java.util.ArrayList;
import java.util.List;

public class ProductListAdapter extends RecyclerView.Adapter<ProductListAdapter.ViewHolder> {

    private List<Product> productList =new ArrayList<>();
    private List<Brand> brandList=new ArrayList<>();
    private List<Color> colorList=new ArrayList<>();
    Context mContext;
    String defaultFragmentKey="";

    ProductViewModel productViewModel;
    LifecycleOwner lifecycleOwner;

    public ProductListAdapter(Activity context, List<Product> _productList, List<Brand> _brandList, List<Color> _colorList, LifecycleOwner lifecycleOwner) {
        this.mContext = context;
        this.productList = _productList;
        this.brandList=_brandList;
        this.colorList=_colorList;
        this.lifecycleOwner=lifecycleOwner;

        productViewModel = ViewModelProviders.of((FragmentActivity) context).get(ProductViewModel.class);
        productViewModel.init();

        //notifyDataSetChanged();
    }
    public ProductListAdapter(Activity context, List<Product> _productList,List<Brand> _brandList,List<Color> _colorList, LifecycleOwner lifecycleOwner,String _defaultFragmentKey) {
        this(context,_productList,_brandList,_colorList,lifecycleOwner);
        this.defaultFragmentKey=_defaultFragmentKey;
    }
    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.prodmgmt_product_rowitem, parent, false);
        return new ProductListAdapter.ViewHolder(view);
    }

    private Brand findBrandById(int BrandID){
        for (Brand brand:this.brandList) {
            if(brand.getId()==BrandID){
                return brand;
            }
        }
        return null;
    }

    private Color findColorById(int ColorID){
        for (Color color:this.colorList) {
            if(color.getId()==ColorID){
                return color;
            }
        }
        return null;
    }

    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    @Override
    public void onBindViewHolder(@NonNull final ViewHolder holder, int position) {
        final Product product = productList.get(position);

        holder.productNameView.setText(product.getProductId() +"-"+ product.getName());
        holder.productDetailsView.setText(product.getDetails());
        Brand brand= findBrandById(product.getBrandId());
        Color color= findColorById(product.getColorId());
        holder.productBrandView.setText(brand.getName());
        holder.productColorView.setText(color.getName());
        final ImageButton editDeleteButtonProduct=holder.editDeleteButtonProduct;
        final String _defaultFragmentKey=this.defaultFragmentKey;
        if(!_defaultFragmentKey.equalsIgnoreCase("")){
            editDeleteButtonProduct.setImageResource(R.drawable.common_icon_move_next);
            holder.editDeleteButtonProduct.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    defaultFragmentAction(product,_defaultFragmentKey);
                }
            });

            holder.productNameView.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    defaultFragmentAction(product,_defaultFragmentKey);
                }
            });

            holder.productDetailsView.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    defaultFragmentAction(product,_defaultFragmentKey);
                }
            });
        }
        else{
            holder.editDeleteButtonProduct.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    PopupMenu popup = new PopupMenu(v.getContext(), editDeleteButtonProduct);
                    popup.getMenuInflater().inflate(R.menu.prodmgmt_popup_menu_product, popup.getMenu());
                    popup.setOnMenuItemClickListener(new PopupMenu.OnMenuItemClickListener() {
                        public boolean onMenuItemClick(MenuItem item) {
                            if(item.getItemId()==R.id.editButton) {
                                ((NavigationHost) mContext).navigateTo(new ProductAddFragment(product.getId()), false);
                            }
                            if(item.getItemId()==R.id.deleteButton) {
                                new AlertDialog.Builder(holder.itemView.getContext(),R.style.AlertDialogCustom)
                                        .setTitle("Delete Product")
                                        .setMessage("Are you sure to delete product?")
                                        .setPositiveButton("Yes", new DialogInterface.OnClickListener() {
                                            public void onClick(DialogInterface dialog, int which) {
                                                productViewModel.deleteProduct(product.getId()).observe(lifecycleOwner,product1 -> {
                                                    ProductManagementApplication.showMessage("Product was deleted successfully");
                                                    ((NavigationHost) mContext).navigateTo(new ProductListFragment(), false);
                                                });
                                            }
                                        }).setNegativeButton("No", new DialogInterface.OnClickListener() {
                                    public void onClick(DialogInterface dialog, int which) {
                                        // do nothing
                                    }
                                }).setIcon(android.R.drawable.ic_dialog_alert)
                                        .show();
                            }
                            if(item.getItemId()==R.id.updatePrice) {
                                ((NavigationHost) mContext).navigateTo(new UpdateProductPriceFragment(product.getId(),""), false);
                            }
                            if(item.getItemId()==R.id.updateInventory) {
                                ((NavigationHost) mContext).navigateTo(new UpdateInventoryByAdminFragment(product.getId(),""), false);
                            }
                            if(item.getItemId()==R.id.submitOrder) {
                                ((NavigationHost) mContext).navigateTo(new CreateOrderByAdminFragment(product.getId()), false);
                            }
                            return true;
                        }
                    });
                    popup.show();
                }
            });
        }

    }

    @Override
    public int getItemCount() {
        return productList==null?0: productList.size();
    }

    private void defaultFragmentAction(Product product,String _defaultFragmentKey){
        switch (_defaultFragmentKey){
            case ProductManagementConstants.DashboardActions.CREATE_INVENTORY_SALESPERSON:
            case ProductManagementConstants.DashboardActions.INVENTORY_MANAGEMENT_ADMIN:
                ((NavigationHost) mContext).navigateTo(new UpdateInventoryByAdminFragment(product.getId(),""), false);
                break;
            case ProductManagementConstants.DashboardActions.CREATE_PRODUCT:
                ((NavigationHost) mContext).navigateTo(new ProductAddFragment(product.getId()), false);
                break;
            case ProductManagementConstants.DashboardActions.PRICE_LIST_UPDATE:
                ((NavigationHost) mContext).navigateTo(new UpdateProductPriceFragment(product.getId(),""), false);
                break;
            case ProductManagementConstants.DashboardActions.CREATE_ORDER_ADMIN:
                ((NavigationHost) mContext).navigateTo(new CreateOrderByAdminFragment(product.getId()), false);
                break;
            case ProductManagementConstants.DashboardActions.ADD_ORDER_BY_SALES_PERSON:
                ((NavigationHost) mContext).navigateTo(new CreateOrderBySalesPersonFragment(product.getId()), false);
                break;
            default:
                ((NavigationHost) mContext).navigateTo(new ProductAddFragment(product.getId()), false);
                break;
        }
    }
    public class ViewHolder extends RecyclerView.ViewHolder {
        TextView productNameView;
        TextView productDetailsView;
        TextView productBrandView;
        TextView productColorView;
        ImageButton editDeleteButtonProduct;
        public ViewHolder(@NonNull final View itemView) {
            super(itemView);

            productNameView = itemView.findViewById(R.id.product_primary_text);
            productDetailsView = itemView.findViewById(R.id.product_secondary_text);
            productBrandView = itemView.findViewById(R.id.product_brand_text);
            productColorView = itemView.findViewById(R.id.product_color_text);
            editDeleteButtonProduct = itemView.findViewById(R.id.editDeleteButtonProduct);

        }
    }
}

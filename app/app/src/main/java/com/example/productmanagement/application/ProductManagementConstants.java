package com.example.productmanagement.application;

public class ProductManagementConstants {
    public static final String ADMIN="admin";
    public static final String SALESPERSON="sales";

    public static class DashboardActions{
        public static final String EMPLOYEE_DETAILS="employeeDetails";
        public static final String INVENTORY_MANAGEMENT_ADMIN="inventoryManagement";
        public static final String PRICE_LIST_UPDATE="priceListUpdate";
        public static final String CREATE_PRODUCT="createProduct";
        public static final String CREATE_ORDER_ADMIN="createOrderAdmin";
        public static final String VIEW_OUTSTANDING_PAYMENT="viewOutstandingPayment";
        public static final String VIEW_STANDARD_PRICE_LIST="viewStandardPriceList";
        public static final String CREATE_CLIENT="createClient";
        public static final String CREATE_INVENTORY_SALESPERSON="createInventory";
        public static final String ADD_BALANCE_PAYMENT="addBalancePayment";
        public static final String ADD_ORDER_BY_SALES_PERSON="addOrderBysales";
        public static final String VIEW_ORDER_HISTORY="viewOrderHistory";
    }

    public static class PaymentModes{
        public static final String PAYMENT_MODE_CASH="Cash";
        public static final String PAYMENT_MODE_CHEQUE="Cheque";
        public static final String PAYMENT_MODE_NETBANKING="NetBanking";
    }
}

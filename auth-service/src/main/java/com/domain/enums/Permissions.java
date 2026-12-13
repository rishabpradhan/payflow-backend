package com.domain.enums;

import lombok.Getter;

@Getter
public enum Permissions {

    // User Management
    USER_READ("USER_READ", "View user information"),
    USER_UPDATE("USER_UPDATE", "Update user information"),
    USER_CREATE("USER_CREATE", "Create users"),
    USER_DELETE("USER_DELETE", "Delete users"),
    USER_LOCK("USER_LOCK", "Lock or unlock user accounts"),
    USER_ROLE_ASSIGN("USER_ROLE_ASSIGN", "Assign roles to users"),

    // Wallet Management
    WALLET_CREATE("WALLET_CREATE", "Create wallet"),
    WALLET_READ("WALLET_READ", "View wallet details"),
    WALLET_UPDATE("WALLET_UPDATE", "Update wallet information"),
    WALLET_FREEZE("WALLET_FREEZE", "Freeze wallet"),
    WALLET_UNFREEZE("WALLET_UNFREEZE", "Unfreeze wallet"),
    WALLET_BALANCE_READ("WALLET_BALANCE_READ", "View wallet balance"),

    // Transfer Management
    TRANSFER_CREATE("TRANSFER_CREATE", "Initiate transfer"),
    TRANSFER_READ("TRANSFER_READ", "View transfer details"),
    TRANSFER_CANCEL("TRANSFER_CANCEL", "Cancel eligible transfers"),
    TRANSFER_APPROVE("TRANSFER_APPROVE", "Approve transfers"),
    TRANSFER_REJECT("TRANSFER_REJECT", "Reject transfers"),
    TRANSFER_HISTORY_READ("TRANSFER_HISTORY_READ", "View transfer history"),

    // Payment Management
    PAYMENT_CREATE("PAYMENT_CREATE", "Initiate payment"),
    PAYMENT_READ("PAYMENT_READ", "View payment details"),
    PAYMENT_CANCEL("PAYMENT_CANCEL", "Cancel eligible payments"),
    PAYMENT_REFUND("PAYMENT_REFUND", "Initiate payment refund"),
    PAYMENT_REFUND_APPROVE("PAYMENT_REFUND_APPROVE", "Approve payment refunds"),

    // Transaction Management
    TRANSACTION_READ("TRANSACTION_READ", "View transactions"),
    TRANSACTION_EXPORT("TRANSACTION_EXPORT", "Export transactions"),
    TRANSACTION_REVERSE("TRANSACTION_REVERSE", "Reverse eligible transactions"),
    TRANSACTION_DISPUTE("TRANSACTION_DISPUTE", "Manage transaction disputes"),

    // Approval Management
    APPROVAL_PENDING_READ("APPROVAL_PENDING_READ", "View pending approvals"),
    APPROVAL_APPROVE("APPROVAL_APPROVE", "Approve requests"),
    APPROVAL_REJECT("APPROVAL_REJECT", "Reject requests"),
    APPROVAL_HISTORY_READ("APPROVAL_HISTORY_READ", "View approval history"),

    // KYC Management
    KYC_READ("KYC_READ", "View KYC information"),
    KYC_VERIFY("KYC_VERIFY", "Verify KYC"),
    KYC_REJECT("KYC_REJECT", "Reject KYC"),

    // Role Management
    ROLE_READ("ROLE_READ", "View roles"),
    ROLE_CREATE("ROLE_CREATE", "Create roles"),
    ROLE_UPDATE("ROLE_UPDATE", "Update roles"),
    ROLE_DELETE("ROLE_DELETE", "Delete roles"),

    // Permission Management
    PERMISSION_READ("PERMISSION_READ", "View permissions"),
    PERMISSION_ASSIGN("PERMISSION_ASSIGN", "Assign permissions to roles"),

    // Audit Management
    AUDIT_READ("AUDIT_READ", "View audit logs"),

    // System Configuration
    SYSTEM_CONFIG_READ("SYSTEM_CONFIG_READ", "View system configuration"),
    SYSTEM_CONFIG_UPDATE("SYSTEM_CONFIG_UPDATE", "Update system configuration");

    private final String code;
    private final String name;

    Permissions(String code, String name) {
        this.code = code;
        this.name = name;
    }
}

package com.aryavart.dairy.dto;

/** Staff login create/edit by a full-access admin. role: ADMIN (full), VIEWER (view only) or STAFF (customers + daily entry). */
public record StaffRequest(String name, String loginId, String password, String role, Boolean active) {
}

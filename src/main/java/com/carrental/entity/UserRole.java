package com.carrental.entity;

/**
 * User role values.
 * Kept as a top-level type so SpringDoc / Jackson never needs to
 * introspect the full User entity when resolving this type in DTOs.
 */
public enum UserRole {
    CUSTOMER,
    ADMIN
}

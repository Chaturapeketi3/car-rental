package com.carrental.entity;

/**
 * Booking status values.
 * Kept as a top-level type so SpringDoc / Jackson never needs to
 * introspect the full Booking entity when resolving this type.
 */
public enum BookingStatus {
    PENDING,
    CONFIRMED,
    CANCELLED
}

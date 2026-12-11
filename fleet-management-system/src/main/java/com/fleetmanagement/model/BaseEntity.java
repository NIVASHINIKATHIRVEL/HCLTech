package com.fleetmanagement.model;

import java.util.UUID;

import com.fleetmanagement.exception.ValidationException;

public abstract class BaseEntity {
    private final UUID id;

    protected BaseEntity() {
        this(UUID.randomUUID());
    }

    protected BaseEntity(UUID id) {
        if (id == null) {
            throw new ValidationException("Entity ID cannot be null.");
        }
        this.id = id;
    }

    public final UUID getId() {
        return id;
    }

    @Override
    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || getClass() != other.getClass()) {
            return false;
        }
        BaseEntity that = (BaseEntity) other;
        return id.equals(that.id);
    }

    @Override
    public final int hashCode() {
        return id.hashCode();
    }
}

package com.shopsphere.common.entity;
import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

@Embeddable
public record Money(
    @Column(name = "amount_paise", nullable = false) long paise
) {

    public static final Money ZERO = new Money(0);

    public Money {
        if (paise < 0) {
            throw new IllegalArgumentException("Money cannot be negative: " + paise);
        }
    }

    public static Money ofPaise(long paise) {
        return new Money(paise);
    }

    public static Money ofRupees(long rupees) {
        return new Money(Math.multiplyExact(rupees, 100));
    }

    public Money add(Money other) {
        return new Money(Math.addExact(paise, other.paise));
    }

    public Money subtract(Money other) {
        return new Money(Math.subtractExact(paise, other.paise));
    }

    public Money multiply(int quantity) {
        return new Money(Math.multiplyExact(paise, quantity));
    }
}

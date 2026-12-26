package com.example.billing;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.time.Clock;
import java.time.Instant;
import java.time.ZoneOffset;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class InvoiceCalculatorTest {

    @Mock
    private DiscountPolicy discountPolicy;

    @InjectMocks
    private InvoiceCalculator calculator;

    private final Clock fixedClock = Clock.fixed(
            Instant.parse("2026-12-17T10:00:00Z"),
            ZoneOffset.UTC
    );

    @Test
    void shouldApplyDiscountWhenSubtotalIsEligible() {
        // Arrange
        BigDecimal subtotal = new BigDecimal("200.00");
        when(discountPolicy.discountFor(subtotal, fixedClock.instant()))
                .thenReturn(new BigDecimal("20.00"));

        // Act
        BigDecimal total = calculator.calculateTotal(subtotal, fixedClock);

        // Assert
        assertThat(total).isEqualByComparingTo("180.00");
        verify(discountPolicy).discountFor(subtotal, fixedClock.instant());
    }

    @Test
    void shouldThrowIllegalArgumentExceptionWhenSubtotalIsNegative() {
        // Arrange
        BigDecimal negativeSubtotal = new BigDecimal("-10.00");

        // Act & Assert
        assertThatThrownBy(() -> calculator.calculateTotal(negativeSubtotal, fixedClock))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("subtotal");

        verifyNoInteractions(discountPolicy);
    }
}

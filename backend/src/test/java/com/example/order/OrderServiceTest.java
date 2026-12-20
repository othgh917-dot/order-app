package com.example.order;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class OrderServiceTest {

    @Mock
    private PaymentGateway gateway;

    private OrderService service;

    @BeforeEach
    void setUp() {
        service = new OrderService(gateway);
    }

    @Test
    void successfulCheckoutReturnsPaidAndCorrectTotal() {
        when(gateway.charge("C-101", 108.0)).thenReturn(true);

        Order order = service.checkout("C-101", 4, 30.0);

        assertEquals("PAID", order.getStatus());
        assertEquals(108.0, order.getTotal(), 0.0001);
        verify(gateway).charge("C-101", 108.0);
    }

    @Test
    void declinedPaymentReturnsFailed() {
        when(gateway.charge("C-102", 80.0)).thenReturn(false);

        Order order = service.checkout("C-102", 2, 40.0);

        assertEquals("FAILED", order.getStatus());
        assertEquals(80.0, order.getTotal(), 0.0001);
        verify(gateway).charge("C-102", 80.0);
    }

    @Test
    void missingCustomerIdIsRejectedWithoutCallingGateway() {
        assertThrows(IllegalArgumentException.class,
                () -> service.checkout(" ", 1, 10.0));
        verifyNoInteractions(gateway);
    }

    @Test
    void nullCustomerIdIsRejectedWithoutCallingGateway() {
        assertThrows(IllegalArgumentException.class,
                () -> service.checkout(null, 1, 10.0));
        verifyNoInteractions(gateway);
    }

    @Test
    void zeroQuantityIsRejectedWithoutCallingGateway() {
        assertThrows(IllegalArgumentException.class,
                () -> service.checkout("C-103", 0, 10.0));
        verifyNoInteractions(gateway);
    }

    @Test
    void negativeQuantityIsRejectedWithoutCallingGateway() {
        assertThrows(IllegalArgumentException.class,
                () -> service.checkout("C-103", -1, 10.0));
        verifyNoInteractions(gateway);
    }

    @Test
    void zeroUnitPriceIsRejectedWithoutCallingGateway() {
        assertThrows(IllegalArgumentException.class,
                () -> service.checkout("C-104", 1, 0.0));
        verifyNoInteractions(gateway);
    }

    @Test
    void negativeUnitPriceIsRejectedWithoutCallingGateway() {
        assertThrows(IllegalArgumentException.class,
                () -> service.checkout("C-104", 1, -5.0));
        verifyNoInteractions(gateway);
    }

    @Test
    void subtotalExactly100DoesNotReceiveDiscount() {
        when(gateway.charge("C-105", 100.0)).thenReturn(true);

        Order order = service.checkout("C-105", 2, 50.0);

        assertEquals(100.0, order.getTotal(), 0.0001);
        verify(gateway).charge("C-105", 100.0);
    }

    @Test
    void subtotalAbove100ReceivesTenPercentDiscount() {
        when(gateway.charge("C-106", 90.009)).thenReturn(true);

        Order order = service.checkout("C-106", 1, 100.01);

        assertEquals(90.009, order.getTotal(), 0.0001);
        verify(gateway).charge("C-106", 90.009);
    }
}

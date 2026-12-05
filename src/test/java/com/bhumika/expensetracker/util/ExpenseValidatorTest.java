package com.bhumika.expensetracker.util;

import com.bhumika.expensetracker.model.Expense;
import com.bhumika.expensetracker.service.ExpenseService;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class ExpenseValidatorTest {

    @Test
    void validAmountIsAccepted() {
        assertEquals(new BigDecimal("250.50"), ExpenseValidator.parseAmount("250.50"));
    }

    @Test
    void zeroOrNegativeAmountIsRejected() {
        assertThrows(IllegalArgumentException.class, () -> ExpenseValidator.parseAmount("0"));
        assertThrows(IllegalArgumentException.class, () -> ExpenseValidator.parseAmount("-100"));
    }

    @Test
    void textAmountIsRejected() {
        assertThrows(IllegalArgumentException.class, () -> ExpenseValidator.parseAmount("abc"));
    }

    @Test
    void amountWithMoreThanTwoDecimalsIsRejected() {
        assertThrows(IllegalArgumentException.class, () -> ExpenseValidator.parseAmount("10.555"));
    }

    @Test
    void emptyDateMeansToday() {
        assertEquals(LocalDate.now(), ExpenseValidator.parseDate(""));
    }

    @Test
    void wrongDateFormatIsRejected() {
        assertThrows(IllegalArgumentException.class, () -> ExpenseValidator.parseDate("05-12-2026"));
    }

    @Test
    void futureDateIsRejected() {
        String tomorrow = LocalDate.now().plusDays(1).toString();
        assertThrows(IllegalArgumentException.class, () -> ExpenseValidator.parseDate(tomorrow));
    }

    @Test
    void categoryIsCaseInsensitive() {
        assertEquals("FOOD", ExpenseValidator.validateCategory(" food "));
    }

    @Test
    void unknownCategoryIsRejected() {
        assertThrows(IllegalArgumentException.class, () -> ExpenseValidator.validateCategory("PETS"));
    }

    @Test
    void emptyTitleIsRejected() {
        assertThrows(IllegalArgumentException.class, () -> ExpenseValidator.validateTitle("   "));
    }

    @Test
    void totalIsCalculatedCorrectly() {
        List<Expense> list = List.of(
                new Expense("Tea", "FOOD", new BigDecimal("20.10"), LocalDate.now()),
                new Expense("Bus", "TRAVEL", new BigDecimal("30.20"), LocalDate.now()));
        assertEquals(new BigDecimal("50.30"), ExpenseService.calculateTotal(list));
    }

    @Test
    void totalOfEmptyListIsZero() {
        assertEquals(BigDecimal.ZERO, ExpenseService.calculateTotal(List.of()));
    }
}
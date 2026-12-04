package com;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.sql.Connection;
import java.util.List;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

public class ReconciliationTest {

    private Connection badData;

    @BeforeEach
    void setUp() throws Exception {
        badData = TestDatabase.create(false);
    }

    @AfterEach
    void tearDown() throws Exception {
        badData.close();
    }

    @Test
    void findsOrphanCustomer() throws Exception {
        List<String> result = ReconciliationChecks.run(badData, ReconciliationChecks.ORPHAN_CUSTOMER);
        assertEquals(List.of("102"), result);
    }

    @Test
    void findsDuplicatePayment() throws Exception {
        List<String> result = ReconciliationChecks.run(badData, ReconciliationChecks.DUPLICATE_PAYMENT);
        assertEquals(List.of("pay-dup"), result);
    }

    @Test
    void findsIncorrectTotal() throws Exception {
        List<String> result = ReconciliationChecks.run(badData, ReconciliationChecks.INCORRECT_TOTAL);
        assertEquals(List.of("105"), result);
    }

    @Test
    void findsInvalidStatus() throws Exception {
        List<String> result = ReconciliationChecks.run(badData, ReconciliationChecks.INVALID_STATUS);
        assertEquals(List.of("106"), result);
    }

    @Test
    void knownGoodOrderIsNotFlagged() throws Exception {
        assertFalse(ReconciliationChecks.run(badData, ReconciliationChecks.ORPHAN_CUSTOMER).contains("101"));
        assertFalse(ReconciliationChecks.run(badData, ReconciliationChecks.DUPLICATE_PAYMENT).contains("pay-101"));
        assertFalse(ReconciliationChecks.run(badData, ReconciliationChecks.INCORRECT_TOTAL).contains("101"));
        assertFalse(ReconciliationChecks.run(badData, ReconciliationChecks.INVALID_STATUS).contains("101"));
    }

    @Test
    void cleanDataHasNoProblems() throws Exception {
        Connection cleanData = TestDatabase.create(true);

        assertEquals(List.of(), ReconciliationChecks.run(cleanData, ReconciliationChecks.ORPHAN_CUSTOMER));
        assertEquals(List.of(), ReconciliationChecks.run(cleanData, ReconciliationChecks.DUPLICATE_PAYMENT));
        assertEquals(List.of(), ReconciliationChecks.run(cleanData, ReconciliationChecks.INCORRECT_TOTAL));
        assertEquals(List.of(), ReconciliationChecks.run(cleanData, ReconciliationChecks.INVALID_STATUS));

        cleanData.close();
    }
}
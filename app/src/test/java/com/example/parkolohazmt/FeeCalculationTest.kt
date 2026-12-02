package com.example.parkolohazmt

import org.junit.Assert.assertEquals
import org.junit.Test

class FeeCalculationTest {
    @Test
    fun feeExamplesFromTask() {
        assertEquals(600, calculateFee(0, 600))
        assertEquals(600, calculateFee(15, 600))
        assertEquals(600, calculateFee(60, 600))
        assertEquals(1200, calculateFee(61, 600))
        assertEquals(1800, calculateFee(125, 600))
    }

    @Test
    fun feeUsesGivenHourlyRate() {
        assertEquals(1000, calculateFee(90, 500))
    }
}

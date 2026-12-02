package com.fintracks.app

import com.fintracks.app.ui.parseAmount
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class ParseAmountTest {
    @Test fun asciiDigitsAndGrouping() {
        assertEquals(1250.0, parseAmount("1,250")!!, 0.0001)
        assertEquals(125.5, parseAmount("125.50")!!, 0.0001)
    }

    @Test fun bengaliDigitsAreRead() {
        assertEquals(125.5, parseAmount("১২৫.৫০")!!, 0.0001)
        assertEquals(300.0, parseAmount(" ৩০০ ")!!, 0.0001)
    }

    @Test fun garbageIsNull() {
        assertNull(parseAmount("abc"))
        assertNull(parseAmount(""))
    }
}

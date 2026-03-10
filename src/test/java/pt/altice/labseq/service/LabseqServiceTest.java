package pt.altice.labseq.service;

import io.quarkus.test.junit.QuarkusTest;
import jakarta.inject.Inject;
import org.junit.jupiter.api.Test;

import java.math.BigInteger;

import static org.junit.jupiter.api.Assertions.assertEquals;

@QuarkusTest
public class LabseqServiceTest {

    @Inject
    LabseqService service;

    @Test
    public void testBaseValues() {
        assertEquals(BigInteger.ZERO, service.calculate(0));
        assertEquals(BigInteger.ONE, service.calculate(1));
        assertEquals(BigInteger.ZERO, service.calculate(2));
        assertEquals(BigInteger.ONE, service.calculate(3));
    }

    @Test
    public void testSequenceValues() {
        assertEquals(BigInteger.ONE, service.calculate(4));
        assertEquals(BigInteger.ONE, service.calculate(5));
        assertEquals(BigInteger.ONE, service.calculate(6));
        assertEquals(BigInteger.valueOf(2), service.calculate(7));
    }

    @Test
    public void testLargeValue() {
        service.calculate(1000);
    }
}
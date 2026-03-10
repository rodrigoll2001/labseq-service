package pt.altice.labseq.service;

import jakarta.enterprise.context.ApplicationScoped;

import java.math.BigInteger;
import java.util.concurrent.ConcurrentHashMap;

@ApplicationScoped
public class LabseqService {

    private final ConcurrentHashMap<Integer, BigInteger> cache = new ConcurrentHashMap<>();

    public LabseqService() {

        cache.put(0, BigInteger.ZERO);
        cache.put(1, BigInteger.ONE);
        cache.put(2, BigInteger.ZERO);
        cache.put(3, BigInteger.ONE);
    }

    public BigInteger calculate(int n) {

        if (n < 0) {
            throw new IllegalArgumentException("n must be non-negative");
        }

        long start = System.currentTimeMillis();

        for (int i = 4; i <= n; i++) {
            cache.computeIfAbsent(i, k ->
                    cache.get(k - 4).add(cache.get(k - 3))
            );
        }

        BigInteger result = cache.get(n);

        long end = System.currentTimeMillis();

        System.out.println("Calculated labseq(" + n + ") in " + (end - start) + " ms");

        return result;
    }
}
import java.math.BigInteger;
import java.nio.file.*;
import java.util.*;

public class Main {

    // Static inner class for point
    static class Point {
        BigInteger x;
        BigInteger y;

        Point(BigInteger x, BigInteger y) {
            this.x = x;
            this.y = y;
        }
    }

    // Lagrange Interpolation to compute f(0)
    public static BigInteger lagrangeAtZero(List<Point> points, int k) {

        BigInteger result = BigInteger.ZERO;

        for (int i = 0; i < k; i++) {

            BigInteger xi = points.get(i).x;
            BigInteger yi = points.get(i).y;

            BigInteger numerator = BigInteger.ONE;
            BigInteger denominator = BigInteger.ONE;

            for (int j = 0; j < k; j++) {
                if (i == j) continue;

                BigInteger xj = points.get(j).x;

                numerator = numerator.multiply(xj.negate());   // (0 - xj)
                denominator = denominator.multiply(xi.subtract(xj));
            }

            BigInteger term = yi.multiply(numerator).divide(denominator);
            result = result.add(term);
        }

        return result;
    }

    public static void main(String[] args) throws Exception {

        if (args.length == 0) {
            System.out.println("Usage: java Main <input-file>");
            return;
        }

        String filePath = args[0];

        // Read JSON file
        String content = new String(Files.readAllBytes(Paths.get(filePath)));

        // Remove spaces and newlines for easier parsing
        content = content.replaceAll("\\s+", "");

        // Extract n
        String nStr = content.split("\"n\":")[1].split(",")[0];
        int n = Integer.parseInt(nStr);

        // Extract k
        String kStr = content.split("\"k\":")[1].split("}")[0];
        int k = Integer.parseInt(kStr);

        List<Point> points = new ArrayList<>();

        // Read first k valid points
        for (int i = 1; i <= n; i++) {

            if (!content.contains("\"" + i + "\":"))
                continue;

            String section = content.split("\"" + i + "\":\\{")[1].split("}")[0];

            String baseStr = section.split("\"base\":\"")[1].split("\"")[0];
            String valueStr = section.split("\"value\":\"")[1].split("\"")[0];

            int base = Integer.parseInt(baseStr);

            BigInteger x = BigInteger.valueOf(i);
            BigInteger y = new BigInteger(valueStr, base);

            points.add(new Point(x, y));

            if (points.size() == k)
                break;
        }

        BigInteger result = lagrangeAtZero(points, k);

        System.out.println("Secret (f(0)) = " + result);
    }
}
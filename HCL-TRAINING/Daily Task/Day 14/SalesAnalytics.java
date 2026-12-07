
import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class SalesAnalytics {

    record Order(
        int orderId,
        String customer,
        String category,
        double amount,
        String status,
        List<String> products
    ) {}

    public static void main(String[] args) {

        List<String> categories = List.of("Electronics", "Clothing", "Food", "Books");
        List<String> customers = List.of("Arun", "Kiran", "Priya", "Ravi", "Divya");
        List<String> statuses = List.of("DELIVERED", "PENDING", "CANCELLED");
        List<String> productNames = List.of(
            "Laptop", "Phone", "Shirt", "Shoes", "Rice", "Milk", "Java Book", "Notebook"
        );

        // Create 1,000 sample orders
        List<Order> orders = IntStream.rangeClosed(1, 1000)
            .mapToObj(i -> new Order(
                i,
                customers.get(i % customers.size()),
                categories.get(i % categories.size()),
                500 + (i % 20) * 250,
                statuses.get(i % statuses.size()),
                List.of(
                    productNames.get(i % productNames.size()),
                    productNames.get((i + 2) % productNames.size())
                )
            ))
            .toList();

        System.out.println("========== SALES ANALYTICS ==========");
        System.out.println("Total Orders: " + orders.stream().count());

        // 1. Filter and map
        System.out.println("\nOrders above Rs. 3000:");
        orders.stream()
            .filter(order -> order.amount() > 3000)
            .limit(5)
            .map(order -> order.orderId() + " - " + order.customer()
                + " - Rs." + order.amount())
            .forEach(System.out::println);

        // 2. Revenue by category using groupingBy
        System.out.println("\nRevenue by Category:");
        Map<String, Double> revenueByCategory = orders.stream()
            .collect(Collectors.groupingBy(
                Order::category,
                Collectors.summingDouble(Order::amount)
            ));

        revenueByCategory.forEach((category, revenue) ->
            System.out.println(category + ": Rs." + revenue)
        );

        // 3. Top 3 customers
        System.out.println("\nTop 3 Customers:");
        orders.stream()
            .collect(Collectors.groupingBy(
                Order::customer,
                Collectors.summingDouble(Order::amount)
            ))
            .entrySet()
            .stream()
            .sorted(Map.Entry.<String, Double>comparingByValue().reversed())
            .limit(3)
            .forEach(entry ->
                System.out.println(entry.getKey() + ": Rs." + entry.getValue())
            );

        // 4. Partition orders into delivered and not delivered
        Map<Boolean, List<Order>> partitionedOrders = orders.stream()
            .collect(Collectors.partitioningBy(
                order -> order.status().equals("DELIVERED")
            ));

        System.out.println("\nDelivered Orders: " + partitionedOrders.get(true).size());
        System.out.println("Other Orders: " + partitionedOrders.get(false).size());

        // 5. Group orders by exact status
        System.out.println("\nOrders by Status:");
        orders.stream()
            .collect(Collectors.groupingBy(
                Order::status,
                Collectors.counting()
            ))
            .forEach((status, count) ->
                System.out.println(status + ": " + count)
            );

        // 6. Average basket size
        double averageBasketSize = orders.stream()
            .mapToInt(order -> order.products().size())
            .average()
            .orElse(0);

        System.out.println("\nAverage Basket Size: " + averageBasketSize);

        // 7. FlatMap, distinct, sorted and joining
        String productList = orders.stream()
            .flatMap(order -> order.products().stream())
            .distinct()
            .sorted()
            .collect(Collectors.joining(", "));

        System.out.println("\nProducts: " + productList);

        // 8. SummarizingDouble
        DoubleSummaryStatistics statistics = orders.stream()
            .collect(Collectors.summarizingDouble(Order::amount));

        System.out.println("\nSales Summary:");
        System.out.println("Count: " + statistics.getCount());
        System.out.println("Total Revenue: Rs." + statistics.getSum());
        System.out.println("Average: Rs." + statistics.getAverage());
        System.out.println("Maximum: Rs." + statistics.getMax());
        System.out.println("Minimum: Rs." + statistics.getMin());

        // 9. toMap
        Map<Integer, String> orderMap = orders.stream()
            .limit(5)
            .collect(Collectors.toMap(
                Order::orderId,
                Order::customer
            ));

        System.out.println("\nFirst 5 Order IDs and Customers: " + orderMap);

        // 10. reduce
        double totalRevenue = orders.stream()
            .map(Order::amount)
            .reduce(0.0, Double::sum);

        System.out.println("\nTotal Revenue using reduce: Rs." + totalRevenue);

        // 11. anyMatch
        boolean hasHighValueOrder = orders.stream()
            .anyMatch(order -> order.amount() > 5000);

        System.out.println("Has order above Rs.5000: " + hasHighValueOrder);

        // 12. Demonstrate laziness
        System.out.println("\nStream Laziness:");
        var lazyStream = orders.stream()
            .filter(order -> order.amount() > 4000)
            .map(Order::customer);

        System.out.println("Stream created. Operations not executed yet.");
        System.out.println("Matching orders: " + lazyStream.count());

        // 13. Sequential vs Parallel processing
        System.out.println("\nSequential vs Parallel Processing:");

        long start = System.nanoTime();
        long sequentialResult = IntStream.rangeClosed(1, 100000)
            .map(SalesAnalytics::cpuHeavyCalculation)
            .asLongStream()
            .sum();
        long sequentialTime = System.nanoTime() - start;

        start = System.nanoTime();
        long parallelResult = IntStream.rangeClosed(1, 100000)
            .parallel()
            .map(SalesAnalytics::cpuHeavyCalculation)
            .asLongStream()
            .sum();
        long parallelTime = System.nanoTime() - start;

        System.out.println("Sequential result: " + sequentialResult);
        System.out.println("Parallel result: " + parallelResult);
        System.out.println("Sequential time: " + sequentialTime / 1_000_000 + " ms");
        System.out.println("Parallel time: " + parallelTime / 1_000_000 + " ms");
    }

    static int cpuHeavyCalculation(int number) {
        int result = number;

        for (int i = 0; i < 1000; i++) {
            result = (result * 31 + i) % 100000;
        }

        return result;
    }
}

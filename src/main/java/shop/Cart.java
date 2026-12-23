package shop;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * A small in-memory shopping cart. No Spring, no database, no browser — pure
 * business logic for BDD practice.
 */
public class Cart {

    public static final Map<String, Double> CATALOGUE = Map.of(
            "Pen", 2.0,
            "Notebook", 5.0,
            "Backpack", 40.0,
            "Headphones", 60.0
    );

    private static final int MAX_QTY_PER_ITEM = 10;
    private static final double FLAT_SHIPPING = 5.0;
    private static final double FREE_SHIPPING_THRESHOLD = 50.0;
    private static final double SAVE20_MIN_SUBTOTAL = 100.0;

    private final Map<String, Integer> items = new LinkedHashMap<>();
    private String appliedCode;

    /**
     * Adds qty of the named item. Throws if qty < 1, item unknown, or resulting qty
     * > 10.
     */
    public void addItem(String name, int qty) {
        if (qty < 1) {
            throw new IllegalArgumentException("Quantity must be at least 1");
        }
        if (!CATALOGUE.containsKey(name)) {
            throw new IllegalArgumentException("Unknown item: " + name);
        }
        int newQty = items.getOrDefault(name, 0) + qty;
        if (newQty > MAX_QTY_PER_ITEM) {
            throw new IllegalArgumentException(
                    "Cannot have more than " + MAX_QTY_PER_ITEM + " of " + name);
        }
        items.put(name, newQty);
    }

    /**
     * Removes the item entirely from the cart.
     */
    public void removeItem(String name) {
        items.remove(name);
    }

    public int getQuantity(String name) {
        return items.getOrDefault(name, 0);
    }

    public boolean contains(String name) {
        return items.containsKey(name) && items.get(name) > 0;
    }

    public Map<String, Integer> getItems() {
        return items;
    }

    public double getSubtotal() {
        double total = 0;
        for (Map.Entry<String, Integer> e : items.entrySet()) {
            total += CATALOGUE.get(e.getKey()) * e.getValue();
        }
        return round2(total);
    }

    /**
     * Applies a discount code. SAVE10 = 10% off always. SAVE20 = 20% off only
     * when subtotal >= $100 (otherwise it is accepted but gives 0% off). Any
     * other code throws "Invalid code".
     */
    public void applyCode(String code) {
        if (!code.equals("SAVE10") && !code.equals("SAVE20")) {
            throw new IllegalArgumentException("Invalid code");
        }
        this.appliedCode = code;
    }

    public double getDiscountRate() {
        if ("SAVE10".equals(appliedCode)) {
            return 0.10;
        }
        if ("SAVE20".equals(appliedCode) && getSubtotal() >= SAVE20_MIN_SUBTOTAL) {
            return 0.20;
        }
        return 0.0;
    }

    public double getDiscountedSubtotal() {
        return round2(getSubtotal() * (1 - getDiscountRate()));
    }

    public double getShipping() {
        if (items.isEmpty()) {
            return 0.0;
        }
        return getDiscountedSubtotal() >= 50.0 ? 0.0 : 5.0;
    }

    public double getTotal() {
        if (items.isEmpty()) {
            return 0.0;
        }
        return getDiscountedSubtotal() + getShipping();
    }

    private static double round2(double v) {
        return Math.round(v * 100.0) / 100.0;
    }
}

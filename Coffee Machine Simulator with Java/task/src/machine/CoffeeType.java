package machine;

public     enum CoffeeType {
    ESPRESSO(1, 250, 0, 16, 4),
    LATTE(2, 350, 75, 20, 7),
    CAPPUCCINO(3, 200, 100, 12, 6);

    final int id;
    final int water;
    final int milk;
    final int beans;
    final int cost;

    CoffeeType(int id, int water, int milk, int beans, int cost) {
        this.id = id;
        this.water = water;
        this.milk = milk;
        this.beans = beans;
        this.cost = cost;
    }

    static CoffeeType fromId(int id) {
        for (CoffeeType type : values()) {
            if (type.id == id) {
                return type;
            }
        }
        return null;
    }
}

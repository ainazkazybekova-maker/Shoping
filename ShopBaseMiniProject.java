public class ShopBaseMiniProject {
    public static void main(String[] args) {
        ShopBase shopBase = new ShopBase();

        shopBase.addMarket(new Market("Globus", "Bishkek", 500000));
        shopBase.addMarket(new Market("Frunze", "Osh", 300000));
        shopBase.addMarket(new Market("Beta Stores", "Naryn", 150000));

        System.out.println("Начальные маркеты:");
        shopBase.displayMarkets();

        shopBase.sortByRevenue();
        System.out.println("\nМаркеты после сортировки по доходу:");
        shopBase.displayMarkets();

        System.out.println("\nОбщий доход: " + shopBase.getTotalRevenue() + " KGS");

        shopBase.removeMarket("Frunze");
        System.out.println("\nПосле удаления Frunze:");
        shopBase.displayMarkets();
    }
}

class Market {
    String name;
    String location;
    double revenue;

    Market(String name, String location, double revenue) {
        this.name = name;
        this.location = location;
        this.revenue = revenue;
    }

    public String toString() {
        return name + " - " + location + " - " + revenue + " KGS";
    }
}


class ShopBase {
    Market[] markets = new Market[10];
    int count = 0;

    void addMarket(Market market) {
        if (count < markets.length) {
            markets[count] = market;
            count++;
            System.out.println("Маркет добавлен: " + market);
        } else {
            System.out.println("Невозможно добавить: массив полный");
        }
    }

    void removeMarket(String name) {
        for (int i = 0; i < count; i++) {
            if (markets[i].name.equals(name)) {
                for (int j = i; j < count - 1; j++) {
                    markets[j] = markets[j + 1];
                }
                count--;
                System.out.println("Маркет удалён: " + name);
                return;
            }
        }
        System.out.println("Маркет не найден: " + name);
    }

    void sortByRevenue() {
        for (int i = 0; i < count - 1; i++) {
            for (int j = 0; j < count - i - 1; j++) {
                if (markets[j].revenue < markets[j + 1].revenue) {
                    Market temp = markets[j];
                    markets[j] = markets[j + 1];
                    markets[j + 1] = temp;
                }
            }
        }
    }

    void displayMarkets() {
        if (count == 0) {
            System.out.println("Список пуст");
        } else {
            for (int i = 0; i < count; i++) {
                System.out.println((i + 1) + ". " + markets[i]);
            }
        }
    }

    double getTotalRevenue() {
        double total = 0;
        for (int i = 0; i < count; i++) {
            total += markets[i].revenue;
        }
        return total;
    }
}
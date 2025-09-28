public class Main {
    public static void main(String[] args) {

            /* Представьте, что вы бэкенд-разработчик в интернет-магазине TechGadgets. Компания запускает новую систему управления заказами,
            и ваша задача — подготовить базовые сущности для каталога товаров и системы заказов.
            Отдел поддержки требует читаемого представления объектов, а служба доставки — корректного сравнения заказов.

                Без правильной реализации:
            - Администраторы не смогут анализировать работу системы.
            - Система будет регистрировать дубликаты заказов.
            - Приоритетные заказы будут обрабатываться как обычные.

              Последовательность шагов для выполнения задания:
            1. Создайте класс Product.
               - Поля id (артикул, int), name (String), price (int) и category (String).
               - Переопределите toString() → "Товар[артикул=..., название=..., цена=..., категория=...]".

            2. Реализуйте сравнение товаров.
                - Переопределите equals():  товары равны при совпадении id и category. Не забудьте, что null может быть у
                  любого товара в любом строковом поле, поэтому такие поля удобно сравнивать через Objects.equals(string1, string2).
                - Протестируйте сравнение товаров через main() - создайте несколько товаров, выведите их на экран,
                  затем выведите на экран результат сравнения попарно.
            3. Создайте класс Order.
                - Поля customer (String), массив Product - basket.
                - Переопределите toString(). Для вывода массива используйте Arrays.toString().
                - Создайте и выведите на экран объект класса Order с заполненным массивом товаров. Обратите внимание на формат вывода массива —
                  Arrays.toString переиспользует внутри реализованный вами метод toString() класса Product.
                - Реализуйте сравнение заказов. В сравнении участвуют все поля класса, включая массив — товары в нем должны
                  полностью совпадать с последовательностью, в которой они лежат в массиве. Вспомните, как вы сравнивали
                  массивы примитивов. Реализуйте аналогичный алгоритм, но сравнение сделайте не через == и !=, а через метод
                  equals(), который вы реализовывали в классе Product — product1.equals(product2). Не забудьте проверить
                  product1 на null, чтобы не получить NullPointerException.
                - Протестируйте сравнение заказов через main() — создайте несколько заказов, выведите их на экран,
                  затем выведите на экран результат сравнения попарно.*/

        Product brown1 = new Product(123, "Brown", 500, "fan");
        Product brown2 = new Product(123, "Brown", 500, "fan");
        Product brown3 = new Product(258, "Brown", 500, "iron");
        System.out.println();

        System.out.println(brown1);
        System.out.println(brown2);
        System.out.println(brown3);
        System.out.println();

        System.out.println("Товар #1 и Товар #2 - " + brown2.equals(brown1));
        System.out.println("Товар #2 и Товар #3 - " + brown2.equals(brown3));
        System.out.println("Товар #1 и Товар #3 - " + brown1.equals(brown3));

        Product[] basket1 = {brown1, brown3};
        Product[] basket2 = {brown2, brown3};
        Order order1 = new Order("customer1", basket1);
        Order order2 = new Order("customer1", basket2);
        Order order3 = new Order("customer2", basket2);
        System.out.println();

        System.out.println(order1);
        System.out.println(order2);
        System.out.println(order3);
        System.out.println();

        System.out.println("Заказ №1 и Заказ №2 - " + order1.equals(order2));
        System.out.println("Заказ №1 и Заказ №3 - " + order1.equals(order3));
        System.out.println("Заказ №2 и Заказ №3 - " + order2.equals(order3));
        System.out.println();

        // Заказчик один и тот же, такие же товары, но разная последовательность товаров в корзине
        Product[] basket3 = {brown3, brown2};
        Order order4 = new Order("customer2", basket3);
        System.out.println(order4);
        System.out.println(order4.equals(order3));
    }
}
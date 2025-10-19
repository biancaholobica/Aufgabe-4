//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {

    List<Integer> keyboards = Arrays.asList(40, 50, 60);
    List<Integer> usb = Arrays.asList(8, 12);
    int budget = 60;

    ElectronicShop shop = new ElectronicShop(keyboards, usb);

    System.out.println("The cheapest keyboard: " + shop.getCheapestKeyboard());
    System.out.println("Most expensive item: " + shop.getMostExpensive());
    System.out.println("Most expensive usb within Marcus's budget: " + shop.getBudgetItem(budget));
    System.out.println("Maximum sum that can be spent: " + shop.getMaxSum(budget));
}

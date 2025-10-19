import java.util.List;

public class ElectronicShop {

    private List<Integer> keyboards;
    private List<Integer> usb;

    //constructor
    public ElectronicShop(List<Integer> keyboards, List<Integer> usb) {
        this.keyboards = keyboards;
        this.usb = usb;
    }

    public int getCheapestKeyboard(){
        if (keyboards.isEmpty()){
            return -1;
        }

        int min = keyboards.get(0);

        for (int price: keyboards ){
            if (price < min){
                min = price;
            }
        }
        return min;
    }

    public int getMostExpensive(){
        int max = -1;
        for (int price: keyboards ){
            if (price > max){
                max = price;
            }
        }

        for  (int price: usb ){
            if (price > max){
                max = price;
            }
        }

        return max;
    }

    public int getBudgetItem(int budget){
        int max = -1;
        for (int price: usb){
            if (price <= budget && price > max){
                max = price;
            }
        }
        return max;
    }

    public int getMaxSum(int budget){
        int max = -1;
        for (int kprice: keyboards){
            for (int uprice: usb){
                int total = kprice + uprice;
                if (total <= budget && total > max){
                    max = total;
                }
            }
        }
        return max;
    }

}

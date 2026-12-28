public class exception_2 {
    public static void main(String[] args){
        int amt  = 5000;
        int quantity = 0;
        try{
            System.out.println("ORDER PROCESS STARTED");
            try{
                int priceperitem = amt / quantity;
                System.out.println("PRICE FOR ITEM: " + priceperitem);

            }
            catch(ArithmeticException e){
                System.out.println("QUANTITY CANNOT BE ZERO");

            }
            System.out.println("ORDER DECLINED");
            int[] orderids = {101,102,103};
            System.out.println("ORDER ID: " + orderids[5]);

        }catch(Exception e){
            System.out.println("ERROR UNABLE TO PROCESS");

        }
        System.out.println("APPLICATION COMPLETED");
    }
}

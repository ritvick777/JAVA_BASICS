class encaps {
    private double bal;
    public void deposit(double amot){
        if ( amot>0){
            bal = bal + amot;
            System.out.println("amount deposited: " + amot);
        }
        else{
            System.out.println("Invalid amount: " + amot);
        }
    }
    public void withdraw(double amot){
        if ( amot>0){
            bal = bal - amot;
            System.out.println("amount withrawed: " + amot);
        }else{
            System.out.println("Invalid amount: " + amot);
        }
    
    }
    public void displaybal(){
        System.out.println("Account balence : " + bal );
    }

    public static void main(String[] args) {
        encaps b1 = new encaps();
        b1.deposit(20000);
        b1.withdraw(10000);
        b1.deposit(999999);
        b1.displaybal();
    }
}

class BankAccount{
    static String BankName;
    static String IFSC;
    static String BranchName;

    String accHName;
    long accNum;
    double balance;

    static void setstaticFields(String BankName, String IFSC, String BranchName){
        BankAccount.BankName = BankName;
        BankAccount.IFSC = IFSC;
        BankAccount.BranchName = BranchName;
    }

    void setNonstaticFields(String accHName, long accNum, double balance){
        this.accHName=accHName;
        this.accNum=accNum;
        this.balance=balance;
    }

    void display(){
        System.out.println("Bank Name\t\t\t"+            ":" + BankName);
        System.out.println("IFSC Code\t"+            ":" + IFSC);
        System.out.println("Branch Name\t"+          ":" + BranchName);
        System.out.println("Account Holder Name\t" + ":" + accHName);
        System.out.println("Account Number\t" +      ":" + accNum);
        System.out.println("Account balance\t"+      ":" + balance);
    }


}
class Bank {
    public static void main(String[] args){
        BankAccount acc1 = new BankAccount();
        BankAccount acc2 = new BankAccount();
        BankAccount.setstaticFields("Bank of India", "BKID", "Sanawad Branch");
        acc1.setNonstaticFields("Divya Patel", 9514101L , 99999999);

        acc1.display();

    }
}


public class Main {
    public static void main(String[] args) {
        AccountHolder jane = new AccountHolder("Jane Anderson", "06/05/1998", "22/4,New York");

        System.out.printf(jane.name);
        BankAccount janesBankAccount = new BankAccount("Jane Anderson","06/05/1998","22/4, New York","299567","sa");
        janesBankAccount.depositCash(500);
        janesBankAccount.withdrawCash(400);
        System.out.println(janesBankAccount.getBalance());




        }
    }

package day13;

public class AccountMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Account acc = new Account();
		acc.setAccNo(123456);
        acc.setName("Kamalam");
        acc.setAmount(213232132.3221);

		System.out.println("Account Number: " + acc.getAccNo());
        System.out.println("Account Holder: " + acc.getName());
        System.out.println("Account Balance: " + acc.getAmount());
	}

}

package Methods;

public class MethodsDemo1 {

	public static void main(String[] args) {
		int ticketprice=150;
		int useramount=1000;
		int purchasetickets=6;
		System.out.println("user can purchase 6 tickets amount:"+ticketprice*purchasetickets);
		System.out.println("Remaining balance:"+useramount%ticketprice);
		System.out.println("");
hello();

	}
	
	static void hello() {
		int shirtprice=800;
		int pantprice=1200;
		int Shoesprice=1500;
		int useramount=4000;
		int totalbill=4300;
		System.out.println("user want to buy shirt:"+2*shirtprice);
		System.out.println("Total bill:"+(2*shirtprice+(pantprice+Shoesprice)));
		System.out.println("Remaing balance:"+(useramount-totalbill));
		System.out.println("");

		welcome();
	}
	
	static void welcome() {
		
		int balance=10000;
		int withdraw=3750;
		
		System.out.println("Remaining balance:"+ (balance-withdraw));
		System.out.println("Num of 500 notes:"+withdraw/500);
		System.out.println("total 500 value:"+7*500);
		System.out.println("Remaining amount:"+(withdraw-3500));
		System.out.println("");
		method();
	}
	
	static void method() {
		
		int recharge=299;
		int balance=1500;
		System.out.println("possible recharges:"+balance/recharge);
		System.out.println("Remaining balance:"+balance%recharge);
	}

}

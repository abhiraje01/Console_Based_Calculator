import java.util.Scanner;
class Calculator{
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("\nWelcome to Elevate Calculator:   \n Elevate Calculator consists a Following Operations:");
		while(true){
		System.out.println("1. Addition");
		System.out.println("2. Substraction");
		System.out.println("3. Multiplication");
		System.out.println("4. Division");
		System.out.println("5. Exit");
		System.out.println("Enter Your Choice: ");
		int choice = sc.nextInt();

		if(choice==5){
			System.out.println("Thank you for Visiting,Visit Again!!!");
			System.exit(0);
		}
		System.out.println("Enter the Number(a): ");
		int a = sc.nextInt();
		System.out.println("Enter the Number(b):");
		int b= sc.nextInt();

		switch(choice){
			case 1 : 
			int c = a+b;
			System.out.println("The Addition is: "+c);
			break;
		
			case 2 : 
			int d = a-b;
			System.out.println("The Subtraction is: "+d);
			break;
		
			case 3 : 
			int e = a*b;
			System.out.println("The Multiplication is: "+e);
			break;
		
			case 4 : 
			int f = a/b;
			if(b!=0)
				System.out.println("The Division is: "+f);
			else 
				System.out.println("Error: Division of 0 is not allowed");
			break;

			default :
				System.out.println("Invalid Choice");
		}
}

	}
}
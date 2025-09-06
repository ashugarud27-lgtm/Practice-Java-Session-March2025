package ExpectionHandling;

//Using finally

public class Customer {

	public static int getmarks(String name) {
		System.out.println("Customer Name is:" + " " + name);

		if (name.equals("Ashwini")) {
			try {
				int i = 8 / 0;
				System.out.println("hello world");

			} catch (ArithmeticException e) {
				System.out.println("AE is coming");

			} finally {
				System.out.println("finally  is  block");
			}
			return 90;

		} else if (name.equals("Ashu")) {
			return 95;
		} else if (name.equals("Garud")) {
			return 0;
		} else {
			System.out.println("customer is not found");
			return 0;
		}

	}

	public static int getmarkscustomer(String name) {
		System.out.println("Customer Name is:" + " " + name);

		if (name.equals("Yuvika")) {
			try {
				int j = 8 / 0;
				System.out.println("hello world");

			} catch (ArithmeticException e) {
				System.out.println("AE is coming");
				return 70;
			} finally {
				System.out.println("finally  is  block");

			}
			return 90;

		} else if (name.equals("Ashu")) {
			return 95;
		} else if (name.equals("Garud")) {
			return 0;
		} else {
			System.out.println("customer is not found");
			return 0;
		}

	}

	public static int getmarkscustomer1(String name) {
		System.out.println("Customer Name is:" + " " + name);

		if (name.equals("Advika")) {
			try {
				int j = 8 / 0;
				System.out.println("hello world");

			} catch (ArithmeticException e) {
				System.out.println("AE is coming");
				return 70;
			} finally {
				System.out.println("finally  is  block");
				return 90;
			}

		} else if (name.equals("Ashu")) {
			return 95;
		} else if (name.equals("Garud")) {
			return 0;
		} else {
			System.out.println("customer is not found");
			return 0;
		}

	}

	public static int getmarkscustomer2(String name) {
		System.out.println("Customer Name is:" + " " + name);

		if (name.equals("Reema")) {
			try {
				int j = 8 / 0;
				System.out.println("hello world");
				return 80;

			} catch (ArithmeticException e) {
				System.out.println("AE is coming");

			} finally {
				System.out.println("finally  is  block");
				return 100;
			}

		} else if (name.equals("Ashu")) {
			return 95;
		} else if (name.equals("Garud")) {
			return 0;
		} else {
			System.out.println("customer is not found");
			return 0;
		}

	}

	public static int getmarkscustomer3(String name) {
		System.out.println("Customer Name is:" + " " + name);

		if (name.equals("Kavi")) {
			try {
				int j = 8 / 2;
				System.out.println("hello world");
				return 80;

			} catch (ArithmeticException e) {
				System.out.println("AE is coming");

			} finally {
				System.out.println("finally  is  block");
				return 100;
			}

		} else if (name.equals("Ashu")) {
			return 95;
		} else if (name.equals("Garud")) {
			return 0;
		} else {
			System.out.println("customer is not found");
			return 0;
		}

	}

	public static int getmarkscustomer4(String name) {
		System.out.println("Customer Name is:" + " " + name);
		
		if (name.equals("Gatha")) {
			try {
				int j = 8 / 0;
				
				System.out.println("hello world");

			} catch (ArithmeticException e) {
				System.out.println("AE is coming");
				return 80;
			} finally {
				System.out.println("finally  is  block");
				System.exit(1);// shutdown the jvm means
				return 100;
			}

		} else if (name.equals("Ashu")) {
			return 95;
		} else if (name.equals("Garud")) {
			return 0;
		} else {
			System.out.println("customer is not found");
			return 0;
		}

	}



	public static void main(String[] args) {

		int m1 = getmarks("Ashwini");

		System.out.println(m1);

		System.out.println("----1--------");

		int m = getmarkscustomer("Yuvika");
		System.out.println(m);

		System.out.println("----2--------");

		int m2 = getmarkscustomer1("Advika");
		System.out.println(m2);

		System.out.println("----3--------");

		int m3 = getmarkscustomer2("Reema");
		System.out.println(m3);

		System.out.println("----4--------");

		int m4 = getmarkscustomer3("Kavi");
		System.out.println(m4);

		System.out.println("----5--------");

		int m5 = getmarkscustomer4("Gatha");
		System.out.println(m5);

		
	}

}

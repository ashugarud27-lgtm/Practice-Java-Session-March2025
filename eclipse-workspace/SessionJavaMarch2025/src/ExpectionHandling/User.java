package ExpectionHandling;



//using finally block 
public class User {

	public static void main(String[] args) {


System.out.println("A");
System.out.println("A");
System.out.println("A");

try {
	int i=9/0;// throwing expection
	System.out.println("Helloworld");
}
catch(ArithmeticException e) {// catch exeception
	System.out.println("AE is coming ");
	e.printStackTrace();
	
}
finally {
	System.out.println("finally is block");
}



System.out.println("-----------1-----------");

System.out.println("B");
System.out.println("B");

try {
	int j=6/2;
	System.out.println("I love Automation");
}
catch(ArithmeticException e) {
	System.out.println("AE is coming--1");
	
}
finally {
	System.out.println("finally is block---2");
}


System.out.println("-----------2-----------");
//this not good pratice withou catch block bcz who will catch exception so always using catch block

System.out.println("c");
System.out.println("c");

try {
	int k=5/0;
	System.out.println("value of k:"+k);
}
finally {
	System.out.println("finally is block 3");
}


System.out.println("-----------3-----------");
//this not good pratice withoutt catch block bcz who will catch exception so always using catch block

System.out.println("D");
System.out.println("D");
try {
	int k=5/0;
	System.out.println("value of k:"+k);
}
finally {
	System.out.println("finally is block 3");
}
System.out.println("Bye......!");

	}

}

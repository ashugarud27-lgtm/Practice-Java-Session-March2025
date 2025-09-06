package ExpectionHandling;

public class Student {
	
	
	public static  int getmarks(String name) {
	if(name.equals("tom")) {
		return 90;
	}
	
	else if(name.equals("jack")) {
		return 95;
	}
	
	else if(name.equals("lisa")) {
		return 85;
	}
	
	else {
		System.out.println("student is  not found");
		throw new Myexception("===== Student not found"+name);
	}
	
	
	}

	public static void main(String[] args) {

	int m1=getmarks("Ashu");
	
	if(m1>=0) {
		System.out.println("print the sheet");
	}
	
	System.out.println("enter the url");

	}	
}
	



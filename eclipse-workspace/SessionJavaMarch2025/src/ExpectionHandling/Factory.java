package ExpectionHandling;

import javax.management.RuntimeErrorException;

public class Factory {

	public static void main(String[] args) {
		String browser="safari";
		
		switch (browser) {
		case "chrome":
			System.out.println("lauch chrome Browser");
			break;
		case "firefox":
			System.out.println("lauch  firefox Browser");
			break;
		case "edge":
			System.out.println("lauch  edge Browser");
			break;
		case "opera":
			System.out.println("lauch opera Browser");
			break;
			

		default:
			System.out.println("pls pass the right browser");
			throw new Myexception("Invalid Browser");
			
		}
		
		System.out.println("enter the url");
		System.out.println("find the element");
		System.out.println("close browser");
		
		

	}

}

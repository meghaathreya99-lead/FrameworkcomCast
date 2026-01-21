package practice.test;

public class CaptureTimeStampTest {

	public static void main(String[] args) {
	
	       String time = new java.util.Date().toString().replace(" ", "_").replace(":" ," ");
	       System.out.println(time);

	}

}

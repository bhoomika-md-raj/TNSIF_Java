package org.tnsif.cg.c2tc.functionalinterface;

@FunctionalInterface //annotation
interface Notification{
	
	void notifyUser(String message);
}

class EmailNotification implements Notification {

	@Override
	public void notifyUser(String message) {
		System.out.println("Sending Email : " + message);
		
	}
	
}

class SMSNotification implements Notification {

	@Override
	public void notifyUser(String message) {
		System.out.println("Send SMS : " + message);
		
	}
	
}

public class FunctionalInterfaceDemo {

	public static void main(String[] args) {
		Notification email = new EmailNotification();
		email.notifyUser("Meeting at 10 am");
		
		System.out.println("--------------------------------");
		
		Notification sms = new SMSNotification();
		sms.notifyUser("Assignment Uploaded");
		
	}

}

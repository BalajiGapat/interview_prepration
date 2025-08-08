package f_factory_design_pattern;

interface Notification{
	public void send(String msg);
}

class SMSNotification implements Notification{

	@Override
	public void send(String msg) {
		System.out.println("SMS Notification msg: "+msg);
	}
	
}

class EmailNotification implements Notification{

	@Override
	public void send(String msg) {
		System.out.println("Email Notification msg: "+msg);
	}
	
}

class NotificationFactory{
	
	public static Notification createNotification(String type) {
		switch(type.toLowerCase()) {
		case "sms":
			return new SMSNotification();
		case "email":
			return new EmailNotification();
		default:
			throw new IllegalArgumentException("Invalid type.");
		}
	}
}

public class DriverClass {
	public static void main(String[] args) {
		Notification n1=NotificationFactory.createNotification("sms");
		n1.send("Good Morninig.");
		
		Notification n2=NotificationFactory.createNotification("email");
		n2.send("Good Morninig.");
	}
}

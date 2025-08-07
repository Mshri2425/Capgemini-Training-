package capgemini;

interface logger{
	void log(String message);
}

interface Level1logger extends logger{
	void lofinfo(String message);
	void logwarning(String message);
	void logerror(String message);
}

interface formattedlogger extends Level1logger{
	String format(String message,String level1);
}

class consolelogger implements formattedlogger{

	@Override
	public void lofinfo(String message) {
		// TODO Auto-generated method stub
		System.out.println(format(message," loginfo"));
	}

	@Override
	public void logwarning(String message) {
		// TODO Auto-generated method stub
		System.out.println(format(message," logwarning"));
	}

	@Override
	public void logerror(String message) {
		// TODO Auto-generated method stub
		System.out.println(format(message," logerror"));
		
	}

	@Override
	public void log(String message) {
		// TODO Auto-generated method stub
		System.out.println(format(message," [default]"));
	}

	@Override
	public String format(String message, String level1) {
		// TODO Auto-generated method stub
		return "Message ["+message + "] level "+level1+java.time.LocalDateTime.now();
	}
	
}

public class JAVA {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		formattedlogger log=new consolelogger();
		log.log("basic log");
		log.lofinfo("application started");
		log.logwarning("battery low");
		log.logerror("NullPointereException");
	}

}

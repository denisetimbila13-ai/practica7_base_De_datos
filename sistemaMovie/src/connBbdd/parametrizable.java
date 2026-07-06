package connBbdd;

public interface parametrizable {
	 public final String ip = "localhost",
	            user = "root",
	            psw = "1234",
	            name = "netflix",
	            port = "3306",
	            drive = "com.mysql.cj.jdbc.Driver";

	    public default String getURL() {

	        return String.format(
	                "jdbc:mysql://%s:%s/%s?user=%s&password=%s&useSSL=false&serverTimezone=UTC",
	                ip, port, name, user, psw);

	    }

}

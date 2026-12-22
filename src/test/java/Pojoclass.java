
public class Pojoclass {

	private String title;
	private String body;
	private String userId;
	private int id;

	public Pojoclass(String title, String body, String userId, int id) {

		this.title = title;

		this.body = body;

		this.userId = userId;

		this.id = id;
	}
	
	 public Pojoclass() {
	    }


	public String getTitle() {
		return title;

	}

	public String getBody() {
		return body;

	}

	public String getUserId() {
		return userId;

	}

	public int getId() {
		return id;

	}

}

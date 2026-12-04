package lab15;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class SecurityTest {

	@Test
	public void testLoginEmptyUserId() {
	    String userId = "", password = "Freddy99";
	    Security security = new Security();
	    boolean actual = security.login(userId, password);
	    boolean expected = false;
	    assertEquals(expected, actual);
	}
	@Test
	public void testLoginEmptyPassword() {
	    String userId = "Username123", password = "";
	    Security security = new Security();
	    boolean actual = security.login(userId, password);
	    boolean expected = false;
	    assertEquals(expected, actual);
	}
	@Test
	public void testLoginShortPassword() {
	    String userId = "Username123", password = "Fred123";
	    Security security = new Security();
	    boolean actual = security.login(userId, password);
	    boolean expected = false;
	    assertEquals(expected, actual);
	}
	@Test
	public void testLoginNoUpperCase() {
	    String userId = "Username123", password = "freddy99";
	    Security security = new Security();
	    boolean actual = security.login(userId, password);
	    boolean expected = false;
	    assertEquals(expected, actual);
	}
	@Test
	public void testLoginNoDigit() {
	    String userId = "Username123", password = "FreddyAb";
	    Security security = new Security();
	    boolean actual = security.login(userId, password);
	    boolean expected = false;
	    assertEquals(expected, actual);
	}
	@Test
	public void testLoginValidCredentials() {
	    String userId = "Username123", password = "Freddy99";
	    Security security = new Security();
	    boolean actual = security.login(userId, password);
	    boolean expected = true;
	    assertEquals(expected, actual);
	}
	@Test
	public void testLoginShortUserId() {
	    String userId = "Bob", password = "Freddy99";
	    Security security = new Security();
	    boolean actual = security.login(userId, password);
	    boolean expected = false;
	    assertEquals(expected, actual);
	}
}

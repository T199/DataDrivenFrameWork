package basics;

import org.testng.annotations.Test;

public class ServiceTest {

	    @Test(expectedExceptions = IllegalArgumentException.class)
	    public void testInvalidInput() {
	        // This should throw IllegalArgumentException
	       // service.process(null);
	    }
	}


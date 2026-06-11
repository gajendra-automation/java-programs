
public class IncreaseSerialNumber {
	    public static void main(String[] args) {
	        String baseSerial = "SN000";
	        int count = 1; // Start count at 1
	        int iterations = 10; // Define how many iterations you want
	        for (int i = 0; i < iterations; i++) {
	            // Generate the new serial number by appending the count to the base serial
	            String serialNumber = baseSerial + count;
	            // Print the current serial number
	            System.out.println("Iteration " + (i + 1) + ": " + serialNumber);
	            // Increase the count by 1 for the next iteration
	            count++;
	        }
	    }
	}


package org.example.hw10;

public class Checked {
    public static class InvalidCnpException extends Exception {
        public InvalidCnpException(String message) {
            super(message);
        }
    }

    public static void validationCnp(String cnp) throws InvalidCnpException {
        if (cnp == null) {
            throw new InvalidCnpException("CNP not set (null)");
        }
        if (cnp.length() != 13) {
            throw new InvalidCnpException("CNP must have 13 digits,  characters recieved: " + cnp);
        }
    }

    static void main(String[] args) {
        String[] samples = {
                "1234567890123",
                "123456789012",
                "12345678901234",
                "123456789012AB",
                null
        };
        for (String cnp : samples) {
            try {
                validationCnp(cnp);
                System.out.println(cnp + " -> correct CNP");
            } catch (InvalidCnpException e) {
                System.out.println(cnp + " -> error: " + e.getMessage());
            }finally {
                System.out.println("finally");
            }
        }
    }
}

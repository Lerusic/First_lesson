package org.example.hw10;

public class Age {
    public static class Donor {
        private static final int MIN_AGE = 18;
        private static final int MAX_AGE = 65;

        private int age;

        public void setAge(int age) {

            if (age < MIN_AGE || age > MAX_AGE) {
                throw new IllegalArgumentException(
                        "Age must be between" + MIN_AGE + " and " + MAX_AGE + ", recieved: " + age);
            }
            this.age = age;
        }

        public int getAge() {
            return age;
        }
    }

    public static void main(String[] args) {
        int[] ages = {17, 18, 65, 66};
        boolean[] shouldFail = {true, false, false, true};
        System.out.printf("%-8s %-12s %-12s %s%n", "возраст", "ожидаем", "получили", "сообщение");
        for (int i = 0; i < ages.length; i++) {
            Age.Donor donor = new Age.Donor();
            String actual;
            String message = "";
            try {
                donor.setAge(ages[i]);
                actual = "OK";
            } catch (IllegalArgumentException e) {
                actual = "Exception";
                message = e.getMessage();
            }
            String expected = shouldFail[i] ? "exception" : "OK";
            System.out.printf("%-8d %-12s %-12s %s%n", ages[i], expected, actual, message);
        }
    }
}
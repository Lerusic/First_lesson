package org.example.hw10;

import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

public class Equals {
    public static class Donor {
        private final String cnp;
        private final String name;

        Donor(String cnp, String name) {
            this.cnp = cnp;
            this.name = name;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (o == null || getClass() != o.getClass()) return false;
            Donor other = (Donor) o;
            return Objects.equals(cnp, other.cnp);
        }

        @Override
        public int hashCode() {
            return Objects.hash(cnp);
        }
    }

    static int failed = 0;

    static void check(String testCase, Object expected, Object actual) {
        boolean ok = Objects.equals(expected, actual);
        if (!ok) failed++;
        System.out.printf("%-40s %-10s %-10s %s%n", testCase, expected, actual, ok ? "PASS" : "FAIL");
    }

    public static void main(String[] args) {
        Donor a = new Donor("1234567890123", "Ion Popescu");
        Donor b = new Donor("1234567890122", "Ion Popescu");
        Donor c = new Donor("9876543210987", "Maria Rusu");
        System.out.printf("%-40s %-10s %-10s %s%n", "case", "expected", "received", "result");

        check("a.equals(a) - to oneself", true, a.equals(a));
        check("a.equals(a) - identical CNP", true, a.equals(b));
        check("a.equals(a) - symmetrical", true, b.equals(a));
        check("a.equals(c) - different CNP", false, a.equals(c));
        check("a.equals(\"line\") - another type", false, a.equals("1234567890123"));
        check("hashCode a == hashCode b", true, a.hashCode() == b.hashCode());


        Set<Donor> donors = new HashSet<>();
        donors.add(a);
        boolean addedB = donors.add(b);
        donors.add(c);

        check("donors.add(b) - identical exists ", false, addedB);
        check("size of a HashSet containing a,b,c", 2, donors.size());
        System.out.println(failed == 0 ? "All tests passed" : "Has not passed: " + failed);
    }

}


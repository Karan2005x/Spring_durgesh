package sectionThirteenJodaDateAndTime;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

public class JodaDemo {
    public static void main(String[] args) {
        LocalDate date = LocalDate.now();
        System.out.println(date);

        LocalTime time = LocalTime.now();
        System.out.println(time);


        System.out.println(date.getDayOfMonth());
        System.out.println(date.getMonthValue());
        System.out.println(date.getYear());
        System.out.println(date.getDayOfYear());

        int n = time.getHour();
        int m = time.getMinute();
        int s = time.getSecond();
        int p = time.getNano();

        System.out.println(n);
        System.out.println(m);
        System.out.println(s);
        System.out.println(p);

        LocalDateTime dt = LocalDateTime.now();
        int dd = dt.getDayOfMonth();
        int mm = dt.getMonthValue();
        int yy = dt.getYear();
        int h = dt.getHour();
        int M = dt.getMinute();
        int S = dt.getSecond();
        int N = dt.getNano();

        System.out.println(dd);
        System.out.println(mm);
        System.out.println(yy);
        System.out.println();

        System.out.println(h);
        System.out.println(S);
        System.out.println(M);
        System.out.println(N);


    }
}

package sectionThirteenJodaDateAndTime;

import java.time.LocalDate;
import java.time.Period;

public class JodaDemo2 {
    public static void main(String[] args) {
        LocalDate birthday = LocalDate.of(2005,8,3);
        LocalDate today = LocalDate.now();

        Period p = Period.between(birthday,today);
        //System.out.println("Agee is %d year % d month %d day : " p.getYears(),p.getMonths(),p.getDays());
    }
}

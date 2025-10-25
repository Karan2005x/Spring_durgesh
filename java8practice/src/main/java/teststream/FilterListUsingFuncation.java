package teststream;

import java.util.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Collectors;

public class FilterListUsingFuncation {

    static String[] operators = {"Airtel", "Jio", "Vodafone", "BSNL"};
    static String[] plans = {"1 Month Plan", "3 Month Plan", "6 Month Plan", "1 Year Plan"};
    static int[] prices = {99, 199, 299, 499, 999, 1299};

    // Generate random 10-digit mobile number starting with 7, 8, or 9
    private static String generateRandomMobileNumber() {
        Random r = new Random();
        int firstDigit = 7 + r.nextInt(3); // 7, 8, or 9
        long rest = (long)(r.nextInt(900000000) + 100000000); // 9 digits
        return firstDigit + String.valueOf(rest);
    }

    public static void main(String[] args) {
        List<SimCard> simCardslist = new ArrayList<>();
        Random random = new Random();

        for (int i = 1; i <= 20; i++) {
            String operator = operators[random.nextInt(operators.length)];
            String company = operator + " Pvt Ltd";
            String plan = plans[random.nextInt(plans.length)];
            int price = prices[random.nextInt(prices.length)];
            String startDate = "2023-01-" + String.format("%02d", random.nextInt(28) + 1);
            String endDate = "2024-01-" + String.format("%02d", random.nextInt(28) + 1);
            String mobile = generateRandomMobileNumber();

            SimCard card = new SimCard(i, startDate, endDate, operator, company, plan, mobile, price);

            simCardslist.add(card);
        }

        SimCard card = new SimCard(21, "2024-01-05", "2024-01-05", "AirCell", "AirCell PVT LTD", "352", "9999900000",
                5000);

        simCardslist.add(card);

        Predicate<SimCard> P = simCard -> simCard.getOperator().equalsIgnoreCase("AirCell");

        Function<SimCard,SimCard> fun = (sim)-> {
            if(P.test(sim))
                return sim;
            else
                return null;
        };

        simCardslist.stream()
                .filter(P)
                .forEach(System.out::println);

        simCardslist.stream()
                .map(fun)
                .collect(Collectors.toList())
                .stream()
                .filter(simCard -> !(simCard == null))
                .forEach(System.out::println);

    }
}
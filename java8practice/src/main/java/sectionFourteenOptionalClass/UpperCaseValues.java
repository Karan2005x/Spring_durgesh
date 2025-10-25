package sectionFourteenOptionalClass;

import java.util.Optional;

public class UpperCaseValues {
    public static void main(String[] args) {

        Optional<String> nameConatiner = getName();

        if (nameConatiner.isPresent()) {
            String name = nameConatiner.get();
            name = name.toUpperCase();
            System.out.println(name);
        }

    }

    public static Optional<String> getName() {

        String name = "Dilip Singh";

        Optional<String> value = Optional.of(name);

        return value;
    }
}
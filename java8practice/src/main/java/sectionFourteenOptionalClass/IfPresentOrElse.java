package sectionFourteenOptionalClass;

import java.util.Optional;

public class IfPresentOrElse {
    public static void main(String[] args) {

        Optional<String> nameContainer = getName();

        nameContainer.ifPresent(val ->{

            System.out.println(val.toUpperCase());
        });

        nameContainer.ifPresentOrElse(
                (val) -> {
                    System.out.println("Value Presented, So converting to Upper Case ");
                    System.out.println(val.toUpperCase());
                },
                () -> System.out.println("Value Not Presented, SO I am just returning default value")
        );
    }
    public static Optional<String> getName() {

        String name = "Dilip Singh";

        Optional<String> value = null;
        if(name == null) {
            value = Optional.empty();
        }else {
            value = Optional.of(name);
        }
        return value;
    }
}

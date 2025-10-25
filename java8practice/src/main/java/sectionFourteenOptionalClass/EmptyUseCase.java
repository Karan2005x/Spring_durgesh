package sectionFourteenOptionalClass;

import java.util.Optional;

public class EmptyUseCase {
    public static void main(String[] args) {

        Optional<String> nameContainer = getName();

        if (nameContainer.isPresent()) {
            String name = nameContainer.get();
            name = name.toUpperCase();
            System.out.println(name);
        }else {
            System.out.println("Value is Not Avilable");
        }

        if(nameContainer.isEmpty()) {
            System.out.println("Yes, Empty");
        }else {
            System.out.println(nameContainer.get().toUpperCase());
        }

    }

    public static Optional<String> getName() {

        String name = "null";

        Optional<String> value;
        value = Optional.of(name);
        return value;
    }
}

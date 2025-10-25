package sectionFourteenOptionalClass;

import java.util.Optional;

public class OrElseMethod {
    public static void main(String[] args) {

        Optional<String> nameContainer = getName();

        String result = nameContainer.or(() -> Optional.of("Java Optional or method Value")).get();

        System.out.println(result);

        result = nameContainer.orElse("This is Or else method value");
        System.out.println(result);

        result = nameContainer.orElseGet(

                () -> {

                    return "This orElseGet Value";
                });
        System.out.println(result);

        result = nameContainer.orElseThrow();
        System.out.println(result);

        // orElseThrow with Supplier
        try {
            nameContainer.orElseThrow(() ->
                    new Exception("This is Exception, NO Value"));
        } catch (Exception e) {

            e.printStackTrace();
        }

    }
    public static Optional<String> getName() {

        String name = "null";

        Optional<String> value = null;
        if (name == null) {
            value = Optional.empty();
        } else {
            value = Optional.of(name);
        }
        return value;
    }

}

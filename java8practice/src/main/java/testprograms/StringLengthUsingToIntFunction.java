package testprograms;

import java.util.function.ToIntFunction;

public class StringLengthUsingToIntFunction {
    public static void main(String[] args) {
        ToIntFunction<String> f = s -> s.length();
        System.out.println(f.applyAsInt("Durga Software Solutions Hyderabad"));
    }
}

package utils;

import net.datafaker.Faker;

import java.util.Locale;

public class RandomDataGenerator {
    private static final Faker FAKER = new Faker(Locale.forLanguageTag("ru"));

    public static String employeeName() {
        return FAKER.name().fullName();
    }

    public static String employeePhone() {
        return FAKER.numerify("+79#########");
    }
}

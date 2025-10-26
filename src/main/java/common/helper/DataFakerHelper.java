package common.helper;


import net.datafaker.Faker;

public class DataFakerHelper {
    private static Faker faker;

    public static Faker createFaker(){
        faker = new Faker();
        return faker;
    }

    public static Faker getFaker(){
        if(faker == null){
            faker = createFaker();
        }
        return faker;
    }
}

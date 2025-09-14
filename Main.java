public class Main {
    public static void main(String[] args) {
        Doner beefDoner = new Doner.Builder()
                .setSize("Large")
                .setBread("Thick")
                .setMeat("Beef")
                .setSauce("Garlic")
                .addTopping("Onion")
                .addTopping("Tomato")
                .addTopping("Pickles")
                .addExtraCheese()
                .setPrice(1800)
                .setCalories(850)
                .build();

        System.out.println(beefDoner);

        Doner chickenDoner = new Doner.Builder()
                .setSize("Medium")
                .setBread("Thin")
                .setMeat("Chicken")
                .setSauce("Spicy")
                .addTopping("Lettuce")
                .addTopping("Cucumber")
                .setPrice(1500)
                .setCalories(700)
                .build();

        System.out.println(chickenDoner);
    }
}

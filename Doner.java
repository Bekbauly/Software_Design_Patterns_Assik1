import java.util.ArrayList; 

import java.util.List; 

  

public class Doner { 

    // Principle: Single Responsibility — Doner class is only responsible for storing the final data 

    private final String size; 

    private final String bread; 

    private final String meat; 

    private final String sauce; 

    private final boolean extraCheese; 

    private final List<String> toppings; 

    private final int price; 

    private final int calories; 

  

    // Private constructor — ensures objects are created only via Builder 

    private Doner(Builder builder) { 

        this.size = builder.size; 

        this.bread = builder.bread; 

        this.meat = builder.meat; 

        this.sauce = builder.sauce; 

        this.extraCheese = builder.extraCheese; 

        this.toppings = builder.toppings; 

        this.price = builder.price; 

        this.calories = builder.calories; 

    } 

  

    @Override 

    public String toString() { 

        // Principle: clear and formatted output makes it easier to debug and read 

        return String.format( 

                "Doner[size=%s, bread=%s, meat=%s, sauce=%s, cheese=%s, toppings=%s, price=%d₸, calories=%d kcal]", 

                size, bread, meat, sauce, extraCheese, toppings, price, calories 

        ); 

    } 

  

    public static class Builder { 

        private String size; 

        private String bread = "Thin";      // Default bread 

        private String meat = "Chicken";    // Default meat 

        private String sauce = "Tomato";    // Default sauce 

        private boolean extraCheese; 

        private List<String> toppings = new ArrayList<>(); // List of vegetables or extras 

        private int price = 1000; 

        private int calories = 500; 

  

        // Principle: small and focused methods — each setter does one thing 

        public Builder setSize(String size) { 

            this.size = size; 

            return this; 

        } 

  

        public Builder setBread(String bread) { 

            this.bread = bread; 

            return this; 

        } 

  

        public Builder setMeat(String meat) { 

            this.meat = meat; 

            return this; 

        } 

  

        public Builder setSauce(String sauce) { 

            this.sauce = sauce; 

            return this; 

        } 

  

        // Extra ingredients like onion, tomato, cucumber etc. 

        public Builder addTopping(String topping) { 

            this.toppings.add(topping); 

            return this; 

        } 

  

        // Principle: instead of using a boolean flag, provide a clear method 

        public Builder addExtraCheese() { 

            this.extraCheese = true; 

            return this; 

        } 

  

        public Builder setPrice(int price) { 

            this.price = price; 

            return this; 

        } 

  

        public Builder setCalories(int calories) { 

            this.calories = calories; 

            return this; 

        } 

  

        // Final step: wrap everything up into a Doner object 

        public Doner build() { 

            return new Doner(this); 

        } 

    } 

} 

package headfirst.designpatterns.builder;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Sandwich {
    private final String bread;           // obligatoire
    private final String meat;            // optionnel
    private final String cheese;          // optionnel
    private final List<String> veggies;   // optionnel
    private final List<String> sauces;    // optionnel
    private final String size;            // optionnel

    private Sandwich(Builder b) {
        this.bread = b.bread;
        this.meat = b.meat;
        this.cheese = b.cheese;
        this.veggies = Collections.unmodifiableList(new ArrayList<>(b.veggies));
        this.sauces = Collections.unmodifiableList(new ArrayList<>(b.sauces));
        this.size = b.size;
    }

    public static Builder builder(String bread) {
        return new Builder(bread);
    }

    @Override
    public String toString() {
        return "Sandwich{" +
                "bread='" + bread + '\'' +
                ", meat='" + meat + '\'' +
                ", cheese='" + cheese + '\'' +
                ", veggies=" + veggies +
                ", sauces=" + sauces +
                ", size='" + size + '\'' +
                '}';
    }

    public static class Builder {
        private final String bread;
        private String meat;
        private String cheese;
        private final List<String> veggies = new ArrayList<>();
        private final List<String> sauces = new ArrayList<>();
        private String size;

        private Builder(String bread) {
            if (bread == null || bread.isBlank()) {
                throw new IllegalArgumentException("bread is required");
            }
            this.bread = bread;
        }

        public Builder meat(String meat) {
            this.meat = meat;
            return this;
        }

        public Builder cheese(String cheese) {
            this.cheese = cheese;
            return this;
        }

        public Builder addVeggie(String veggie) {
            if (veggie != null && !veggie.isBlank()) this.veggies.add(veggie);
            return this;
        }

        public Builder addSauce(String sauce) {
            if (sauce != null && !sauce.isBlank()) this.sauces.add(sauce);
            return this;
        }

        public Builder size(String size) {
            this.size = size;
            return this;
        }

        public Sandwich build() {
            return new Sandwich(this);
        }
    }
}

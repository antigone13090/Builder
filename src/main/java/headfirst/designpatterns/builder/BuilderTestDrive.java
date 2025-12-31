package headfirst.designpatterns.builder;

public class BuilderTestDrive {
    public static void main(String[] args) {
        Sandwich simple = Sandwich.builder("baguette").build();
        System.out.println("Simple: " + simple);

        Sandwich custom = Sandwich.builder("pain de mie")
                .meat("poulet")
                .cheese("emmental")
                .addVeggie("salade")
                .addVeggie("tomate")
                .addSauce("mayo")
                .size("XL")
                .build();
        System.out.println("Custom: " + custom);

        Sandwich veggie = Sandwich.builder("complet")
                .addVeggie("concombre")
                .addVeggie("poivron")
                .addSauce("huile d'olive")
                .build();
        System.out.println("Veggie: " + veggie);
    }
}

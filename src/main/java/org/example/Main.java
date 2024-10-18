package org.example;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;

public class Main {
    public static void main(String[] args) {


        Ingredient ardeiRosu = new Ingredient("Ardei rosu", "rosu");
        Ingredient ardeiGalben = new Ingredient("Ardei galben", "rosu");
        Ingredient cotletPorc = new Ingredient("Cotlet porc");
        Ingredient ceapaRosie = new Ingredient("Ceapa", "rosie");
        Ingredient ceapaGalbena = new Ingredient("Ceapa", "galbena");
        Ingredient morcov = new Ingredient("Morvoc");
        Ingredient usturoi = new Ingredient("Usturoi");
        Ingredient unt = new Ingredient("Unt");
        Ingredient zaharBrun = new Ingredient("Zahar Brun");
        Ingredient rozmarin = new Ingredient("Rozmarin");
        Ingredient cimbru = new Ingredient("Cimbru");

        RecipeIngredient CotletPorcCuptorArdeiRosu = new RecipeIngredient(ardeiRosu, 1.0, 2.0, 1.0);
        RecipeIngredient CotletPorcCuptorArdeiGalben = new RecipeIngredient(ardeiGalben, 1.0, 2.0, 1.0);
        RecipeIngredient CotletPorcCuptorCotlet = new RecipeIngredient(cotletPorc, 500.0, 1000.0, 500.0);
        RecipeIngredient CotletPorcCuptorCeapaGalbena = new RecipeIngredient(ceapaGalbena, 1.0, 2.0, 1.0);
        RecipeIngredient CotletPorcCuptorMorcov = new RecipeIngredient(morcov, 1.0, 2.0, 1.0);
        RecipeIngredient CotletPorcCuptorUsturoi = new RecipeIngredient(usturoi, 3.0, 10.0, 6.0);
        RecipeIngredient CotletPorcCuptorUnt = new RecipeIngredient(unt, 40.0, 60.0, 40.0);
        RecipeIngredient CotletPorcCuptorZaharBrun = new RecipeIngredient(zaharBrun, 1.0, 2.0, 1.0);
        RecipeIngredient CotletPorcCuptorRozmarin = new RecipeIngredient(rozmarin, 1.0, 2.0, 1.0);
        RecipeIngredient CotletPorcCuptorCimbru = new RecipeIngredient(cimbru, 1.0, 2.0, 1.0);


        ArrayList<RecipeIngredient> ListaCotletPorc = new ArrayList<>();
        ListaCotletPorc.add(CotletPorcCuptorArdeiRosu);
        ListaCotletPorc.add(CotletPorcCuptorArdeiGalben);
        ListaCotletPorc.add(CotletPorcCuptorArdeiGalben);
        ListaCotletPorc.add(CotletPorcCuptorCotlet);
        ListaCotletPorc.add(CotletPorcCuptorCeapaGalbena);
        ListaCotletPorc.add(CotletPorcCuptorMorcov);
        ListaCotletPorc.add(CotletPorcCuptorUsturoi);
        ListaCotletPorc.add(CotletPorcCuptorUnt);
        ListaCotletPorc.add(CotletPorcCuptorZaharBrun);
        ListaCotletPorc.add(CotletPorcCuptorRozmarin);
        ListaCotletPorc.add(CotletPorcCuptorCimbru);
     //   System.out.println(ListaCotletPorc);

        Utensil tavaCuptor = new Utensil("Tava mica cuptor");
        Utensil tigaie30 = new Utensil("Tigaie 30cm");

ArrayList<Utensil> UtensilCotletPorc = new ArrayList<>();
        UtensilCotletPorc.add(tavaCuptor);
        UtensilCotletPorc.add(tigaie30);
    //    System.out.println(UtensilCotletPorc);
Step step1 = new Step(1,"Pune cimbru, rozmarin si usturoi peste cotlet");
        Step step2 = new Step(2,"Pune cimbru, rozmarin si usturoi peste cotlet");
        ArrayList<Step>  StepsCotlet = new ArrayList<>();
        StepsCotlet.add(step1);
        StepsCotlet.add(step2);
 //       System.out.println(StepsCotlet);
        Recipe cotletDePorcLegumeCaramelizate =new Recipe("Cotlet de porc cu legume caramelizate",
                ListaCotletPorc,
                UtensilCotletPorc, StepsCotlet,"no other", Duration.ofMinutes(10L),Duration.ofMinutes(10L),true);
   //     System.out.println(cotletDePorcLegumeCaramelizate);

System.out.println(cotletDePorcLegumeCaramelizate);

  //      System.out.println(cotletDePorcLegumeCaramelizate.ingredients);
    //   System.out.println(cotletDePorcLegumeCaramelizate.name);

      //  System.out.println(Stream.of(cotletDePorcLegumeCaramelizate.ingredients.get(1)));
   //  System.out.println(Stream.of(cotletDePorcLegumeCaramelizate.ingredients.get(2)));

       // Stream<ArrayList<RecipeIngredient>> s =Stream.of(cotletDePorcLegumeCaramelizate.ingredients);
       // System.out.println(s);
 //      static <ArrayList<RecipeIngredient> listOfIngredientsByRecipe(List<Recipe>){
           return;
   //     };

        /**
         *  static String nameOfOldest(List<Person> persons) {
         *         return persons.stream()
         *                 .max(Comparator.comparing(Person::getAge))
         *                 .map(Person::getName)
         *                 .orElse("NONE");
         *     }
          */

    }


}
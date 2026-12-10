import java.util.Scanner;

public class Menu
{
    public static void main(String[] args)
    {
        Scanner scanner = new Scanner(System.in);
        RecipeBook book = new RecipeBook();

        int choice = -1;

        while (choice != 0)
        {
            System.out.println("\n===== RECIPE BOOK =====");
            System.out.println("1. Display all recipes");
            System.out.println("2. Display by category");
            System.out.println("3. Search for a recipe");
            System.out.println("4. Search by ingredient");
            System.out.println("5. Display quick recipes");
            System.out.println("6. Suggest a recipe");
            System.out.println("7. Add a recipe");
            System.out.println("8. Remove a recipe");
            System.out.println("9. Display statistics");
            System.out.println("10. Modify special attributes");
            System.out.println("0. Exit");

            System.out.print("Enter your choice: ");
            choice = scanner.nextInt();
            scanner.nextLine();

            if (choice == 1)
            {
                book.displayAllRecipes();
            }
            else if (choice == 2)
            {
                System.out.print("Enter category: ");
                book.displayByCategory(scanner.nextLine());
            }
            else if (choice == 3)
            {
                System.out.print("Enter title: ");
                Recipe recipe = book.searchRecipe(scanner.nextLine());

                if (recipe != null)
                {
                    recipe.displayRecipe();
                }
                else
                {
                    System.out.println("Recipe not found.");
                }
            }
            else if (choice == 4)
            {
                System.out.print("Enter ingredient: ");
                book.searchByIngredient(scanner.nextLine());
            }
            else if (choice == 5)
            {
                System.out.print("Enter maximum time: ");
                book.displayQuickRecipes(scanner.nextInt());
                scanner.nextLine();
            }
            else if (choice == 6)
            {
                System.out.print("Enter category: ");
                Recipe recipe = book.suggestRecipe(scanner.nextLine());

                if (recipe != null)
                {
                    recipe.displayRecipe();
                }
                else
                {
                    System.out.println("No recipe found.");
                }
            }
            else if (choice == 7)
            {
                System.out.print("Enter title: ");
                String title = scanner.nextLine();

                System.out.print("Enter preparation time: ");
                int time = scanner.nextInt();
                scanner.nextLine();

                System.out.print("Enter instructions: ");
                String instructions = scanner.nextLine();

                System.out.print("Enter category: ");
                String category = scanner.nextLine();

                System.out.print("Enter ingredients separated by commas: ");
                String[] ingredients = scanner.nextLine().split(",");

                book.addRecipe(title, time, instructions,
                               category, ingredients);
            }
            else if (choice == 8)
            {
                System.out.print("Enter title: ");

                if (book.removeRecipe(scanner.nextLine()))
                {
                    book.setRecipes(book.getRecipes());
                    System.out.println("Recipe removed.");
                }
                else
                {
                    System.out.println("Recipe not found.");
                }
            }
            else if (choice == 9)
            {
                book.displayStatistics();
            }
            else if (choice == 10)
            {
                System.out.print("Enter recipe title: ");
                Recipe recipe = book.searchRecipe(scanner.nextLine());

                if (recipe instanceof Breakfast)
                {
                    Breakfast b = (Breakfast) recipe;

                    System.out.println("Quick preparation: "
                                       + b.isQuickPreparation());

                    System.out.print("Quick preparation (true/false): ");
                    b.setQuickPreparation(scanner.nextBoolean());
                    scanner.nextLine();
                }
                else if (recipe instanceof Dinner)
                {
                    Dinner d = (Dinner) recipe;

                    System.out.println("Current servings: "
                                       + d.getNumberOfServings());

                    System.out.print("Enter number of servings: ");
                    d.setNumberOfServings(scanner.nextInt());
                    scanner.nextLine();
                }
                else if (recipe instanceof lunch)
                {
                    lunch l = (lunch) recipe;

                    System.out.println("Portable: " + l.isPortable());

                    System.out.print("Portable (true/false): ");
                    l.setPortable(scanner.nextBoolean());
                    scanner.nextLine();
                }
                else if (recipe instanceof dessert)
                {
                    dessert d = (dessert) recipe;

                    System.out.println("Requires refrigeration: "
                                       + d.requiresRefrigeration());

                    System.out.print("Refrigeration (true/false): ");
                    d.setRequiresRefrigeration(scanner.nextBoolean());
                    scanner.nextLine();
                }
                else
                {
                    System.out.println("No special attributes found.");
                }
            }
            else if (choice == 0)
            {
                System.out.println("Goodbye!");
            }
            else
            {
                System.out.println("Invalid choice.");
            }
        }

        scanner.close();
    }
}
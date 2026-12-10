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
            System.out.println("\n===== RECIPE BOOK MENU =====");
            System.out.println("1. Display all recipes");
            System.out.println("2. Display recipes by category");
            System.out.println("3. Search for a recipe");
            System.out.println("4. Search by ingredient");
            System.out.println("5. Display quick recipes");
            System.out.println("6. Suggest a random recipe");
            System.out.println("7. Add a recipe");
            System.out.println("8. Remove a recipe");
            System.out.println("9. Display statistics");
            System.out.println("0. Exit");

            System.out.print("Enter your choice: ");
             choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice)
            {
                case 1:
                    book.displayAllRecipes();
                    break;

                case 2:
                    System.out.print("Enter category: ");
                    String category = scanner.nextLine();

                    book.displayByCategory(category);
                    break;

                case 3:
                    System.out.print("Enter recipe title: ");
                    String title = scanner.nextLine();

                    Recipe recipe = book.searchRecipe(title);

                    if (recipe != null)
                    {
                        recipe.displayRecipe();
                    }
                    else
                    {
                        System.out.println("Recipe not found.");
                    }
                    break;

                case 4:
                    System.out.print("Enter ingredient: ");
                    String ingredient = scanner.nextLine();

                    book.searchByIngredient(ingredient);
                    break;

                case 5:
                    System.out.print("Enter maximum preparation time: ");
                    int maxTime = scanner.nextInt();
                    scanner.nextLine();

                    book.displayQuickRecipes(maxTime);
                    break;

                case 6:
                    System.out.print("Enter category: ");
                    String selectedCategory = scanner.nextLine();

                    Recipe suggestion = 
                        book.suggestRecipe(selectedCategory);

                    if (suggestion != null)
                    {
                        suggestion.displayRecipe();
                    }
                    else
                    {
                        System.out.println("No recipe found.");
                    }
                    break;

                case 7:
                    System.out.print("Enter recipe title: ");
                    String newTitle = scanner.nextLine();

                    System.out.print("Enter preparation time: ");
                    int time = scanner.nextInt();
                    scanner.nextLine();

                    System.out.print("Enter instructions: ");
                    String instructions = scanner.nextLine();

                    System.out.print("Enter category: ");
                    String newCategory = scanner.nextLine();

                    System.out.print("Enter ingredients separated by commas: ");
                    String[] ingredients = 
                        scanner.nextLine().split(",\\s*");

                    book.addRecipe(newTitle, time, instructions,
                                   newCategory, ingredients);

                    System.out.println("Recipe added successfully.");
                    break;

                case 8:
                    System.out.print("Enter recipe title to remove: ");
                    String removeTitle = scanner.nextLine();

                    if (book.removeRecipe(removeTitle))
                    {
                        book.setRecipes(book.getRecipes());
                        System.out.println("Recipe removed.");
                    }
                    else
                    {
                        System.out.println("Recipe not found.");
                    }
                    break;

                case 9:
                    book.displayStatistics();
                    break;

                case 0:
                    System.out.println("Thank you for using Recipe Book!");
                    break;

                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }

        scanner.close();
    }
}
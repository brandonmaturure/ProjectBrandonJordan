------------------------------------------------------------------------
This is the project README file. Here, you should describe your project.
Tell the reader (someone who does not know anything about this project)
all they need to know. The comments should usually include at least:
------------------------------------------------------------------------

Recipe Class

Recipe()  Initializes a recipe with its basic information.
displayRecipe()  Displays all recipe information.
getTitle() Returns the recipe's title.
getIngredients() Returns the list of ingredients.
getpreparationtime() Returns the preparation time.
getInstructions() Returns the cooking instructions.
addIngredient() Adds an ingredient to the recipe.
getRecipeDetails() Returns the recipe information as a String.
getCategory() Returns the recipe's category.
setCategory() Changes the recipe's category.

RecipeBook Class

RecipeBook() Initializes the ArrayLists and loads predefined recipes.
addRecipe() (with ingredients)  Creates and adds a recipe to the appropriate lists.
addRecipe() (without ingredients)  Adds a recipe without ingredients to the main list.
getRecipes() Returns all recipes.
setRecipes() Replaces the recipe list and updates the category lists.
toString() Returns the total number of recipes as a String.
equals() Compares two RecipeBook objects.
getBreakfastRecipes() Returns all breakfast recipes.
getLunchRecipes() Returns all lunch recipes.
getDinnerRecipes()  Returns all dinner recipes.
getDessertRecipes()  Returns all dessert recipes.
removeRecipe() Removes a recipe from the main list by its title.
loadRecipes()  Loads ten predefined recipes.
searchRecipe()  Searches for a recipe by its title.
displayAllRecipes()  Displays all recipes.
filterByCategory() Returns recipes matching a specific category.
suggestRecipe() Returns a random recipe from a selected category.
displayByCategory() Displays recipes from a selected category.
searchByIngredient()  Displays recipes containing a specific ingredient.
displayQuickRecipes() Displays recipes within a maximum preparation time.
displayStatistics()  Displays the number of recipes in each category and in total.

 Breakfast Class

Breakfast() Initializes a breakfast recipe using the parent constructor.
showAllRecipes()  Displays all breakfast recipes from the recipe book.
getCategory() Returns "Breakfast".
isQuickPreparation()  Returns whether the recipe is marked as quick to prepare.
setQuickPreparation()  Updates the quick preparation attribute.
equals()  Compares two Breakfast objects.

 lunch Class

lunch()  Initializes a lunch recipe using the parent constructor.
showAllRecipes()  Displays all lunch recipes from the recipe book.
getCategory() Returns "Lunch".
isPortable()  Returns whether the meal is portable.
equals() Compares two lunch objects.

Dinner Class

Dinner()  Initializes a dinner recipe using the parent constructor.
getCategory()  Returns "Dinner".
setNumberOfServings()  Updates the number of servings.
equals() Compares two Dinner objects.

dessert Class

dessert()  Initializes a dessert recipe using the parent constructor.
getCategory()  Returns "Dessert".
requiresRefrigeration()  Returns whether the dessert requires refrigeration.
showAllRecipes()  Displays all dessert recipes from the recipe book.
equals()  Compares two dessert objects.

 RecipeBookTest Class

testAddRecipe()  Verifies that an added recipe can be found.
testSearchRecipe()  Verifies that an existing recipe can be found.
testRemoveRecipe()  Verifies that a recipe is removed from the main list.
testFilterByCategory()  Verifies that filtering returns the correct number of dinner recipes.

 BreakfastTest Class

testConstructor() Verifies that the constructor initializes the title correctly.
testGetCategory()  Verifies that the category is "Breakfast".
testQuickPreparation()  Verifies the initial quick preparation value.
testSetter()  Verifies that the quick preparation attribute can be modified.

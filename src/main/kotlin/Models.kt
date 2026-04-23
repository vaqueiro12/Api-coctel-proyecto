import kotlinx.serialization.Serializable

@Serializable
data class CocktailResponse(
    val drinks: List<Drink>?
)

@Serializable
data class Drink(
    val idDrink: String,
    val strDrink: String,
    val strDrinkThumb: String,
    val strIngredient1: String? = null,
    val strIngredient2: String? = null,
    val strIngredient3: String? = null,
    val strIngredient4: String? = null,
    val strIngredient5: String? = null,
    val strMeasure1: String? = null,
    val strMeasure2: String? = null,
    val strMeasure3: String? = null,
    val strMeasure4: String? = null,
    val strMeasure5: String? = null
) {
    fun getIngredients(): List<String> {
        val ingredients = mutableListOf<String>()
        val addIngredient = { ing: String?, measure: String? ->
            if (!ing.isNullOrBlank()) {
                val m = measure?.trim() ?: ""
                ingredients.add(if (m.isNotEmpty()) "$m $ing" else ing)
            }
        }
        addIngredient(strIngredient1, strMeasure1)
        addIngredient(strIngredient2, strMeasure2)
        addIngredient(strIngredient3, strMeasure3)
        addIngredient(strIngredient4, strMeasure4)
        addIngredient(strIngredient5, strMeasure5)
        return ingredients
    }
}

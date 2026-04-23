import kotlinx.browser.document
import kotlinx.browser.window
import kotlinx.coroutines.MainScope
import kotlinx.coroutines.await
import kotlinx.coroutines.launch
import kotlinx.serialization.json.Json
import org.w3c.dom.Element
import org.w3c.dom.HTMLDivElement

val jsonSerializer = Json { ignoreUnknownKeys = true }

fun main() {
    window.onload = {
        fetchCocktails()
    }
}

fun fetchCocktails() {
    MainScope().launch {
        try {
            val response = window.fetch("https://www.thecocktaildb.com/api/json/v1/1/search.php?i=vodka").await()
            if (response.ok) {
                val text = response.text().await()
                val cocktailResponse = jsonSerializer.decodeFromString<CocktailResponse>(text)
                renderCocktails(cocktailResponse.drinks)
            } else {
                showError("Error al obtener los datos de la API: ${response.status}")
            }
        } catch (e: Exception) {
            showError("Excepción al cargar los cócteles: ${e.message}")
        }
    }
}

fun renderCocktails(drinks: List<Drink>?) {
    val loading = document.getElementById("loading")
    val grid = document.getElementById("cocktail-grid")
    
    loading?.classList?.add("hidden")
    
    if (drinks.isNullOrEmpty()) {
        showError("No se encontraron cócteles.")
        return
    }
    
    grid?.classList?.remove("hidden")
    
    drinks.forEach { drink ->
        val card = createCocktailCard(drink)
        grid?.appendChild(card)
    }
}

fun createCocktailCard(drink: Drink): Element {
    val card = document.createElement("div") as HTMLDivElement
    card.className = "card"
    
    val img = document.createElement("img")
    img.setAttribute("src", drink.strDrinkThumb)
    img.setAttribute("alt", drink.strDrink)
    
    val content = document.createElement("div")
    content.className = "card-content"
    
    val title = document.createElement("h2")
    title.className = "card-title"
    title.textContent = drink.strDrink
    
    val ingTitle = document.createElement("div")
    ingTitle.className = "ingredients-title"
    ingTitle.textContent = "Ingredientes:"
    
    val list = document.createElement("ul")
    list.className = "ingredients-list"
    
    drink.getIngredients().forEach { ingredient ->
        val li = document.createElement("li")
        li.textContent = ingredient
        list.appendChild(li)
    }
    
    content.appendChild(title)
    content.appendChild(ingTitle)
    content.appendChild(list)
    
    card.appendChild(img)
    card.appendChild(content)
    
    return card
}

fun showError(message: String) {
    val loading = document.getElementById("loading")
    val errorDiv = document.getElementById("error-message")
    
    loading?.classList?.add("hidden")
    errorDiv?.classList?.remove("hidden")
    errorDiv?.textContent = message
}

package udg.cuvalles.app.retrofit

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch

class PostViewModel : ViewModel() {

    var postsState by mutableStateOf<List<DataPost>>(emptyList())
        private set

    var isLoading by mutableStateOf(false)
        private set

    var errorMessage by mutableStateOf<String?>(null)
        private set

    init {
        fetchPosts()
    }

    fun fetchPosts() {
        viewModelScope.launch {
            isLoading = true
            errorMessage = null
            try {
                postsState = ApiService.instance.getPosts()
            } catch (e: Exception) {
                errorMessage = e.localizedMessage ?: "Error de conexión"
                e.printStackTrace()
            } finally {
                isLoading = false
            }
        }
    }
}
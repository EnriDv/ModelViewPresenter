// Archivo: ui/main/MainActivity.kt
package com.example.modelviewpresenter.ui.main

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
// import com.example.modelviewpresenter.data.repository.UserRepository
import UserRepository
import com.example.modelviewpresenter.ui.main.composables.MainScreen
import com.example.modelviewpresenter.ui.theme.ModelViewPresenterTheme

class MainActivity : ComponentActivity(), MainContract.View {

    private lateinit var presenter: MainContract.Presenter

    private val userName = mutableStateOf("Cargando...")
    private val userStatus = mutableStateOf("Estado: ...")
    private val isLoading = mutableStateOf(false)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // 1. Inicializar el Modelo y el Presentador
        val repository = UserRepository()
        presenter = MainPresenter(this, repository)

        setContent {
            ModelViewPresenterTheme {
                // 2. Pasamos los estados al Composable
                MainScreen(
                    name = userName.value,
                    status = userStatus.value,
                    isLoading = isLoading.value,
                    onUpdateClicked = {
                        // 3. La Vista informa al Presentador
                        presenter.onUpdateButtonClicked()
                    }
                )
            }
        }

        // 4. Iniciar la carga de datos (Caso de Uso 1)
        presenter.loadData()
    }

    // El Presentador ordena y la Vista actualiza su estado.

    override fun showUserName(name: String) {
        userName.value = name
    }

    override fun showUserStatus(status: String) {
        userStatus.value = "Estado: $status"
    }

    override fun showLoading() {
        isLoading.value = true
    }

    override fun hideLoading() {
        isLoading.value = false
    }

    override fun showError(message: String) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show()
    }

    override fun onDestroy() {
        presenter.onDestroy()
        super.onDestroy()
    }
}
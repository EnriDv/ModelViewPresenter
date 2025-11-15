package com.example.modelviewpresenter.ui.main

import UserRepository
class MainPresenter(
    private var view: MainContract.View?,
    private val repository: UserRepository
) : MainContract.Presenter {

    override fun loadData() {
        view?.showLoading()

        try {
            val user = repository.getUser()
            view?.showUserName(user.name)
            view?.showUserStatus(user.status)
        } catch (e: Exception) {
            view?.showError("Error al cargar datos")
        }

        view?.hideLoading()
    }

    override fun onUpdateButtonClicked() {
        view?.showLoading()

        val updatedUser = repository.updateUserStatus()

        view?.showUserStatus(updatedUser.status)

        view?.hideLoading()
    }

    override fun onDestroy() {
        view = null
    }
}
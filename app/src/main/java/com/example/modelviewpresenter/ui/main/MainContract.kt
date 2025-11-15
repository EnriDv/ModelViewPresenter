
interface MainContract {
    // Lo que la Vista (Activity) DEBE implementar.
    interface View {
        fun showUserName(name: String)
        fun showUserStatus(status: String)
        fun showLoading()
        fun hideLoading()
        fun showError(message: String)
    }


    // Lo que el Presentador DEBE implementar.
    interface Presenter {
        fun loadData()
        fun onUpdateButtonClicked()
        fun onDestroy()
    }
}
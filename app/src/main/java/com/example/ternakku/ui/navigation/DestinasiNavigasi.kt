package com.example.ternakku.ui.navigation

interface DestinasiNavigasi {
    val route: String
    val title: String
}

object DestinasiLogin : DestinasiNavigasi {
    override val route = "login"
    override val title = "Masuk TernakKU"
}

object DestinasiRegister : DestinasiNavigasi {
    override val route = "register"
    override val title = "Daftar Akun"
}

object DestinasiHome : DestinasiNavigasi {
    override val route = "home"
    override val title = "Katalog TernakKU"
}

object DestinasiEntry : DestinasiNavigasi {
    override val route = "entry"
    override val title = "Tambah Hewan"
}

object DestinasiDetail : DestinasiNavigasi {
    override val route = "detail"
    override val title = "Detail Hewan"
    const val HEWAN_ID_ARG = "hewanId"
    val routeWithArgs = "$route/{$HEWAN_ID_ARG}"
}

object DestinasiEdit : DestinasiNavigasi {
    override val route = "edit"
    override val title = "Edit Hewan"
    const val HEWAN_ID_ARG = "hewanId"
    val routeWithArgs = "$route/{$HEWAN_ID_ARG}"
}
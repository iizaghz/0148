package com.example.ternakku.uicontroller.route

object DestinasiDetail : DestinasiNavigasi {
    override val route = "detail"
    override val titleRes = "Detail Ternak"

    const val itemIdArg = "id"

    val routeWithArgs = "$route/{$itemIdArg}"
}
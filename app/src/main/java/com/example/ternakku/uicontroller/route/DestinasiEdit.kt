package com.example.ternakku.uicontroller.route

object DestinasiEdit : DestinasiNavigasi {
    override val route = "edit"
    override val titleRes = "Edit Ternak"

    const val itemIdArg = "id"

    val routeWithArgs = "$route/{$itemIdArg}"
}
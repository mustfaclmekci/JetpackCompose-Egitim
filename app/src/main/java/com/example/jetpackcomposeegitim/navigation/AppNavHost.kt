package com.example.jetpackcompose.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.jetpackcompose.ui.notes.NotesScreen
import com.example.jetpackcompose.ui.notesdetail.NoteDetailScreen
import com.example.jetpackcomposeegitim.ui.noteadd.NoteAddScreen

@Composable
fun AppNavHost(
    modifier: Modifier = Modifier,
    navController: NavHostController,
    startDestination: String = NavigatioItem.Note.route // uygulama ilk hangi sayfayla başlasın
) {

    NavHost(
        modifier = modifier,
        navController = navController,
        startDestination = startDestination
    ) {
        composable(NavigatioItem.Note.route) {
            //notun üstüne basınca detay kısmını açmak icin composable
            NotesScreen(onClickDetail = { id ->
                navController.navigate("${NavigatioItem.NoteDetail.route}/$id")
            },
                // artı butonuna basınca not ekleme ekranına gider
                onClickAdd = {
                    navController.navigate((NavigatioItem.NoteAdd.route))
                })
        }
        //not kayıt ettikten sonra notlar sayfasına dönmek için
        composable(NavigatioItem.NoteAdd.route) {
            NoteAddScreen(
                navigateHome =  {
                    navController.navigate(NavigatioItem.Note.route)
                }
            )
        }
        // not detay ekranı id ile yönlendirme yapılır
        composable("${NavigatioItem.NoteDetail.route}/{id}") {
            val id = it.arguments?.getString("id")?.toIntOrNull() ?: -1
            NoteDetailScreen(id = id)
        }

    }
}
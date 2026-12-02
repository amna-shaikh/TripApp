package com.example.shared



import androidx.compose.ui.window.ComposeUIViewController
import platform.UIKit.UIViewController

//fun TodoScreenViewController(repository: TodoRepository): UIViewController {
//    return ComposeUIViewController(
//
//    ) {
//        TodoScreen(repository = repository)
//    }
//}


fun TodoScreenViewController(repository: TodoRepository): UIViewController {
    return ComposeUIViewController {
        TodoScreen(repository = repository)
    }
}
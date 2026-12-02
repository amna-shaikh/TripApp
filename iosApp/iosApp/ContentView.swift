//
//  ContentView.swift
//  iosApp
//
//  Created by Amna Shaikh on 19/01/2026.
//

import SwiftUI

import sharedKit


struct ContentView: View {
    // Database singleton

    var body: some View {
        TodoAppView()
            .ignoresSafeArea(.all)
    }
}


struct TodoAppView: UIViewControllerRepresentable {
    func makeUIViewController(context: Context) -> UIViewController {
        // Database banao
        let dbBuilder = Database_iosKt.getDatabaseBuilder()
        let database = DatabaseKt.getRoomDatabase(builder: dbBuilder)

        // Repository banao
        let repository = TodoRepository(database: database)

        // Compose UI return karo
        return TodoScreenViewControllerKt.TodoScreenViewController(repository: repository)
    }

    func updateUIViewController(_ uiViewController: UIViewController, context: Context) {
        // No updates needed
    }
}

struct ComposeView: UIViewControllerRepresentable {
    let database: AppDatabase

    func makeUIViewController(context: Context) -> UIViewController {
        let repository = TodoRepository(database: database)

        return TodoScreenViewControllerKt.TodoScreenViewController(
            repository: repository
        )
    }

    func updateUIViewController(_ uiViewController: UIViewController, context: Context) {}
}


//
// struct ComposeView: UIViewControllerRepresentable {
//     func makeUIViewController(context: Context) -> UIViewController {
//         MainViewControllerKt.MainViewController()
//     }
//     func updateUIViewController(_ uiViewController: UIViewController, context: Context) {}
// }

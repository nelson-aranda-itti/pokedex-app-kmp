import SwiftUI
import Shared

@main struct iOSApp: App {
    
    init() {
        KoinHelperKt.startKoinIos()
    }

    var body: some Scene {
        WindowGroup {
            ContentView()
        }
    }
}
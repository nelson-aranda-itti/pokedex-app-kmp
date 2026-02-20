import Foundation
import Shared

class PokemonListViewModel: ObservableObject {
    private let viewModel: Shared.PokemonListViewModel
    private let flowHelper: FlowHelper
    private var scope: Closeable? = nil

    @Published var state: PokemonListUiState

    init() {
        self.viewModel = KoinHelper().getPokemonListViewModel()
        self.flowHelper = FlowHelper()
        self.state = PokemonListUiState(isLoading: true, pokemons: [], error: nil)
        
        self.scope = self.flowHelper.observeListState(viewModel: viewModel) { [weak self] state in
            self?.state = state
        }
    }

    deinit {
        scope?.close()
    }
}

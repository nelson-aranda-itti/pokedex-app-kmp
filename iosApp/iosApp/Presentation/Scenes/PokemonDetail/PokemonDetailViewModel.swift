import Foundation
import Shared

class PokemonDetailViewModel: ObservableObject {
    private let viewModel: Shared.PokemonDetailViewModel
    private let flowHelper: FlowHelper
    private var scope: Closeable? = nil

    @Published var state: PokemonDetailUiState

    init() {
        self.viewModel = KoinHelper().getPokemonDetailViewModel()
        self.flowHelper = FlowHelper()
        self.state = PokemonDetailUiState(isLoading: true, pokemon: nil, error: nil)
        
        self.scope = self.flowHelper.observeDetailState(viewModel: viewModel) { [weak self] state in
            self?.state = state
        }
    }

    func loadPokemon(id: Int32) {
        viewModel.loadPokemon(id: id)
    }

    deinit {
        scope?.close()
    }
}

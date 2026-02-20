import SwiftUI
import Shared

struct PokemonListView: View {
    @StateObject private var viewModel = PokemonListViewModel()

    var body: some View {
        NavigationView {
            Group {
                if viewModel.state.isLoading {
                    ProgressView("Loading...")
                } else if let error = viewModel.state.error {
                    Text("Error: \(error)")
                        .foregroundColor(.red)
                } else {
                    List(viewModel.state.pokemons as? [Pokemon] ?? [], id: \.id) { pokemon in
                        NavigationLink(destination: PokemonDetailView(pokemonId: pokemon.id)) {
                            PokemonRow(pokemon: pokemon)
                        }
                    }
                }
            }
            .navigationTitle("Pokedex")
        }
    }
}

struct PokemonRow: View {
    let pokemon: Pokemon

    var body: some View {
        HStack {
            AsyncImage(url: URL(string: pokemon.imageUrl)) { phase in
                switch phase {
                case .empty:
                    ProgressView()
                case .success(let image):
                    image.resizable()
                         .aspectRatio(contentMode: .fill)
                case .failure:
                    Image(systemName: "photo")
                @unknown default:
                    EmptyView()
                }
            }
            .frame(width: 60, height: 60)
            .clipShape(Circle())
            
            VStack(alignment: .leading) {
                Text("#\(pokemon.id)")
                    .font(.caption)
                    .foregroundColor(.secondary)
                Text(pokemon.name)
                    .font(.headline)
            }
        }
    }
}

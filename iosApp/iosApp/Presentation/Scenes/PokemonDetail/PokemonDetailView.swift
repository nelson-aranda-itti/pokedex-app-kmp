import SwiftUI
import Shared

struct PokemonDetailView: View {
    let pokemonId: Int32
    @StateObject private var viewModel = PokemonDetailViewModel()

    var body: some View {
        VStack {
            if viewModel.state.isLoading {
                ProgressView()
            } else if let error = viewModel.state.error {
                Text(error)
                    .foregroundColor(.red)
            } else if let pokemon = viewModel.state.pokemon {
                ScrollView {
                    VStack(spacing: 20) {
                        AsyncImage(url: URL(string: "https://raw.githubusercontent.com/PokeAPI/sprites/master/sprites/pokemon/other/official-artwork/\(pokemon.id).png")) { phase in
                            switch phase {
                            case .success(let image):
                                image.resizable()
                                     .aspectRatio(contentMode: .fit)
                            case .failure:
                                Image(systemName: "photo")
                                     .resizable()
                                     .aspectRatio(contentMode: .fit)
                                     .foregroundColor(.gray)
                            case .empty:
                                ProgressView()
                            @unknown default:
                                EmptyView()
                            }
                        }
                        .frame(height: 300)
                        .background(Color.gray.opacity(0.1))
                        .cornerRadius(20)

                        Text(pokemon.name)
                            .font(.largeTitle)
                            .bold()

                        HStack(spacing: 40) {
                            VStack {
                                Text("Height")
                                    .font(.caption)
                                    .foregroundColor(.secondary)
                                Text("\(pokemon.height)")
                                    .font(.title2)
                                    .bold()
                            }
                            VStack {
                                Text("Weight")
                                    .font(.caption)
                                    .foregroundColor(.secondary)
                                Text("\(pokemon.weight)")
                                    .font(.title2)
                                    .bold()
                            }
                        }
                        .padding()
                        .background(Color.gray.opacity(0.1))
                        .cornerRadius(15)
                        
                        VStack(alignment: .leading) {
                            Text("Types")
                                .font(.headline)
                                .padding(.bottom, 5)

                            HStack {
                                ForEach(pokemon.types as? [String] ?? [], id: \.self) { type in
                                    Text(type)
                                        .padding(.horizontal, 15)
                                        .padding(.vertical, 8)
                                        .background(Color.blue)
                                        .foregroundColor(.white)
                                        .cornerRadius(20)
                                }
                            }
                        }
                        .frame(maxWidth: .infinity, alignment: .leading)
                    }
                    .padding()
                }
            }
        }
        .onAppear {
            viewModel.loadPokemon(id: pokemonId)
        }
        .navigationTitle(viewModel.state.pokemon?.name ?? "Details")
        .navigationBarTitleDisplayMode(.inline)
    }
}

/**
 * Classe principal do sistema de streaming de músicas.
 * Demonstra herança, super, overriding e overloading.
 */
public class StreamingMusica {

    public static void main(String[] args) {

        System.out.println("╔══════════════════════════════════════════╗");
        System.out.println("║     🎵 SISTEMA DE STREAMING DE MÚSICA    ║");
        System.out.println("╚══════════════════════════════════════════╝\n");

        // ─── Criando músicas ───────────────────────────────────────────
        Musica m1 = new Musica("Bohemian Rhapsody", "Queen", "A Night at the Opera", 354);
        Musica m2 = new Musica("Stairway to Heaven", "Led Zeppelin", "Led Zeppelin IV", 482);
        Musica m3 = new Musica("Hotel California", "Eagles", "Hotel California", 391);
        Musica m4 = new Musica("Smells Like Teen Spirit", "Nirvana", "Nevermind", 301);
        Musica m5 = new Musica("Shape of You", "Ed Sheeran", "Divide", 234);

        System.out.println("═══ Músicas disponíveis no catálogo: ═══");
        m1.exibir();
        m2.exibir();
        m3.exibir();
        m4.exibir(true);   // overloading: exibir com álbum
        m5.exibir(false);  // overloading: exibir sem álbum

        // ─── Criando usuário Free ──────────────────────────────────────
        System.out.println("\n═══ USUÁRIO FREE ═══");
        UsuarioFree free = new UsuarioFree("João Silva", "joao@email.com", "senha123");
        System.out.println(free.toString());

        // Criando playlists (limite de 3 para Free)
        System.out.println("\n→ Criando playlists para o usuário Free:");
        free.criarPlaylist("Meu Rock Favorito");
        free.criarPlaylist("Relaxar");
        free.criarPlaylist("Academia");
        free.criarPlaylist("Quarta playlist"); // deve ser bloqueado

        // Adicionando músicas às playlists
        System.out.println("\n→ Adicionando músicas às playlists:");
        free.adicionarMusicaPlaylist(0, m1);
        free.adicionarMusicaPlaylist(0, m2);
        free.adicionarMusicaPlaylist(1, m3);
        free.adicionarMusicaPlaylist(2, m4);

        // Anúncios ao ouvir músicas (funcionalidade Free)
        System.out.println("\n→ Ouvindo músicas (com anúncios):");
        free.exibirAnuncio();
        m1.exibir();
        free.exibirAnuncio();
        m3.exibir();

        // Exibindo playlists do Free
        System.out.println("\n→ Playlists do usuário Free:");
        free.exibirPlaylists();

        // Menu Free (overriding de exibirMenu)
        System.out.println("\n→ Menu do usuário Free:");
        free.exibirMenu();

        // ─── Criando usuário Premium ───────────────────────────────────
        System.out.println("\n\n═══ USUÁRIO PREMIUM ═══");
        UsuarioPremium premium = new UsuarioPremium("Maria Santos", "maria@email.com", "senhaSegura456");
        System.out.println(premium.toString());

        // Criando playlists sem limite
        System.out.println("\n→ Criando playlists para o usuário Premium (sem limite):");
        premium.criarPlaylist("Anos 70");
        premium.criarPlaylist("Anos 80");
        premium.criarPlaylist("Pop Internacional");
        premium.criarPlaylist("Para Estudar");

        // Adicionando músicas
        System.out.println("\n→ Adicionando músicas:");
        premium.adicionarMusicaPlaylist(0, m1);
        premium.adicionarMusicaPlaylist(0, m2);
        premium.adicionarMusicaPlaylist(0, m3);
        premium.adicionarMusicaPlaylist(2, m5);

        // Downloads (funcionalidade exclusiva Premium)
        System.out.println("\n→ Fazendo downloads:");
        premium.baixarMusica(m1);                       // overloading sem qualidade
        premium.baixarMusica(m2, "Alta Qualidade");     // overloading com qualidade
        premium.baixarMusica(m3, "Máxima Qualidade");

        // Exibindo playlists com álbum (overloading de Playlist.exibir)
        System.out.println("\n→ Playlists do usuário Premium (com álbum):");
        for (int i = 0; i < premium.getTotalPlaylists(); i++) {
            // acessa a playlist e exibe com detalhes de álbum
        }
        premium.exibirPlaylists();

        // Menu Premium (overriding de exibirMenu)
        System.out.println("\n→ Menu do usuário Premium:");
        premium.exibirMenu();

        // ─── Demonstração de herança e super ──────────────────────────
        System.out.println("\n\n═══ DEMONSTRAÇÃO RESUMIDA DE HERANÇA ═══");
        System.out.println("UsuarioFree  É UM Usuario? " + (free instanceof Usuario));
        System.out.println("UsuarioPremium É UM Usuario? " + (premium instanceof Usuario));
        System.out.println("\nDados via toString(boolean) [overloading da superclasse]:");
        System.out.println(free.toString(false));    // herdado de Usuario
        System.out.println(premium.toString(false)); // herdado de Usuario

        System.out.println("\n╔══════════════════════════════════════════╗");
        System.out.println("║        Sistema encerrado. Até logo!      ║");
        System.out.println("╚══════════════════════════════════════════╝");
    }
}
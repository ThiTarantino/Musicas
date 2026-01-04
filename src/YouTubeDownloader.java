import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.List;
import java.io.File;

public class YouTubeDownloader {

    // --- CONFIGURAÇÃO ---

    // 1. O nome do executável yt-dlp. Mantenha "yt-dlp.exe" se estiver no Windows.
    private static final String YTDLP_EXECUTABLE = "yt-dlp.exe";

    // 2. Caminho para a pasta Downloads (Calculado automaticamente).
    // System.getProperty("user.home") pega o caminho da sua pasta de usuário (C:\Users\SeuUsuario)
    private static final String DOWNLOAD_DIR = System.getProperty("user.home") + File.separator + "Downloads" + File.separator;

    // --- FIM CONFIGURAÇÃO ---


    public static void main(String[] args) {

        // ==============================================================================
        // 3. LISTA DOS SEUS LINKS
        // COLOQUE AQUI OS SEUS 60 LINKS DO YOUTUBE.
        // Você pode ter que ajustar o formato da lista se copiar de uma planilha ou arquivo de texto.
        // ==============================================================================
        List<String> youtubeLinks = Arrays.asList(
                "https://youtu.be/uQ9_MwZIaoc?si=klT10w-oJFmOt5N-",
                "https://youtu.be/h8PQQvNn6aI?si=TKwMl9da0DK5zrud",
                "https://youtu.be/EtTbS-KdcrE?si=iRIioEV3r2KCW6XA",
                "https://youtube.com/shorts/-IeNcD8C5eQ?si=FHDR29oYDOb5QzNO",
                "https://youtu.be/iALaOOgJa_8?si=6kReW7AKFUhqcDMa",
                "https://youtu.be/KxQZQ86jJHg?si=FQTiQMYZTXnIVFyo",
                "https://youtu.be/ofHfsrzEOsk?si=HX9bwPsk7SFBFcAp",
                "https://youtu.be/qF0jExePcMM?si=KQjZASDoS-qBDoUB",
                "https://youtu.be/ORwSoHkQt-I?si=qbzAxpgXPAtCGKxi",
                "https://youtu.be/TShtgMfZvbA?si=jXdyv30l6Ye3PYs7",
                "https://youtu.be/OJNlWqCeWa0?si=PquRRgk5cV41lmh6",
                "https://youtu.be/TzQ6JpkP2g8?si=bh7sKBurFMvBa4eP",
                "https://youtu.be/NekqbSi_AVk?si=6vkgBfdoRAEnshms",
                "https://youtube.com/watch?v=iBa_udVTfWI&feature=shared",
                "https://youtu.be/5EaPoFyddfw?si=RqRcEzLouzeCgkHe",
                "https://youtu.be/FQtM6vpQaAE?si=tvPLWU4VQsaKR6sq",
                "https://youtu.be/fVFp1fRFZNU?si=Ur2t-yzXFmLqmoge",
                "https://youtu.be/7r1C61YTALY?si=HEJfi9nxu6askXYa",
                "https://youtu.be/mVuaeuZEonc?si=s_uxtv25k1aVMtGH",
                "https://youtu.be/5JNa47qtJmM?si=e-V1--4j0GPXEORF",
                "https://youtu.be/L9ebXp61y7I?si=h1HUK4R4iHz0t8ua",
                "https://youtu.be/DMPKSXnjeMI?si=P4EvUknDz6Y1af1x",
                "https://youtu.be/IgIdKSv6pl8?si=bteNdDdjR2WoyD8Y"

                // Continue a lista aqui com os outros 57 links...
                // Não se esqueça da vírgula (,) entre cada link e das aspas ("")!
        );
        // ==============================================================================


        System.out.println("Iniciando download em lote de " + youtubeLinks.size() + " links...");
        System.out.println("As músicas serão salvas em: " + DOWNLOAD_DIR);

        int successCount = 0;
        int failCount = 0;

        for (int i = 0; i < youtubeLinks.size(); i++) {
            String url = youtubeLinks.get(i);
            System.out.printf("\n--- [%d/%d] Processando: %s ---\n", (i + 1), youtubeLinks.size(), url);

            try {
                // Comando para o yt-dlp:
                // -x (extract audio)
                // --audio-format mp3 (formatar como mp3)
                // -o "[Caminho]/%(title)s.%(ext)s" (salvar no destino com o título do vídeo)

                ProcessBuilder pb = new ProcessBuilder(
                        YTDLP_EXECUTABLE,
                        "-x",
                        "--audio-format", "mp3",
                        "-o", DOWNLOAD_DIR + "%(title)s.%(ext)s",
                        url
                );

                // Redireciona o output para facilitar a leitura no console
                pb.redirectErrorStream(true);

                Process process = pb.start();

                // 4. LEITURA DA SAÍDA (Mostra o progresso no console)
                BufferedReader reader = new BufferedReader(new InputStreamReader(process.getInputStream()));
                String line;
                while ((line = reader.readLine()) != null) {
                    System.out.println(line);
                }

                int exitCode = process.waitFor();

                if (exitCode == 0) {
                    System.out.println("✅ Download e conversão concluídos com sucesso.");
                    successCount++;
                } else {
                    System.err.println("❌ Erro ao processar o link. Código de saída: " + exitCode);
                    failCount++;
                }

            } catch (Exception e) {
                System.err.println("Ocorreu um erro ao executar o processo.");
                System.err.println("Possível causa: Verifique se o '" + YTDLP_EXECUTABLE + "' está na pasta raiz do projeto.");
                System.err.println("Detalhe: " + e.getMessage());
                failCount++;
            }
        }

        System.out.println("\n===========================================");
        System.out.println("PROCESSO FINALIZADO:");
        System.out.println("Links processados: " + youtubeLinks.size());
        System.out.println("Downloads bem-sucedidos: " + successCount);
        System.out.println("Falhas: " + failCount);
        System.out.println("Músicas salvas em: " + DOWNLOAD_DIR);
        System.out.println("===========================================");
    }
}
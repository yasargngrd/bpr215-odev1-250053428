public class Main {

    public static void main(String[] args) {

        System.out.println("BPR215 Ödev 1 | Yaşar Güngördü | 250053428");

        System.out.println("\n--- TARAYICI GEÇMİŞİ ---");

        BrowserHistory browser = new BrowserHistory("https://google.com");
        browser.printState();

        browser.visit("https://youtube.com");
        browser.printState();

        browser.visit("https://github.com");
        browser.printState();

        browser.visit("https://instagram.com");
        browser.printState();

        browser.visit("https://wikipedia.org");
        browser.printState();

        browser.back();
        browser.printState();

        browser.back();
        browser.printState();

        browser.forward();
        browser.printState();

        browser.visit("https://netflix.com");
        browser.printState();

        while (browser.back()) {
            browser.printState();
        }

        browser.printState();

        try {
            browser.visit("http://example.com");
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }

        browser.printState();

        System.out.println("\n--- İNDİRME YÖNETİCİSİ ---");

        DownloadManager manager = new DownloadManager();

        manager.add(new Download("arsiv.zip", 20));
        manager.printState();

        manager.add(new Download("belge.pdf", 10));
        manager.printState();

        manager.add(new Download("cizim.png", 5));
        manager.printState();

        manager.add(new Download("ders.mp4", 40));
        manager.printState();

        manager.add(new Download("ekran.jpg", 8));
        manager.printState();

        manager.add(new Download("film.mp4", 100));
        manager.printState();

        for (int i = 0; i < 3; i++) {
            manager.processNext();
            manager.printState();
        }

        manager.add(new Download("grafik.png", 12));
        manager.printState();

        manager.add(new Download("haber.pdf", 6));
        manager.printState();

        manager.add(new Download("icerik.zip", 30));
        manager.printState();

        for (int i = 0; i < 6; i++) {
            manager.processNext();
            manager.printState();
        }

        manager.processNext();
        manager.printState();
    }
}
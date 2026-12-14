public class DownloadManager {

    private CircularArrayQueue<Download> queue;
    private int pendingMb;

    public DownloadManager() {
        queue = new CircularArrayQueue<>();
        pendingMb = 0;
    }

    public void add(Download download) {
        queue.enqueue(download);
        pendingMb += download.getSizeMb();
    }

    public void processNext() {
        if (queue.isEmpty()) {
            System.out.println("Bekleyen indirme yok.");
            return;
        }

        Download download = queue.dequeue();
        pendingMb -= download.getSizeMb();

        System.out.println(
                download.getFileName() +
                        " indirildi (" +
                        download.getSizeMb() + " MB)"
        );
    }

    public int getPendingMb() {
        return pendingMb;
    }

    public void printState() {
        System.out.println(
                "Kuyruk: " + queue +
                        " | Eleman: " + queue.size() +
                        " | Kapasite: " + queue.capacity() +
                        " | Bekleyen: " + pendingMb + " MB"
        );
    }
}
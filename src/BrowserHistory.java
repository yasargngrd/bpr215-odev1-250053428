public class BrowserHistory {

    private LinkedStack<String> backStack;
    private LinkedStack<String> forwardStack;
    private String currentPage;

    public BrowserHistory(String homePage) {
        if (homePage == null || !homePage.startsWith("https://")) {
            throw new IllegalArgumentException("Geçersiz adres.");
        }

        backStack = new LinkedStack<>();
        forwardStack = new LinkedStack<>();
        currentPage = homePage;
    }

    public void visit(String url) {
        if (url == null || !url.startsWith("https://")) {
            throw new IllegalArgumentException("Geçersiz adres.");
        }

        backStack.push(currentPage);
        forwardStack.clear();
        currentPage = url;
    }

    public boolean back() {
        if (backStack.isEmpty()) {
            return false;
        }

        forwardStack.push(currentPage);
        currentPage = backStack.pop();

        return true;
    }

    public boolean forward() {
        if (forwardStack.isEmpty()) {
            return false;
        }

        backStack.push(currentPage);
        currentPage = forwardStack.pop();

        return true;
    }

    public void printState() {
        System.out.println(
                "Sayfa: " + currentPage +
                        " | Geri: " + backStack +
                        " | İleri: " + forwardStack
        );
    }
}
class theory {
    int tmark = 40;

    void display() {
        System.out.println("tmark: " + tmark);

    }
}

class pratical extends theory {
    int pmark = 40;

    void praticaldisplay() {
        System.out.println("pratical mark: " + pmark);
        int totalmark = tmark + pmark;
        System.out.println("total mark: " + totalmark);
    }
}

public class singleinheritance {
    public static void main(String[] args) {
        pratical t = new pratical();
        t.display();
        t.praticaldisplay();
    }
}
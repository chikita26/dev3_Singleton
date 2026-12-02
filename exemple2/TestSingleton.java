package construction.singleton;

public class TestSingleton {
    public static void main(String[] args) {
        int som = Singleton.getInstance().Somme(2, 5, 1);
        System.out.println("la somme est: " + som);
        
        // une instance est déjà en cours

        Singleton s1 = Singleton.getInstance(8, 3, 2);
        s1.affiche();

        Singleton s2 = Singleton.getInstance(16, 19, 4);
        s2.affiche();

    }
}
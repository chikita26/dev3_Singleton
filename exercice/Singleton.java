package construction.singleton;

public final class Singleton {
    private static Singleton instance = null;
    public int x;
    public int y;
    public int z; // AJOUT : l'attribut z

    private Singleton() {
        super();
    }

    // AJOUT : constructeur mis à jour avec z
    private Singleton(int x2, int y2, int z2) {
        this.x = x2;
        this.y = y2;
        this.z = z2; 
    }

    public static Singleton getInstance() {
        if (instance == null) {
            instance = new Singleton();
        }
        return instance;
    }

    // AJOUT : paramètre z
    public static Singleton getInstance(int x, int y, int z) {
        if (instance == null) {
            instance = new Singleton(x, y, z);
        }
        return instance;
    }

    // AJOUT : paramètre z
    public int Somme(int x, int y, int z) {
        return x + y + z;
    }
    
    // AJOUT : méthode Produit (qui était dans ton diagramme UML)
    public int Produit(int x, int y, int z) {
        return x * y * z;
    }

    // AJOUT : paramètre z
    public float moyenne(int x, int y, int z) {
        // On divise par 3.0f pour avoir un résultat float précis, comme dans l'esprit de ta capture
        return (float) Somme(x, y, z) / 3; 
    }

    // AJOUT : la nouvelle méthode soustraction
    public int soustraction(int x, int y, int z) {
        return x - y - z;
    }

    public void affiche() {
        // AJOUT : affichage de z
        System.out.println("je suis une instance et mes valeurs sont: x= " + this.x + ", y= " + this.y + " et z= " + this.z);
    }

    // redéfinir la méthode clone pour empêcher son utilisation
    @Override
    public Object clone() throws CloneNotSupportedException {
        throw new CloneNotSupportedException();
    }
}
public class Compte {
    // TODO: Définir les attributs (id unique, solde, nom du titulaire, etc.)
    // TODO: Implémenter le constructeur
    // TODO: Implémenter les getters et setters
    // TODO: Implémenter les méthodes de dépôt et de retrait (en gérant les cas limites)

    // Je mets les attributs en private pour eviter qu'ils soient modifiables hors de la classe Compte
    private int id;
    private int solde;
    private String name;

    public Compte(int id, int solde, String name){
        this.id = id;
        this.solde = solde;
        this.name = name;
    }
    public int getId(){
        return this.id;
    }
    public int getSolde(){
        return this.solde;
    }
    public String getName(){
        return this.name;
    }
    public void setName(String name){
        this.name = name;
    }
    public void depot(int montant){
        if (montant < 0){
            System.out.println("Le montant doit être strictement supérieur a 0");
        }
        else{
        solde += montant;
        }

    }
    public void retrait(int montant){
        if (montant < 0){
            System.out.println("Le montant doit être strictement supérieur a 0");
        }else {
            if (solde < montant) {
                System.out.println("Erreur : solde insuffisant");
            } else {
                solde = solde - montant;
                System.out.println("Retrait réussi");
            }
        }
    }
    @Override
    public String toString(){
        return "Id: "+getId()+" | nom: "+getName()+" | Solde: "+getSolde();
    }
    public String toFileString(){
        return getId()+";"+getName()+";"+getSolde();
    }

}

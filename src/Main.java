import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // TODO: Initialiser BanqueManager et charger les données existantes
        // TODO: Implémenter la boucle de menu principale de l'application console
        // TODO: Gérer la validation des entrées utilisateur (Scanner)
        System.out.println("Bienvenue dans le Système de Gestion de Comptes Bancaires !");
        BanqueManager manager = new BanqueManager();
        String filepath = "comptes.txt";
        manager.lire("comptes.txt");
        Scanner input = new Scanner(System.in);
        while(true){
            System.out.println("1. Creer un compte \n2. Rechercher un compte \n3. Liste des comptes \n4. Supprimer compte \n5. Faire un depot \n6. Faire un retrait \n7. Quitter");
            System.out.print("Quelle operation voulez vous effectuer ?: ");
            // On utilise nextLine() combiné avec parseInt() pour toutes les saisies numériques
            // afin d'éviter le saut de ligne problématique propre au fonctionnement par défaut de Scanner.nextInt()
            String choise = input.nextLine();
            try{
                int option = Integer.parseInt(choise);
                if (option == 1){
                    System.out.print("L'identifiant du compte: ");
                    String idd = input.nextLine();
                    try{
                        int id = Integer.parseInt(idd);
                        if (manager.existeDeja(id)){
                            System.out.println("Erreur: Identifiant deja pris");
                            continue;
                        }
                        System.out.print("le nom du compte: ");
                        String name = input.nextLine();
                        System.out.print("le solde du compte: ");
                        String soldee = input.nextLine();
                        try{
                            int solde = Integer.parseInt(soldee);
                            Compte compte = new Compte(id, solde, name);
                            manager.addCompte(compte);
                        }
                        catch (NumberFormatException e){
                            System.out.println("Erreur: entrez une valeur numerique");
                        }
                    }
                    catch (NumberFormatException e){
                        System.out.println("Erreur: entrez une valeur numerique");
                    }
                }
                if (option == 2){
                    System.out.print("L'identifiant du compte: ");
                    String idd = input.nextLine();
                    try{
                        int id = Integer.parseInt(idd);
                        manager.rechercherCompte(id);
                    }
                    catch(NumberFormatException e){
                        System.out.println("Erreur: Entrez une valeur numerique");
                    }
                }
                if (option == 3){
                    for (Compte e: manager.getComptes()){
                        System.out.println(e);
                    }
                }
                if (option == 4){
                    System.out.print("L'identifiant du compte: ");
                    String idd = input.nextLine();
                    try{
                        int id = Integer.parseInt(idd);
                        manager.deleteCompte(id);
                    }
                    catch (NumberFormatException e){
                        System.out.println("Erreur: Entrez une valeur numerique");
                    }
                }
                if (option == 5){
                    System.out.print("L'identifiant du compte sur lequel vous voulez effectuer le depot: ");
                    String idd = input.nextLine();
                    try{
                        int id = Integer.parseInt(idd);
                        boolean find = false;
                        for (Compte c: manager.getComptes()){
                            if(c.getId() == id){
                                System.out.print("Quelle somme voulez vous poser: ");
                                String soldee = input.nextLine();
                                try{
                                    int solde = Integer.parseInt(soldee);
                                    c.depot(solde);
                                    System.out.println("Depot effectue avec succès");
                                    find = true;
                                    break;
                                }
                                catch (NumberFormatException e){
                                    System.out.println("Erreur: Entrez une valeur numerique");
                                }
                            }
                        }
                        if(!find){
                            System.out.println("Compte introuvable");
                        }
                    }
                    catch (NumberFormatException e){
                        System.out.println("Erreur: Entrez une valeur numerique");
                    }
                }
                if (option == 6){
                    System.out.print("L'identifiant du compte: ");
                    String idd = input.nextLine();
                    try{
                        int id = Integer.parseInt(idd);
                        boolean find = false;
                        for (Compte c: manager.getComptes()){
                            if (c.getId() == id){
                                System.out.print("Quelle somme retirer ?: ");
                                String soomme = input.nextLine();
                                try{
                                    int somme = Integer.parseInt(soomme);
                                    c.retrait(somme);
                                    System.out.println("Retrait effectue avec succès");
                                    find = true;
                                    break;
                                }
                                catch (NumberFormatException e){
                                    System.out.println("Erreur: Entrez une valeur numerique");
                                }
                            }
                        }
                        if (!find){
                            System.out.println("Compte Introuvable");
                        }
                    }
                    catch (NumberFormatException e){
                        System.out.println("Erreur: Entrez une valeur numerique");
                    }
                }
                if (option == 7){
                    manager.enregistrer("comptes.txt");
                    System.out.println("Au revoir !");
                    break;
                }
            }
            catch(NumberFormatException e){
                System.out.println("Erreur: Entrez unne valeur numerique");
            }
        }
    }
}

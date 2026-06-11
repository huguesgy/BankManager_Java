import java.io.*;
import java.util.ArrayList;

public class BanqueManager {
    // TODO: Définir la structure pour stocker les comptes (ex: List, Map)
    // TODO: Implémenter la création, recherche, liste et suppression de comptes
    // TODO: Gérer la persistance dans "comptes.txt" (sauvegarde et chargement)

    // J'ai cree une arraylist parce qu'elle est dynamique ( sa taille augmente en fonction de la quantite de donnee qu'on veut mettre a l'interieur
    private ArrayList<Compte> comptes;
    // Initialisation de la liste pour pouvoir commencer à y insérer des objets
    public BanqueManager(){
        comptes = new ArrayList<>();
    }
    // Une methode qui va nous permettre d'ajouter de nouveau comptes assez facilement, juste avec un objet Compte
    public void addCompte(Compte compte){
        comptes.add(compte);
    }
    // Permet d'exposer la liste des comptes pour un traitement externe
    public  ArrayList<Compte> getComptes(){
        return comptes;
    }
    // Pour chercher un compte juste avec son identifiant parce que c'est plus simple comme ça, juste une comparaison entre l'id recherche et l'id des autres comptes.
    public void rechercherCompte(int id){
        boolean trouv = false;
        for (Compte e: comptes){
            if (e.getId() == id){
                System.out.println(e);
                trouv = true;
                break;
            }
        }
        if (!trouv){
            System.out.println("Compte introuvable");
        }
    }
    // Supprimer un compte avec cette methode qui a juste besoin de l'id du compte à supprimer, il lui suffira juste de faire une comparaison et de supprimer le compte dint l'id correspond
    public void deleteCompte(int id){
        boolean trouv = false;
        for (Compte e: comptes){
            if (e.getId() == id){
                comptes.remove(e);
                System.out.println("Compte supprime");
                trouv = true;
                break;
            }
        }
        if(!trouv){
            System.out.println("Compte introuvable");
        }
    }
    public boolean existeDeja(int id){
        for(Compte c: comptes){
            if (c.getId() == id){
                return true;
            }
        }
        return false;
    }
    // Methode pour enregister les infos des comptes dans un fichier txt, de cette manière meme si on ferme le programme les infos reste en memoire (memoire morte)
    public void enregistrer(String filepath){
        try(BufferedWriter writer = new BufferedWriter(new FileWriter(filepath))){
            for (Compte e: comptes){
                writer.write(e.toFileString());
                writer.newLine();
            }
            System.out.println("Sauvegarde effectue avec succes");
        }
        catch (IOException e){
            System.out.println("Erreur :"+e.getMessage());
        }
    }
    // Methode pour aller chercher les informations enregistrer dans le fichier de sauvegarde
    public void lire(String filepath){
        File fichier = new File(filepath);
        if(!fichier.exists()){
            System.out.println("Le fichier n'existe pas encore. Un nouveau sera créé");
            return;
        }
        try(BufferedReader read = new BufferedReader(new FileReader(filepath))){
            String line;
            while((line = read.readLine()) != null){
                String[] parts = line.split(";");
                int id = Integer.parseInt(parts[0]);
                String name = parts[1];
                int solde = Integer.parseInt(parts[2]);
                Compte compte = new Compte(id, solde, name);
                comptes.add(compte);
            }
        }
        catch (IOException e){
            System.out.println("Erreur de lecture : "+e.getMessage());
        }
    }

}

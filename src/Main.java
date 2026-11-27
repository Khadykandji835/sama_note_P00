import java.util.ArrayList;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main{
    public ArrayList<Enseignant> enseignants = new ArrayList<Enseignant>();
    public ArrayList<Etudiant> etudiants = new ArrayList<Etudiant>();
   public ArrayList<Personne>personnes=  new ArrayList<>();
    Scanner sc = new Scanner(System.in);

    void main() {
        int choix,continuer;
        do {
            affichageMenu();
            choix = Integer.parseInt(sc.nextLine());
            switch (choix) {
                case 1:
                    saisiEnseignant();
                    break;
                case 2:
                    saisiEtudiant();
                    break;
                case 3:
                    ajouterNotes();
                    break;
                case 4:
                    affichageEnseignant();
                    break;
                case 5:
                    affichageEtudiant();
                    break;
                case 6:
                    rechercherEnsignant();
                    break;
                case 7:
                    rechercherEtudiant();
                    break;
                case 8:
                    genererbulletin();
                    break;
                case 9:
                    modifieresnseignant();
                    break;
                case 10:
                    modifieretudiant();
                    break;
                case 11:
                    System.out.println("Bye Bye !!!!!!!!!");
                    break;
                default:
                    System.out.println("Erreur !!!!!!!!!");
            }
            System.out.println("1 pour retourner au menu 0 pour quitter");
            continuer =  Integer.parseInt(sc.nextLine());
        }while (continuer == 1);


    }
    public void affichageMenu(){
        System.out.println("***********Menu***********");
        System.out.printf("* %-23s*\n","1. Saisire Enseignant");
        System.out.printf("* %-23s*\n","2. Saisire Etudiant");
        System.out.printf("* %-23s*\n","3. Saisire Note");
        System.out.printf("* %-23s*\n","4. Afficher Enseignant");
        System.out.printf("* %-23s*\n","5. Afficher Etudiant");
        System.out.printf("* %-23s*\n","6. Rechercher Enseignant");
        System.out.printf("* %-23s*\n","6. Rechercher Etudiant");
        System.out.printf("* %-23s*\n","7. Generer Bulletin");
        System.out.printf("* %-23s*\n","8. Modifier Enseignant");
        System.out.printf("* %-23s*\n","9. Modifier Etudiant");
        System.out.printf("* %-23s*\n","10. afficher annuaire");
        System.out.printf("* %-23s*\n","11 . Quitter");
        System.out.println("***********Menu***********");
    }

    public void saisiEnseignant(){
        String nom,prenom,matiere;
        int continuer=0;
        System.out.println("****Saisie Enseignant*****");
        do {
            System.out.print("Nom :");
            nom = sc.nextLine();
            System.out.print("Prenom :");
            prenom = sc.nextLine();
            System.out.print("Matiere :");
            matiere = sc.nextLine();
            Enseignant ens = new Enseignant(nom,prenom,matiere);
            enseignants.add(ens);
            personnes.add(ens);
            System.out.println("Clicquer sur 1 pour continuer ou 0 pour quitter");
            continuer =  Integer.parseInt(sc.nextLine());
        }while (continuer == 1);
    }

    public void saisiEtudiant(){
        String nom,prenom,matricule;
        int continuer=0;
        System.out.println("****Saisie Etudiant*****");
        do {
            System.out.print("Nom :");
            nom = sc.nextLine();
            System.out.print("Prenom :");
            prenom = sc.nextLine();
            System.out.print("Matricule :");
            matricule = sc.nextLine();
            Etudiant e = new Etudiant(matricule,nom,prenom);
            etudiants.add(e);
            personnes.add(e);
            e.enrigistrer();
            System.out.println("Clicquer sur 1 pour continuer ou 0 pour quitter");
            continuer =  Integer.parseInt(sc.nextLine());
        }while (continuer == 1);
    }
    public void affichageEnseignant(){
        System.out.println("****Affichage Enseignant*****");
        if(enseignants.isEmpty()){
            System.out.println("Aucun Enseignant !!!!!!!!!");
        }else{
            for(Enseignant e:enseignants){
                System.out.printf("* %-26s*\n",e);
            }
        }
        System.out.println("**Fin Affichage Enseignant***");
    }
    public void affichageEtudiant(){
        System.out.println("**** Affichage Etudiant *****");
        if(etudiants.isEmpty()){
            System.out.println("Aucun Etudiant !!!!!!!!!");
        }else{
            for(Etudiant e:etudiants){
                System.out.printf("* %-26s*\n",e);
            }
        }
        System.out.println("** Fin Affichage Etudiant ***");
    }
                //RECCHERCHE ENSEIGNANT//

    public void  rechercherEnsignant(){
        String nom;
        System.out.println("**** Rechercher Enseignat ****");
        System.out.println("nom :");
        nom = sc.nextLine();
        Enseignant ens = rechercherparnom(nom);
        if(ens ==null){
            System.out.println("Enseignant non retrouvé!!!!!!!!!!");
        }else {
            System.out.printf("* %-26s*\n",ens);

        }
        System.out.println("** Fin recherche enseignant **");
    }
    public Enseignant rechercherparnom(String nom){
        for (Enseignant ens1 :enseignants){
            if (ens1.getNom().equals(nom)){
                return ens1;
            }

        }
        return null;
    }
    public void rechercherEtudiant(){
        String matricule;
        System.out.println("**** Rechercher Etudiant *****");
        System.out.print("Matricule : ");
        matricule = sc.nextLine();
        Etudiant e = rechercherParMatricule(matricule);
        if(e == null){
            System.out.println("Etudiant non trouvé!!!!!!!!!!!");
        }else {
            System.out.printf("* %-26s*\n",e);
        }
        System.out.println("** Fin Rechercher Etudiant ***");
    }
    public Etudiant rechercherParMatricule(String matricule){
        for (Etudiant e:etudiants){
            if(e.getMatricule().equals(matricule)){
                return e;
            }
        }
        return null;
    }
    public void ajouterNotes(){
        int continuer=0;
        Double valeur;
        String matricule ,matiere;
        System.out.println("**** ajouter Notes *****");
        System.out.print("Matricule : ");
        matricule = sc.nextLine();
        Etudiant e = rechercherParMatricule(matricule);
        if (e==null){
            System.out.println("Etudiant introuvable");
        }else {
            do {
                System.out.print("matiere : ");
                matiere =sc.nextLine();
                System.out.print("valeur : ");
                valeur =Double.parseDouble(sc.nextLine());
                Note n =new Note(matiere,valeur);
                e.ajouteNote(n);

            }while (continuer==1);
        }
    }
    public void genererbulletin(){
        String matricule;
        System.out.println("**** affichage bulletin *****");
        System.out.print("Matricule : ");
        matricule = sc.nextLine();
        Etudiant e = rechercherParMatricule(matricule);
        if (e==null){
            System.out.println("Etudiant introuvable");
        }else {
            e.afficherbulletin();

        }
    }
    public Enseignant rechercherenseignantparmatier(String matier){
        for (Enseignant enseignant:enseignants){
            if (enseignant.getMatiere().equals(matier)){
                return enseignant;
            }
        }
        return null;
    }

    public  void modifieresnseignant(){
        int continuer =0;
        String nouveauPrenom,nouveauNom,nouveauMatier;
        System.out.println("rechercher par matier");
        String matier =sc.nextLine();
        Enseignant enseignant=rechercherenseignantparmatier(matier);
        if (enseignant==null){
            System.out.println(matier+" est inexistane");
        }else {
            do {
                System.out.println("donnez le nouveau matier");
                nouveauMatier =sc.nextLine();
                System.out.println("donner le nouveau nom");
                nouveauNom = sc.nextLine();
                System.out.println("donner le nouveau prenom");
                nouveauPrenom = sc.nextLine();
            }while (continuer==1);

        }


    }
    public Etudiant rechercheretudiantparmatricule(String matricule){
        for (Etudiant etudiant:etudiants){
            if (etudiant.getMatricule().equals(matricule)){
                return etudiant;
            }
        }
        return null;
    }

    public  void modifieretudiant(){
        int continuer =0;
        String nouveauPrenom,nouveauNom,nouveauMatricule;
        System.out.println("rechercher par matier");
        String matricule =sc.nextLine();
        Enseignant enseignant=rechercherenseignantparmatier(matricule);
        if (etudiants==null){
            System.out.println(matricule+" est inexistane");
        }else {
            do {
                System.out.println("donnez le nouveau matricule");
                nouveauMatricule =sc.nextLine();
                System.out.println("donner le nouveau nom");
                nouveauNom = sc.nextLine();
                System.out.println("donner le nouveau prenom");
                nouveauPrenom = sc.nextLine();
            }while (continuer==1);

        }


    }

    public void AfficherAnnuaire(){
        for (Personne p:personnes){
            System.out.println(p);
        }
    }
}
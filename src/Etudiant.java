import config.Connexion;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.ArrayList;

    public class Etudiant  extends Personne {
        private String matricule;

        public ArrayList<Note> notes =  new ArrayList<Note>();
        public Etudiant(String matricule, String nom, String prenom) {
            super(nom,prenom);
            this.matricule = matricule;
        }
        public String getMatricule() {

            return matricule;
        }
        public void setMatricule(String matricule) {

            this.matricule = matricule;
        }
        public String getNom() {
            return nom;
        }
        public void setNom(String nom) {

            this.nom = nom;
        }
        public String getPrenom() {

            return prenom;
        }
        public void setPrenom(String prenom) {

            this.prenom = prenom;
        }

        public String toString(){

            return matricule + " " + prenom + " " + nom;
        }

        public void ajouteNote(Note n){

            notes.add(n);
        }
        public String nomComplet(){

            return "maticule :"+ matricule + super.nomComplet();
        }
        public double moyenne(){
            double somme =0;
            for (Note n: notes){
                somme +=n.getValeur();
            }
            return somme/notes.size();
        }
        public String mention(){
            if (moyenne()<10){
                return "insuffisant";
            }else if (moyenne()<12){
                return "pasable";
            }else if (moyenne()<14){
                return "Assez bien";
            }else if (moyenne()<16){
                return "Bien";
            }else if (moyenne()<18){
                return "Tres Bien";
            }else{
                return "Excellent";
            }

        }
        public void afficherbulletin(){
            System.out.println(nomComplet());
            for (Note n :notes ){
                System.out.println(n.getMatiere()+" "+n.getValeur());
            }
            System.out.println("moyenne : "+moyenne());
            System.out.println("mention : "+mention());
        }
        public void enrigistrer(){
            String sql = "INSERT INTO etudiant(matricule,nom,prenom)valus(?,?,?)";
            try (Connection cn = Connexion.ouvrir();
                 PreparedStatement ps = cn.prepareStatement(sql)){
                ps.setString(1,matricule);
                ps.setString(2,nom);
                ps.setString(3,prenom);
                ps.executeUpdate();

            }catch (SQLException ex){
                System.out.println("erreur de connexion :" +ex.getMessage());
            }

        }
    }


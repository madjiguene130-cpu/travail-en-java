import java.util.ArrayList;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    ArrayList<Enseignant> enseignants = new ArrayList<Enseignant>();
    ArrayList<Etudiant> etudiants = new ArrayList<Etudiant>();
    ArrayList<Personne>personnes = new ArrayList<>();
    Scanner sc = new Scanner(System.in);
    void main() {
        int choix, continuer;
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
                    rechercherEtudiant();
                    break;
                case 7:
                    rechercherEnsaignant();
                    break;
                case 8:
                    modufierEtudiant();
                    break;
                case 9:
                    modufierEnseignant();
                    break;
                case 10:
                    genererbulletin();
                    break;
                case 11:
                    afficheranuaire();
                    break;

                case 12:
                    System.out.println("Bye Bye !!!!!!!!!");
                    break;
                default:
                    System.out.println("Erreur !!!!!!!!!");
            }
            System.out.println("1 pour retourner au menu ou une autre touche pour quitter");
            continuer = Integer.parseInt(sc.nextLine());
        } while (continuer == 1);


    }

    public void affichageMenu() {
        System.out.println("***********Menu***********");
        System.out.printf("* %-23s*\n", "1. Saisire Enseignant");
        System.out.printf("* %-23s*\n", "2. Saisire Etudiant");
        System.out.printf("* %-23s*\n", "3. Saisire Note");
        System.out.printf("* %-23s*\n", "4. Afficher Enseignant");
        System.out.printf("* %-23s*\n", "5. Afficher Etudiant");
        System.out.printf("* %-23s*\n", "6. Rechercher Etudiant");
        System.out.printf("* %-23s*\n", "7. Rechercher Ensaignant");
        System.out.printf("* %-23s*\n", "8. modifier Etudiant");
        System.out.printf("* %-23s*\n", "9. modifier Ensaignant ");
        System.out.printf("* %-23s*\n", "10. Generer Bulletin");
        System.out.printf("* %-23s*\n", "11. Quitter");
        System.out.println("***********Menu***********");
    }

    public void saisiEnseignant() {
        String nom, prenom, matiere;
        int continuer = 0;
        System.out.println("****Saisie Enseignant*****");
        do {
            System.out.print("Nom :");
            nom = sc.nextLine();
            System.out.print("Prenom :");
            prenom = sc.nextLine();
            System.out.print("Matiere :");
            matiere = sc.nextLine();
            Enseignant e = new Enseignant(nom, prenom, matiere);
            enseignants.add(e);
            personnes.add(e);
            System.out.println("Clicquer sur 1 pour continuer ou une autre touche pour quitter");
            continuer = Integer.parseInt(sc.nextLine());
        } while (continuer == 1);
    }

    public void saisiEtudiant() {
        String nom, prenom, matricule;
        int continuer = 0;
        System.out.println("****Saisie Etudiant*****");
        do {
            System.out.print(" Matricule :");
            matricule = sc.nextLine();
            System.out.print(" nom:");
            nom = sc.nextLine();
            System.out.print(" Prenom:");
            prenom= sc.nextLine();
            Etudiant e = new Etudiant(matricule, nom, prenom);
            etudiants.add(e);
            personnes.add(e);
            System.out.println("Clicquer sur 1 pour continuer ou une autre touche pour quitter");
            continuer = Integer.parseInt(sc.nextLine());
        } while (continuer == 1);
    }

    public void affichageEnseignant() {
        System.out.println("****Affichage Enseignant*****");
        if (enseignants.isEmpty()) {
            System.out.println("Aucun Enseignant !!!!!!!!!");
        } else {
            for (Enseignant e : enseignants) {
                System.out.printf("* %-26s*\n", e);
            }
        }
        System.out.println("**Fin Affichage Enseignant***");
    }

    public void affichageEtudiant() {
        System.out.println("**** Affichage Etudiant *****");
        if (etudiants.isEmpty()) {
            System.out.println("Aucun Etudiant !!!!!!!!!");
        } else {
            for (Etudiant e : etudiants) {
                System.out.printf("* %-26s*\n", e);
            }
        }
        System.out.println("** Fin Affichage Etudiant ***");
    }

    public void rechercherEtudiant() {
        String matricule;
        System.out.println("**** Rechercher Etudiant *****");
        System.out.print("Matricule : ");
        matricule = sc.nextLine();
        Etudiant e = rechercherParMatricule(matricule);
        if (e == null) {
            System.out.println("Etudiant non trouvé!!!!!!!!!!!");
        } else {
            System.out.printf("* %-26s*\n", e);
        }
        System.out.println("** Fin Rechercher Etudiant ***");
    }

    public Etudiant rechercherParMatricule(String matricule) {
        for (Etudiant e : etudiants) {
            if (e.getMatricule().equals(matricule)) {
                return e;
            }
        }
        return null;
    }

    public void rechercherEnsaignant() {
        String matiere;
        System.out.println("**** Rechercher Ensaignant *****");
        System.out.print("matiere : ");
        matiere = sc.nextLine();
        Enseignant e = rechercherParMatiere(matiere);
        if (e == null) {
            System.out.println("Enseignant non trouvé!!!!!!!!!!!");
        } else {
            System.out.printf("* %-26s*\n", e);
        }
        System.out.println("** Fin Rechercher Enseignant ***");
    }


    public Enseignant rechercherParMatiere(String matiere) {
        for (Enseignant e : enseignants) {
            if (e.getMatiere().equals(matiere)) {

                return e;
            }
        }

        return null;

    }

    public void ajouterNotes() {
        int continuer = 0;
        Double valeur;
        String matricule, matiere;
        System.out.println("**** ajouter Notes *****");
        System.out.print("Matricule : ");
        matricule = sc.nextLine();
        Etudiant e = rechercherParMatricule(matricule);
        if (e == null) {
            System.out.println("Etudiant introuvable");
        } else {
            do {
                System.out.print("matiere : ");
                matiere = sc.nextLine();
                System.out.print("valeur : ");
                valeur = Double.parseDouble(sc.nextLine());
                Note n = new Note(matiere, valeur);
                e.ajouteNote(n);

            } while (continuer == 1);
        }
    }

    public void genererbulletin() {
        String matricule;
        System.out.println("**** affichage bulletin *****");
        System.out.print("Matricule : ");
        matricule = sc.nextLine();
        Etudiant e = rechercherParMatricule(matricule);
        if (e == null) {
            System.out.println("Etudiant introuvable");
        } else {
            e.afficherbulletin();

        }


    }

    //    modifierEtudiant
    public void modufierEtudiant() {
        boolean trouve=false;
        System.out.println("**** modifier Etudiant *****");
        System.out.println("donner la matricule a rechercher");
        String matriculerechercher=sc.nextLine();
        for (Etudiant e:etudiants){
            if (e.getMatricule().equals(matriculerechercher)){
                    trouve = true;
                System.out.println("donner le nouveau nom");
                e.setNom(sc.nextLine());
                System.out.println("donner le nouveau prenon");
                e.setPrenom(sc.nextLine());
                System.out.println("donner le nouveau matricile");
                e.setMatricule(sc.nextLine());
                System.out.println("**** modification reussi *****");
                break;

            }if (!trouve){


            }
        }
        System.out.println("aucune etudiant trouver pour cet matricule");
    }
    //modufierEnseignant
    public void modufierEnseignant() {

        boolean trouve=false;
        System.out.println("**** modifier enseignant *****");
        System.out.println("donner la matiere a rechercher");
        String matiererechercher=sc.nextLine();
        for (Enseignant e:enseignants){
            if (e.getMatiere().equals(matiererechercher)){
                trouve = true;
                System.out.println("donner le nouveau nom");
                e.setNom(sc.nextLine());
                System.out.println("donner le nouveau prenon");
                e.setPrenom(sc.nextLine());
                System.out.println("donner le nouveau matiere");
                e.setMatiere(sc.nextLine());
                System.out.println("**** modification reussi *****");
                break;

            }if (!trouve){


            }
        }
        System.out.println("aucune enseignant trouver pour cette matiere");



    }
    public void afficheranuaire(){
        for (Personne p : personnes);
    }
}


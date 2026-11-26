import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

/**
 * appli locasio pr gerer la loc de voitures (marques, modeles, voitures et agence)
 * tout est stocke en memoire et l'interface est faite avec swing
 */
public class Locasio {

    // les classes de base pr nos objets

    /**
     * classe mere abstraite qui definit un vehicule de base
     */
    static abstract class Vehicule {
        private String motorisation;

        public String getMotorisation() { 
        	return motorisation; 
        }
        
        public void setMotorisation(String motorisation) {
        	this.motorisation = motorisation; 
        }
    }

    /**
     * represente une marque de voiture (ex: peugeot)
     */
    static class Marque {
        private String nom;

        /**
         * cree une nouvelle marque avec son nom
         */
        public Marque(String nom) {
            this.nom = nom;
        }

        public String getNom() { 
        	return nom; 
        }
        
        public void setNom(String nom) { 
        	this.nom = nom; 
        }

        // affiche direct le nom ds les listes
        public String toString() {
            return nom;
        }
    }

    /**
     * represente un modele de voiture rattache a une marque
     */
    static class ModeleVoiture {
        private String nom;
        private String reference;
        private Marque marque;

        /**
         * cree un modele avec son nom, sa ref et sa marque
         */
        public ModeleVoiture(String nom, String reference, Marque marque) {
            this.nom = nom;
            this.reference = reference;
            this.marque = marque;
        }

        public String getNom() { 
        	return nom; 
        }
        public void setNom(String nom) {
        	this.nom = nom; 
        }
        public String getReference() { 
        	return reference; 
        }
        public void setReference(String reference) {
        	this.reference = reference; 
        }
        public Marque getMarque() {
        	return marque; 
        }
        public void setMarque(Marque marque) {
        	this.marque = marque; 
        }

        // txt affiche ds les listes
        public String toString() {
            return marque.getNom() + " " + nom + " (" + reference + ")";
        }
    }

    /**
     * classe voiture qui recup les infos de vehicule
     */
    static class Voiture extends Vehicule {
        private String immat;
        private ModeleVoiture modele;
        private String couleur;
        private int km;

        /**
         * cree une voiture complete avec ttes ses infos
         */
        public Voiture(String immat, String motorisation, ModeleVoiture modele, String couleur, int km) {
            this.immat = immat;
            setMotorisation(motorisation);
            this.modele = modele;
            this.couleur = couleur;
            this.km = km;
        }

        public String getImmat() { 
        	return immat; 
        }
        public void setImmat(String immat) {
        	this.immat = immat; 
        }
        public ModeleVoiture getModele() {
        	return modele; 
        }
        public void setModele(ModeleVoiture modele) {
        	this.modele = modele; 
        }
        public String getCouleur() { 
        	return couleur; 
        }
        public void setCouleur(String couleur) {
        	this.couleur = couleur; 
        }
        public int getKm() { 
        	return km; 
        }
        public void setKm(int km) { 
        	this.km = km; 
        }

        // txt affiche ds la liste des voitures
        public String toString() {
            return immat + " - " + modele.toString() + " - " + couleur + " - " + km + " km";
        }

        /**
         * met les infos de la voiture en xml
         */
        public String toXML() {
            return "<voiture><immat>" + immat + "</immat><couleur>" + couleur + "</couleur></voiture>";
        }

        /**
         * met les infos de la voiture en json
         */
        public String toJSON() {
            return "{\"immat\":\"" + immat + "\", \"couleur\":\"" + couleur + "\"}";
        }

        /**
         * met les infos de la voiture en csv (separe par des ;)
         */
        public String toCSV() {
            return immat + ";" + modele.getNom() + ";" + couleur + ";" + km;
        }
    }

    /**
     * classe pr l'agence de loc
     */
    static class Agence {
        private String nom;
        private String rue;

        /**
         * cree l'agence avec son nom et son adresse
         */
        public Agence(String nom, String rue) {
            this.nom = nom;
            this.rue = rue;
        }

        public String getNom() { 
        	return nom; 
        }
        public void setNom(String nom) { 
        	this.nom = nom; 
        }
        public String getRue() { 
        	return rue; 
        }
        public void setRue(String rue) { 
        	this.rue = rue; 
        }

        public String toString() {
            return nom + " (" + rue + ")";
        }
    }

    // listes qui gardent nos donnees en memoire tant que l'appli tourne
    private static ArrayList<Marque> marques = new ArrayList<>();
    private static ArrayList<ModeleVoiture> modeles = new ArrayList<>();
    private static ArrayList<Voiture> voitures = new ArrayList<>();
    private static Agence agence = new Agence("Locasio", "rue des pyramides");

    /**
     * point d'entree du prog : initialise les donnees de test et ouvre la fenetre de co
     */
    public static void main(String[] args) {
        // on cree qq fausses donnees pr tester au debut
        Marque m1 = new Marque("Peugeot");
        marques.add(m1);
        ModeleVoiture mod1 = new ModeleVoiture("208", "P208", m1);
        modeles.add(mod1);
        voitures.add(new Voiture("AA-111-BB", "Essence", mod1, "Bleu", 12000));

        // crea de la petite fenetre pr se co
        JFrame fenetreLogin = new JFrame("Connexion Locasio");
        fenetreLogin.setSize(300, 150);
        fenetreLogin.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        // grille de 3 lignes et 2 col pr ranger les cases
        fenetreLogin.setLayout(new GridLayout(3, 2));

        // champs pr taper le login, le mdp et le btn
        JTextField champUser = new JTextField();
        JPasswordField champPass = new JPasswordField();
        JButton btnConnexion = new JButton("Entrer");

        // on ajoute tt ds la fenetre
        fenetreLogin.add(new JLabel("Login (admin) :"));
        fenetreLogin.add(champUser);
        fenetreLogin.add(new JLabel("Mot de passe (1234) :"));
        fenetreLogin.add(champPass);
        fenetreLogin.add(new JLabel(""));
        fenetreLogin.add(btnConnexion);

        // ce qui se passe qd on clique sur entrer
        btnConnexion.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                // on recup ce que l'user a ecrit
                String u = champUser.getText();
                String p = new String(champPass.getPassword());

                // on verif si c bon
                if (u.equals("admin") && p.equals("1234")) {
                    // on ferme la fenetre de co et on ouvre la vraie appli
                    fenetreLogin.dispose();
                    ouvrirFenetrePrincipale();
                } else {
                    // sinon on affiche une petite fenetre d'erreur
                    JOptionPane.showMessageDialog(fenetreLogin, "Erreur de connexion");
                }
            }
        });

        // on centre la fenetre sur l'ecran et on l'affiche
        fenetreLogin.setLocationRelativeTo(null);
        fenetreLogin.setVisible(true);
    }

    /**
     * cree et affiche la fenetre principale avec le menu et les ecrans de gestion
     */
    public static void ouvrirFenetrePrincipale() {
        JFrame fenetre = new JFrame("Locasio - " + agence.toString());
        fenetre.setSize(600, 400);
        fenetre.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // zone au milieu qui va changer selon le menu choisi
        JPanel zoneCentrale = new JPanel(new BorderLayout());
        fenetre.add(zoneCentrale);

        // crea de la barre de menu en haut       
        JMenuBar barreMenu = new JMenuBar();
        JMenu menu = new JMenu("Menu");
        JMenuItem menuMarques = new JMenuItem("Marques");
        JMenuItem menuModeles = new JMenuItem("Modèles");
        JMenuItem menuVoitures = new JMenuItem("Voitures");
        JMenuItem menuAgence = new JMenuItem("Agence");

        // on range les choix ds le menu
        menu.add(menuMarques);
        menu.add(menuModeles);
        menu.add(menuVoitures);
        menu.add(menuAgence);
        barreMenu.add(menu);
        fenetre.setJMenuBar(barreMenu);

        // qd on clique sur marques ds le menu
        menuMarques.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                // on vide ce qu'il y avait avant au milieu
                zoneCentrale.removeAll();
                
                // barre du haut avec le champ txt et les btns
                JPanel haut = new JPanel();
                JTextField txtNom = new JTextField(10);
                JButton btnAjout = new JButton("Ajouter");
                JButton btnModif = new JButton("Modifier");
                JButton btnSuppr = new JButton("Supprimer");
                JButton btnRech = new JButton("Rechercher");

                haut.add(new JLabel("Nom :"));
                haut.add(txtNom);
                haut.add(btnAjout);
                haut.add(btnModif);
                haut.add(btnSuppr);
                haut.add(btnRech);

                // on remplit la liste visible a l'ecran avec nos marques en memoire
                DefaultListModel<Marque> modeleListe = new DefaultListModel<>();
                for (int i = 0; i < marques.size(); i++) {
                    modeleListe.addElement(marques.get(i));
                }
                JList<Marque> listeGraphique = new JList<>(modeleListe);

                // btn pr ajouter une nouv marque
                btnAjout.addActionListener(new ActionListener() {
                    public void actionPerformed(ActionEvent ev) {
                        Marque m = new Marque(txtNom.getText());
                        marques.add(m);
                        modeleListe.addElement(m);
                        txtNom.setText("");
                    }
                });

                // btn pr changer le nom de la marque selec
                btnModif.addActionListener(new ActionListener() {
                    public void actionPerformed(ActionEvent ev) {
                        Marque sel = listeGraphique.getSelectedValue();
                        if (sel != null) {
                            sel.setNom(txtNom.getText());
                            listeGraphique.repaint();
                        }
                    }
                });

                // btn pr effacer la marque selec
                btnSuppr.addActionListener(new ActionListener() {
                    public void actionPerformed(ActionEvent ev) {
                        Marque sel = listeGraphique.getSelectedValue();
                        if (sel != null) {
                            marques.remove(sel);
                            modeleListe.removeElement(sel);
                        }
                    }
                });

                // btn pr filtrer la liste selon ce qu'on a tape
                btnRech.addActionListener(new ActionListener() {
                    public void actionPerformed(ActionEvent ev) {
                        modeleListe.clear();
                        for (int i = 0; i < marques.size(); i++) {
                            if (marques.get(i).getNom().contains(txtNom.getText())) {
                                modeleListe.addElement(marques.get(i));
                            }
                        }
                    }
                });

                // on place les elem et on met a jour l'affichage
                zoneCentrale.add(haut, BorderLayout.NORTH);
                zoneCentrale.add(new JScrollPane(listeGraphique), BorderLayout.CENTER);
                zoneCentrale.revalidate();
                zoneCentrale.repaint();
            }
        });

        // qd on clique sur modeles ds le menu
        menuModeles.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                zoneCentrale.removeAll();
                JPanel haut = new JPanel();
                JTextField txtNom = new JTextField(8);
                JTextField txtRef = new JTextField(6);
                
                // menu deroulant pr choisir la marque du modele
                JComboBox<Marque> comboMarques = new JComboBox<>();
                for (int i = 0; i < marques.size(); i++) {
                    comboMarques.addItem(marques.get(i));
                }
                JButton btnAjout = new JButton("Ajouter");
                JButton btnSuppr = new JButton("Supprimer");

                haut.add(new JLabel("Nom :"));
                haut.add(txtNom);
                haut.add(new JLabel("Ref :"));
                haut.add(txtRef);
                haut.add(comboMarques);
                haut.add(btnAjout);
                haut.add(btnSuppr);

                // affichage de la liste des modeles
                DefaultListModel<ModeleVoiture> modeleListe = new DefaultListModel<>();
                for (int i = 0; i < modeles.size(); i++) {
                    modeleListe.addElement(modeles.get(i));
                }
                JList<ModeleVoiture> listeGraphique = new JList<>(modeleListe);

                // ajout d'un modele avec la marque choisie ds le menu deroulant
                btnAjout.addActionListener(new ActionListener() {
                    public void actionPerformed(ActionEvent ev) {
                        Marque m = (Marque) comboMarques.getSelectedItem();
                        ModeleVoiture mod = new ModeleVoiture(txtNom.getText(), txtRef.getText(), m);
                        modeles.add(mod);
                        modeleListe.addElement(mod);
                    }
                });

                // suppr du modele selec
                btnSuppr.addActionListener(new ActionListener() {
                    public void actionPerformed(ActionEvent ev) {
                        ModeleVoiture sel = listeGraphique.getSelectedValue();
                        if (sel != null) {
                            modeles.remove(sel);
                            modeleListe.removeElement(sel);
                        }
                    }
                });

                zoneCentrale.add(haut, BorderLayout.NORTH);
                zoneCentrale.add(new JScrollPane(listeGraphique), BorderLayout.CENTER);
                zoneCentrale.revalidate();
                zoneCentrale.repaint();
            }
        });

        // qd on clique sur voitures ds le menu
        menuVoitures.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                zoneCentrale.removeAll();
                JPanel haut = new JPanel();
                JTextField txtImmat = new JTextField(7);
                JTextField txtCouleur = new JTextField(6);
                JTextField txtKm = new JTextField(5);
                
                // menu deroulant avec ts les modeles existants
                JComboBox<ModeleVoiture> comboModeles = new JComboBox<>();
                for (int i = 0; i < modeles.size(); i++) {
                    comboModeles.addItem(modeles.get(i));
                }
                JButton btnAjout = new JButton("Ajouter");

                haut.add(new JLabel("Immat:")); haut.add(txtImmat);
                haut.add(new JLabel("Couleur:")); haut.add(txtCouleur);
                haut.add(new JLabel("Km:")); haut.add(txtKm);
                haut.add(comboModeles);
                haut.add(btnAjout);

                // affichage de la liste des voitures
                DefaultListModel<Voiture> modeleListe = new DefaultListModel<>();
                for (int i = 0; i < voitures.size(); i++) {
                    modeleListe.addElement(voitures.get(i));
                }
                JList<Voiture> listeGraphique = new JList<>(modeleListe);

                // barre en bas pr suppr ou exporter la voiture selec
                JPanel bas = new JPanel();
                JButton btnSuppr = new JButton("Supprimer");
                JButton btnXML = new JButton("toXML");
                JButton btnJSON = new JButton("toJSON");
                JButton btnCSV = new JButton("toCSV");
                bas.add(btnSuppr);
                bas.add(btnXML);
                bas.add(btnJSON);
                bas.add(btnCSV);

                // ajout d'une nouv voiture
                btnAjout.addActionListener(new ActionListener() {
                    public void actionPerformed(ActionEvent ev) {
                        ModeleVoiture mod = (ModeleVoiture) comboModeles.getSelectedItem();
                        // on transf le txt des km en vrai nb
                        int km = Integer.parseInt(txtKm.getText());
                        Voiture v = new Voiture(txtImmat.getText(), "Essence", mod, txtCouleur.getText(), km);
                        voitures.add(v);
                        modeleListe.addElement(v);
                    }
                });

                // suppr de la voiture selec
                btnSuppr.addActionListener(new ActionListener() {
                    public void actionPerformed(ActionEvent ev) {
                        Voiture sel = listeGraphique.getSelectedValue();
                        if (sel != null) {
                            voitures.remove(sel);
                            modeleListe.removeElement(sel);
                        }
                    }
                });

                // affiche une fenetre pop-up avec les infos en xml
                btnXML.addActionListener(new ActionListener() {
                    public void actionPerformed(ActionEvent ev) {
                        Voiture sel = listeGraphique.getSelectedValue();
                        if (sel != null) JOptionPane.showMessageDialog(fenetre, sel.toXML());
                    }
                });

                // affiche une fenetre pop-up avec les infos en json
                btnJSON.addActionListener(new ActionListener() {
                    public void actionPerformed(ActionEvent ev) {
                        Voiture sel = listeGraphique.getSelectedValue();
                        if (sel != null) JOptionPane.showMessageDialog(fenetre, sel.toJSON());
                    }
                });

                // affiche une fenetre pop-up avec les infos en csv
                btnCSV.addActionListener(new ActionListener() {
                    public void actionPerformed(ActionEvent ev) {
                        Voiture sel = listeGraphique.getSelectedValue();
                        if (sel != null) JOptionPane.showMessageDialog(fenetre, sel.toCSV());
                    }
                });

                zoneCentrale.add(haut, BorderLayout.NORTH);
                zoneCentrale.add(new JScrollPane(listeGraphique), BorderLayout.CENTER);
                zoneCentrale.add(bas, BorderLayout.SOUTH);
                zoneCentrale.revalidate();
                zoneCentrale.repaint();
            }
        });

        // qd on clique sur agence ds le menu
        menuAgence.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                zoneCentrale.removeAll();
                JPanel p = new JPanel();
                // champs pre-remplis avec les infos actuelles de l'agence
                JTextField txtNom = new JTextField(agence.getNom(), 10);
                JTextField txtRue = new JTextField(agence.getRue(), 15);
                JButton btnSave = new JButton("Enregistrer");

                p.add(new JLabel("Nom :")); p.add(txtNom);
                p.add(new JLabel("Rue :")); p.add(txtRue);
                p.add(btnSave);

                // sauvegarde les modifs de l'agence et met a jour le titre de la fenetre
                btnSave.addActionListener(new ActionListener() {
                    public void actionPerformed(ActionEvent ev) {
                        agence.setNom(txtNom.getText());
                        agence.setRue(txtRue.getText());
                        fenetre.setTitle("Locasio - " + agence.toString());
                        JOptionPane.showMessageDialog(fenetre, "Agence modifiée !");
                    }
                });

                zoneCentrale.add(p, BorderLayout.NORTH);
                zoneCentrale.revalidate();
                zoneCentrale.repaint();
            }
        });

        // centre la fenetre principale et la rend visible
        fenetre.setLocationRelativeTo(null);
        fenetre.setVisible(true);
    }
}
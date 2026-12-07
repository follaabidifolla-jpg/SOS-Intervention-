package com.example.sosintervention;

// Hetha class يمثل expert fi application
public class Expert {

    // Informations mta3 expert
    private String nom;
    private String specialite;
    private double tarifHoraire;
    private String telephone;
    private String email;

    // Coordonnees mta3 blaset expert
    private double latitude;
    private double longitude;

    // Bech na3rfou ken expert disponible wala le
    private boolean estDisponible;

    // Image mta3 specialite
    private int iconeResId;

    // Constructor: ya5ou les informations w y3abbi bihom expert jdida
    public Expert(String nom, String specialite,
                  double tarifHoraire,
                  String telephone, String email,
                  double latitude, double longitude,
                  boolean estDisponible, int iconeResId) {

        this.nom = nom;
        this.specialite = specialite;
        this.tarifHoraire = tarifHoraire;
        this.telephone = telephone;
        this.email = email;
        this.latitude = latitude;
        this.longitude = longitude;
        this.estDisponible = estDisponible;
        this.iconeResId = iconeResId;
    }

    // Getters: bech narj3ou kol information wa7adha

    public String getNom() {
        return nom;
    }

    public String getSpecialite() {
        return specialite;
    }

    public double getTarifHoraire() {
        return tarifHoraire;
    }

    public String getTelephone() {
        return telephone;
    }

    public String getEmail() {
        return email;
    }

    public double getLatitude() {
        return latitude;
    }

    public double getLongitude() {
        return longitude;
    }

    public boolean isEstDisponible() {
        return estDisponible;
    }

    public int getIconeResId() {
        return iconeResId;
    }
}

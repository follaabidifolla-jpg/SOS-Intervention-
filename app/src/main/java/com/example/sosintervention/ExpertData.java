package com.example.sosintervention;
import java.util.ArrayList;

public class ExpertData {
    public static ArrayList<Expert> getExperts() {

        // Na3mlou liste fergha bech nzidou feha les experts
        ArrayList<Expert> experts = new ArrayList<>();

        // 1. Plombier
        // Nzidou expert esmou Ahmed w specialite mte3ou plomberie
        experts.add(new Expert(
                "Ahmed Ben Salem", "Plombier", 45,
                "20111222", "ahmed@gmail.com",
                36.8065, 10.1815, true, R.drawable.ic_water
        ));

        // 2. Serrurier
        // Expert e5er specialiste fil serrures
        experts.add(new Expert(
                "Sami Trabelsi", "Serrurier", 60,
                "22123456", "sami@gmail.com",
                36.8008, 10.1800, false, R.drawable.ic_lock
        ));

        // 3. Electricien
        // Nzidou expert y5dem fil electricite
        experts.add(new Expert(
                "Mourad Gharbi", "Électricien", 55,
                "23111222", "mourad@gmail.com",
                36.8180, 10.1650, true, R.drawable.ic_bolt
        ));

        // 4. Réparateur café
        // Expert specialiste fi reparation machines a cafe
        experts.add(new Expert(
                "Nader Khelifi", "Réparateur café", 40,
                "98123456", "nader@gmail.com",
                36.8320, 10.1700, true, R.drawable.ic_coffee
        ));

        // 5. Technicien Telecom
        // Nzidou technicien specialiste fil telecom
        experts.add(new Expert(
                "Fares Mansour", "Technicien Telecom", 70,
                "55123456", "fares@gmail.com",
                36.7900, 10.1900, false, R.drawable.ic_wifi
        ));

        // 6. Climatisation
        // Expert y5dem fi installation w reparation climatisation
        experts.add(new Expert(
                "Hichem Jaziri", "Climatisation", 50,
                "26123456", "hichem@gmail.com",
                36.8450, 10.2050, true, R.drawable.ic_snow
        ));

        // 7. Plombier
        // Nzidou plombier e5er fi liste
        experts.add(new Expert(
                "Walid Saidi", "Plombier", 35,
                "50123456", "walid@gmail.com",
                36.8100, 10.1550, false, R.drawable.ic_water
        ));

        // 8. Serrurier
        // Serrurier e5er specialiste fil serrures
        experts.add(new Expert(
                "Yassine Ayari", "Serrurier", 48,
                "27123456", "yassine@gmail.com",
                36.8250, 10.1950, true, R.drawable.ic_lock
        ));

        // 9. Electricien
        // Nzidou electricien e5er
        experts.add(new Expert(
                "Khaled Oueslati", "Électricien", 65,
                "93123456", "khaled@gmail.com",
                36.7850, 10.1600, false, R.drawable.ic_bolt
        ));

        // 10. Technicien Telecom
        // Technicien e5er fi domaine telecom
        experts.add(new Expert(
                "Mohamed Frikha", "Technicien Telecom", 42,
                "21123456", "mohamed@gmail.com",
                36.8350, 10.1850, true, R.drawable.ic_wifi
        ));

        // 11. Réparation électroménager
        // Expert specialiste fi reparation appareils electromenagers
        experts.add(new Expert(
                "Bilel Saada", "Réparation électroménager", 58,
                "29123456", "bilel@gmail.com",
                36.8000, 10.2100, false, R.drawable.ic_tools
        ));

        // 12. Climatisation
        // Expert e5er fi specialite climatisation
        experts.add(new Expert(
                "Anis Ben Amor", "Climatisation", 45,
                "94123456", "anis@gmail.com",
                36.8150, 10.2000, true, R.drawable.ic_snow
        ));

        // Fil e5er nraj3ou liste kemla mta3 les experts
        return experts;
    }
}

package com.example.navigation;
import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import android.util.Patterns;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {

    // 1) Références vers les champs de saisie
    private EditText nom, email, phone, adresse, ville;

    // 2) Référence vers le bouton
    private Button btnEnvoyer;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        // 3) Cycle de vie : onCreate est appelé à la création de l'écran
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main); // 4) Lie l'UI XML à cette Activity

        // 5) Récupérer les vues par leurs IDs (définis dans XML)
        nom     = findViewById(R.id.input_fullname);
        email   = findViewById(R.id.input_mail);
        phone   = findViewById(R.id.input_phone);
        adresse = findViewById(R.id.input_address);
        ville   = findViewById(R.id.input_city);
        btnEnvoyer = findViewById(R.id.btnSubmit);

        // 6) Écouter le clic sur "Envoyer"
        btnEnvoyer.setOnClickListener(v -> {
            // 6.1) Lire le texte des champs
            String sNom     = nom.getText().toString().trim();
            String sEmail   = email.getText().toString().trim();
            String sPhone   = phone.getText().toString().trim();
            String sAdresse = adresse.getText().toString().trim();
            String sVille   = ville.getText().toString().trim();

            // 6.2) Validation ultra-simple (débutant) : champs obligatoires
            if (sNom.isEmpty() || sEmail.isEmpty()) {
                Toast.makeText(this, "Nom et Email sont obligatoires.", Toast.LENGTH_SHORT).show();
                return; // stoppe l'envoi
            }
            if (!Patterns.EMAIL_ADDRESS.matcher(sEmail).matches()) {
                Toast.makeText(this, "Email invalide.", Toast.LENGTH_SHORT).show();
                return;
            }

            // 6.3) Construire un Intent explicite vers l'écran 2
            Intent i = new Intent(MainActivity.this, Screen2Activity.class);

            // 6.4) Passer les données avec des « extras » (clé/valeur)
            i.putExtra("nom", sNom);
            i.putExtra("email", sEmail);
            i.putExtra("phone", sPhone);
            i.putExtra("adresse", sAdresse);
            i.putExtra("ville", sVille);

            // 6.5) Démarrer l'activité de récapitulatif
            startActivity(i);
        });
    }
}
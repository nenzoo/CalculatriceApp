package com.example.myapplication;


import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

public class MainActivity extends AppCompatActivity {

    private EditText ecran;
    private double chiffre1;
    private boolean clicOperateur = false;
    private boolean update = false;
    private String operateur = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        ecran = findViewById(R.id.editTextDisplay);
        ecran.setText("0");

        // Configuration des boutons numériques
        findViewById(R.id.button0).setOnClickListener(v -> chiffreClick(v));
        findViewById(R.id.button1).setOnClickListener(v -> chiffreClick(v));
        findViewById(R.id.button2).setOnClickListener(v -> chiffreClick(v));
        findViewById(R.id.button3).setOnClickListener(v -> chiffreClick(v));
        findViewById(R.id.button4).setOnClickListener(v -> chiffreClick(v));
        findViewById(R.id.button5).setOnClickListener(v -> chiffreClick(v));
        findViewById(R.id.button6).setOnClickListener(v -> chiffreClick(v));
        findViewById(R.id.button7).setOnClickListener(v -> chiffreClick(v));
        findViewById(R.id.button8).setOnClickListener(v -> chiffreClick(v));
        findViewById(R.id.button9).setOnClickListener(v -> chiffreClick(v));

        // Configuration des opérateurs
        findViewById(R.id.buttonPlus).setOnClickListener(v -> plusClick(v));
        findViewById(R.id.buttonMinus).setOnClickListener(v -> moinsClick(v));
        findViewById(R.id.buttonMultiply).setOnClickListener(v -> multClick(v));
        findViewById(R.id.buttonDivide).setOnClickListener(v -> divClick(v));

        // Configuration des boutons spéciaux
        findViewById(R.id.buttonEqual).setOnClickListener(v -> egalClick(v));
        findViewById(R.id.buttonClear).setOnClickListener(v -> clearClick(v));
        findViewById(R.id.buttonDot).setOnClickListener(v -> dotClick(v));
    }

    // Méthode pour les boutons numériques
    public void chiffreClick(View view) {
        if (update) {
            ecran.setText(((Button) view).getText().toString());
            update = false;
        } else {
            String texteActuel = ecran.getText().toString();
            if (texteActuel.equals("0") || texteActuel.equals("Erreur")) {
                ecran.setText(((Button) view).getText().toString());
            } else {
                ecran.setText(texteActuel + ((Button) view).getText().toString());
            }
        }
    }

    // bouton +
    public void plusClick(View view) {
        if (clicOperateur) {
            calcul();
            if (!ecran.getText().toString().equals("Erreur")) {
                ecran.setText(String.valueOf(chiffre1));
            }
        } else {
            try {
                chiffre1 = Double.parseDouble(ecran.getText().toString());
                clicOperateur = true;
            } catch (NumberFormatException e) {
                ecran.setText("Erreur");
                return;
            }
        }
        operateur = "+";
        update = true;
    }

    // bouton -
    public void moinsClick(View view) {
        if (clicOperateur) {
            calcul();
            if (!ecran.getText().toString().equals("Erreur")) {
                ecran.setText(String.valueOf(chiffre1));
            }
        } else {
            try {
                chiffre1 = Double.parseDouble(ecran.getText().toString());
                clicOperateur = true;
            } catch (NumberFormatException e) {
                ecran.setText("Erreur");
                return;
            }
        }
        operateur = "-";
        update = true;
    }

    // bouton *
    public void multClick(View view) {
        if (clicOperateur) {
            calcul();
            if (!ecran.getText().toString().equals("Erreur")) {
                ecran.setText(String.valueOf(chiffre1));
            }
        } else {
            try {
                chiffre1 = Double.parseDouble(ecran.getText().toString());
                clicOperateur = true;
            } catch (NumberFormatException e) {
                ecran.setText("Erreur");
                return;
            }
        }
        operateur = "*";
        update = true;
    }

    // bouton /
    public void divClick(View view) {
        if (clicOperateur) {
            calcul();
            if (!ecran.getText().toString().equals("Erreur")) {
                ecran.setText(String.valueOf(chiffre1));
            }
        } else {
            try {
                chiffre1 = Double.parseDouble(ecran.getText().toString());
                clicOperateur = true;
            } catch (NumberFormatException e) {
                ecran.setText("Erreur");
                return;
            }
        }
        operateur = "/";
        update = true;
    }

    // méthode qui fait le calcul demandé par l'utilisateur
    private void calcul() {
        try {
            double chiffre2 = Double.parseDouble(ecran.getText().toString());

            switch (operateur) {
                case "+":
                    chiffre1 = chiffre1 + chiffre2;
                    break;
                case "-":
                    chiffre1 = chiffre1 - chiffre2;
                    break;
                case "*":
                    chiffre1 = chiffre1 * chiffre2;
                    break;
                case "/":
                    if (chiffre2 == 0) {
                        ecran.setText("Erreur");
                        chiffre1 = 0;
                        clicOperateur = false;
                        operateur = "";
                        return;
                    }
                    chiffre1 = chiffre1 / chiffre2;
                    break;
            }
            ecran.setText(String.valueOf(chiffre1));
        } catch (NumberFormatException e) {
            ecran.setText("Erreur");
            chiffre1 = 0;
            clicOperateur = false;
            operateur = "";
        }
    }

    // bouton C
    public void clearClick(View view) {
        ecran.setText("0");
        clicOperateur = false;
        update = false;
        chiffre1 = 0;
        operateur = "";
    }

    //bouton =
    public void egalClick(View view) {
        if (clicOperateur) {
            calcul();
            update = true;
            clicOperateur = false;
        }
    }

    //bouton .
    public void dotClick(View view) {
        String texteActuel = ecran.getText().toString();
        if (update) {
            ecran.setText("0.");
            update = false;
        } else if (!texteActuel.contains(".")) {
            ecran.setText(texteActuel + ".");
        }
    }
}
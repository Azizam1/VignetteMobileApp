package com.example.prix;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import android.app.Activity;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.ListView;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.SeekBar;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import com.google.android.material.dialog.MaterialAlertDialogBuilder;

public class MainActivity extends AppCompatActivity {

    private EditText edM;
    private Spinner spT;
    private SeekBar seekP;
    private RadioGroup rdgC;
    private RadioButton rdE;
    private Button btnA, btnE, btnV;
    private ListView lstA;
    private ArrayAdapter<Automobile> adpA;

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_main,menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        if (item.getItemId()==R.id.ajouter){
            ajouter();
        } else if (item.getItemId()==R.id.efface) {
            effacer();
        } else if (item.getItemId()==R.id.vider) {
            vider();
        }
        else {
            Quitter();
        }
        return super.onOptionsItemSelected(item);
    }

    private void Quitter() {
        finish();
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        initialiser();

    }
    private void initialiser() {
        edM = findViewById(R.id.edM);
        spT = findViewById(R.id.spT);
        seekP = findViewById(R.id.seekP);
        rdgC = findViewById(R.id.rdgC);
        rdE = findViewById(R.id.rdE);
        btnA = findViewById(R.id.btnA);
        btnE = findViewById(R.id.btnE);
        btnV = findViewById(R.id.btnV);
        lstA = findViewById(R.id.lstA);
        adpA= new ArrayAdapter<Automobile>(this, android.R.layout.simple_list_item_1);
        lstA.setAdapter(adpA);
        ecouteurs();

    }
    private void ecouteurs() {
       btnE.setOnClickListener(v -> effacer());
       btnA.setOnClickListener(v -> ajouter());
       btnV.setOnClickListener(v -> vider());
       lstA.setOnItemClickListener((parent, view, position , id) -> afficher(position));
    }

    private void ajouter() {
        if (!edM.getText().toString().isEmpty()){
            String matricule=edM.getText().toString();
            int type = spT.getSelectedItemPosition();
            int puissance = seekP.getProgress();
            String carburant="Essence";
            if (rdgC.getCheckedRadioButtonId()==R.id.rdD){
                carburant="GPL";
            }

            Automobile auto= new Automobile(matricule,type,puissance,carburant);
            adpA.add(auto);
            effacer();

        }else{
            Toast.makeText(this, "erreurrr", Toast.LENGTH_SHORT).show();
        }

    }

    private void effacer() {
        edM.setText("");
        spT.setSelection(0);
        seekP.setProgress(4);
        rdE.setChecked(true);
        m2://rdgC.check(R.id.rdE);
        edM.requestFocus();


    }

    private void vider() {
    AlertDialog.Builder alertdial= new AlertDialog.Builder(this);
    alertdial.setTitle("vider");
    alertdial.setMessage("voulez vouz videz?");
    alertdial.setPositiveButton("oui", new DialogInterface.OnClickListener() {
        @Override
        public void onClick(DialogInterface dialog, int which) {
            Toast.makeText(MainActivity.this, "vous avez cliquer sur oui", Toast.LENGTH_SHORT).show();
            adpA.clear();
        }

    });
    alertdial.setNegativeButton("non", new DialogInterface.OnClickListener() {
        @Override
        public void onClick(DialogInterface dialog, int which) {
            Toast.makeText(MainActivity.this, "vous avez cliquer sur non", Toast.LENGTH_SHORT).show();
        }
    });
    alertdial.setNeutralButton("Annuler", new DialogInterface.OnClickListener() {
        @Override
        public void onClick(DialogInterface dialog, int which) {
            Toast.makeText(MainActivity.this, "vous avez cliquer sur Annuler", Toast.LENGTH_SHORT).show();
        }
    });
    alertdial.show();

    }

    private void afficher(int position) {
        Automobile auto = adpA.getItem(position);
        if (auto != null) {
            LayoutInflater inflater = getLayoutInflater();
            View layout = inflater.inflate(R.layout.toast_layout, (ViewGroup) findViewById(R.id.LT_id));
            ImageView image = layout.findViewById(R.id.image);
            image.setImageResource(R.drawable.icar); // ton icône perso
            TextView text = layout.findViewById(R.id.text);
            String message = String.format("Matricule: %s\nType: %d\nPuissance: %d CV\nCarburant: %s", auto.getMatricule(), auto.getType(), auto.getPuissance(), auto.getCarburent());
            text.setText(message);

            Toast t = new Toast(getApplicationContext());
            t.setDuration(Toast.LENGTH_LONG);
            t.setView(layout);
            t.setGravity(Gravity.TOP | Gravity.CENTER_HORIZONTAL, 0, 100);
            t.show();
        }
    }

}

package com.example.zooexercise;

import android.os.AsyncTask;
import android.os.Bundle;
import android.view.View;
import android.widget.Adapter;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.Spinner;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.database.AbstractDatabase;
import com.example.entities.Animal;
import com.example.entities.Elephant;
import com.example.entities.Lion;
import com.example.entities.Parrot;

import java.util.Objects;

public class AddAnimal extends AppCompatActivity {
    private Button save;
    private Spinner speciesSpinner;
    private String name, description, diet, s, origin;
    private int age;
    private Animal animal;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.add_animal);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        speciesSpinner = findViewById(R.id.speciesSpinner);
        ArrayAdapter<CharSequence> adapter = ArrayAdapter.createFromResource(this, R.array.species_array, android.R.layout.simple_spinner_item);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        speciesSpinner.setAdapter(adapter);

        save = findViewById(R.id.btnSave);
        save.setOnClickListener(l -> {
            saveData();
        });

    }
    private void saveData(){
            name = findViewById(R.id.txtName).getContentDescription().toString();
            description = findViewById(R.id.txtDescription).getContentDescription().toString();
            origin = findViewById(R.id.txtOrigin).getContentDescription().toString();
            diet = findViewById(R.id.txtDiet).getContentDescription().toString();
            age = Integer.parseInt(findViewById(R.id.txtAge).getContentDescription().toString());

    }
    public abstract class SpinnerActivity extends AddAnimal implements AdapterView.OnItemSelectedListener{
        public void onItemSelected(AdapterView<?> parent, View view, int pos, long id){
        }
        public void onNothingSelected(AdapterView<?> parent){

        }
    }
    private void createObject(){
        if(Objects.equals(s, "Lion"))
        animal = new Lion() {
        };
        else if(Objects.equals(s, "Elephant")){
            animal = new Elephant(){
            };
        }
        else if(Objects.equals(s, "Parrot")){
            animal = new Parrot(){
            };
        }
    }

    private void save(){
        AsyncTask.execute(()->
        AbstractDatabase.getDatabase(this).getAnimalDao().insert(animal));
    }

}

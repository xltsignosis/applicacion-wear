package com.ssdev.weara01;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.function.Function;

public class MainActivity extends AppCompatActivity {


    ImageView imKotlin, imPHP, imPython;
    TextView txTitulo;

//    String Kotlin = "El gran libro de kotlin";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        funcionIDS();

        funcionClic();


    }

    private void funcionIDS() {
        //acceder a la parte visual a la parte logica
        imKotlin = findViewById(R.id.imageblackwatch_logo_ow);
        imPHP = findViewById(R.id.imageblackwatch_logo_ow);
        imPython = findViewById(R.id.imageblackwatch_logo_ow);

        txTitulo = findViewById(R.id.texTitulo);

    }

    private void funcionClic() {
        // imKotlin
        imKotlin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                txTitulo.setText("El gran libro de kotlin");

            }
        });

        imKotlin.setOnLongClickListener(new View.OnLongClickListener() {
            @Override
            public boolean onLongClick(View v) {

                Toast.makeText(MainActivity.this, "Para prgramadores de perfil \n backend", Toast.LENGTH_LONG).show();

                return false;
            }
        });
        // imPHP
        imPHP.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                txTitulo.setText("El gran libro de PHP");

            }
        });

        imPHP.setOnLongClickListener(new View.OnLongClickListener() {
            @Override
            public boolean onLongClick(View v) {
                Toast.makeText(MainActivity.this, "construir aplicaciones web \n dinamicas", Toast.LENGTH_LONG).show();
                return false;
            }
        });
        // imPython
        imPython.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                txTitulo.setText("Programacion con python");

            }
        });

        imPython.setOnLongClickListener(new View.OnLongClickListener() {
            @Override
            public boolean onLongClick(View v) {
                Toast.makeText(MainActivity.this, "Programacion backend, frontend \n y analisis de datos", Toast.LENGTH_LONG).show();
                return false;
            }
        });
    }
}
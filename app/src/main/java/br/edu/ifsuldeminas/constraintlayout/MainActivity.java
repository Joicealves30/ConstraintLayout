package br.edu.ifsuldeminas.constraintlayout;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Button btnBlogPost = findViewById(R.id.btnBlogPost);
        Button btnSerie = findViewById(R.id.btnSerie);
        Button btnConcurso = findViewById(R.id.btnConcurso);

        btnBlogPost.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, BlogPostActivity.class);
                startActivity(intent);
            }
        });

        btnSerie.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, SerieActivity.class);
                startActivity(intent);
            }
        });

        btnConcurso.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, ConcursoTextosActivity.class);
                startActivity(intent);
            }
        });
    }
}
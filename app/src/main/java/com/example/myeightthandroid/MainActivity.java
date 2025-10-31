package com.example.myeightthandroid;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;
import android.widget.TextView;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {
    DBHelper db;
    ListView listView;
    List<Person> people;
    ArrayAdapter<String> adapter;
    List<String> names;
    Button btnAdd, btnLogout;
    TextView tvWelcome;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Toolbar tb = findViewById(R.id.toolbar_main);
        tb.setTitle("Osteria Gia — Data");
        tb.setTitleTextColor(getResources().getColor(android.R.color.white));

        db = new DBHelper(this);
        listView = findViewById(R.id.list_people);
        btnAdd = findViewById(R.id.btn_add);
        btnLogout = findViewById(R.id.btn_logout);
        tvWelcome = findViewById(R.id.tv_welcome);

        // Tampilkan username yang dikirim dari LoginActivity
        Intent intent = getIntent();
        String username = intent.getStringExtra("username");
        if (username != null) {
            tvWelcome.setText("Selamat datang, " + username + "!");
        } else {
            tvWelcome.setText("Selamat datang di Osteria Gia!");
        }

        // Tombol tambah data
        btnAdd.setOnClickListener(v -> {
            startActivity(new Intent(MainActivity.this, CreateActivity.class));
        });

        // Tombol logout
        btnLogout.setOnClickListener(v -> {
            new AlertDialog.Builder(MainActivity.this)
                    .setTitle("Logout")
                    .setMessage("Apakah Anda yakin ingin keluar?")
                    .setPositiveButton("Ya", (dialog, which) -> {
                        Intent i = new Intent(MainActivity.this, LoginActivity.class);
                        i.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
                        startActivity(i);
                        finish();
                    })
                    .setNegativeButton("Batal", null)
                    .show();
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        refreshList();
    }

    void refreshList() {
        people = db.getAllPeople();
        names = new ArrayList<>();
        for (Person p : people) {
            names.add(p.getFullName() + " — " + p.getOccupation());
        }
        adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, names);
        listView.setAdapter(adapter);

        listView.setOnItemClickListener((parent, view, position, id) -> {
            final Person sel = people.get(position);
            CharSequence[] items = {"Lihat", "Edit", "Hapus"};
            new AlertDialog.Builder(MainActivity.this)
                    .setTitle(sel.getFullName())
                    .setItems(items, (dialog, which) -> {
                        if (which == 0) {
                            Intent i = new Intent(MainActivity.this, ViewActivity.class);
                            i.putExtra("id", sel.getId());
                            startActivity(i);
                        } else if (which == 1) {
                            Intent i = new Intent(MainActivity.this, UpdateActivity.class);
                            i.putExtra("id", sel.getId());
                            startActivity(i);
                        } else {
                            new AlertDialog.Builder(MainActivity.this)
                                    .setTitle("Hapus")
                                    .setMessage("Hapus data " + sel.getFullName() + " ?")
                                    .setPositiveButton("Ya", (d, w) -> {
                                        db.deletePerson(sel.getId());
                                        refreshList();
                                    })
                                    .setNegativeButton("Batal", null)
                                    .show();
                        }
                    }).show();
        });
    }
}

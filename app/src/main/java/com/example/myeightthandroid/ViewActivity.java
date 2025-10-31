package com.example.myeightthandroid;

import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class ViewActivity extends AppCompatActivity {
    DBHelper db;
    long id;
    TextView tv;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_view); // buat layout sederhana read-only

        id = getIntent().getLongExtra("id", -1);
        db = new DBHelper(this);

        tv = findViewById(R.id.tv_details);
        Person p = db.getPerson(id);
        if (p != null) {
            String s = "Nama: " + p.getFullName() + "\n"
                    + "DOB: " + p.getDob() + "\n"
                    + "Gender: " + p.getGender() + "\n"
                    + "Alamat: " + p.getAddress() + "\n"
                    + "HP: " + p.getPhone() + "\n"
                    + "Email: " + p.getEmail() + "\n"
                    + "Pekerjaan: " + p.getOccupation() + "\n"
                    + "Perusahaan: " + p.getCompany() + "\n"
                    + "Pendidikan: " + p.getEducation() + "\n"
                    + "Catatan: " + p.getNotes();
            tv.setText(s);
        }
    }
}

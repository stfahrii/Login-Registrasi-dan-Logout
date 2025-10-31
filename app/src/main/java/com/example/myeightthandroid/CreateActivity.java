package com.example.myeightthandroid;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class CreateActivity extends AppCompatActivity {
    DBHelper db;
    EditText etFull, etDob, etGender, etAddress, etPhone, etEmail, etOcc, etCompany, etEdu, etNotes;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_create);

        db = new DBHelper(this);

        // Hubungkan dengan field di XML
        etFull = findViewById(R.id.et_fullname);
        etDob = findViewById(R.id.et_dob);
        etGender = findViewById(R.id.et_gender);
        etAddress = findViewById(R.id.et_address);
        etPhone = findViewById(R.id.et_phone);
        etEmail = findViewById(R.id.et_email);
        etOcc = findViewById(R.id.et_occupation);
        etCompany = findViewById(R.id.et_company);
        etEdu = findViewById(R.id.et_education);
        etNotes = findViewById(R.id.et_notes);

        Button btnSave = findViewById(R.id.btn_save);
        Button btnCancel = findViewById(R.id.btn_cancel);

        // Tombol Simpan
        btnSave.setOnClickListener(v -> {
            Person p = new Person();
            p.setFullName(etFull.getText().toString().trim());
            p.setDob(etDob.getText().toString().trim());
            p.setGender(etGender.getText().toString().trim());
            p.setAddress(etAddress.getText().toString().trim());
            p.setPhone(etPhone.getText().toString().trim());
            p.setEmail(etEmail.getText().toString().trim());
            p.setOccupation(etOcc.getText().toString().trim());
            p.setCompany(etCompany.getText().toString().trim());
            p.setEducation(etEdu.getText().toString().trim());
            p.setNotes(etNotes.getText().toString().trim());

            long id = db.insertPerson(p);
            if (id > 0) {
                Toast.makeText(this, "Data berhasil disimpan", Toast.LENGTH_SHORT).show();
                finish(); // kembali ke MainActivity
            } else {
                Toast.makeText(this, "Gagal menyimpan data", Toast.LENGTH_SHORT).show();
            }
        });

        // Tombol Batal
        btnCancel.setOnClickListener(v -> finish());
    }
}

package com.example.myeightthandroid;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class UpdateActivity extends AppCompatActivity {
    DBHelper db;
    EditText etFull, etDob, etGender, etAddress, etPhone, etEmail, etOcc, etCompany, etEdu, etNotes;
    long id;
    Person person;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_update);

        db = new DBHelper(this);
        id = getIntent().getLongExtra("id", -1);

        // Ambil reference ke semua field (id sama dengan activity_create.xml)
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

        // Load data dari DB sesuai id
        person = db.getPerson(id);
        if (person != null) {
            etFull.setText(person.getFullName());
            etDob.setText(person.getDob());
            etGender.setText(person.getGender());
            etAddress.setText(person.getAddress());
            etPhone.setText(person.getPhone());
            etEmail.setText(person.getEmail());
            etOcc.setText(person.getOccupation());
            etCompany.setText(person.getCompany());
            etEdu.setText(person.getEducation());
            etNotes.setText(person.getNotes());
        }

        // Tombol Update
        btnSave.setOnClickListener(v -> {
            if (person != null) {
                person.setFullName(etFull.getText().toString().trim());
                person.setDob(etDob.getText().toString().trim());
                person.setGender(etGender.getText().toString().trim());
                person.setAddress(etAddress.getText().toString().trim());
                person.setPhone(etPhone.getText().toString().trim());
                person.setEmail(etEmail.getText().toString().trim());
                person.setOccupation(etOcc.getText().toString().trim());
                person.setCompany(etCompany.getText().toString().trim());
                person.setEducation(etEdu.getText().toString().trim());
                person.setNotes(etNotes.getText().toString().trim());

                int rows = db.updatePerson(person);
                if (rows > 0) {
                    Toast.makeText(this, "Data berhasil diperbarui", Toast.LENGTH_SHORT).show();
                    finish();
                } else {
                    Toast.makeText(this, "Gagal memperbarui data", Toast.LENGTH_SHORT).show();
                }
            }
        });

        // Tombol Batal
        btnCancel.setOnClickListener(v -> finish());
    }
}

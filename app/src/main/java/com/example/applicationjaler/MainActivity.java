package com.example.applicationjaler;

import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.applicationjaler.R;

public class MainActivity extends AppCompatActivity {

    EditText edtNama, edtPassword, edtEmail, edtAddress;
    Spinner spJurusan;
    RadioGroup rgSemester;
    CheckBox cbAgree;
    Button btnRegister;
    TextView txtHasil;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        edtNama = findViewById(R.id.edtNama);
        edtPassword = findViewById(R.id.edtPassword);
        edtEmail = findViewById(R.id.edtEmail);
        edtAddress = findViewById(R.id.edtAddress);

        spJurusan = findViewById(R.id.spJurusan);
        rgSemester = findViewById(R.id.rgSemester);

        cbAgree = findViewById(R.id.cbAgree);
        btnRegister = findViewById(R.id.btnRegister);

        txtHasil = findViewById(R.id.txtHasil);

        String[] jurusan = {
                "-- Pilih Jurusan --",
                "Teknik Informatika",
                "Sistem Informasi",
                "Ilmu Komputer"
        };

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_dropdown_item,
                jurusan
        );

        spJurusan.setAdapter(adapter);

        btnRegister.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                String nama = edtNama.getText().toString();
                String password = edtPassword.getText().toString();
                String email = edtEmail.getText().toString();
                String address = edtAddress.getText().toString();

                String jurusanDipilih = spJurusan.getSelectedItem().toString();

                int selectedId = rgSemester.getCheckedRadioButtonId();

                if (nama.isEmpty() ||
                        password.isEmpty() ||
                        email.isEmpty() ||
                        address.isEmpty()) {

                    Toast.makeText(MainActivity.this,
                            "Semua field harus diisi",
                            Toast.LENGTH_SHORT).show();
                    return;
                }

                if (jurusanDipilih.equals("-- Pilih Jurusan --")) {
                    Toast.makeText(MainActivity.this,
                            "Pilih jurusan terlebih dahulu",
                            Toast.LENGTH_SHORT).show();
                    return;
                }

                if (selectedId == -1) {
                    Toast.makeText(MainActivity.this,
                            "Pilih semester",
                            Toast.LENGTH_SHORT).show();
                    return;
                }

                if (!cbAgree.isChecked()) {
                    Toast.makeText(MainActivity.this,
                            "Checklist agreement terlebih dahulu",
                            Toast.LENGTH_SHORT).show();
                    return;
                }

                RadioButton rbSemester = findViewById(selectedId);
                String semester = rbSemester.getText().toString();

                String hasil =
                        "Data yang Didaftarkan\n\n" +
                                "Nama : " + nama + "\n" +
                                "Email : " + email + "\n" +
                                "Address : " + address + "\n" +
                                "Jurusan : " + jurusanDipilih + "\n" +
                                "Semester : " + semester;

                txtHasil.setText(hasil);

                Toast.makeText(MainActivity.this,
                        "Registrasi berhasil",
                        Toast.LENGTH_SHORT).show();
            }
        });

    }
}
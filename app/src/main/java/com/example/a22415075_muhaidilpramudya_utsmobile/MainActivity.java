package com.example.a22415075_muhaidilpramudya_utsmobile;

import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

/**
 * Class MainActivity menangani logika interaktif aplikasi MrPotato.
 * Kelas ini mengatur visibilitas 10 bagian tubuh/aksesoris karakter Mr. Potato
 * berdasarkan status centang CheckBox dan tombol aksi massal (Tampilkan Semua / Sembunyikan Semua),
 * serta mencatat aktivitas pada Logcat dan menampilkan pesan Toast.
 *
 * @author Muh Aidil Pramudya (NIM: 22415075)
 */
public class MainActivity extends AppCompatActivity {

    /** TAG konstanta untuk pencatatan log pada Logcat */
    private static final String TAG = "MrPotatoApp";

    // Deklarasi komponen View identitas mahasiswa
    private ImageView imgProfil;
    private TextView tvNama;
    private TextView tvNim;

    // Deklarasi 11 ImageView karakter MrPotato
    private ImageView imgBody;
    private ImageView imgEars;
    private ImageView imgArms;
    private ImageView imgShoes;
    private ImageView imgEyes;
    private ImageView imgMouth;
    private ImageView imgEyebrows;
    private ImageView imgMustache;
    private ImageView imgNose;
    private ImageView imgGlasses;
    private ImageView imgHat;

    // Deklarasi 10 CheckBox kontrol aksesoris/bagian tubuh
    private CheckBox cbHat;
    private CheckBox cbEyebrows;
    private CheckBox cbNose;
    private CheckBox cbEars;
    private CheckBox cbArms;
    private CheckBox cbMouth;
    private CheckBox cbEyes;
    private CheckBox cbMustache;
    private CheckBox cbGlasses;
    private CheckBox cbShoes;

    // Deklarasi 2 tombol bonus
    private Button btnShowAll;
    private Button btnHideAll;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        Log.d(TAG, "onCreate dipanggil: Inisialisasi komponen dan view aplikasi");

        // Inisialisasi seluruh komponen View dari file layout XML
        initViews();

        // Memasang OnCheckedChangeListener pada 10 CheckBox menggunakan helper method ringkas
        setupCheckBoxListeners();

        // Memasang OnClickListener pada tombol bonus (Tampilkan Semua & Sembunyikan Semua)
        setupBonusButtonListeners();
    }

    /**
     * Inisialisasi seluruh elemen UI berdasarkan ID dari layout XML.
     */
    private void initViews() {
        // Inisialisasi view identitas mahasiswa
        imgProfil = findViewById(R.id.imgProfil);
        tvNama = findViewById(R.id.tvNama);
        tvNim = findViewById(R.id.tvNim);

        // Inisialisasi ImageView bagian tubuh/aksesoris karakter MrPotato
        imgBody = findViewById(R.id.imgBody);
        imgEars = findViewById(R.id.imgEars);
        imgArms = findViewById(R.id.imgArms);
        imgShoes = findViewById(R.id.imgShoes);
        imgEyes = findViewById(R.id.imgEyes);
        imgMouth = findViewById(R.id.imgMouth);
        imgEyebrows = findViewById(R.id.imgEyebrows);
        imgMustache = findViewById(R.id.imgMustache);
        imgNose = findViewById(R.id.imgNose);
        imgGlasses = findViewById(R.id.imgGlasses);
        imgHat = findViewById(R.id.imgHat);

        // Inisialisasi CheckBox kontrol aksesoris
        cbHat = findViewById(R.id.cbHat);
        cbEyebrows = findViewById(R.id.cbEyebrows);
        cbNose = findViewById(R.id.cbNose);
        cbEars = findViewById(R.id.cbEars);
        cbArms = findViewById(R.id.cbArms);
        cbMouth = findViewById(R.id.cbMouth);
        cbEyes = findViewById(R.id.cbEyes);
        cbMustache = findViewById(R.id.cbMustache);
        cbGlasses = findViewById(R.id.cbGlasses);
        cbShoes = findViewById(R.id.cbShoes);

        // Inisialisasi tombol bonus
        btnShowAll = findViewById(R.id.btnShowAll);
        btnHideAll = findViewById(R.id.btnHideAll);
    }

    /**
     * Memasang listener OnCheckedChangeListener untuk seluruh CheckBox
     * dengan memanfaatkan helper method ringkas tanpa duplikasi kode.
     */
    private void setupCheckBoxListeners() {
        bindCheckBoxToImage(cbHat, imgHat, getString(R.string.label_hat));
        bindCheckBoxToImage(cbEyebrows, imgEyebrows, getString(R.string.label_eyebrows));
        bindCheckBoxToImage(cbNose, imgNose, getString(R.string.label_nose));
        bindCheckBoxToImage(cbEars, imgEars, getString(R.string.label_ears));
        bindCheckBoxToImage(cbArms, imgArms, getString(R.string.label_arms));
        bindCheckBoxToImage(cbMouth, imgMouth, getString(R.string.label_mouth));
        bindCheckBoxToImage(cbEyes, imgEyes, getString(R.string.label_eyes));
        bindCheckBoxToImage(cbMustache, imgMustache, getString(R.string.label_mustache));
        bindCheckBoxToImage(cbGlasses, imgGlasses, getString(R.string.label_glasses));
        bindCheckBoxToImage(cbShoes, imgShoes, getString(R.string.label_shoes));
    }

    /**
     * Method helper ringkas untuk menghubungkan CheckBox dengan ImageView terkait.
     * Saat status centang berubah:
     * - Mengubah visibilitas ImageView (View.VISIBLE atau View.INVISIBLE)
     * - Menampilkan Toast singkat perubahan status
     * - Mencetak log status ke Logcat
     *
     * @param checkBox  CheckBox yang dipasang listener
     * @param imageView ImageView karakter yang akan diatur visibilitasnya
     * @param partName  Nama aksesoris/bagian tubuh untuk pesan Toast dan Log
     */
    private void bindCheckBoxToImage(CheckBox checkBox, ImageView imageView, String partName) {
        checkBox.setOnCheckedChangeListener((buttonView, isChecked) -> {
            // Ubah visibilitas ImageView sesuai status centang
            imageView.setVisibility(isChecked ? View.VISIBLE : View.INVISIBLE);

            // Tampilkan pesan Toast singkat
            String message = getString(isChecked ? R.string.toast_part_shown : R.string.toast_part_hidden, partName);
            Toast.makeText(MainActivity.this, message, Toast.LENGTH_SHORT).show();

            // Cetak pesan log status perubahan di Logcat
            Log.d(TAG, "Status " + partName + ": " + (isChecked ? "DITAMPILKAN" : "DISEMBUNYIKAN"));
        });
    }

    /**
     * Memasang listener OnClickListener untuk tombol bonus "Tampilkan Semua" dan "Sembunyikan Semua".
     */
    private void setupBonusButtonListeners() {
        btnShowAll.setOnClickListener(v -> setAllPartsChecked(true));
        btnHideAll.setOnClickListener(v -> setAllPartsChecked(false));
    }

    /**
     * Mengubah status centang seluruh CheckBox secara sekaligus dan
     * menyinkronkan visibilitas seluruh ImageView bagian tubuh.
     *
     * @param isChecked true untuk menampilkan semua, false untuk menyembunyikan semua
     */
    private void setAllPartsChecked(boolean isChecked) {
        CheckBox[] checkBoxes = {
            cbHat, cbEyebrows, cbNose, cbEars, cbArms,
            cbMouth, cbEyes, cbMustache, cbGlasses, cbShoes
        };

        ImageView[] imageViews = {
            imgHat, imgEyebrows, imgNose, imgEars, imgArms,
            imgMouth, imgEyes, imgMustache, imgGlasses, imgShoes
        };

        for (int i = 0; i < checkBoxes.length; i++) {
            checkBoxes[i].setChecked(isChecked);
            imageViews[i].setVisibility(isChecked ? View.VISIBLE : View.INVISIBLE);
        }

        // Tampilkan pesan Toast ringkasan aksi massal
        String message = getString(isChecked ? R.string.toast_show_all : R.string.toast_hide_all);
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show();

        // Cetak log aksi massal pada Logcat
        Log.d(TAG, "Tombol " + (isChecked ? "Tampilkan Semua" : "Sembunyikan Semua") + " diklik");
    }

    // ================================================
    // IMPLEMENTASI SIKLUS HIDUP ACTIVITY (LIFECYCLE)
    // ================================================

    @Override
    protected void onStart() {
        super.onStart();
        Log.d(TAG, "onStart dipanggil: Activity mulai terlihat oleh pengguna");
    }

    @Override
    protected void onResume() {
        super.onResume();
        Log.d(TAG, "onResume dipanggil: Activity siap berinteraksi dengan pengguna");
    }

    @Override
    protected void onPause() {
        super.onPause();
        Log.d(TAG, "onPause dipanggil: Activity kehilangan fokus sementara");
    }

    @Override
    protected void onStop() {
        super.onStop();
        Log.d(TAG, "onStop dipanggil: Activity tidak lagi terlihat di layar");
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        Log.d(TAG, "onDestroy dipanggil: Activity sedang dihancurkan/dibersihkan");
    }
}

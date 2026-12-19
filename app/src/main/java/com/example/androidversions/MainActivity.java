package com.example.androidversions;

import android.os.Bundle;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.snackbar.Snackbar;

import java.text.Collator;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;

public class MainActivity extends AppCompatActivity {

    private List<AndroidVersion> versionList;
    private AndroidVersionAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        RecyclerView recyclerView = findViewById(R.id.recycler_view);
        Button sortButton = findViewById(R.id.sort_button);

        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        versionList = new ArrayList<>();
        versionList.add(new AndroidVersion(R.drawable.images_1, "Donut", "1.6"));
        versionList.add(new AndroidVersion(R.drawable.images_2, "Éclair", "2.0 – 2.1"));
        versionList.add(new AndroidVersion(R.drawable.images_3, "Froyo", "2.2 – 2.2.3"));
        versionList.add(new AndroidVersion(R.drawable.images_4, "Gingerbread", "2.3 – 2.3.7"));
        versionList.add(new AndroidVersion(R.drawable.images_5, "Honeycomb", "3.0 – 3.2.6"));
        versionList.add(new AndroidVersion(R.drawable.images_6, "Ice Cream Sandwich", "4.0 – 4.0.4"));
        versionList.add(new AndroidVersion(R.drawable.images_7, "Jelly Bean", "4.1 – 4.3.1"));
        versionList.add(new AndroidVersion(R.drawable.images_8, "KitKat", "4.4 – 4.4.4"));
        versionList.add(new AndroidVersion(R.drawable.images_9, "Lollipop", "5.0 – 5.1.1"));
        versionList.add(new AndroidVersion(R.drawable.images_10, "Marshmallow", "6.0 – 6.0.1"));
        versionList.add(new AndroidVersion(R.drawable.images_11, "Nougat", "7.0 – 7.1.2"));
        versionList.add(new AndroidVersion(R.drawable.images_12, "Oreo", "8.0 – 8.1"));

        adapter = new AndroidVersionAdapter(versionList, version ->
                Snackbar.make(findViewById(R.id.main),
                        "You selected: " + version.getCodeName() + " (" + version.getVersion() + ")",
                        Snackbar.LENGTH_SHORT).show()
        );

        recyclerView.setAdapter(adapter);

        sortButton.setOnClickListener(v -> {
            Collator collator = Collator.getInstance(new Locale("en", "US"));
            Collections.sort(versionList, (v1, v2) -> collator.compare(v1.getCodeName(), v2.getCodeName()));
            adapter.notifyDataSetChanged();
            Snackbar.make(findViewById(R.id.main), "Sorted alphabetically", Snackbar.LENGTH_SHORT).show();
        });
    }
}
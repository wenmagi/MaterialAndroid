package com.screens.activity.carousel;

import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.appbar.MaterialToolbar;
import com.screens.R;
import com.screens.adapter.AdapterCarousel;
import com.screens.data.DataGenerator;
import com.screens.helper.StartSnapHelper;
import com.screens.model.Image;
import com.screens.utils.Tools;

import java.util.List;

public class CarouselBasicM3 extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_carousel_basic_m3);


        RecyclerView recycler = findViewById(R.id.recycler);
        // generate data
        List<Image> items = DataGenerator.getImageDate(this);

        recycler.setAdapter(new AdapterCarousel(this, items));

        initToolbar();
    }

    private void initToolbar() {
        MaterialToolbar material_toolbar = findViewById(R.id.material_toolbar);
        setSupportActionBar(material_toolbar);
        Tools.setSystemBarColor(this, R.color.grey_5);
        Tools.setSystemBarLight(this);
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_search_setting, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        if (item.getItemId() == android.R.id.home) {
            finish();
        } else {
            Toast.makeText(getApplicationContext(), item.getTitle(), Toast.LENGTH_SHORT).show();
        }
        return super.onOptionsItemSelected(item);
    }
}
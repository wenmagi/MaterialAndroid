package com.screens.activity.picker;

import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.datepicker.MaterialDatePicker;
import com.google.android.material.datepicker.MaterialPickerOnPositiveButtonClickListener;
import com.screens.R;
import com.screens.utils.Tools;

public class PickerDateM3 extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_picker_date_m3);
        initToolbar();
    }

    private void initToolbar() {
        MaterialToolbar material_toolbar = findViewById(R.id.material_toolbar);
        setSupportActionBar(material_toolbar);
        Tools.setSystemBarColor(this, R.color.grey_5);
        Tools.setSystemBarLight(this);
    }

    public void clickAction(View view) {
        int id = view.getId();
        if (id == R.id.date_pick) {
            MaterialDatePicker.Builder materialDateBuilder = MaterialDatePicker.Builder.datePicker();
            materialDateBuilder.setTitleText("Select date");
            MaterialDatePicker materialDatePicker = materialDateBuilder.build();
            materialDatePicker.show(getSupportFragmentManager(), "DATE_PICKER");
            materialDatePicker.addOnPositiveButtonClickListener(new MaterialPickerOnPositiveButtonClickListener() {
                @Override
                public void onPositiveButtonClick(Object selection) {
                    ((Button) findViewById(R.id.date_pick)).setText("DATE PICK : " + materialDatePicker.getHeaderText());
                }
            });

        } else if (id == R.id.date_range_pick) {
            MaterialDatePicker.Builder materialDateBuilder2 = MaterialDatePicker.Builder.dateRangePicker();
            materialDateBuilder2.setTitleText("Select date range");
            MaterialDatePicker materialDatePicker2 = materialDateBuilder2.build();
            materialDatePicker2.show(getSupportFragmentManager(), "DATE_RANGE_PICKER");
            materialDatePicker2.addOnPositiveButtonClickListener(new MaterialPickerOnPositiveButtonClickListener() {
                @Override
                public void onPositiveButtonClick(Object selection) {
                    ((Button) findViewById(R.id.date_range_pick)).setText("DATE RANGE PICK : " + materialDatePicker2.getHeaderText());
                }
            });
        }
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
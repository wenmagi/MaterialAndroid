package com.screens.activity.toolbar;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;

import com.screens.R;
import com.screens.utils.Tools;

public class ToolbarBottomM3 extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_toolbar_bottom_m3);

        Tools.setSystemBarColor(this, R.color.grey_5);
        Tools.setSystemBarLight(this);
    }

}
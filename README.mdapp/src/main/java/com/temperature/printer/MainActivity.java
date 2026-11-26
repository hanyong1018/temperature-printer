package com.temperature.printer;

import android.app.Activity;
import android.os.Bundle;
import android.content.SharedPreferences;
import android.widget.*;
import android.view.Gravity;

public class MainActivity extends Activity {

    EditText vehicle;
    SharedPreferences prefs;

    @Override
    public void onCreate(Bundle state) {
        super.onCreate(state);

        prefs = getSharedPreferences("settings", MODE_PRIVATE);

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(30, 40, 30, 30);

        TextView title = new TextView(this);
        title.setText("차량번호 설정");
        title.setTextSize(24);
        title.setGravity(Gravity.CENTER);
        layout.addView(title);

        vehicle = new EditText(this);
        vehicle.setSingleLine(true);
        vehicle.setText(prefs.getString("vehicle", "6282"));
        vehicle.setHint("차량번호 입력");
        layout.addView(vehicle);

        Button save = new Button(this);
        save.setText("차량번호 저장");
        layout.addView(save);

        save.setOnClickListener(v -> {
            String number = vehicle.getText().toString().trim();

            if (number.isEmpty()) {
                vehicle.setError("차량번호를 입력하세요");
                return;
            }

            prefs.edit().putString("vehicle", number).apply();

            Toast.makeText(this,
                "차량번호 저장 완료",
                Toast.LENGTH_SHORT).show();
        });

        setContentView(layout);
    }
}

package com.simats.smrnew;

import android.content.Context;
import android.os.Bundle;
import android.os.VibrationEffect;
import android.os.Vibrator;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.toolbox.JsonObjectRequest;
import com.android.volley.toolbox.Volley;

import org.json.JSONException;
import org.json.JSONObject;

public class RemoteActivity extends AppCompatActivity {
    private String roomId, roomName;
    private RequestQueue requestQueue;
    private Vibrator vibrator;

    private LinearLayout layoutTvRemote, layoutAcRemote;
    private Button btnModeTv, btnModeAc;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_remote);

        roomId = getIntent().getStringExtra("ROOM_ID");
        roomName = getIntent().getStringExtra("ROOM_NAME");

        TextView tvRoomTitle = findViewById(R.id.tvRoomTitle);
        if (roomName != null) tvRoomTitle.setText(roomName);

        requestQueue = Volley.newRequestQueue(this);
        vibrator = (Vibrator) getSystemService(Context.VIBRATOR_SERVICE);

        layoutTvRemote = findViewById(R.id.layoutTvRemote);
        layoutAcRemote = findViewById(R.id.layoutAcRemote);
        btnModeTv = findViewById(R.id.btnModeTv);
        btnModeAc = findViewById(R.id.btnModeAc);

        findViewById(R.id.btnBack).setOnClickListener(v -> finish());

        setupModes();
        setupTvButtons();
        setupAcButtons();
    }

    private void setupModes() {
        btnModeTv.setOnClickListener(v -> {
            layoutTvRemote.setVisibility(View.VISIBLE);
            layoutAcRemote.setVisibility(View.GONE);
            btnModeTv.setBackgroundResource(R.drawable.btn_primary);
            btnModeTv.setTextColor(getResources().getColor(R.color.white));
            btnModeAc.setBackgroundResource(android.R.color.transparent);
            btnModeAc.setTextColor(getResources().getColor(R.color.gray));
        });

        btnModeAc.setOnClickListener(v -> {
            layoutTvRemote.setVisibility(View.GONE);
            layoutAcRemote.setVisibility(View.VISIBLE);
            btnModeAc.setBackgroundResource(R.drawable.btn_primary);
            btnModeAc.setTextColor(getResources().getColor(R.color.white));
            btnModeTv.setBackgroundResource(android.R.color.transparent);
            btnModeTv.setTextColor(getResources().getColor(R.color.gray));
        });
    }

    private void setupTvButtons() {
        int[] tvButtonIds = {R.id.btnTvPower, R.id.btnTvSettings, R.id.btnTvBack, R.id.btnTvUp, R.id.btnTvDown, R.id.btnTvLeft, R.id.btnTvRight, R.id.btnTvOk};
        for (int id : tvButtonIds) {
            Button btn = findViewById(id);
            if (btn != null) {
                btn.setOnClickListener(v -> {
                    animateButton(btn);
                    String cmd = "BUTTON";
                    if (id == R.id.btnTvPower) cmd = "POWER";
                    sendCommand("TV", cmd, btn.getText().toString());
                });
            }
        }
    }

    private void setupAcButtons() {
        int[] acButtonIds = {R.id.btnAcPower, R.id.btnAcMode, R.id.btnAcSpeed, R.id.btnAcTempDown, R.id.btnAcTempUp};
        for (int id : acButtonIds) {
            Button btn = findViewById(id);
            if (btn != null) {
                btn.setOnClickListener(v -> {
                    animateButton(btn);
                    String cmd = "BUTTON";
                    if (id == R.id.btnAcPower) cmd = "POWER";
                    else if (id == R.id.btnAcTempDown || id == R.id.btnAcTempUp) cmd = "TEMP";
                    sendCommand("AC", cmd, btn.getText().toString());
                });
            }
        }
    }

    private void animateButton(View v) {
        if (vibrator != null && vibrator.hasVibrator()) {
            vibrator.vibrate(VibrationEffect.createOneShot(30, VibrationEffect.DEFAULT_AMPLITUDE));
        }
        v.animate().scaleX(0.9f).scaleY(0.9f).setDuration(50).withEndAction(() -> {
            v.animate().scaleX(1.0f).scaleY(1.0f).setDuration(50).start();
        }).start();
    }

    private void sendCommand(String device, String command, String value) {
        Toast.makeText(this, "Sending command...", Toast.LENGTH_SHORT).show();

        String url = Constants.BASE_URL + "/send-command";
        JSONObject payload = new JSONObject();
        try {
            payload.put("roomId", roomId);
            payload.put("device", device);
            payload.put("command", command);
            payload.put("value", value);
        } catch (JSONException e) {
            e.printStackTrace();
        }

        JsonObjectRequest request = new JsonObjectRequest(Request.Method.POST, url, payload,
                response -> {
                    try {
                        String msg = response.getString("message");
                        Toast.makeText(this, msg, Toast.LENGTH_SHORT).show();
                    } catch (JSONException e) {
                        e.printStackTrace();
                    }
                },
                error -> {
                    Log.e("Remote", "Error sending command", error);
                    Toast.makeText(this, "Failed. Is backend running?", Toast.LENGTH_SHORT).show();
                });

        requestQueue.add(request);
    }
}

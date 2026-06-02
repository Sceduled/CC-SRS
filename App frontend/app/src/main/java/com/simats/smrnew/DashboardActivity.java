package com.simats.smrnew;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.toolbox.JsonObjectRequest;
import com.android.volley.toolbox.Volley;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class DashboardActivity extends AppCompatActivity {
    private LinearLayout roomsListContainer;
    private RequestQueue requestQueue;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);

        roomsListContainer = findViewById(R.id.roomsListContainer);
        requestQueue = Volley.newRequestQueue(this);

        findViewById(R.id.navQuick).setOnClickListener(v -> {
            startActivity(new Intent(this, QuickAccessActivity.class));
        });
        findViewById(R.id.navHistory).setOnClickListener(v -> {
            startActivity(new Intent(this, HistoryActivity.class));
        });
        findViewById(R.id.navProfile).setOnClickListener(v -> {
            startActivity(new Intent(this, ProfileActivity.class));
        });

        fetchRooms();
    }

    private void fetchRooms() {
        String url = Constants.BASE_URL + "/rooms";
        
        JsonObjectRequest request = new JsonObjectRequest(Request.Method.GET, url, null,
                response -> {
                    try {
                        if (response.getBoolean("success")) {
                            JSONArray data = response.getJSONArray("data");
                            for (int i = 0; i < data.length(); i++) {
                                JSONObject room = data.getJSONObject(i);
                                addRoomCard(room.getString("id"), room.getString("name"), room.getString("type"), room.getString("desc"));
                            }
                        }
                    } catch (JSONException e) {
                        e.printStackTrace();
                    }
                },
                error -> {
                    Log.e("Dashboard", "Error fetching rooms", error);
                    Toast.makeText(this, "Failed to load from backend, using offline data", Toast.LENGTH_SHORT).show();
                    // Fallback mock data
                    addRoomCard("R101", "ROOM 101", "Computer Lab", "T16-F01-W01-R01");
                    addRoomCard("R102", "ROOM 102", "AI Lab", "T16-F01-W01-R02");
                    addRoomCard("R103", "ROOM 103", "Class Room", "T16-F01-W01-R03");
                    addRoomCard("R201", "ROOM 201", "Class Room", "T16-F02-W02-R01");
                    addRoomCard("R202", "ROOM 202", "Class Room", "T16-F02-W02-R02");
                    addRoomCard("R305", "ROOM 305", "Computer Lab", "T16-F03-W03-R05");
                    addRoomCard("R310", "ROOM 310", "Class Room", "T16-F03-W03-R10");
                    addRoomCard("R402", "ROOM 402", "Class Room", "T16-F04-W04-R02");
                    addRoomCard("R501", "ROOM 501", "Class Room", "T16-F05-W05-R01");
                });

        requestQueue.add(request);
    }

    private void addRoomCard(String id, String name, String type, String desc) {
        View view = LayoutInflater.from(this).inflate(R.layout.item_room, roomsListContainer, false);
        
        TextView tvRoomName = view.findViewById(R.id.tvRoomName);
        TextView tvRoomType = view.findViewById(R.id.tvRoomType);
        TextView tvRoomDesc = view.findViewById(R.id.tvRoomDesc);
        
        tvRoomName.setText(name);
        tvRoomType.setText(type.toUpperCase());
        tvRoomDesc.setText(desc);
        
        view.setOnClickListener(v -> {
            Intent intent = new Intent(DashboardActivity.this, RemoteActivity.class);
            intent.putExtra("ROOM_ID", id);
            intent.putExtra("ROOM_NAME", name);
            startActivity(intent);
        });
        
        roomsListContainer.addView(view);
    }
}

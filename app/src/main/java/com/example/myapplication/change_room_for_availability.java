package com.example.myapplication;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import android.content.Intent;
import android.widget.PopupMenu;
import android.view.MenuItem;

public class change_room_for_availability extends AppCompatActivity {
    private Button profilebutton, backbtn;
    private Button  meetingroom1, meetingroom2, meetingroom3, meetingroom4, meetingroom5, seminarroom1, seminarroom2;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.change_room_for_availability);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.change_room), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        profilebutton = findViewById(R.id.profilebutton_main);
        profilebutton.setOnClickListener(v -> {
            PopupMenu popup = new PopupMenu(this, v);
            popup.getMenuInflater().inflate(R.menu.manager_menu, popup.getMenu());
            popup.setOnMenuItemClickListener(item -> onOptionsItemsSelected(item));
            popup.show();

        });
        meetingroom1 = findViewById(R.id.meetingroom1);
        meetingroom1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(change_room_for_availability.this, room_availability.class);//change to employeerequests
                startActivity(intent);
            }
        });
        meetingroom2 = findViewById(R.id.meetingroom2);
        meetingroom2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(change_room_for_availability.this, room_availability.class);//change to employeerequests
                startActivity(intent);
            }
        });
        meetingroom3 = findViewById(R.id.meetingroom3);
        meetingroom3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(change_room_for_availability.this, room_availability.class);//change to employeerequests
                startActivity(intent);
            }
        });
        meetingroom4 = findViewById(R.id.meetingroom4);
        meetingroom4.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(change_room_for_availability.this, room_availability.class);//change to employeerequests
                startActivity(intent);
            }
        });
        meetingroom5 = findViewById(R.id.meetingroom5);
        meetingroom5.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(change_room_for_availability.this, room_availability.class);//change to employeerequests
                startActivity(intent);
            }
        });
        seminarroom1 = findViewById(R.id.seminarroom1);
        seminarroom1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(change_room_for_availability.this, room_availability.class);//change to employeerequests
                startActivity(intent);
            }
        });
        seminarroom2 = findViewById(R.id.seminarroom2);
        seminarroom2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(change_room_for_availability.this, room_availability.class);//change to employeerequests
                startActivity(intent);
            }
        });
        backbtn = findViewById(R.id.backbtn);
        backbtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(change_room_for_availability.this, room_availability.class);//change to employeerequests
                startActivity(intent);
            }
        });







    }


    public boolean onOptionsItemsSelected(MenuItem item){
        if(item.getItemId() == R.id.homebtn){
            Intent intent = new Intent(this, manager_home_screen.class);
            startActivity(intent);
            return true;
        }else if(item.getItemId() == R.id.pending_requests){
            Intent intent = new Intent(this, booking_requests.class);
            startActivity(intent);
            return true;
        }else if(item.getItemId() == R.id.logoutbtn){
            Intent intent = new Intent(this, logout_msg.class);
            startActivity(intent);
            return true;
        }else if(item.getItemId() == R.id.my_bookings){
            Intent intent = new Intent(this, manager_bookings.class);
            startActivity(intent);
            return true;
        }
        else if(item.getItemId() == R.id.room_availabilities){
            Intent intent = new Intent(this, room_availability.class);
            startActivity(intent);
            return true;
        }

        else{
            return true;
        }
    }
}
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

public class manager_success_for_employee_booking extends AppCompatActivity {
    private Button profilebutton;
    private Button homebtn, my_bookings, employee_requests;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.manager_success_for_employee_booking);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.m_success_for_emp_booking), (v, insets) -> {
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
        homebtn = findViewById(R.id.homebtn);
        homebtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(manager_success_for_employee_booking.this, manager_home_screen.class);//change to managerconfirmself
                startActivity(intent);
            }
        });
        my_bookings = findViewById(R.id.my_bookings);
        my_bookings.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(manager_success_for_employee_booking.this, manager_bookings.class);//change to mybookings
                startActivity(intent);
            }
        });
        employee_requests = findViewById(R.id.employee_requests);
        employee_requests.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(manager_success_for_employee_booking.this, booking_requests.class);//change to employeerequests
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
            Intent intent = new Intent(this, manager_employee_requests.class);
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
        }else if(item.getItemId() == R.id.room_availabilities){
            Intent intent = new Intent(this, room_availability.class);
            startActivity(intent);
            return true;
        }
        else{
            return true;
        }
    }
}
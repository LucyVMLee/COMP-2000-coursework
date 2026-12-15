package com.example.myapplication;

import android.content.res.ColorStateList;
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
import android.widget.Toast;

public class manager_confirm_self_booking extends AppCompatActivity {
    private Button profilebutton;
    private Button gotootherbookings;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.manager_self_booking_confirmation);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.manager_self_booking_confirmation), (v, insets) -> {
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
        gotootherbookings = findViewById(R.id.other_requests);
        gotootherbookings.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(manager_confirm_self_booking.this, manager_bookings.class);//change to managerconfirmself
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
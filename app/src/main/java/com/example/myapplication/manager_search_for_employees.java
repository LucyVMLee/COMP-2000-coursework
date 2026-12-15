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

public class manager_search_for_employees extends AppCompatActivity {
    private Button profilebutton;
    private Button backBtn;
    private Button employeex;
    private Button employeey;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.manager_search_for_employee);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.search_for_employee_booking), (v, insets) -> {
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
        backBtn = findViewById(R.id.backbtn);
        backBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(manager_search_for_employees.this, manager_choose_e_or_m.class);
                startActivity(intent);
            }
        });

        employeex = findViewById(R.id.employeex);
        employeex.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view){
                Intent intent = new Intent(manager_search_for_employees.this, manager_confirm_for_employee.class); //change to the employee confirm
                startActivity(intent);
            }
        });

        employeey = findViewById(R.id.employeey);
        employeey.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view){
                Intent intent = new Intent(manager_search_for_employees.this, manager_confirm_for_employee.class); //chagne to employee confirm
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
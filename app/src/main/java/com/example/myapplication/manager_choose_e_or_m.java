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

public class manager_choose_e_or_m extends AppCompatActivity {
    private Button profilebtn;
    private Button backbutton;
    private Button managerchoice;
    private Button employeechoice;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        Toast.makeText(getApplicationContext(), "man choose", Toast.LENGTH_LONG).show();
        setContentView(R.layout.book_a_room_choice_e_or_m);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.employee_or_manager), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });




        profilebtn = findViewById(R.id.profilebutton_main);
        profilebtn.setOnClickListener(v ->{
            PopupMenu popup = new PopupMenu(this, v);
            popup.getMenuInflater().inflate(R.menu.manager_menu, popup.getMenu());
            popup.setOnMenuItemClickListener(item -> onOptionsItemsSelected(item));
            popup.show();

        });
        backbutton = findViewById(R.id.backbtn);
        backbutton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(manager_choose_e_or_m.this, booking_requests.class);//change to managerconfirmself
                startActivity(intent);
            }
        });
        managerchoice = findViewById(R.id.choice_manager);
        managerchoice.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view){
                Toast.makeText(getApplicationContext(), "myself", Toast.LENGTH_SHORT).show();
                Intent intent = new Intent(manager_choose_e_or_m.this, manager_confirm_self_booking.class); //need to change this
                startActivity(intent);
            }
        });
        employeechoice = findViewById(R.id.choice_employee);
        employeechoice.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view){
                Toast.makeText(getApplicationContext(), "employee", Toast.LENGTH_LONG).show();
                Intent intent = new Intent(manager_choose_e_or_m.this, manager_search_for_employees.class); //need to change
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
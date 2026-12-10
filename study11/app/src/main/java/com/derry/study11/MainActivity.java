package com.derry.study11;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.Spinner;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    private Spinner spweek;
    private Spinner spParty;
    private ImageView imgParty;
    private int[] partykey = new int[]{
            R.drawable.partykey43,R.drawable.partykey44,R.drawable.partykey45,R.drawable.partykey46,
            R.drawable.partykey47
    };
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main),(v,insets)->{
            Insets insets1 = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(insets1.left,insets1.top,insets1.right,insets1.bottom);
            return insets;
        });
        Initview();
        InitData();
    }
    private void Initview() {
        imgParty = findViewById(R.id.img_card);
        spParty = findViewById(R.id.sp_party);
        spParty.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener(){
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id){
                imgParty.setImageResource(partykey[position]);
            }
            @Override
            public void onNothingSelected(AdapterView<?> parent) {

            }
        });
        spweek = findViewById(R.id.sp_week);
        spweek.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener(){
           @Override
           public void onItemSelected(AdapterView<?> parent, View view, int position, long id){

           }
           @Override
            public void onNothingSelected(AdapterView<?> parent) {

            }
        });
    }
    private void InitData() {
        ArrayAdapter arrayAdapter2 = new ArrayAdapter(this,R.layout.item_spinner,R.id.tv_name,
                getResources().getStringArray(R.array.PartyKeyReform));
        spParty.setAdapter(arrayAdapter2);
        ArrayAdapter arrayAdapter1 = new ArrayAdapter(this, androidx.appcompat.R.layout.support_simple_spinner_dropdown_item,
                getResources().getStringArray(R.array.Week));
        spweek.setAdapter(arrayAdapter1);
    }
}
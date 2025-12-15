package com.example.myapplication;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.RadioGroup;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity implements RadioGroup.OnCheckedChangeListener {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_btn);

        final EditText et_1 = findViewById(R.id.et_1);
        final EditText et_2 = findViewById(R.id.et_2);
        final EditText et_3 = findViewById(R.id.et_3);
        final EditText et_4 = findViewById(R.id.et_4);

        btn2 = findViewById(R.id.btn2);
        btn2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Log.i("MainActivity","匿名内部类按钮被点击");
                Log.i("et_1",et_1.getText().toString());
                Log.i("et_2",et_2.getText().toString());
                Log.i("et_3",et_3.getText().toString());
                Log.i("et_4",et_4.getText().toString());

                Toast.makeText(MainActivity.this,"匿名内部类按钮被点击",Toast.LENGTH_SHORT).show();
            }
        });

        RadioGroup rg_gender = findViewById(R.id.rg_gender);
        //添加切换事件，也可以添加点击事件
        rg_gender.setOnCheckedChangeListener(this);

        CheckBox cb_1 = findViewById(R.id.cb_1);
        CheckBox cb_2 = findViewById(R.id.cb_2);
        cb_1.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                Log.i("onCheckedChanged",cb_1.getText().toString() + (isChecked ? "被选中":"取消选中"));
            }
        });


    }

    public void login(View v){
        Log.i("MainActivity","按钮被点击");
    }

    private Button btn2;

    @Override
    public void onCheckedChanged(RadioGroup group, int checkedId) {      //checkedId表示当前选中的按钮
        switch (checkedId){
            case R.id.rb_male:
                Log.i("onCheckedChanged","男");
                break;
            case R.id.rb_female:
                Log.i("onCheckedChanged","女");
                break;
        }

    }
}
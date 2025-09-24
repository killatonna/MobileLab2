package com.example.lab2mobile;

import android.os.Bundle;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;

import java.util.Calendar;

public class MainActivity extends AppCompatActivity {

    EditText editTextFIO;
    RadioGroup radioGroupGender;
    Spinner spinnerCourse;
    SeekBar seekBarDifficulty;
    CalendarView calendarViewBirthday;
    TextView textViewOutput, textViewDifficulty;
    Button buttonRegister;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editTextFIO = findViewById(R.id.editTextFIO);
        radioGroupGender = findViewById(R.id.radioGroupGender);
        spinnerCourse = findViewById(R.id.spinnerCourse);
        seekBarDifficulty = findViewById(R.id.seekBarDifficulty);
        calendarViewBirthday = findViewById(R.id.calendarViewBirthday);
        textViewOutput = findViewById(R.id.textViewOutput);
        textViewDifficulty = findViewById(R.id.textViewDifficulty);
        buttonRegister = findViewById(R.id.buttonRegister);

        String[] courses = {"1 курс", "2 курс", "3 курс", "4 курс"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_item, courses);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerCourse.setAdapter(adapter);

        seekBarDifficulty.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                textViewDifficulty.setText(String.valueOf(progress + 1));
            }
            public void onStartTrackingTouch(SeekBar seekBar) {}
            public void onStopTrackingTouch(SeekBar seekBar) {}
        });

        final Calendar calendar = Calendar.getInstance();
        calendarViewBirthday.setOnDateChangeListener((view, year, month, dayOfMonth) -> {
            calendar.set(year, month, dayOfMonth);
        });

        buttonRegister.setOnClickListener(view -> {
            String fio = editTextFIO.getText().toString();

            int selectedId = radioGroupGender.getCheckedRadioButtonId();
            String gender = "Не выбран";
            if (selectedId != -1) {
                gender = ((RadioButton)findViewById(selectedId)).getText().toString();
            }

            String course = spinnerCourse.getSelectedItem().toString();
            int difficulty = seekBarDifficulty.getProgress() + 1;
            int day = calendar.get(Calendar.DAY_OF_MONTH);
            int month = calendar.get(Calendar.MONTH) + 1;
            int year = calendar.get(Calendar.YEAR);

            String zodiacSign = getZodiacSign(day, month);

            String output = "ФИО: " + fio +
                    "\nПол: " + gender +
                    "\nКурс: " + course +
                    "\nСложность: " + difficulty +
                    "\nДата рождения: " + day + "." + month + "." + year +
                    "\nЗнак зодиака: " + zodiacSign;

            textViewOutput.setText(output);
        });
    }
   private String getZodiacSign(int day, int month) {
        if ((month == 3 && day >= 21) || (month == 4 && day <= 19)) return "Овен";
        if ((month == 4 && day >= 20) || (month == 5 && day <= 20)) return "Телец";
        if ((month == 5 && day >= 21) || (month == 6 && day <= 20)) return "Близнецы";
        if ((month == 6 && day >= 21) || (month == 7 && day <= 22)) return "Рак";
        if ((month == 7 && day >= 23) || (month == 8 && day <= 22)) return "Лев";
        if ((month == 8 && day >= 23) || (month == 9 && day <= 22)) return "Дева";
        if ((month == 9 && day >= 23) || (month == 10 && day <= 22)) return "Весы";
        if ((month == 10 && day >= 23) || (month == 11 && day <= 21)) return "Скорпион";
        if ((month == 11 && day >= 22) || (month == 12 && day <= 21)) return "Стрелец";
        if ((month == 12 && day >= 22) || (month == 1 && day <= 19)) return "Козерог";
        if ((month == 1 && day >= 20) || (month == 2 && day <= 18)) return "Водолей";
        if ((month == 2 && day >= 19) || (month == 3 && day <= 20)) return "Рыбы";
        return "";
    }
}

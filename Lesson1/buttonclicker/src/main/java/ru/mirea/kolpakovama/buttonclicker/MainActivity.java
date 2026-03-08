package ru.mirea.kolpakovama.buttonclicker;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    private TextView tvOut;
    private Button btnWhoAmI;
    private Button btnItIsNotMe;
    private CheckBox checkBox;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        tvOut = findViewById(R.id.tvOut);
        btnWhoAmI = findViewById(R.id.btnWhoAmI);
        btnItIsNotMe = findViewById(R.id.btnItIsNotMe);
        checkBox = findViewById(R.id.checkBox);

        View.OnClickListener oclBtnWhoAmI = new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                tvOut.setText("Мой номер по списку № 11");
                if (checkBox != null) {
                    checkBox.setChecked(!checkBox.isChecked());
                }
            }
        };
        btnWhoAmI.setOnClickListener(oclBtnWhoAmI);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;

        });
    }
    public void onMyButtonClick(View view) {
        // Показываем Toast сообщение
        Toast.makeText(this, "Ещё один способ!", Toast.LENGTH_SHORT).show();

        // Изменяем состояние CheckBox (ставим/снимаем галочку)
        if (checkBox != null) {
            checkBox.setChecked(!checkBox.isChecked()); // Инвертируем состояние
        }

        // Изменяем текст tvOut
        if (tvOut != null) {
            assert checkBox != null;
            tvOut.setText("Кнопка нажата! CheckBox: " +
                    (checkBox.isChecked() ? "отмечен" : "не отмечен"));
        }
    }
}
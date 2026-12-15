
package ru.verbicky.psychology;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.view.Gravity;
import android.widget.*;

public class MainActivity extends Activity {

    int gold = Color.rgb(201,164,92);
    int black = Color.rgb(9,9,9);

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        showLogin();
    }

    TextView text(String value, int size, int color) {
        TextView t = new TextView(this);
        t.setText(value);
        t.setTextSize(size);
        t.setTextColor(color);
        t.setGravity(Gravity.CENTER);
        return t;
    }

    void showLogin() {
        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setGravity(Gravity.CENTER);
        layout.setPadding(28,28,28,28);
        layout.setBackgroundColor(black);

        TextView logo = text("♛ VERBICKY",30,gold);
        logo.setTypeface(null,Typeface.BOLD);
        layout.addView(logo);

        layout.addView(text("P S Y C H O L O G Y",12,Color.WHITE));

        EditText email = new EditText(this);
        email.setHint("Электронная почта");
        email.setSingleLine(true);
        layout.addView(email);

        EditText password = new EditText(this);
        password.setHint("Пароль");
        password.setInputType(129);
        layout.addView(password);

        Button login = new Button(this);
        login.setText("ВОЙТИ");
        layout.addView(login);

        login.setOnClickListener(v -> showDashboard());

        setContentView(layout);
    }

    void showDashboard() {
        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(24,40,24,24);
        layout.setBackgroundColor(black);

        layout.addView(text("♛ VERBICKY",28,gold));
        layout.addView(text("ЛИЧНЫЙ КАБИНЕТ",14,Color.WHITE));

        String[] sections = {
            "КЛИЕНТЫ",
            "АНКЕТЫ И ОТВЕТЫ",
            "АРХИВ",
            "НАСТРОЙКИ"
        };

        for(String section : sections) {
            Button button = new Button(this);
            button.setText(section);
            layout.addView(button);
        }

        setContentView(layout);
    }
}

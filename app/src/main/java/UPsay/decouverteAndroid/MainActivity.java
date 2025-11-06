package UPsay.decouverteAndroid;

import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        //EdgeToEdge.enable(this);
        //setContentView(R.layout.activity_main);

        //ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            //Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            //v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            //return insets;
        //});
        setContentView(new MonView(this, null));
    }

    public void dessin(View view) {
        TextView t = findViewById(R.id.textView2);
        t.setText("Bouton cliqué !");
    }

    public void changeCouleur(View view) {
        ConstraintLayout layout = findViewById(R.id.mainLayout);
        layout.setBackgroundColor(Color.parseColor("#FF5722"));
    }

    public void changeImage(View view) {
        ImageView img = findViewById(R.id.myImage);
        img.setImageResource(R.mipmap.my_image);
    }
}

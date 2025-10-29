package nhn.ntech.androiddevproth2;

import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import android.view.ViewOutlineProvider;
import android.widget.Button;
import android.widget.EditText;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import eightbitlab.com.blurview.BlurTarget;

public class MainActivity extends AppCompatActivity {


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, 0, systemBars.right, 0);
            return insets;
        });

        mapping();
        float radius = 20f;

        View decorView = getWindow().getDecorView();
        // A view hierarchy you want blur. The BlurTarget can't include the BlurView that targets it.
        BlurTarget target = findViewById(R.id.target);

        // Optional:
        // Set the drawable to draw in the beginning of each blurred frame.
        // Can be used in case your layout has a lot of transparent space and your content
        // gets a low alpha value after blur is applied.
        Drawable windowBackground = decorView.getBackground();

        // Optionally pass a custom BlurAlgorithm and scale factor as additional parameters.
        // You might want to set a smaller scale factor on API 31+ to have a more precise blur with less flickering.
//        blurView.setupWith(target)
//                .setFrameClearDrawable(windowBackground) // Optional. Useful when your root has a lot of transparent background, which results in semi-transparent blurred content. This will make the background opaque
//                .setBlurRadius(radius);
//        blurView.setOutlineProvider(ViewOutlineProvider.BACKGROUND);
//        blurView.setClipToOutline(true);
    }

    private void mapping(){


    }
}
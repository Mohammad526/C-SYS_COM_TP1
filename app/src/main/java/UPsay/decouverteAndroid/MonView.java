package UPsay.decouverteAndroid;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;

import java.util.logging.Handler;

public class MonView extends View {

    // Coordonnées du texte (initialement au centre)
    float posX = 200;
    float posY = 200;

    public MonView(Context context, AttributeSet attrs) {
        super(context, attrs);
    }

    @Override
    public void onDraw(Canvas canvas) {

        Paint p = new Paint();

        p.setColor(Color.BLACK);
        p.setStyle(Paint.Style.FILL);
        canvas.drawRect(0, 0, getWidth(), getHeight(), p);


        p.setColor(Color.GREEN);
        p.setTextSize(100);
        p.setTextAlign(Paint.Align.CENTER);

        String texte = "Bonjour MONDE !";

        canvas.drawText(texte, posX, posY, p);
        p.setColor(Color.BLACK);
        canvas.drawRect(0, 0, getWidth(), getHeight(), p);
        p.setColor(Color.BLUE);
        p.setStyle(Paint.Style.FILL);
        canvas.drawCircle(posX, posY, 80, p);
    }

    @Override
    public boolean onTouchEvent(MotionEvent event) {

        posX = event.getX();
        posY = event.getY();

        invalidate();

        return true;
    }
}
//public class MonView extends View {
//
//    Paint p = new Paint();
//
//    // Position du cercle
//    float x = 100;
//    float y = 300;
//
//    float dx = 10;
//
//    Handler h = new Handler();
//
//    Runnable r = new Runnable() {
//        @Override
//        public void run() {
//
//            x += dx;
//
//            // Rebond sur les bords
//            if (x > getWidth() - 80 || x < 80) {
//                dx = -dx;
//            }
//
//            // Redessiner
//            invalidate();
//
//            // Relancer l’animation
//            h.notify(this, 30);
//        }
//    };
//
//    public MonView(Context context, AttributeSet attrs) {
//        super(context, attrs);
//
//
//       // h.post(r);
//    }
//
//    @Override
//    protected void onDraw(Canvas canvas) {
//        super.onDraw(canvas);
//
//        // Fond noir
//        p.setColor(Color.BLACK);
//        canvas.drawRect(0, 0, getWidth(), getHeight(), p);
//
//        // Cercle rouge animé
//        p.setColor(Color.RED);
//        canvas.drawCircle(x, y, 80, p);
//    }
//}
//public class MonView extends View {
//
//    Paint p = new Paint();
//

//    float userX = 200;
//    float userY = 600;
//
//    float autoX = 100;
//    float autoY = 200;
//    float dx = 10;
//
//    Handler h = new Handler();
//
//    Runnable r = new Runnable() {
//        @Override
//        public void run() {
//
//            // Mouvement automatique du cercle rouge
//            autoX += dx;
//
//            // Rebond sur les bords
//            if (autoX > getWidth() - 80 || autoX < 80) {
//                dx = -dx;
//            }
//
//            // Redessiner
//            invalidate();
//
//            // Boucle d'animation
//            h.notify(this, 30);
//        }
//    };
//
//    public MonView(Context context, AttributeSet attrs) {
//        super(context, attrs);
//    }
//
//    @Override
//    protected void onAttachedToWindow() {
//        super.onAttachedToWindow();
//        //h.post(r);
//    }
//
//    @Override
//    protected void onDraw(Canvas canvas) {
//        super.onDraw(canvas);
//
//        // Fond noir
//        p.setColor(Color.BLACK);
//        canvas.drawRect(0, 0, getWidth(), getHeight(), p);
//
//        p.setColor(Color.BLUE);
//        canvas.drawCircle(userX, userY, 80, p);
//
//        p.setColor(Color.RED);
//        canvas.drawCircle(autoX, autoY, 80, p);
//
//        float dist = (float) Math.sqrt(
//                Math.pow(userX - autoX, 2) + Math.pow(userY - autoY, 2)
//        );
//
//        if (dist < 160) {  // rayon 80 + rayon 80
//            p.setColor(Color.YELLOW);
//            p.setTextSize(100);
//            p.setTextAlign(Paint.Align.CENTER);
//            canvas.drawText("Collision !", getWidth() / 2, 200, p);
//        }
//    }
//
//    @Override
//    public boolean onTouchEvent(MotionEvent event) {
//
//        // Déplacement du cercle bleu avec le doigt
//        userX = event.getX();
//        userY = event.getY();
//
//        // Redessiner
//        invalidate();
//
//        return true;
//    }
//}

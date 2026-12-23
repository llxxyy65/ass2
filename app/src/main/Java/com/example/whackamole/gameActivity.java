package com.example.whackamole;
import android.content.Intent;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;

/**
 * Game screen, create mole objects and run game logic
 */
public class GameActivity extends AppCompatActivity {
    private GameLogic gameLogic;
    private ArrayList<Mole> moleList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_game);

        TextView tvScore = findViewById(R.id.tv_score_text);
        TextView tvTimer = findViewById(R.id.tv_timer_text);

        int[] moleIds = {
                R.id.iv_without_mole_01,R.id.iv_without_mole_02,R.id.iv_without_mole_03,
                R.id.iv_without_mole_04,R.id.iv_without_mole_05,R.id.iv_without_mole_06,
                R.id.iv_without_mole_07,R.id.iv_without_mole_08,R.id.iv_without_mole_09
        };

        moleList = new ArrayList<>();
        for(int i=0;i<9;i++){
            ImageView iv = findViewById(moleIds[i]);
            final int pos = i;
            iv.setOnClickListener(v -> {
                if(gameLogic!=null){
                    gameLogic.moleTapped(pos);
                }
            });
            Mole moleObj = new Mole(i, iv);
            moleList.add(moleObj);
        }

        gameLogic = new GameLogic(this, moleList, tvScore, tvTimer);
        gameLogic.startGame();

        new android.os.Handler().postDelayed(new Runnable() {
            @Override
            public void run() {
                if(!gameLogic.getIsGameRunning()){
                    int finalScore = gameLogic.getCurrentScore();
                    Intent intent = new Intent(GameActivity.this, PlayerActivity.class);
                    intent.putExtra("FINAL_SCORE", finalScore);
                    startActivity(intent);
                    finish();
                }else{
                    new android.os.Handler().postDelayed(this,200);
                }
            }
        }, 200);
    }

    @Override
    protected void onPause() {
        super.onPause();
        if(gameLogic!=null){
            gameLogic.stopMoleLoop();
        }
    }
}

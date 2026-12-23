package com.example.whackamole;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.RadioGroup;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

/**
 * After game finish: input player name, choose avatar colour, save to leaderboard
 */
public class PlayerActivity extends AppCompatActivity {
    private TextView tvPlayerScore;
    private EditText etPlayername;
    private RadioGroup rgAvatar;
    private int finalScore;
    private Leaderboard leaderboard;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_player);

        tvPlayerScore = findViewById(R.id.tv_playerscore);
        etPlayername = findViewById(R.id.et_playername);
        rgAvatar = findViewById(R.id.rg_avatar);
        leaderboard = Leaderboard.getInstance();

        Bundle extras = getIntent().getExtras();
        if(extras!=null){
            finalScore = extras.getInt("FINAL_SCORE");
        }
        tvPlayerScore.setText("Score: "+ finalScore);
    }

    public void onClickSubmit(View view){
        String name = etPlayername.getText().toString();
        if(name.isEmpty()) name = "Anonymous";

        Drawable selectedAvatar;
        int checkedId = rgAvatar.getCheckedRadioButtonId();
        if(checkedId == R.id.rb_grey){
            selectedAvatar = getDrawable(R.drawable.avatar_grey);
        }else if(checkedId == R.id.rb_blue){
            selectedAvatar = getDrawable(R.drawable.avatar_blue);
        }else if(checkedId == R.id.rb_orange){
            selectedAvatar = getDrawable(R.drawable.avatar_orange);
        }else if(checkedId == R.id.rb_green){
            selectedAvatar = getDrawable(R.drawable.avatar_green);
        }else if(checkedId == R.id.rb_purple){
            selectedAvatar = getDrawable(R.drawable.avatar_purple);
        }else{
            selectedAvatar = getDrawable(R.drawable.avatar_pink);
        }

        Player newPlayer = new Player(name, selectedAvatar, finalScore);
        leaderboard.updateLeaderboard(newPlayer);

        Intent intent = new Intent(PlayerActivity.this, LeaderboardActivity.class);
        startActivity(intent);
        finish();
    }
}

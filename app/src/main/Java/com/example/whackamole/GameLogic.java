package com.example.whackamole;
import android.content.Context;
import android.os.CountDownTimer;
import android.os.Handler;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Random;

/**
 * Core game logic: timer, mole spawn loop, scoring
 */
public class GameLogic {
    private static final long MOLE_DISPLAY_TIME = 1000;
    private static final long GAME_DURATION = 30000;

    private int currentScore;
    private int timeRemaining;
    private int currentMoleIndex;

    private Handler moleHandler;
    private Runnable moleRunnable;
    private CountDownTimer gameTimer;
    private Random random;

    private ArrayList<Mole> moles;
    private TextView scoreTextView;
    private TextView timerText;
    private boolean isGameRunning;
    private Context context;

    public GameLogic(Context context, ArrayList<Mole> moleViews, TextView scoreText, TextView timerText) {
        this.context = context;
        this.moles = moleViews;
        this.scoreTextView = scoreText;
        this.timerText = timerText;
        currentScore = 0;
        random = new Random();
        isGameRunning = false;
        moleHandler = new Handler();
    }

    public void startGame() {
        isGameRunning = true;
        currentScore = 0;
        updateScoreText();
        startTimer();
        startMoleLoop();
    }

    private void startTimer() {
        gameTimer = new CountDownTimer(GAME_DURATION,1000) {
            @Override
            public void onTick(long millisUntilFinished) {
                timeRemaining = (int)(millisUntilFinished /1000);
                timerText.setText("Time: "+ timeRemaining);
            }
            @Override
            public void onFinish() {
                stopMoleLoop();
                isGameRunning = false;
            }
        };
        gameTimer.start();
    }

    private void startMoleLoop() {
        moleRunnable = new Runnable() {
            @Override
            public void run() {
                if(isGameRunning){
                    hideMole(currentMoleIndex);
                    int nextIdx = random.nextInt(9);
                    showMole(nextIdx);
                    currentMoleIndex = nextIdx;
                    moleHandler.postDelayed(this, MOLE_DISPLAY_TIME);
                }
            }
        };
        moleHandler.post(moleRunnable);
    }

    public void stopMoleLoop() {
        if(moleRunnable!=null){
            moleHandler.removeCallbacks(moleRunnable);
        }
        if(gameTimer!=null){
            gameTimer.cancel();
        }
        hideAllMoles();
    }

    private void hideAllMoles(){
        for(Mole m : moles){
            m.setVisible(false);
            m.getImageView().setImageResource(R.drawable.img_without_mole);
        }
    }

    public void showMole(int index){
        Mole m = moles.get(index);
        m.setVisible(true);
        m.getImageView().setImageResource(R.drawable.img_with_mole);
    }

    public void hideMole(int index){
        Mole m = moles.get(index);
        m.setVisible(false);
        m.getImageView().setImageResource(R.drawable.img_without_mole);
    }

    public void updateScoreText(){
        scoreTextView.setText("Score: "+ currentScore);
    }

    public void moleTapped(int moleIndex){
        Mole tapped = moles.get(moleIndex);
        if(tapped.isVisible() && isGameRunning){
            currentScore++;
            updateScoreText();
            hideMole(moleIndex);
        }
    }

    public int getCurrentScore(){
        return currentScore;
    }
    public boolean getIsGameRunning(){
        return isGameRunning;
    }
}

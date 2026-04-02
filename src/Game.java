import java.awt.Color;
import java.awt.event.KeyEvent;

import edu.princeton.cs.introcs.StdDraw;
//
public class Game {
	public static final double MIN_VELOCITY = 0.005;
	public static final double MAX_VELOCITY = 0.01;
	public static final int INITIAL_BALL_COUNT = 3;
	public static final double RADIUS = 0.025;
	public static final double PLAYER_SPEED = 0.01;
	private static final int SCORE_INTERVAL_TIME = 10000;



	public Game() {
		Ball ball = new Ball(MAX_VELOCITY, PLAYER_SPEED, MIN_VELOCITY, MAX_VELOCITY, INITIAL_BALL_COUNT);
		Player player = new Player(0.5, 0.5, PLAYER_SPEED);
		StdDraw.enableDoubleBuffering();


	}

	public static void main(String[] args) {
		double minVelocity = 0.005;
		double maxVelocity = 0.01;
		int redBallCount = 3;
		double radius = 0.025;
		int score = 0;
		int highScore = 0;
		double playerX = 0.5;
		double playerY = 0.5;
		double playerSpeed = 0.01;
		double[] ballX = new double[redBallCount];
		double[] ballY = new double[redBallCount];
		double[] ballXV = new double[redBallCount];
		double[] ballYV = new double[redBallCount];
		
		for(int i = 0; i < redBallCount; i++) {
			ballX[i] = Math.random();
			ballY[i] = Math.random();
			ballXV[i] = Math.random() * (maxVelocity - minVelocity) + minVelocity;
			ballYV[i] = Math.random() * (maxVelocity - minVelocity) + minVelocity;
		}
		
		StdDraw.enableDoubleBuffering();
		
		long prevTime = System.currentTimeMillis();
		long curTime = System.currentTimeMillis();
		
		while (true) {
			
			StdDraw.clear();
			boolean collision = false;
			for(int i = 0; i < redBallCount; i++) {
				
			
				ballX[i] = ballX[i] + ballXV[i];
				ballY[i] = ballY[i] + ballYV[i];
				if(ballX[i] + radius > 1 || ballX[i] - radius < 0) { 
					ballXV[i] = -ballXV[i];
				}
				if(ballY[i] + radius > 1 || ballY[i] - radius < 0) { 
					ballYV[i] = -ballYV[i];
				}
				for(int j = 0; j < redBallCount; j++) {
					if(i != j) {
						double distance = Math.sqrt(Math.pow(ballX[i] - ballX[j], 2) + Math.pow(ballY[i] - ballY[j], 2));
						if(distance < 2 * radius) {
							ballXV[i] = -ballXV[i];
							ballYV[i] = -ballYV[i];
						}
					}
				}
				
				double distance = Math.sqrt(Math.pow(ballX[i] - playerX, 2) + Math.pow(ballY[i] - playerY, 2));
				if(distance < 2 * radius) {
					collision = true;
				}
			}
			
			if(collision) {
				redBallCount = 3;
				for(int i = 0; i < redBallCount; i++) {
					ballX[i] = Math.random();
					ballY[i] = Math.random();
					ballXV[i] = Math.random() * (maxVelocity - minVelocity) + minVelocity;
					ballYV[i] = Math.random() * (maxVelocity - minVelocity) + minVelocity;
					score = 0;
					prevTime = System.currentTimeMillis();
					curTime = System.currentTimeMillis();
					playerX = 0.5;
					playerY = 0.5;
				}
				
				
			}
			
			if(StdDraw.isKeyPressed(KeyEvent.VK_W)) {
				playerY = playerY + playerSpeed;
			}
			if(StdDraw.isKeyPressed(KeyEvent.VK_S)) {
				playerY = playerY - playerSpeed;
			}
			if(StdDraw.isKeyPressed(KeyEvent.VK_A)) {
				playerX = playerX - playerSpeed;
			}
			if(StdDraw.isKeyPressed(KeyEvent.VK_D)) {
				playerX = playerX + playerSpeed;
			}
			
			if(playerX > 1) {
				playerX = 1;
			}
			if(playerX < 0) {
				playerX = 0;
			}
			if(playerY > 1) {
				playerY = 1;
			}
			if(playerY < 0) {
				playerY = 0;
			}
			
			long now = System.currentTimeMillis();
			if(now > prevTime + 1000) {
				score++;
				if(score > highScore) {
					highScore = score;
				}
				prevTime = now;
			}
			
			if(now > curTime + 10000) {
				redBallCount++;
				double[] ballXnew = new double[redBallCount];
				double[] ballYnew = new double[redBallCount];
				double[] ballXVnew = new double[redBallCount];
				double[] ballYVnew = new double[redBallCount];
				for(int i = 0; i < redBallCount - 1; i++) {
					ballXnew[i] = ballX[i];
					ballYnew[i] = ballY[i];
					ballXVnew[i] = ballXV[i];
					ballYVnew[i] = ballYV[i];
				}
				ballXnew[redBallCount - 1] = Math.random();
				ballYnew[redBallCount - 1] = Math.random();
				ballXVnew[redBallCount - 1] = Math.random() * (maxVelocity - minVelocity) + minVelocity;
				ballYVnew[redBallCount - 1] = Math.random() * (maxVelocity - minVelocity) + minVelocity;
				ballX = ballXnew;
				ballY = ballYnew;
				ballXV = ballXVnew;
				ballYV = ballYVnew;
				curTime = now;
			}
			StdDraw.setPenColor(Color.red);
			for(int i = 0; i < redBallCount; i++) {
				StdDraw.filledCircle(ballX[i], ballY[i], radius);
			}
			
			StdDraw.setPenColor(Color.black);
			StdDraw.filledCircle(playerX, playerY, radius);
			StdDraw.text(0.5, 0.1, "Score: " + score + " High Score: " + highScore);
			
			StdDraw.show();
			StdDraw.pause(10);
			
		}
	}
}

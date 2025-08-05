package com.mygame.game;

import com.badlogic.gdx.ApplicationAdapter;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.PerspectiveCamera;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.Vector3;

public class GameScreen extends ApplicationAdapter {
    private SpriteBatch batch;
    private PerspectiveCamera camera;
    private Vector3 playerPosition;
    private float playerSpeed = 5.0f;

    @Override
    public void create() {
        batch = new SpriteBatch();
        camera = new PerspectiveCamera(67, Gdx.graphics.getWidth(), Gdx.graphics.getHeight());
        camera.position.set(0, 1.8f, 5);
        camera.lookAt(0, 1.8f, 0);
        camera.near = 0.1f;
        camera.far = 300f;
        playerPosition = new Vector3(0, 1.8f, 5);
    }

    @Override
    public void render() {
        // Limpar a tela
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT | GL20.GL_DEPTH_BUFFER_BIT);

        // Controlar a movimentação do jogador
        if (Gdx.input.isKeyPressed(Input.Keys.W)) {
            playerPosition.z -= playerSpeed * Gdx.graphics.getDeltaTime();
        }
        if (Gdx.input.isKeyPressed(Input.Keys.S)) {
            playerPosition.z += playerSpeed * Gdx.graphics.getDeltaTime();
        }
        if (Gdx.input.isKeyPressed(Input.Keys.A)) {
            playerPosition.x -= playerSpeed * Gdx.graphics.getDeltaTime();
        }
        if (Gdx.input.isKeyPressed(Input.Keys.D)) {
            playerPosition.x += playerSpeed * Gdx.graphics.getDeltaTime();
        }

        // Atualizar a posição da câmera
        camera.position.set(playerPosition);
        camera.update();

        // Renderizar a cena
        batch.begin();
        // Aqui você colocaria a renderização de modelos, texturas e outras entidades
        batch.end();
    }

    @Override
    public void resize(int width, int height) {
        camera.viewportWidth = width;
        camera.viewportHeight = height;
        camera.update();
    }

    @Override
    public void dispose() {
        batch.dispose();
    }
}

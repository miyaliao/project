package edu.sustech.xiangqi.audio;

import javax.sound.sampled.*;
import java.io.File;
import java.io.IOException;
import java.net.URL;

public class MusicManager {

    private static Clip bgmClip;
    private static float currentVolume = 0.0f; // 0 表示原始音量

    // 播放并循环背景音乐
    public static void playBgm(String resourcePath) {
        stopBgm(); // 避免重复播放
        try {
            File file = new File(resourcePath);
            if (file.exists()) { // 先校验文件是否存在
                URL url = file.toURI().toURL(); // 转换为标准 URL
                // 后续使用 url 加载音频...
                AudioInputStream ais = AudioSystem.getAudioInputStream(url);


                bgmClip = AudioSystem.getClip();
                bgmClip.open(ais);

                setBgmVolume(currentVolume);
                bgmClip.loop(Clip.LOOP_CONTINUOUSLY); // 无限循环
                bgmClip.start();
            } else {
                System.out.println("文件不存在：" + resourcePath);
            }
        } catch (UnsupportedAudioFileException | IOException | LineUnavailableException e) {
            e.printStackTrace();
        }
        
    }

    // 停止 BGM
    public static void stopBgm() {
        if (bgmClip != null && bgmClip.isRunning()) {
            bgmClip.stop();
        }
    }

    // 释放资源（关闭游戏时调用）
    public static void close() {
        if (bgmClip != null) {
            bgmClip.close();
            bgmClip = null;
        }
    }

    // 设置音量（dB），例如 -10f 比较小声，0f 原声，-30f 几乎听不到
    public static void setBgmVolume(float db) {
        currentVolume = db;
        if (bgmClip == null) return;

        try {
            FloatControl control = (FloatControl) bgmClip.getControl(FloatControl.Type.MASTER_GAIN);
            control.setValue(db);
        } catch (IllegalArgumentException e) {
            // 有些声卡可能不支持这个控制，忽略即可
        }
    }

    // 静音/取消静音 的简单写法（可选）
    public static void mute(boolean mute) {
        if (mute) {
            setBgmVolume(-80f); // 几乎听不到
        } else {
            setBgmVolume(0f);   // 原始音量
        }
    }
}

package br.com.topaz.heartbeat;

import android.content.Context;

/* JADX INFO: loaded from: classes6.dex */
@Deprecated
public class VoiceAuthentication {

    public interface VoiceAuthenticationCallback {
        void onFinish(int i, int i2);
    }

    @Deprecated
    public void addParameter(String str, String str2) {
    }

    @Deprecated
    public boolean prepare() {
        return false;
    }

    @Deprecated
    public void release() {
    }

    @Deprecated
    public void sendRecord() {
    }

    @Deprecated
    public void sendRecordAsBaseVoice() {
    }

    @Deprecated
    public void startRecord() {
    }

    @Deprecated
    public void stopRecord() {
    }

    @Deprecated
    public byte[] getAudioBuffer() {
        return new byte[0];
    }

    @Deprecated
    public VoiceAuthentication(Context context, VoiceAuthenticationCallback voiceAuthenticationCallback) {
    }
}

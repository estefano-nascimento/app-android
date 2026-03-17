package br.com.topaz.heartbeat.token;

/* JADX INFO: loaded from: classes6.dex */
public class TokenResponse {
    private int duration;
    private String token;

    public String getToken() {
        return this.token;
    }

    public int getDuration() {
        return this.duration;
    }

    public TokenResponse(String str, int i) {
        this.token = str;
        this.duration = i;
    }
}

package com.tencent.turingcam;

/* JADX INFO: loaded from: classes10.dex */
public class wiSNn extends Thread {
    public final /* synthetic */ TUmP8 a;

    public wiSNn(TUmP8 tUmP8) {
        this.a = tUmP8;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        try {
            TUmP8.a(this.a);
        } catch (Throwable unused) {
        }
    }
}

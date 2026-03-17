package com.tencent.turingcam;

import android.view.MotionEvent;
import android.view.Window;
import com.tencent.turingcam.b0J7G;

/* JADX INFO: loaded from: classes10.dex */
public class a2zkO extends v0KaV {
    public final String b;
    public final Xjpd8 c;

    public a2zkO(Window.Callback callback, String str, Xjpd8 xjpd8) {
        super(callback);
        this.b = str;
        this.c = xjpd8;
    }

    @Override // com.tencent.turingcam.v0KaV, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        JUeK5 jUeK5;
        Xjpd8 xjpd8 = this.c;
        String str = this.b;
        b0J7G.spXPg spxpg = (b0J7G.spXPg) xjpd8;
        if (!spxpg.a.get()) {
            synchronized (JUeK5.i) {
                jUeK5 = JUeK5.k;
                if (jUeK5 == null) {
                    jUeK5 = new JUeK5();
                } else {
                    JUeK5.k = jUeK5.a;
                    JUeK5.j--;
                    jUeK5.a = null;
                }
            }
            jUeK5.b = str;
            jUeK5.c = motionEvent.getAction();
            jUeK5.d = motionEvent.getDeviceId();
            jUeK5.e = motionEvent.getToolType(0);
            jUeK5.f = motionEvent.getPressure();
            jUeK5.g = motionEvent.getSize();
            jUeK5.h = System.currentTimeMillis();
            spxpg.b.obtainMessage(2, jUeK5).sendToTarget();
        }
        return super.dispatchTouchEvent(motionEvent);
    }
}

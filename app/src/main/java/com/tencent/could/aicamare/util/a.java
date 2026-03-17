package com.tencent.could.aicamare.util;

import android.view.MotionEvent;

/* JADX INFO: loaded from: classes10.dex */
public class a {
    public static float a(MotionEvent motionEvent) {
        float x2 = motionEvent.getX(0) - motionEvent.getX(1);
        float y = motionEvent.getY(0) - motionEvent.getY(1);
        return (float) Math.sqrt((x2 * x2) + (y * y));
    }
}

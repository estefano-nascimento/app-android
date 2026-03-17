package com.tencent.turingcam;

import android.content.Context;
import android.os.Build;
import android.os.Looper;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes10.dex */
public class T0QUa {
    public static final Map<String, A0PGF> a;
    public static final AtomicReference<XStYH> b;
    public static String c;

    static {
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        a = concurrentHashMap;
        b = new AtomicReference<>();
        concurrentHashMap.put("C892BA2", new y8N3A());
        concurrentHashMap.put("43780D5", new y8N3A());
        concurrentHashMap.put("7CD3AF2", new y8N3A());
        concurrentHashMap.put("22792AF", new wmqhz());
        c = "";
        try {
            c = FcJPA.a(Build.MANUFACTURER.toLowerCase().getBytes()).substring(0, 7);
        } catch (Throwable unused) {
        }
    }

    public static XStYH a(Context context) {
        AtomicReference<XStYH> atomicReference = b;
        XStYH xStYH = atomicReference.get();
        if (xStYH != null) {
            return xStYH;
        }
        synchronized (atomicReference) {
            XStYH xStYH2 = atomicReference.get();
            if (xStYH2 != null) {
                return xStYH2;
            }
            if (Looper.myLooper() == Looper.getMainLooper()) {
                return XStYH.a(-11);
            }
            A0PGF a0pgf = (A0PGF) ((ConcurrentHashMap) a).get(c);
            if (a0pgf == null) {
                return XStYH.a(-10);
            }
            XStYH xStYHA = a0pgf.a(context);
            atomicReference.set(xStYHA);
            return xStYHA;
        }
    }
}

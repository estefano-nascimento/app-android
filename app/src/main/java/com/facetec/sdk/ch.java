package com.facetec.sdk;

import android.os.Parcel;
import java.util.HashMap;
import java.util.Timer;

/* JADX INFO: loaded from: classes4.dex */
final class ch {
    private static final HashMap<Integer, Object> d = new HashMap<>();
    private static Timer e = null;

    ch() {
    }

    static <T> void d(T t, Parcel parcel) {
        if (t != null) {
            parcel.writeInt(c(t));
        } else {
            parcel.writeInt(0);
        }
    }

    static <T> T e(Parcel parcel) {
        int i = parcel.readInt();
        if (i != 0) {
            return (T) c(i);
        }
        return null;
    }

    private static int c(Object obj) {
        final int iHashCode;
        synchronized (ch.class) {
            iHashCode = obj.hashCode();
            if (e == null) {
                e = new Timer();
            }
            e.schedule(new dg(new Runnable() { // from class: com.facetec.sdk.ch$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    ch.c(iHashCode);
                }
            }), 300000L);
            d.put(Integer.valueOf(iHashCode), obj);
        }
        return iHashCode;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Object c(int i) {
        Object objRemove;
        synchronized (ch.class) {
            HashMap<Integer, Object> map = d;
            objRemove = map.remove(Integer.valueOf(i));
            if (e != null && map.isEmpty()) {
                e.cancel();
                e = null;
            }
        }
        return objRemove;
    }
}

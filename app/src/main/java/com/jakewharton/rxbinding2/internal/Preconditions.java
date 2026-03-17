package com.jakewharton.rxbinding2.internal;

import android.os.Looper;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposables;

/* JADX INFO: loaded from: classes5.dex */
public final class Preconditions {
    public static void IsEnabledMessageCompanion(Object obj, String str) {
        if (obj == null) {
            throw new NullPointerException(str);
        }
    }

    public static boolean IsEnabledMessage(Observer<?> observer) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            return true;
        }
        observer.onSubscribe(Disposables.IsEnabledMessageCompanion());
        StringBuilder sb = new StringBuilder("Expected to be called on the main thread but was ");
        sb.append(Thread.currentThread().getName());
        observer.onError(new IllegalStateException(sb.toString()));
        return false;
    }

    private Preconditions() {
        throw new AssertionError("No instances.");
    }
}

package com.squareup.picasso;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import com.squareup.picasso.Picasso;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes5.dex */
abstract class Action<T> {
    final int ColorUtils;
    final Drawable ColorUtilsCompanion;
    final int FlutterError;
    final String IsEnabledMessage;
    boolean IsEnabledMessageCompanion;
    final Picasso Messages_gKt;
    final int ToggleMessage;
    final Object ToggleMessageCompanion;
    final boolean WakelockPlusApi;
    final WeakReference<T> WakelockPlusApiCodec;
    final Request WakelockPlusApiCompanion;
    boolean WakelockPlusApiCompanioncodec2;

    abstract void IsEnabledMessage(Bitmap bitmap, Picasso.LoadedFrom loadedFrom);

    abstract void IsEnabledMessage(Exception exc);

    static class RequestWeakReference<M> extends WeakReference<M> {
        final Action IsEnabledMessageCompanion;

        RequestWeakReference(Action action, M m, ReferenceQueue<? super M> referenceQueue) {
            super(m, referenceQueue);
            this.IsEnabledMessageCompanion = action;
        }
    }

    Action(Picasso picasso, T t, Request request, int i, int i2, int i3, Drawable drawable, String str, Object obj, boolean z) {
        this.Messages_gKt = picasso;
        this.WakelockPlusApiCompanion = request;
        this.WakelockPlusApiCodec = t == null ? null : new RequestWeakReference(this, t, picasso.ToggleMessageCompanion);
        this.FlutterError = i;
        this.ToggleMessage = i2;
        this.WakelockPlusApi = z;
        this.ColorUtils = i3;
        this.ColorUtilsCompanion = drawable;
        this.IsEnabledMessage = str;
        this.ToggleMessageCompanion = obj == null ? this : obj;
    }

    T ColorUtils() {
        WeakReference<T> weakReference = this.WakelockPlusApiCodec;
        if (weakReference == null) {
            return null;
        }
        return weakReference.get();
    }

    void FlutterError() {
        this.IsEnabledMessageCompanion = true;
    }
}

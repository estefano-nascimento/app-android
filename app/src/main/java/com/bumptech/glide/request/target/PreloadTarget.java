package com.bumptech.glide.request.target;

import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.bumptech.glide.RequestManager;
import com.bumptech.glide.request.transition.Transition;

/* JADX INFO: loaded from: classes4.dex */
public final class PreloadTarget<Z> extends CustomTarget<Z> {
    private static final Handler ColorUtilsCompanion = new Handler(Looper.getMainLooper(), new Handler.Callback() { // from class: com.bumptech.glide.request.target.PreloadTarget.1
        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            if (message.what != 1) {
                return false;
            }
            PreloadTarget preloadTarget = (PreloadTarget) message.obj;
            preloadTarget.IsEnabledMessage.ColorUtils(preloadTarget);
            return true;
        }
    });
    final RequestManager IsEnabledMessage;

    @Override // com.bumptech.glide.request.target.Target
    public final void ColorUtils(Drawable drawable) {
    }

    public static <Z> PreloadTarget<Z> IsEnabledMessageCompanion(RequestManager requestManager, int i, int i2) {
        return new PreloadTarget<>(requestManager, Integer.MIN_VALUE, Integer.MIN_VALUE);
    }

    private PreloadTarget(RequestManager requestManager, int i, int i2) {
        super(i, i2);
        this.IsEnabledMessage = requestManager;
    }

    @Override // com.bumptech.glide.request.target.Target
    public final void ColorUtilsCompanion(Z z, Transition<? super Z> transition) {
        ColorUtilsCompanion.obtainMessage(1, this).sendToTarget();
    }
}

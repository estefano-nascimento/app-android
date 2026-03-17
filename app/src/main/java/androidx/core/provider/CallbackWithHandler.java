package androidx.core.provider;

import android.graphics.Typeface;
import android.os.Handler;
import androidx.core.provider.FontRequestWorker;
import androidx.core.provider.FontsContractCompat;

/* JADX INFO: loaded from: classes2.dex */
class CallbackWithHandler {
    private final FontsContractCompat.FontRequestCallback ColorUtils;
    private final Handler IsEnabledMessage;

    CallbackWithHandler(FontsContractCompat.FontRequestCallback fontRequestCallback, Handler handler) {
        this.ColorUtils = fontRequestCallback;
        this.IsEnabledMessage = handler;
    }

    final void FlutterError(FontRequestWorker.TypefaceResult typefaceResult) {
        if (typefaceResult.IsEnabledMessage == 0) {
            final Typeface typeface = typefaceResult.ColorUtilsCompanion;
            final FontsContractCompat.FontRequestCallback fontRequestCallback = this.ColorUtils;
            this.IsEnabledMessage.post(new Runnable() { // from class: androidx.core.provider.CallbackWithHandler.1
                @Override // java.lang.Runnable
                public void run() {
                    fontRequestCallback.IsEnabledMessageCompanion(typeface);
                }
            });
        } else {
            final int i = typefaceResult.IsEnabledMessage;
            final FontsContractCompat.FontRequestCallback fontRequestCallback2 = this.ColorUtils;
            this.IsEnabledMessage.post(new Runnable() { // from class: androidx.core.provider.CallbackWithHandler.2
                @Override // java.lang.Runnable
                public void run() {
                    fontRequestCallback2.ColorUtils(i);
                }
            });
        }
    }
}

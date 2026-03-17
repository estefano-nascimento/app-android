package br.com.xpinc.mobile.commons.rasp.generated.callback;

import android.view.View;
import com.dynatrace.android.callback.Callback;

/* JADX INFO: loaded from: classes3.dex */
public final class OnClickListener implements View.OnClickListener {
    private static int ColorUtils = 1;
    private static int IsEnabledMessage;
    final int ColorUtilsCompanion = 1;
    final Listener FlutterError;

    public interface Listener {
        void IsEnabledMessage();
    }

    public OnClickListener(Listener listener) {
        this.FlutterError = listener;
    }

    /* JADX WARN: Finally extract failed */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 125;
        ColorUtils = i2 % 128;
        Object obj = null;
        try {
            if (i2 % 2 == 0) {
                Callback.onClick_enter(view);
                this.FlutterError.IsEnabledMessage();
                Callback.onClick_exit();
                obj.hashCode();
                throw null;
            }
            Callback.onClick_enter(view);
            this.FlutterError.IsEnabledMessage();
            Callback.onClick_exit();
            int i3 = ColorUtils + 79;
            IsEnabledMessage = i3 % 128;
            if (i3 % 2 != 0) {
                throw null;
            }
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }
}

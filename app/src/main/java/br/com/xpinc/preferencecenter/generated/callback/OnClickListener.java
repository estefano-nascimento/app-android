package br.com.xpinc.preferencecenter.generated.callback;

import android.view.View;
import com.dynatrace.android.callback.Callback;

/* JADX INFO: loaded from: classes3.dex */
public final class OnClickListener implements View.OnClickListener {
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;
    final Listener ColorUtilsCompanion;
    final int IsEnabledMessage = 1;

    public interface Listener {
        void IsEnabledMessageCompanion();
    }

    public OnClickListener(Listener listener) {
        this.ColorUtilsCompanion = listener;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i = 2 % 2;
        int i2 = FlutterError + 51;
        IsEnabledMessageCompanion = i2 % 128;
        try {
            if (i2 % 2 != 0) {
                Callback.onClick_enter(view);
                this.ColorUtilsCompanion.IsEnabledMessageCompanion();
                Callback.onClick_exit();
                int i3 = 29 / 0;
            } else {
                Callback.onClick_enter(view);
                this.ColorUtilsCompanion.IsEnabledMessageCompanion();
                Callback.onClick_exit();
            }
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }
}

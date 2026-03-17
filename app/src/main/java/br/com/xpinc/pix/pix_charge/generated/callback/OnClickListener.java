package br.com.xpinc.pix.pix_charge.generated.callback;

import android.view.View;
import com.dynatrace.android.callback.Callback;

/* JADX INFO: loaded from: classes3.dex */
public final class OnClickListener implements View.OnClickListener {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;
    final Listener FlutterError;
    final int IsEnabledMessageCompanion;

    public interface Listener {
        void ColorUtils(int i);
    }

    public OnClickListener(Listener listener, int i) {
        this.FlutterError = listener;
        this.IsEnabledMessageCompanion = i;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 81;
        ColorUtilsCompanion = i2 % 128;
        try {
            if (i2 % 2 == 0) {
                Callback.onClick_enter(view);
                this.FlutterError.ColorUtils(this.IsEnabledMessageCompanion);
            } else {
                Callback.onClick_enter(view);
                this.FlutterError.ColorUtils(this.IsEnabledMessageCompanion);
                Callback.onClick_exit();
                throw null;
            }
        } finally {
            Callback.onClick_exit();
        }
    }
}

package br.com.xpinc.stock.dynamic.generated.callback;

import android.view.View;
import com.dynatrace.android.callback.Callback;

/* JADX INFO: loaded from: classes3.dex */
public final class OnClickListener implements View.OnClickListener {
    private static int ColorUtils = 1;
    private static int IsEnabledMessage;
    final Listener ColorUtilsCompanion;
    final int IsEnabledMessageCompanion;

    public interface Listener {
        void ColorUtils(int i);
    }

    public OnClickListener(Listener listener, int i) {
        this.ColorUtilsCompanion = listener;
        this.IsEnabledMessageCompanion = i;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 15;
        ColorUtils = i2 % 128;
        try {
            if (i2 % 2 == 0) {
                Callback.onClick_enter(view);
                this.ColorUtilsCompanion.ColorUtils(this.IsEnabledMessageCompanion);
                Callback.onClick_exit();
                int i3 = 63 / 0;
            } else {
                Callback.onClick_enter(view);
                this.ColorUtilsCompanion.ColorUtils(this.IsEnabledMessageCompanion);
                Callback.onClick_exit();
            }
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }
}

package br.com.xpinc.finance.transference.lobby.generated.callback;

import android.view.View;
import com.dynatrace.android.callback.Callback;

/* JADX INFO: loaded from: classes3.dex */
public final class OnClickListener implements View.OnClickListener {
    private static int ColorUtils = 0;
    private static int IsEnabledMessage = 1;
    final int ColorUtilsCompanion;
    final Listener IsEnabledMessageCompanion;

    public interface Listener {
        void ColorUtilsCompanion(int i);
    }

    public OnClickListener(Listener listener, int i) {
        this.IsEnabledMessageCompanion = listener;
        this.ColorUtilsCompanion = i;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 25;
        ColorUtils = i2 % 128;
        try {
            if (i2 % 2 != 0) {
                Callback.onClick_enter(view);
                this.IsEnabledMessageCompanion.ColorUtilsCompanion(this.ColorUtilsCompanion);
                Callback.onClick_exit();
                int i3 = 21 / 0;
            } else {
                Callback.onClick_enter(view);
                this.IsEnabledMessageCompanion.ColorUtilsCompanion(this.ColorUtilsCompanion);
                Callback.onClick_exit();
            }
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }
}

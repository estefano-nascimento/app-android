package br.com.xpinc.finance.digitalaccount.generated.callback;

import android.view.View;
import com.dynatrace.android.callback.Callback;

/* JADX INFO: loaded from: classes3.dex */
public final class OnClickListener implements View.OnClickListener {
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;
    final Listener ColorUtils;
    final int ColorUtilsCompanion = 1;

    public interface Listener {
        void IsEnabledMessageCompanion();
    }

    public OnClickListener(Listener listener) {
        this.ColorUtils = listener;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 125;
        IsEnabledMessage = i2 % 128;
        try {
            if (i2 % 2 == 0) {
                Callback.onClick_enter(view);
                this.ColorUtils.IsEnabledMessageCompanion();
                Callback.onClick_exit();
                int i3 = 45 / 0;
            } else {
                Callback.onClick_enter(view);
                this.ColorUtils.IsEnabledMessageCompanion();
                Callback.onClick_exit();
            }
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }
}

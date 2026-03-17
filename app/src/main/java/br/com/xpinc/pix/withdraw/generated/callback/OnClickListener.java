package br.com.xpinc.pix.withdraw.generated.callback;

import android.view.View;
import com.dynatrace.android.callback.Callback;

/* JADX INFO: loaded from: classes3.dex */
public final class OnClickListener implements View.OnClickListener {
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;
    final Listener ColorUtils;
    final int ColorUtilsCompanion = 5;

    public interface Listener {
        void ColorUtils();
    }

    public OnClickListener(Listener listener) {
        this.ColorUtils = listener;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 45;
        IsEnabledMessage = i2 % 128;
        try {
            if (i2 % 2 == 0) {
                Callback.onClick_enter(view);
                this.ColorUtils.ColorUtils();
                Callback.onClick_exit();
                int i3 = 14 / 0;
            } else {
                Callback.onClick_enter(view);
                this.ColorUtils.ColorUtils();
                Callback.onClick_exit();
            }
            int i4 = IsEnabledMessageCompanion + 111;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }
}

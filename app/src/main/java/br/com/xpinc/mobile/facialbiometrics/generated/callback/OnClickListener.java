package br.com.xpinc.mobile.facialbiometrics.generated.callback;

import android.view.View;
import com.dynatrace.android.callback.Callback;

/* JADX INFO: loaded from: classes3.dex */
public final class OnClickListener implements View.OnClickListener {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    final Listener IsEnabledMessage;
    final int IsEnabledMessageCompanion;

    public interface Listener {
        void IsEnabledMessageCompanion(int i);
    }

    public OnClickListener(Listener listener, int i) {
        this.IsEnabledMessage = listener;
        this.IsEnabledMessageCompanion = i;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 67;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            this.IsEnabledMessage.IsEnabledMessageCompanion(this.IsEnabledMessageCompanion);
            Callback.onClick_exit();
            int i4 = ColorUtilsCompanion + 73;
            ColorUtils = i4 % 128;
            if (i4 % 2 == 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }
}

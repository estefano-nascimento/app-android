package br.com.xp.productoperations.generated.callback;

import android.view.View;
import com.dynatrace.android.callback.Callback;

/* JADX INFO: loaded from: classes3.dex */
public final class OnClickListener implements View.OnClickListener {
    private static int ColorUtils = 1;
    private static int IsEnabledMessage;
    final Listener ColorUtilsCompanion;
    final int IsEnabledMessageCompanion = 1;

    public interface Listener {
        void IsEnabledMessage();
    }

    public OnClickListener(Listener listener) {
        this.ColorUtilsCompanion = listener;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 59;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            this.ColorUtilsCompanion.IsEnabledMessage();
            Callback.onClick_exit();
            int i4 = IsEnabledMessage + 109;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }
}

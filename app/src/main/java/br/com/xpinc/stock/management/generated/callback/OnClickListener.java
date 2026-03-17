package br.com.xpinc.stock.management.generated.callback;

import android.view.View;
import com.dynatrace.android.callback.Callback;

/* JADX INFO: loaded from: classes3.dex */
public final class OnClickListener implements View.OnClickListener {
    private static int ColorUtils = 0;
    private static int IsEnabledMessage = 1;
    final int FlutterError;
    final Listener IsEnabledMessageCompanion;

    public interface Listener {
        void IsEnabledMessage(int i);
    }

    public OnClickListener(Listener listener, int i) {
        this.IsEnabledMessageCompanion = listener;
        this.FlutterError = i;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 97;
        ColorUtils = i2 % 128;
        try {
            if (i2 % 2 == 0) {
                Callback.onClick_enter(view);
                this.IsEnabledMessageCompanion.IsEnabledMessage(this.FlutterError);
                return;
            }
            Callback.onClick_enter(view);
            this.IsEnabledMessageCompanion.IsEnabledMessage(this.FlutterError);
            Callback.onClick_exit();
            Object obj = null;
            obj.hashCode();
            throw null;
        } finally {
            Callback.onClick_exit();
        }
    }
}

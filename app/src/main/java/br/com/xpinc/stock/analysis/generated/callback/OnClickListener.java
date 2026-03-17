package br.com.xpinc.stock.analysis.generated.callback;

import android.view.View;
import com.dynatrace.android.callback.Callback;

/* JADX INFO: loaded from: classes3.dex */
public final class OnClickListener implements View.OnClickListener {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    final int ColorUtils;
    final Listener IsEnabledMessageCompanion;

    public interface Listener {
        void ColorUtilsCompanion(int i);
    }

    public OnClickListener(Listener listener, int i) {
        this.IsEnabledMessageCompanion = listener;
        this.ColorUtils = i;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i = 2 % 2;
        int i2 = FlutterError + 65;
        IsEnabledMessage = i2 % 128;
        try {
            if (i2 % 2 == 0) {
                Callback.onClick_enter(view);
                this.IsEnabledMessageCompanion.ColorUtilsCompanion(this.ColorUtils);
                Callback.onClick_exit();
                int i3 = 60 / 0;
            } else {
                Callback.onClick_enter(view);
                this.IsEnabledMessageCompanion.ColorUtilsCompanion(this.ColorUtils);
                Callback.onClick_exit();
            }
            int i4 = FlutterError + 47;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }
}

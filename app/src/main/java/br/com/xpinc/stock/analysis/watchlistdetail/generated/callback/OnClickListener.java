package br.com.xpinc.stock.analysis.watchlistdetail.generated.callback;

import android.view.View;
import com.dynatrace.android.callback.Callback;

/* JADX INFO: loaded from: classes3.dex */
public final class OnClickListener implements View.OnClickListener {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessage;
    final Listener ColorUtils;
    final int FlutterError;

    public interface Listener {
        void ColorUtilsCompanion(int i);
    }

    public OnClickListener(Listener listener, int i) {
        this.ColorUtils = listener;
        this.FlutterError = i;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 83;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            this.ColorUtils.ColorUtilsCompanion(this.FlutterError);
            Callback.onClick_exit();
            int i4 = IsEnabledMessage + 21;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }
}

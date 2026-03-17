package br.com.xpinc.stock.commonsui.generated.callback;

import android.view.View;
import com.dynatrace.android.callback.Callback;

/* JADX INFO: loaded from: classes3.dex */
public final class OnClickListener implements View.OnClickListener {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    final Listener ColorUtils;
    final int ColorUtilsCompanion;

    public interface Listener {
        void ColorUtils(int i);
    }

    public OnClickListener(Listener listener, int i) {
        this.ColorUtils = listener;
        this.ColorUtilsCompanion = i;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 37;
        FlutterError = i2 % 128;
        try {
            if (i2 % 2 == 0) {
                Callback.onClick_enter(view);
                this.ColorUtils.ColorUtils(this.ColorUtilsCompanion);
            } else {
                Callback.onClick_enter(view);
                this.ColorUtils.ColorUtils(this.ColorUtilsCompanion);
                Callback.onClick_exit();
                throw null;
            }
        } finally {
            Callback.onClick_exit();
        }
    }
}

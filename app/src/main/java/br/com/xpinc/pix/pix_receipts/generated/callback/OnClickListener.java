package br.com.xpinc.pix.pix_receipts.generated.callback;

import android.view.View;
import com.dynatrace.android.callback.Callback;

/* JADX INFO: loaded from: classes3.dex */
public final class OnClickListener implements View.OnClickListener {
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;
    final Listener ColorUtils;
    final int IsEnabledMessageCompanion;

    public interface Listener {
        void ColorUtils(int i);
    }

    public OnClickListener(Listener listener, int i) {
        this.ColorUtils = listener;
        this.IsEnabledMessageCompanion = i;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i = 2 % 2;
        int i2 = FlutterError + 65;
        ColorUtilsCompanion = i2 % 128;
        try {
            if (i2 % 2 == 0) {
                Callback.onClick_enter(view);
                this.ColorUtils.ColorUtils(this.IsEnabledMessageCompanion);
                Callback.onClick_exit();
                int i3 = 61 / 0;
            } else {
                Callback.onClick_enter(view);
                this.ColorUtils.ColorUtils(this.IsEnabledMessageCompanion);
                Callback.onClick_exit();
            }
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }
}

package br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.generated.callback;

import android.view.View;
import com.dynatrace.android.callback.Callback;

/* JADX INFO: loaded from: classes3.dex */
public final class OnClickListener implements View.OnClickListener {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    final Listener ColorUtils;
    final int ColorUtilsCompanion;

    public interface Listener {
        void FlutterError(int i);
    }

    public OnClickListener(Listener listener, int i) {
        this.ColorUtils = listener;
        this.ColorUtilsCompanion = i;
    }

    /* JADX WARN: Finally extract failed */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i = 2 % 2;
        int i2 = FlutterError + 27;
        IsEnabledMessage = i2 % 128;
        try {
            if (i2 % 2 == 0) {
                Callback.onClick_enter(view);
                this.ColorUtils.FlutterError(this.ColorUtilsCompanion);
                Callback.onClick_exit();
                throw null;
            }
            Callback.onClick_enter(view);
            this.ColorUtils.FlutterError(this.ColorUtilsCompanion);
            Callback.onClick_exit();
            int i3 = FlutterError + 29;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }
}

package br.com.xp.dynamic.generated.callback;

import android.view.View;
import com.dynatrace.android.callback.Callback;

/* JADX INFO: loaded from: classes2.dex */
public final class OnClickListener implements View.OnClickListener {
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;
    final Listener ColorUtilsCompanion;
    final int IsEnabledMessage;

    public interface Listener {
        void FlutterError(int i);
    }

    public OnClickListener(Listener listener, int i) {
        this.ColorUtilsCompanion = listener;
        this.IsEnabledMessage = i;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i = 2 % 2;
        int i2 = FlutterError + 65;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            this.ColorUtilsCompanion.FlutterError(this.IsEnabledMessage);
            Callback.onClick_exit();
            int i4 = IsEnabledMessageCompanion + 29;
            FlutterError = i4 % 128;
            if (i4 % 2 != 0) {
                throw null;
            }
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }
}

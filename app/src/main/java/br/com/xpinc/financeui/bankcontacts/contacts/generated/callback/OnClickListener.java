package br.com.xpinc.financeui.bankcontacts.contacts.generated.callback;

import android.view.View;
import com.dynatrace.android.callback.Callback;

/* JADX INFO: loaded from: classes3.dex */
public final class OnClickListener implements View.OnClickListener {
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;
    final int ColorUtilsCompanion = 1;
    final Listener IsEnabledMessage;

    public interface Listener {
        void ColorUtilsCompanion();
    }

    public OnClickListener(Listener listener) {
        this.IsEnabledMessage = listener;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i = 2 % 2;
        int i2 = FlutterError + 51;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            this.IsEnabledMessage.ColorUtilsCompanion();
            Callback.onClick_exit();
            int i4 = IsEnabledMessageCompanion + 93;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }
}

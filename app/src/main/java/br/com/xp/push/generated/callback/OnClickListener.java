package br.com.xp.push.generated.callback;

import android.view.View;
import com.dynatrace.android.callback.Callback;

/* JADX INFO: loaded from: classes3.dex */
public final class OnClickListener implements View.OnClickListener {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessage;
    final int FlutterError;
    final Listener IsEnabledMessageCompanion;

    public interface Listener {
        void IsEnabledMessageCompanion(int i);
    }

    public OnClickListener(Listener listener, int i) {
        this.IsEnabledMessageCompanion = listener;
        this.FlutterError = i;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 33;
        ColorUtilsCompanion = i2 % 128;
        try {
            if (i2 % 2 != 0) {
                Callback.onClick_enter(view);
                this.IsEnabledMessageCompanion.IsEnabledMessageCompanion(this.FlutterError);
            } else {
                Callback.onClick_enter(view);
                this.IsEnabledMessageCompanion.IsEnabledMessageCompanion(this.FlutterError);
                Callback.onClick_exit();
                throw null;
            }
        } finally {
            Callback.onClick_exit();
        }
    }
}

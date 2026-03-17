package br.com.xpinc.pix.withdraw.generated.callback;

import android.widget.CompoundButton;

/* JADX INFO: loaded from: classes3.dex */
public final class OnCheckedChangeListener implements CompoundButton.OnCheckedChangeListener {
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;
    final Listener IsEnabledMessage;
    final int IsEnabledMessageCompanion;

    public interface Listener {
        void ColorUtils(int i, boolean z);
    }

    public OnCheckedChangeListener(Listener listener, int i) {
        this.IsEnabledMessage = listener;
        this.IsEnabledMessageCompanion = i;
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 27;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            this.IsEnabledMessage.ColorUtils(this.IsEnabledMessageCompanion, z);
            return;
        }
        this.IsEnabledMessage.ColorUtils(this.IsEnabledMessageCompanion, z);
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}

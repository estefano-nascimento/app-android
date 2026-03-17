package br.com.xpinc.pix.withdraw.generated.callback;

import android.view.View;
import android.widget.AdapterView;
import com.dynatrace.android.callback.Callback;

/* JADX INFO: loaded from: classes3.dex */
public final class OnItemClickListener implements AdapterView.OnItemClickListener {
    private static int ColorUtils = 1;
    private static int FlutterError;
    final Listener ColorUtilsCompanion;
    final int IsEnabledMessageCompanion;

    public interface Listener {
        void ColorUtils(int i, AdapterView adapterView, int i2);
    }

    public OnItemClickListener(Listener listener, int i) {
        this.ColorUtilsCompanion = listener;
        this.IsEnabledMessageCompanion = i;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
        int i2 = 2 % 2;
        int i3 = ColorUtils + 35;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        Callback.onItemClick_enter(view, i);
        try {
            this.ColorUtilsCompanion.ColorUtils(this.IsEnabledMessageCompanion, adapterView, i);
            Callback.onItemClick_exit();
            int i5 = ColorUtils + 79;
            FlutterError = i5 % 128;
            if (i5 % 2 != 0) {
                throw null;
            }
        } catch (Throwable th) {
            Callback.onItemClick_exit();
            throw th;
        }
    }
}

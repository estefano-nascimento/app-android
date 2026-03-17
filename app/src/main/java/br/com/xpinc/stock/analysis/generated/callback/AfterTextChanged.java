package br.com.xpinc.stock.analysis.generated.callback;

import android.text.Editable;
import androidx.databinding.adapters.TextViewBindingAdapter;

/* JADX INFO: loaded from: classes3.dex */
public final class AfterTextChanged implements TextViewBindingAdapter.AfterTextChanged {
    private static int ColorUtils = 1;
    private static int IsEnabledMessageCompanion;
    final Listener FlutterError;
    final int IsEnabledMessage;

    public interface Listener {
        void ColorUtils(int i, Editable editable);
    }

    public AfterTextChanged(Listener listener, int i) {
        this.FlutterError = listener;
        this.IsEnabledMessage = i;
    }

    @Override // androidx.databinding.adapters.TextViewBindingAdapter.AfterTextChanged
    public final void afterTextChanged(Editable editable) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 5;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        this.FlutterError.ColorUtils(this.IsEnabledMessage, editable);
        int i4 = IsEnabledMessageCompanion + 125;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}

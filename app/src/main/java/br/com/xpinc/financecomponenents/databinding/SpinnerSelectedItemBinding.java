package br.com.xpinc.financecomponenents.databinding;

import android.view.View;
import androidx.viewbinding.ViewBinding;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes7.dex */
public final class SpinnerSelectedItemBinding implements ViewBinding {
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final SomaTextView ColorUtils;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 39;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return IsEnabledMessage();
        }
        IsEnabledMessage();
        throw null;
    }

    private SomaTextView IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = FlutterError + 7;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.ColorUtils;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}

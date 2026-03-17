package br.com.xpinc.stock.analysis.databinding;

import android.view.View;
import androidx.viewbinding.ViewBinding;
import com.xpinc.soma.toggles.SomaCheckBox;

/* JADX INFO: loaded from: classes8.dex */
public final class ItemTimeBinding implements ViewBinding {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private final SomaCheckBox ColorUtils;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = FlutterError + 39;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            IsEnabledMessage();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        SomaCheckBox somaCheckBoxIsEnabledMessage = IsEnabledMessage();
        int i3 = FlutterError + 7;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        return somaCheckBoxIsEnabledMessage;
    }

    private SomaCheckBox IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 117;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        SomaCheckBox somaCheckBox = this.ColorUtils;
        int i5 = i2 + 23;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return somaCheckBox;
    }
}

package br.com.xpinc.financecomponenents.databinding;

import android.view.View;
import androidx.viewbinding.ViewBinding;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes7.dex */
public final class SpinnerSelectorItemBinding implements ViewBinding {
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;
    private final SomaTextView ColorUtils;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 103;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        SomaTextView somaTextViewIsEnabledMessage = IsEnabledMessage();
        int i4 = IsEnabledMessageCompanion + 71;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return somaTextViewIsEnabledMessage;
    }

    private SomaTextView IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 123;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        SomaTextView somaTextView = this.ColorUtils;
        int i5 = i3 + 79;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return somaTextView;
        }
        throw null;
    }
}

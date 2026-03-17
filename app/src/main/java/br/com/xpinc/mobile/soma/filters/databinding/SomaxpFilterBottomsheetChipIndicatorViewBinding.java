package br.com.xpinc.mobile.soma.filters.databinding;

import android.view.View;
import androidx.viewbinding.ViewBinding;
import com.google.android.material.chip.Chip;

/* JADX INFO: loaded from: classes8.dex */
public final class SomaxpFilterBottomsheetChipIndicatorViewBinding implements ViewBinding {
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final Chip ColorUtilsCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 115;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Chip chipIsEnabledMessage = IsEnabledMessage();
        int i4 = IsEnabledMessage + 75;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 80 / 0;
        }
        return chipIsEnabledMessage;
    }

    private Chip IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 45;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        Object obj = null;
        if (i2 % 2 != 0) {
            throw null;
        }
        Chip chip = this.ColorUtilsCompanion;
        int i4 = i3 + 35;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return chip;
        }
        obj.hashCode();
        throw null;
    }
}

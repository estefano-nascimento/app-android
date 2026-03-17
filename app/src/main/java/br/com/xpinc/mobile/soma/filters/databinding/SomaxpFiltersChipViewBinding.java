package br.com.xpinc.mobile.soma.filters.databinding;

import android.view.View;
import androidx.viewbinding.ViewBinding;
import com.google.android.material.chip.Chip;

/* JADX INFO: loaded from: classes8.dex */
public final class SomaxpFiltersChipViewBinding implements ViewBinding {
    private static int ColorUtils = 1;
    private static int FlutterError;
    private final Chip ColorUtilsCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = ColorUtils + 29;
        FlutterError = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            IsEnabledMessageCompanion();
            throw null;
        }
        Chip chipIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i3 = ColorUtils + 67;
        FlutterError = i3 % 128;
        if (i3 % 2 == 0) {
            return chipIsEnabledMessageCompanion;
        }
        obj.hashCode();
        throw null;
    }

    private Chip IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 69;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        Chip chip = this.ColorUtilsCompanion;
        int i5 = i2 + 17;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 58 / 0;
        }
        return chip;
    }
}

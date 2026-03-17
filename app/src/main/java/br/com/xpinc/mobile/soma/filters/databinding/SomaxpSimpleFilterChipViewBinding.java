package br.com.xpinc.mobile.soma.filters.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.viewbinding.ViewBinding;
import br.com.xpinc.mobile.soma.filters.R;
import com.google.android.material.chip.Chip;

/* JADX INFO: loaded from: classes8.dex */
public final class SomaxpSimpleFilterChipViewBinding implements ViewBinding {
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    private final Chip ColorUtils;
    public final Chip IsEnabledMessage;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = FlutterError + 75;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Chip chipColorUtils = ColorUtils();
        int i4 = FlutterError + 59;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return chipColorUtils;
        }
        throw null;
    }

    private SomaxpSimpleFilterChipViewBinding(Chip chip, Chip chip2) {
        this.ColorUtils = chip;
        this.IsEnabledMessage = chip2;
    }

    public static SomaxpSimpleFilterChipViewBinding IsEnabledMessage(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 95;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return ColorUtilsCompanion(layoutInflater.inflate(R.layout.WakelockPlusApiCodec, viewGroup, false));
    }

    private static SomaxpSimpleFilterChipViewBinding ColorUtilsCompanion(View view) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 91;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        Chip chip = (Chip) view;
        SomaxpSimpleFilterChipViewBinding somaxpSimpleFilterChipViewBinding = new SomaxpSimpleFilterChipViewBinding(chip, chip);
        int i3 = FlutterError + 95;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        return somaxpSimpleFilterChipViewBinding;
    }

    public final Chip ColorUtils() {
        int i = 2 % 2;
        int i2 = FlutterError + 67;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Chip chip = this.ColorUtils;
        int i4 = i3 + 9;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 57 / 0;
        }
        return chip;
    }
}

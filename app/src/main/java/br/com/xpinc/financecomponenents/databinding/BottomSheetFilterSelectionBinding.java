package br.com.xpinc.financecomponenents.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RadioGroup;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.financecomponenents.R;
import com.xpinc.soma.buttons.SomaButton;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes3.dex */
public abstract class BottomSheetFilterSelectionBinding extends ViewDataBinding {
    private static int ColorUtils = 0;
    private static int IsEnabledMessageCompanion = 1;
    public final RadioGroup ColorUtilsCompanion;
    public final SomaButton FlutterError;
    public final SomaTextView IsEnabledMessage;

    protected BottomSheetFilterSelectionBinding(Object obj, View view, RadioGroup radioGroup, SomaButton somaButton, SomaTextView somaTextView) {
        super(obj, view, 0);
        this.ColorUtilsCompanion = radioGroup;
        this.FlutterError = somaButton;
        this.IsEnabledMessage = somaTextView;
    }

    public static BottomSheetFilterSelectionBinding ColorUtils(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 37;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        BottomSheetFilterSelectionBinding bottomSheetFilterSelectionBindingIsEnabledMessageCompanion = IsEnabledMessageCompanion(layoutInflater, viewGroup, false, DataBindingUtil.getDefaultComponent());
        int i4 = IsEnabledMessageCompanion + 55;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 62 / 0;
        }
        return bottomSheetFilterSelectionBindingIsEnabledMessageCompanion;
    }

    @Deprecated
    private static BottomSheetFilterSelectionBinding IsEnabledMessageCompanion(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtils + 91;
        IsEnabledMessageCompanion = i2 % 128;
        BottomSheetFilterSelectionBinding bottomSheetFilterSelectionBinding = (BottomSheetFilterSelectionBinding) (i2 % 2 == 0 ? ViewDataBinding.inflateInternal(layoutInflater, R.layout.ColorUtils, viewGroup, true, obj) : ViewDataBinding.inflateInternal(layoutInflater, R.layout.ColorUtils, viewGroup, false, obj));
        int i3 = ColorUtils + 49;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 3 / 0;
        }
        return bottomSheetFilterSelectionBinding;
    }
}

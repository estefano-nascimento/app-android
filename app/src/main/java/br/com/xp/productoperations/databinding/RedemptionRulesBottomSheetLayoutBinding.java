package br.com.xp.productoperations.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import br.com.xp.productoperations.R;
import com.xpinc.soma.buttons.SomaButton;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes3.dex */
public abstract class RedemptionRulesBottomSheetLayoutBinding extends ViewDataBinding {
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;
    public final SomaButton ColorUtils;
    public final SomaTextView IsEnabledMessage;

    protected RedemptionRulesBottomSheetLayoutBinding(Object obj, View view, SomaButton somaButton, SomaTextView somaTextView) {
        super(obj, view, 0);
        this.ColorUtils = somaButton;
        this.IsEnabledMessage = somaTextView;
    }

    public static RedemptionRulesBottomSheetLayoutBinding ColorUtils(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 65;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return ColorUtils(layoutInflater, viewGroup, true, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    private static RedemptionRulesBottomSheetLayoutBinding ColorUtils(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        int i;
        boolean z2;
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion + 119;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            i = R.layout.IEngagementSignalsCallback;
            z2 = false;
        } else {
            i = R.layout.IEngagementSignalsCallback;
            z2 = true;
        }
        RedemptionRulesBottomSheetLayoutBinding redemptionRulesBottomSheetLayoutBinding = (RedemptionRulesBottomSheetLayoutBinding) ViewDataBinding.inflateInternal(layoutInflater, i, viewGroup, z2, obj);
        int i4 = IsEnabledMessageCompanion + 43;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return redemptionRulesBottomSheetLayoutBinding;
    }
}

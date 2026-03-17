package br.com.xpinc.stock.widget.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.stock.widget.R;
import com.xpinc.soma.buttons.SomaButton;
import com.xpinc.soma.toggles.SomaCheckBox;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes4.dex */
public abstract class BottomSheetOutdatedProfileBinding extends ViewDataBinding {
    private static int ToggleMessageCompanion = 0;
    private static int WakelockPlusApiCompanion = 1;
    public final SomaTextView ColorUtils;
    public final SomaCheckBox ColorUtilsCompanion;
    public final ConstraintLayout FlutterError;
    public final SomaButton IsEnabledMessage;
    public final SomaTextView IsEnabledMessageCompanion;

    protected BottomSheetOutdatedProfileBinding(Object obj, View view, SomaButton somaButton, SomaCheckBox somaCheckBox, ConstraintLayout constraintLayout, SomaTextView somaTextView, SomaTextView somaTextView2) {
        super(obj, view, 0);
        this.IsEnabledMessage = somaButton;
        this.ColorUtilsCompanion = somaCheckBox;
        this.FlutterError = constraintLayout;
        this.ColorUtils = somaTextView;
        this.IsEnabledMessageCompanion = somaTextView2;
    }

    public static BottomSheetOutdatedProfileBinding IsEnabledMessage(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 3;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        BottomSheetOutdatedProfileBinding bottomSheetOutdatedProfileBindingIsEnabledMessageCompanion = IsEnabledMessageCompanion(layoutInflater, viewGroup, true, DataBindingUtil.getDefaultComponent());
        int i4 = WakelockPlusApiCompanion + 71;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return bottomSheetOutdatedProfileBindingIsEnabledMessageCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Deprecated
    private static BottomSheetOutdatedProfileBinding IsEnabledMessageCompanion(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 125;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        BottomSheetOutdatedProfileBinding bottomSheetOutdatedProfileBinding = (BottomSheetOutdatedProfileBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.ColorUtilsCompanion, viewGroup, true, obj);
        int i4 = WakelockPlusApiCompanion + 89;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return bottomSheetOutdatedProfileBinding;
    }
}

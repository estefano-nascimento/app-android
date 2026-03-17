package br.com.xpinc.acquisition.components.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import br.com.xpinc.acquisition.components.R;
import com.xpinc.soma.buttons.SomaButton;

/* JADX INFO: loaded from: classes7.dex */
public final class AcquisitionBottomSheetViewBinding implements ViewBinding {
    private static int IsEnabledMessageCompanion = 0;
    private static int WakelockPlusApiCompanion = 1;
    public final SomaButton ColorUtils;
    public final LinearLayout ColorUtilsCompanion;
    public final LinearLayout FlutterError;
    private final ConstraintLayout IsEnabledMessage;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        ConstraintLayout constraintLayoutIsEnabledMessage;
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 57;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            constraintLayoutIsEnabledMessage = IsEnabledMessage();
            int i3 = 97 / 0;
        } else {
            constraintLayoutIsEnabledMessage = IsEnabledMessage();
        }
        int i4 = WakelockPlusApiCompanion + 27;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return constraintLayoutIsEnabledMessage;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private AcquisitionBottomSheetViewBinding(ConstraintLayout constraintLayout, LinearLayout linearLayout, LinearLayout linearLayout2, SomaButton somaButton) {
        this.IsEnabledMessage = constraintLayout;
        this.ColorUtilsCompanion = linearLayout;
        this.FlutterError = linearLayout2;
        this.ColorUtils = somaButton;
    }

    public static AcquisitionBottomSheetViewBinding ColorUtils(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 59;
        WakelockPlusApiCompanion = i2 % 128;
        View viewInflate = i2 % 2 == 0 ? layoutInflater.inflate(R.layout.IsEnabledMessageCompanion, viewGroup, true) : layoutInflater.inflate(R.layout.IsEnabledMessageCompanion, viewGroup, false);
        viewGroup.addView(viewInflate);
        AcquisitionBottomSheetViewBinding acquisitionBottomSheetViewBindingColorUtils = ColorUtils(viewInflate);
        int i3 = IsEnabledMessageCompanion + 29;
        WakelockPlusApiCompanion = i3 % 128;
        int i4 = i3 % 2;
        return acquisitionBottomSheetViewBindingColorUtils;
    }

    private static AcquisitionBottomSheetViewBinding ColorUtils(View view) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 17;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        int i4 = R.id.IsEnabledMessage;
        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i4);
        if (linearLayout != null) {
            int i5 = WakelockPlusApiCompanion + 9;
            IsEnabledMessageCompanion = i5 % 128;
            if (i5 % 2 == 0) {
                i4 = R.id.WakelockPlusApiCompanionExternalSyntheticLambda1;
                LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(view, i4);
                if (linearLayout2 != null) {
                    i4 = R.id.ICustomTabsCallback_Parcel;
                    SomaButton somaButton = (SomaButton) ViewBindings.findChildViewById(view, i4);
                    if (somaButton != null) {
                        return new AcquisitionBottomSheetViewBinding((ConstraintLayout) view, linearLayout, linearLayout2, somaButton);
                    }
                }
            } else {
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i4)));
    }

    private ConstraintLayout IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 19;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        ConstraintLayout constraintLayout = this.IsEnabledMessage;
        if (i3 == 0) {
            int i4 = 65 / 0;
        }
        return constraintLayout;
    }
}

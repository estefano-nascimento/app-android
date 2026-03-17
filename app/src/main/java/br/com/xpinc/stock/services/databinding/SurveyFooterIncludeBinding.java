package br.com.xpinc.stock.services.databinding;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import br.com.xpinc.stock.services.R;
import com.xpinc.soma.buttons.SomaLoadingButton;
import com.xpinc.soma.toggles.SomaCheckBox;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes4.dex */
public final class SurveyFooterIncludeBinding implements ViewBinding {
    private static int ToggleMessage = 0;
    private static int WakelockPlusApi = 1;
    public final View ColorUtils;
    public final ConstraintLayout ColorUtilsCompanion;
    public final SomaCheckBox FlutterError;
    public final SomaLoadingButton IsEnabledMessage;
    public final ConstraintLayout IsEnabledMessageCompanion;
    private final ConstraintLayout ToggleMessageCompanion;
    public final SomaTextView WakelockPlusApiCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 63;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        ConstraintLayout constraintLayoutColorUtils = ColorUtils();
        int i4 = WakelockPlusApi + 47;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
        return constraintLayoutColorUtils;
    }

    private SurveyFooterIncludeBinding(ConstraintLayout constraintLayout, SomaLoadingButton somaLoadingButton, SomaCheckBox somaCheckBox, ConstraintLayout constraintLayout2, ConstraintLayout constraintLayout3, View view, SomaTextView somaTextView) {
        this.ToggleMessageCompanion = constraintLayout;
        this.IsEnabledMessage = somaLoadingButton;
        this.FlutterError = somaCheckBox;
        this.IsEnabledMessageCompanion = constraintLayout2;
        this.ColorUtilsCompanion = constraintLayout3;
        this.ColorUtils = view;
        this.WakelockPlusApiCompanion = somaTextView;
    }

    public static SurveyFooterIncludeBinding IsEnabledMessage(View view) {
        int i = 2 % 2;
        int i2 = R.id.IsEnabledMessageCompanion;
        SomaLoadingButton somaLoadingButton = (SomaLoadingButton) ViewBindings.findChildViewById(view, i2);
        if (somaLoadingButton != null) {
            i2 = R.id.WakelockPlusApi;
            SomaCheckBox somaCheckBox = (SomaCheckBox) ViewBindings.findChildViewById(view, i2);
            if (somaCheckBox != null) {
                int i3 = WakelockPlusApi + 49;
                ToggleMessage = i3 % 128;
                int i4 = i3 % 2;
                i2 = R.id.ToggleMessageCompanion;
                ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(view, i2);
                if (constraintLayout != null) {
                    int i5 = ToggleMessage + 93;
                    WakelockPlusApi = i5 % 128;
                    if (i5 % 2 == 0) {
                        ViewBindings.findChildViewById(view, R.id.IPostMessageService_Parcel);
                        throw null;
                    }
                    ConstraintLayout constraintLayout2 = (ConstraintLayout) view;
                    i2 = R.id.IPostMessageService_Parcel;
                    View viewFindChildViewById = ViewBindings.findChildViewById(view, i2);
                    if (viewFindChildViewById != null) {
                        i2 = R.id.ITrustedWebActivityServiceDefault;
                        SomaTextView somaTextView = (SomaTextView) ViewBindings.findChildViewById(view, i2);
                        if (somaTextView != null) {
                            return new SurveyFooterIncludeBinding(constraintLayout2, somaLoadingButton, somaCheckBox, constraintLayout, constraintLayout2, viewFindChildViewById, somaTextView);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    private ConstraintLayout ColorUtils() {
        int i = 2 % 2;
        int i2 = ToggleMessage;
        int i3 = i2 + 95;
        WakelockPlusApi = i3 % 128;
        int i4 = i3 % 2;
        ConstraintLayout constraintLayout = this.ToggleMessageCompanion;
        int i5 = i2 + 53;
        WakelockPlusApi = i5 % 128;
        int i6 = i5 % 2;
        return constraintLayout;
    }
}

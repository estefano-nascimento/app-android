package br.com.xpinc.stock.widget.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import br.com.xpinc.stock.widget.R;
import br.com.xpinc.stock.widget.xpviewcomponents.XPBigRadioButton;

/* JADX INFO: loaded from: classes9.dex */
public final class XpBigradioGroupBinding implements ViewBinding {
    private static int Messages_gKt = 0;
    private static int ToggleMessageCompanion = 1;
    public final XPBigRadioButton ColorUtils;
    private final ConstraintLayout ColorUtilsCompanion;
    public final XPBigRadioButton FlutterError;
    public final Guideline IsEnabledMessage;
    public final ConstraintLayout IsEnabledMessageCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 49;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            ColorUtilsCompanion();
            throw null;
        }
        ConstraintLayout constraintLayoutColorUtilsCompanion = ColorUtilsCompanion();
        int i3 = Messages_gKt + 79;
        ToggleMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 4 / 0;
        }
        return constraintLayoutColorUtilsCompanion;
    }

    private XpBigradioGroupBinding(ConstraintLayout constraintLayout, XPBigRadioButton xPBigRadioButton, XPBigRadioButton xPBigRadioButton2, ConstraintLayout constraintLayout2, Guideline guideline) {
        this.ColorUtilsCompanion = constraintLayout;
        this.ColorUtils = xPBigRadioButton;
        this.FlutterError = xPBigRadioButton2;
        this.IsEnabledMessageCompanion = constraintLayout2;
        this.IsEnabledMessage = guideline;
    }

    public static XpBigradioGroupBinding ColorUtils(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 85;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        View viewInflate = layoutInflater.inflate(R.layout.ITrustedWebActivityCallback, viewGroup, false);
        viewGroup.addView(viewInflate);
        XpBigradioGroupBinding xpBigradioGroupBindingColorUtils = ColorUtils(viewInflate);
        int i4 = ToggleMessageCompanion + 61;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return xpBigradioGroupBindingColorUtils;
    }

    private static XpBigradioGroupBinding ColorUtils(View view) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 41;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        int i4 = R.id.IsEnabledMessage;
        XPBigRadioButton xPBigRadioButton = (XPBigRadioButton) ViewBindings.findChildViewById(view, i4);
        if (xPBigRadioButton != null) {
            i4 = R.id.FlutterError;
            XPBigRadioButton xPBigRadioButton2 = (XPBigRadioButton) ViewBindings.findChildViewById(view, i4);
            if (xPBigRadioButton2 != null) {
                int i5 = ToggleMessageCompanion + 47;
                Messages_gKt = i5 % 128;
                if (i5 % 2 == 0) {
                    ConstraintLayout constraintLayout = (ConstraintLayout) view;
                    i4 = R.id.ICustomTabsServiceStubProxy;
                    Guideline guideline = (Guideline) ViewBindings.findChildViewById(view, i4);
                    if (guideline != null) {
                        return new XpBigradioGroupBinding(constraintLayout, xPBigRadioButton, xPBigRadioButton2, constraintLayout, guideline);
                    }
                } else {
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i4)));
    }

    private ConstraintLayout ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 75;
        int i3 = i2 % 128;
        Messages_gKt = i3;
        int i4 = i2 % 2;
        ConstraintLayout constraintLayout = this.ColorUtilsCompanion;
        int i5 = i3 + 111;
        ToggleMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return constraintLayout;
        }
        throw null;
    }
}

package br.com.xpinc.termspolicy.ui.databinding;

import android.view.View;
import androidx.viewbinding.ViewBinding;
import br.com.xpinc.termspolicy.ui.base.TermsPolicyPrimaryButton;

/* JADX INFO: loaded from: classes9.dex */
public final class ViewTermsPolicyPrimaryButtonBinding implements ViewBinding {
    private static int ColorUtils = 0;
    private static int IsEnabledMessage = 1;
    private final TermsPolicyPrimaryButton ColorUtilsCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 109;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        TermsPolicyPrimaryButton termsPolicyPrimaryButtonIsEnabledMessage = IsEnabledMessage();
        int i4 = ColorUtils + 75;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 7 / 0;
        }
        return termsPolicyPrimaryButtonIsEnabledMessage;
    }

    private TermsPolicyPrimaryButton IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 43;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        TermsPolicyPrimaryButton termsPolicyPrimaryButton = this.ColorUtilsCompanion;
        int i5 = i2 + 107;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return termsPolicyPrimaryButton;
    }
}

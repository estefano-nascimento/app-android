package br.com.xp.xpviewcomponents.databinding;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;

/* JADX INFO: loaded from: classes6.dex */
public final class CustomDescriptionDialogBinding implements ViewBinding {
    private static int ColorUtils = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final ConstraintLayout ColorUtilsCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = ColorUtils + 47;
        IsEnabledMessageCompanion = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            IsEnabledMessage();
            obj.hashCode();
            throw null;
        }
        ConstraintLayout constraintLayoutIsEnabledMessage = IsEnabledMessage();
        int i3 = ColorUtils + 123;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            return constraintLayoutIsEnabledMessage;
        }
        throw null;
    }

    private ConstraintLayout IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 15;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        ConstraintLayout constraintLayout = this.ColorUtilsCompanion;
        int i5 = i2 + 101;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return constraintLayout;
    }
}

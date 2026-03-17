package br.com.xp.xpviewcomponents.databinding;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;

/* JADX INFO: loaded from: classes6.dex */
public final class ViewSimpleFilterBinding implements ViewBinding {
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final ConstraintLayout ColorUtils;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 5;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return IsEnabledMessage();
        }
        IsEnabledMessage();
        throw null;
    }

    private ConstraintLayout IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 15;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        ConstraintLayout constraintLayout = this.ColorUtils;
        int i5 = i3 + 47;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return constraintLayout;
    }
}

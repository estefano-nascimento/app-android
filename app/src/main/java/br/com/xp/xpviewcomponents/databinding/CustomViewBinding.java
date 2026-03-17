package br.com.xp.xpviewcomponents.databinding;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;

/* JADX INFO: loaded from: classes6.dex */
public final class CustomViewBinding implements ViewBinding {
    private static int ColorUtils = 1;
    private static int IsEnabledMessageCompanion;
    private final ConstraintLayout IsEnabledMessage;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 103;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return IsEnabledMessageCompanion();
        }
        IsEnabledMessageCompanion();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private ConstraintLayout IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtils + 33;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        ConstraintLayout constraintLayout = this.IsEnabledMessage;
        int i4 = i3 + 3;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 29 / 0;
        }
        return constraintLayout;
    }
}

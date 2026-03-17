package br.com.xpinc.acquisition.components.databinding;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;

/* JADX INFO: loaded from: classes7.dex */
public final class TitleDescriptionSkeletonBinding implements ViewBinding {
    private static int ColorUtils = 1;
    private static int IsEnabledMessageCompanion;
    private final ConstraintLayout IsEnabledMessage;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = ColorUtils + 45;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return IsEnabledMessageCompanion();
        }
        IsEnabledMessageCompanion();
        throw null;
    }

    private ConstraintLayout IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtils + 9;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.IsEnabledMessage;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}

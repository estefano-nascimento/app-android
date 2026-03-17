package br.com.xp.productoperations.databinding;

import android.view.View;
import android.widget.LinearLayout;
import androidx.viewbinding.ViewBinding;

/* JADX INFO: loaded from: classes6.dex */
public final class AcquisitionFragmentItemBinding implements ViewBinding {
    private static int ColorUtils = 0;
    private static int IsEnabledMessage = 1;
    private final LinearLayout IsEnabledMessageCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = ColorUtils + 117;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        LinearLayout linearLayoutIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = IsEnabledMessage + 121;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return linearLayoutIsEnabledMessageCompanion;
        }
        throw null;
    }

    private LinearLayout IsEnabledMessageCompanion() {
        LinearLayout linearLayout;
        int i = 2 % 2;
        int i2 = ColorUtils + 33;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 == 0) {
            linearLayout = this.IsEnabledMessageCompanion;
            int i4 = 8 / 0;
        } else {
            linearLayout = this.IsEnabledMessageCompanion;
        }
        int i5 = i3 + 51;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return linearLayout;
    }
}

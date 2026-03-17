package br.com.xp.xpviewcomponents.databinding;

import android.view.View;
import android.widget.LinearLayout;
import androidx.viewbinding.ViewBinding;

/* JADX INFO: loaded from: classes6.dex */
public final class ViewTitleDescriptionRowBinding implements ViewBinding {
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;
    private final LinearLayout FlutterError;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 91;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        LinearLayout linearLayoutColorUtils = ColorUtils();
        int i4 = IsEnabledMessage + 123;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return linearLayoutColorUtils;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private LinearLayout ColorUtils() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 9;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        LinearLayout linearLayout = this.FlutterError;
        int i5 = i2 + 73;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 61 / 0;
        }
        return linearLayout;
    }
}

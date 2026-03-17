package br.com.xp.dynamic.databinding;

import android.view.View;
import android.widget.ScrollView;
import androidx.viewbinding.ViewBinding;

/* JADX INFO: loaded from: classes6.dex */
public final class ActivityDynamicBinding implements ViewBinding {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessageCompanion;
    private final ScrollView IsEnabledMessage;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 47;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        ScrollView scrollViewColorUtils = ColorUtils();
        int i4 = ColorUtilsCompanion + 105;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return scrollViewColorUtils;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private ScrollView ColorUtils() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 63;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.IsEnabledMessage;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}

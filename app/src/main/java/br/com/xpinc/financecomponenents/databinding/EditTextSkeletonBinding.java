package br.com.xpinc.financecomponenents.databinding;

import android.view.View;
import android.widget.RelativeLayout;
import androidx.viewbinding.ViewBinding;

/* JADX INFO: loaded from: classes7.dex */
public final class EditTextSkeletonBinding implements ViewBinding {
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;
    private final RelativeLayout ColorUtilsCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 5;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            IsEnabledMessage();
            throw null;
        }
        RelativeLayout relativeLayoutIsEnabledMessage = IsEnabledMessage();
        int i3 = FlutterError + 45;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        return relativeLayoutIsEnabledMessage;
    }

    private RelativeLayout IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = FlutterError + 69;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.ColorUtilsCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}

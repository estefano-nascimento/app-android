package br.com.xpinc.acquisition.components.databinding;

import android.view.View;
import android.widget.RelativeLayout;
import androidx.viewbinding.ViewBinding;

/* JADX INFO: loaded from: classes7.dex */
public final class DividerSkeletonBinding implements ViewBinding {
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final RelativeLayout FlutterError;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 13;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            IsEnabledMessageCompanion();
            throw null;
        }
        RelativeLayout relativeLayoutIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i3 = IsEnabledMessageCompanion + 25;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        return relativeLayoutIsEnabledMessageCompanion;
    }

    private RelativeLayout IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 97;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        RelativeLayout relativeLayout = this.FlutterError;
        int i5 = i2 + 61;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return relativeLayout;
    }
}

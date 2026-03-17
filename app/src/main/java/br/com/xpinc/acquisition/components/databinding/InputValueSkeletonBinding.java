package br.com.xpinc.acquisition.components.databinding;

import android.view.View;
import android.widget.RelativeLayout;
import androidx.viewbinding.ViewBinding;

/* JADX INFO: loaded from: classes7.dex */
public final class InputValueSkeletonBinding implements ViewBinding {
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private final RelativeLayout ColorUtilsCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 59;
        FlutterError = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            IsEnabledMessage();
            throw null;
        }
        RelativeLayout relativeLayoutIsEnabledMessage = IsEnabledMessage();
        int i3 = FlutterError + 5;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 == 0) {
            return relativeLayoutIsEnabledMessage;
        }
        obj.hashCode();
        throw null;
    }

    private RelativeLayout IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = FlutterError + 71;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        RelativeLayout relativeLayout = this.ColorUtilsCompanion;
        int i5 = i3 + 85;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return relativeLayout;
    }
}

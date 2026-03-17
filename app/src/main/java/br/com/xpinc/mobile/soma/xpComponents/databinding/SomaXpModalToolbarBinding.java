package br.com.xpinc.mobile.soma.xpComponents.databinding;

import android.view.View;
import androidx.appcompat.widget.Toolbar;
import androidx.viewbinding.ViewBinding;

/* JADX INFO: loaded from: classes8.dex */
public final class SomaXpModalToolbarBinding implements ViewBinding {
    private static int ColorUtils = 1;
    private static int IsEnabledMessage;
    private final Toolbar FlutterError;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 31;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Toolbar toolbarIsEnabledMessage = IsEnabledMessage();
        int i4 = ColorUtils + 87;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return toolbarIsEnabledMessage;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private Toolbar IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 47;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        Toolbar toolbar = this.FlutterError;
        int i5 = i3 + 73;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return toolbar;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}

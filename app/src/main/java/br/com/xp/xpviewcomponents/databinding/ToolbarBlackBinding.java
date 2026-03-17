package br.com.xp.xpviewcomponents.databinding;

import android.view.View;
import androidx.appcompat.widget.Toolbar;
import androidx.viewbinding.ViewBinding;

/* JADX INFO: loaded from: classes3.dex */
public final class ToolbarBlackBinding implements ViewBinding {
    private static int ColorUtils = 0;
    private static int IsEnabledMessageCompanion = 1;
    public final Toolbar ColorUtilsCompanion;
    private final Toolbar IsEnabledMessage;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        Toolbar toolbarIsEnabledMessage;
        int i = 2 % 2;
        int i2 = ColorUtils + 83;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            toolbarIsEnabledMessage = IsEnabledMessage();
            int i3 = 35 / 0;
        } else {
            toolbarIsEnabledMessage = IsEnabledMessage();
        }
        int i4 = IsEnabledMessageCompanion + 91;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return toolbarIsEnabledMessage;
    }

    private ToolbarBlackBinding(Toolbar toolbar, Toolbar toolbar2) {
        this.IsEnabledMessage = toolbar;
        this.ColorUtilsCompanion = toolbar2;
    }

    public static ToolbarBlackBinding FlutterError(View view) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 123;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        Toolbar toolbar = (Toolbar) view;
        ToolbarBlackBinding toolbarBlackBinding = new ToolbarBlackBinding(toolbar, toolbar);
        int i4 = ColorUtils + 13;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return toolbarBlackBinding;
    }

    private Toolbar IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 19;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        Toolbar toolbar = this.IsEnabledMessage;
        int i5 = i2 + 71;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return toolbar;
    }
}

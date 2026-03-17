package br.com.xp.xpviewcomponents.databinding;

import android.view.View;
import androidx.appcompat.widget.Toolbar;
import androidx.viewbinding.ViewBinding;

/* JADX INFO: loaded from: classes3.dex */
public final class ToolbarWhiteBinding implements ViewBinding {
    private static int ColorUtils = 1;
    private static int FlutterError;
    private final Toolbar IsEnabledMessage;
    public final Toolbar IsEnabledMessageCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = ColorUtils + 83;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Toolbar toolbarColorUtilsCompanion = ColorUtilsCompanion();
        int i4 = ColorUtils + 57;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return toolbarColorUtilsCompanion;
    }

    private ToolbarWhiteBinding(Toolbar toolbar, Toolbar toolbar2) {
        this.IsEnabledMessage = toolbar;
        this.IsEnabledMessageCompanion = toolbar2;
    }

    public static ToolbarWhiteBinding FlutterError(View view) {
        int i = 2 % 2;
        int i2 = FlutterError + 121;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        Toolbar toolbar = (Toolbar) view;
        ToolbarWhiteBinding toolbarWhiteBinding = new ToolbarWhiteBinding(toolbar, toolbar);
        int i4 = FlutterError + 109;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return toolbarWhiteBinding;
    }

    private Toolbar ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = FlutterError + 69;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return this.IsEnabledMessage;
        }
        throw null;
    }
}

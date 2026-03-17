package br.com.xpinc.mobile.commons.pdfviewer.databinding;

import android.view.View;
import androidx.appcompat.widget.Toolbar;
import androidx.viewbinding.ViewBinding;

/* JADX INFO: loaded from: classes3.dex */
public final class ToolbarBlackBinding implements ViewBinding {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;
    private final Toolbar ColorUtils;
    public final Toolbar FlutterError;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 125;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            ColorUtilsCompanion();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Toolbar toolbarColorUtilsCompanion = ColorUtilsCompanion();
        int i3 = IsEnabledMessage + 19;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        return toolbarColorUtilsCompanion;
    }

    private ToolbarBlackBinding(Toolbar toolbar, Toolbar toolbar2) {
        this.ColorUtils = toolbar;
        this.FlutterError = toolbar2;
    }

    public static ToolbarBlackBinding ColorUtilsCompanion(View view) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 105;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        Toolbar toolbar = (Toolbar) view;
        ToolbarBlackBinding toolbarBlackBinding = new ToolbarBlackBinding(toolbar, toolbar);
        int i4 = IsEnabledMessage + 19;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return toolbarBlackBinding;
    }

    private Toolbar ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 121;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.ColorUtils;
        }
        throw null;
    }
}

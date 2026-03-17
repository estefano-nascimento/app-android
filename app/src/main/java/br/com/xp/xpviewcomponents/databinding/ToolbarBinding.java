package br.com.xp.xpviewcomponents.databinding;

import android.view.View;
import androidx.appcompat.widget.Toolbar;
import androidx.viewbinding.ViewBinding;

/* JADX INFO: loaded from: classes6.dex */
public final class ToolbarBinding implements ViewBinding {
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final Toolbar ColorUtilsCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 105;
        IsEnabledMessage = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            ColorUtilsCompanion();
            throw null;
        }
        Toolbar toolbarColorUtilsCompanion = ColorUtilsCompanion();
        int i3 = IsEnabledMessage + 91;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            return toolbarColorUtilsCompanion;
        }
        obj.hashCode();
        throw null;
    }

    private Toolbar ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 89;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        Toolbar toolbar = this.ColorUtilsCompanion;
        int i5 = i2 + 49;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return toolbar;
        }
        throw null;
    }
}

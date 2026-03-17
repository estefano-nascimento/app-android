package br.com.xpinc.stock.management.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import br.com.xpinc.stock.management.R;
import com.xpinc.soma.toolbar.SomaToolbar;

/* JADX INFO: loaded from: classes3.dex */
public final class ActivityStockPositionBinding implements ViewBinding {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessage;
    public final SomaToolbar ColorUtils;
    public final FrameLayout FlutterError;
    private final ConstraintLayout IsEnabledMessageCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 59;
        IsEnabledMessage = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            IsEnabledMessageCompanion();
            obj.hashCode();
            throw null;
        }
        ConstraintLayout constraintLayoutIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i3 = ColorUtilsCompanion + 33;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 == 0) {
            return constraintLayoutIsEnabledMessageCompanion;
        }
        throw null;
    }

    private ActivityStockPositionBinding(ConstraintLayout constraintLayout, FrameLayout frameLayout, SomaToolbar somaToolbar) {
        this.IsEnabledMessageCompanion = constraintLayout;
        this.FlutterError = frameLayout;
        this.ColorUtils = somaToolbar;
    }

    public static ActivityStockPositionBinding ColorUtils(LayoutInflater layoutInflater) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 97;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return IsEnabledMessageCompanion(layoutInflater);
        }
        IsEnabledMessageCompanion(layoutInflater);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static ActivityStockPositionBinding IsEnabledMessageCompanion(LayoutInflater layoutInflater) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 37;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        ActivityStockPositionBinding activityStockPositionBindingIsEnabledMessageCompanion = IsEnabledMessageCompanion(layoutInflater.inflate(R.layout.IsEnabledMessageCompanion, (ViewGroup) null, false));
        int i4 = ColorUtilsCompanion + 57;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return activityStockPositionBindingIsEnabledMessageCompanion;
        }
        throw null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x003a, code lost:
    
        if (r0 != null) goto L13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0043, code lost:
    
        return new br.com.xpinc.stock.management.databinding.ActivityStockPositionBinding((androidx.constraintlayout.widget.ConstraintLayout) r4, r2, r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x002f, code lost:
    
        if (r0 != null) goto L13;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static br.com.xpinc.stock.management.databinding.ActivityStockPositionBinding IsEnabledMessageCompanion(android.view.View r4) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.stock.management.databinding.ActivityStockPositionBinding.ColorUtilsCompanion
            int r1 = r1 + 117
            int r2 = r1 % 128
            br.com.xpinc.stock.management.databinding.ActivityStockPositionBinding.IsEnabledMessage = r2
            int r1 = r1 % r0
            if (r1 != 0) goto L58
            int r1 = br.com.xpinc.stock.management.R.id.ToggleMessage
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r4, r1)
            android.widget.FrameLayout r2 = (android.widget.FrameLayout) r2
            if (r2 == 0) goto L44
            int r1 = br.com.xpinc.stock.management.databinding.ActivityStockPositionBinding.IsEnabledMessage
            int r1 = r1 + 7
            int r3 = r1 % 128
            br.com.xpinc.stock.management.databinding.ActivityStockPositionBinding.ColorUtilsCompanion = r3
            int r1 = r1 % r0
            if (r1 != 0) goto L32
            int r1 = br.com.xpinc.stock.management.R.id.IEngagementSignalsCallback_Parcel
            android.view.View r0 = androidx.viewbinding.ViewBindings.findChildViewById(r4, r1)
            com.xpinc.soma.toolbar.SomaToolbar r0 = (com.xpinc.soma.toolbar.SomaToolbar) r0
            r3 = 29
            int r3 = r3 / 0
            if (r0 == 0) goto L44
            goto L3c
        L32:
            int r1 = br.com.xpinc.stock.management.R.id.IEngagementSignalsCallback_Parcel
            android.view.View r0 = androidx.viewbinding.ViewBindings.findChildViewById(r4, r1)
            com.xpinc.soma.toolbar.SomaToolbar r0 = (com.xpinc.soma.toolbar.SomaToolbar) r0
            if (r0 == 0) goto L44
        L3c:
            br.com.xpinc.stock.management.databinding.ActivityStockPositionBinding r1 = new br.com.xpinc.stock.management.databinding.ActivityStockPositionBinding
            androidx.constraintlayout.widget.ConstraintLayout r4 = (androidx.constraintlayout.widget.ConstraintLayout) r4
            r1.<init>(r4, r2, r0)
            return r1
        L44:
            android.content.res.Resources r4 = r4.getResources()
            java.lang.String r4 = r4.getResourceName(r1)
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "Missing required view with ID: "
            java.lang.String r4 = r1.concat(r4)
            r0.<init>(r4)
            throw r0
        L58:
            int r0 = br.com.xpinc.stock.management.R.id.ToggleMessage
            android.view.View r4 = androidx.viewbinding.ViewBindings.findChildViewById(r4, r0)
            android.widget.FrameLayout r4 = (android.widget.FrameLayout) r4
            r4 = 0
            r4.hashCode()
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.management.databinding.ActivityStockPositionBinding.IsEnabledMessageCompanion(android.view.View):br.com.xpinc.stock.management.databinding.ActivityStockPositionBinding");
    }

    public final ConstraintLayout IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 119;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        ConstraintLayout constraintLayout = this.IsEnabledMessageCompanion;
        int i5 = i3 + 97;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return constraintLayout;
    }
}

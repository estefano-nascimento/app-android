package br.com.xp.dynamic.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import br.com.xp.components.PieLineView;
import br.com.xp.dynamic.R;

/* JADX INFO: loaded from: classes6.dex */
public final class ViewDynamicSimplePieChartBinding implements ViewBinding {
    private static int ColorUtils = 0;
    private static int IsEnabledMessageCompanion = 1;
    public final PieLineView ColorUtilsCompanion;
    private final ConstraintLayout FlutterError;
    public final PieLineView IsEnabledMessage;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 123;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        ConstraintLayout constraintLayoutIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = ColorUtils + 13;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return constraintLayoutIsEnabledMessageCompanion;
    }

    private ViewDynamicSimplePieChartBinding(ConstraintLayout constraintLayout, PieLineView pieLineView, PieLineView pieLineView2) {
        this.FlutterError = constraintLayout;
        this.ColorUtilsCompanion = pieLineView;
        this.IsEnabledMessage = pieLineView2;
    }

    public static ViewDynamicSimplePieChartBinding ColorUtils(LayoutInflater layoutInflater) {
        int i = 2 % 2;
        int i2 = ColorUtils + 47;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        ViewDynamicSimplePieChartBinding viewDynamicSimplePieChartBindingColorUtilsCompanion = ColorUtilsCompanion(layoutInflater);
        if (i3 == 0) {
            int i4 = 72 / 0;
        }
        return viewDynamicSimplePieChartBindingColorUtilsCompanion;
    }

    private static ViewDynamicSimplePieChartBinding ColorUtilsCompanion(LayoutInflater layoutInflater) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 3;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        ViewDynamicSimplePieChartBinding viewDynamicSimplePieChartBindingColorUtilsCompanion = ColorUtilsCompanion(layoutInflater.inflate(R.layout.RemoteActionCompatParcelizer, (ViewGroup) null, false));
        int i4 = IsEnabledMessageCompanion + 83;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return viewDynamicSimplePieChartBindingColorUtilsCompanion;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0027 A[PHI: r2
      0x0027: PHI (r2v3 br.com.xp.components.PieLineView) = (r2v2 br.com.xp.components.PieLineView), (r2v6 br.com.xp.components.PieLineView) binds: [B:8:0x0025, B:5:0x001a] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static br.com.xp.dynamic.databinding.ViewDynamicSimplePieChartBinding ColorUtilsCompanion(android.view.View r4) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xp.dynamic.databinding.ViewDynamicSimplePieChartBinding.ColorUtils
            int r1 = r1 + 5
            int r2 = r1 % 128
            br.com.xp.dynamic.databinding.ViewDynamicSimplePieChartBinding.IsEnabledMessageCompanion = r2
            int r1 = r1 % r0
            if (r1 != 0) goto L1d
            int r1 = br.com.xp.dynamic.R.id.read
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r4, r1)
            br.com.xp.components.PieLineView r2 = (br.com.xp.components.PieLineView) r2
            r3 = 85
            int r3 = r3 / 0
            if (r2 == 0) goto L42
            goto L27
        L1d:
            int r1 = br.com.xp.dynamic.R.id.read
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r4, r1)
            br.com.xp.components.PieLineView r2 = (br.com.xp.components.PieLineView) r2
            if (r2 == 0) goto L42
        L27:
            int r1 = br.com.xp.dynamic.R.id.INotificationSideChannel_Parcel
            android.view.View r3 = androidx.viewbinding.ViewBindings.findChildViewById(r4, r1)
            br.com.xp.components.PieLineView r3 = (br.com.xp.components.PieLineView) r3
            if (r3 == 0) goto L42
            br.com.xp.dynamic.databinding.ViewDynamicSimplePieChartBinding r1 = new br.com.xp.dynamic.databinding.ViewDynamicSimplePieChartBinding
            androidx.constraintlayout.widget.ConstraintLayout r4 = (androidx.constraintlayout.widget.ConstraintLayout) r4
            r1.<init>(r4, r2, r3)
            int r4 = br.com.xp.dynamic.databinding.ViewDynamicSimplePieChartBinding.IsEnabledMessageCompanion
            int r4 = r4 + 111
            int r2 = r4 % 128
            br.com.xp.dynamic.databinding.ViewDynamicSimplePieChartBinding.ColorUtils = r2
            int r4 = r4 % r0
            return r1
        L42:
            android.content.res.Resources r4 = r4.getResources()
            java.lang.String r4 = r4.getResourceName(r1)
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "Missing required view with ID: "
            java.lang.String r4 = r1.concat(r4)
            r0.<init>(r4)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.dynamic.databinding.ViewDynamicSimplePieChartBinding.ColorUtilsCompanion(android.view.View):br.com.xp.dynamic.databinding.ViewDynamicSimplePieChartBinding");
    }

    public final ConstraintLayout IsEnabledMessageCompanion() {
        ConstraintLayout constraintLayout;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 71;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 != 0) {
            constraintLayout = this.FlutterError;
            int i4 = 88 / 0;
        } else {
            constraintLayout = this.FlutterError;
        }
        int i5 = i3 + 35;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return constraintLayout;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}

package br.com.xp.dynamic.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import br.com.xp.components.XPCircularProgress;
import br.com.xp.dynamic.R;

/* JADX INFO: loaded from: classes6.dex */
public final class ItemCircleChartProductBinding implements ViewBinding {
    private static int Messages_gKt = 0;
    private static int ToggleMessage = 1;
    public final ImageView ColorUtils;
    private final ConstraintLayout ColorUtilsCompanion;
    public final XPCircularProgress FlutterError;
    public final TextView IsEnabledMessage;
    public final TextView IsEnabledMessageCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 107;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            ColorUtilsCompanion();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        ConstraintLayout constraintLayoutColorUtilsCompanion = ColorUtilsCompanion();
        int i3 = ToggleMessage + 87;
        Messages_gKt = i3 % 128;
        int i4 = i3 % 2;
        return constraintLayoutColorUtilsCompanion;
    }

    private ItemCircleChartProductBinding(ConstraintLayout constraintLayout, XPCircularProgress xPCircularProgress, ImageView imageView, TextView textView, TextView textView2) {
        this.ColorUtilsCompanion = constraintLayout;
        this.FlutterError = xPCircularProgress;
        this.ColorUtils = imageView;
        this.IsEnabledMessage = textView;
        this.IsEnabledMessageCompanion = textView2;
    }

    public static ItemCircleChartProductBinding ColorUtils(LayoutInflater layoutInflater) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 87;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        ItemCircleChartProductBinding itemCircleChartProductBindingIsEnabledMessageCompanion = IsEnabledMessageCompanion(layoutInflater);
        int i4 = ToggleMessage + 89;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return itemCircleChartProductBindingIsEnabledMessageCompanion;
    }

    private static ItemCircleChartProductBinding IsEnabledMessageCompanion(LayoutInflater layoutInflater) {
        int i;
        boolean z;
        int i2 = 2 % 2;
        int i3 = Messages_gKt + 9;
        ToggleMessage = i3 % 128;
        Object obj = null;
        if (i3 % 2 == 0) {
            i = R.layout.ColorUtils;
            z = true;
        } else {
            i = R.layout.ColorUtils;
            z = false;
        }
        ItemCircleChartProductBinding itemCircleChartProductBindingFlutterError = FlutterError(layoutInflater.inflate(i, (ViewGroup) null, z));
        int i4 = ToggleMessage + 115;
        Messages_gKt = i4 % 128;
        if (i4 % 2 == 0) {
            return itemCircleChartProductBindingFlutterError;
        }
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0027 A[PHI: r2
      0x0027: PHI (r2v3 br.com.xp.components.XPCircularProgress) = (r2v2 br.com.xp.components.XPCircularProgress), (r2v10 br.com.xp.components.XPCircularProgress) binds: [B:8:0x0025, B:5:0x001a] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static br.com.xp.dynamic.databinding.ItemCircleChartProductBinding FlutterError(android.view.View r9) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xp.dynamic.databinding.ItemCircleChartProductBinding.Messages_gKt
            int r1 = r1 + 23
            int r2 = r1 % 128
            br.com.xp.dynamic.databinding.ItemCircleChartProductBinding.ToggleMessage = r2
            int r1 = r1 % r0
            if (r1 != 0) goto L1d
            int r1 = br.com.xp.dynamic.R.id._CREATION
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r9, r1)
            br.com.xp.components.XPCircularProgress r2 = (br.com.xp.components.XPCircularProgress) r2
            r3 = 91
            int r3 = r3 / 0
            if (r2 == 0) goto L65
            goto L27
        L1d:
            int r1 = br.com.xp.dynamic.R.id._CREATION
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r9, r1)
            br.com.xp.components.XPCircularProgress r2 = (br.com.xp.components.XPCircularProgress) r2
            if (r2 == 0) goto L65
        L27:
            r5 = r2
            int r1 = br.com.xp.dynamic.R.id.IPostMessageService
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r9, r1)
            r6 = r2
            android.widget.ImageView r6 = (android.widget.ImageView) r6
            if (r6 == 0) goto L65
            int r1 = br.com.xp.dynamic.R.id.MediaBrowserCompatMediaBrowserImplBase5
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r9, r1)
            r7 = r2
            android.widget.TextView r7 = (android.widget.TextView) r7
            if (r7 == 0) goto L65
            int r1 = br.com.xp.dynamic.databinding.ItemCircleChartProductBinding.Messages_gKt
            int r1 = r1 + 39
            int r2 = r1 % 128
            br.com.xp.dynamic.databinding.ItemCircleChartProductBinding.ToggleMessage = r2
            int r1 = r1 % r0
            int r1 = br.com.xp.dynamic.R.id.MediaBrowserCompatMediaBrowserImplBase4
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r9, r1)
            r8 = r2
            android.widget.TextView r8 = (android.widget.TextView) r8
            if (r8 == 0) goto L65
            br.com.xp.dynamic.databinding.ItemCircleChartProductBinding r1 = new br.com.xp.dynamic.databinding.ItemCircleChartProductBinding
            r4 = r9
            androidx.constraintlayout.widget.ConstraintLayout r4 = (androidx.constraintlayout.widget.ConstraintLayout) r4
            r3 = r1
            r3.<init>(r4, r5, r6, r7, r8)
            int r9 = br.com.xp.dynamic.databinding.ItemCircleChartProductBinding.ToggleMessage
            int r9 = r9 + 51
            int r2 = r9 % 128
            br.com.xp.dynamic.databinding.ItemCircleChartProductBinding.Messages_gKt = r2
            int r9 = r9 % r0
            return r1
        L65:
            android.content.res.Resources r9 = r9.getResources()
            java.lang.String r9 = r9.getResourceName(r1)
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "Missing required view with ID: "
            java.lang.String r9 = r1.concat(r9)
            r0.<init>(r9)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.dynamic.databinding.ItemCircleChartProductBinding.FlutterError(android.view.View):br.com.xp.dynamic.databinding.ItemCircleChartProductBinding");
    }

    public final ConstraintLayout ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = Messages_gKt;
        int i3 = i2 + 29;
        ToggleMessage = i3 % 128;
        int i4 = i3 % 2;
        ConstraintLayout constraintLayout = this.ColorUtilsCompanion;
        int i5 = i2 + 103;
        ToggleMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return constraintLayout;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}

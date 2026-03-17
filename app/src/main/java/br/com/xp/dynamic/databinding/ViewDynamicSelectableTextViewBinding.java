package br.com.xp.dynamic.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import br.com.xp.components.XPProgressView;
import br.com.xp.dynamic.R;

/* JADX INFO: loaded from: classes2.dex */
public final class ViewDynamicSelectableTextViewBinding implements ViewBinding {
    private static int ColorUtils = 0;
    private static int Messages_gKt = 1;
    public final ConstraintLayout ColorUtilsCompanion;
    private final ConstraintLayout FlutterError;
    public final TextView IsEnabledMessage;
    public final XPProgressView IsEnabledMessageCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = ColorUtils + 3;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        ConstraintLayout constraintLayoutIsEnabledMessage = IsEnabledMessage();
        int i4 = Messages_gKt + 93;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return constraintLayoutIsEnabledMessage;
    }

    private ViewDynamicSelectableTextViewBinding(ConstraintLayout constraintLayout, XPProgressView xPProgressView, ConstraintLayout constraintLayout2, TextView textView) {
        this.FlutterError = constraintLayout;
        this.IsEnabledMessageCompanion = xPProgressView;
        this.ColorUtilsCompanion = constraintLayout2;
        this.IsEnabledMessage = textView;
    }

    public static ViewDynamicSelectableTextViewBinding IsEnabledMessageCompanion(LayoutInflater layoutInflater) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 51;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return IsEnabledMessage(layoutInflater);
        }
        IsEnabledMessage(layoutInflater);
        throw null;
    }

    private static ViewDynamicSelectableTextViewBinding IsEnabledMessage(LayoutInflater layoutInflater) {
        int i;
        int i2 = 2 % 2;
        boolean z = true;
        int i3 = ColorUtils + 1;
        Messages_gKt = i3 % 128;
        if (i3 % 2 == 0) {
            i = R.layout.INotificationSideChannel;
        } else {
            i = R.layout.INotificationSideChannel;
            z = false;
        }
        return ColorUtilsCompanion(layoutInflater.inflate(i, (ViewGroup) null, z));
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0027 A[PHI: r2
      0x0027: PHI (r2v3 br.com.xp.components.XPProgressView) = (r2v2 br.com.xp.components.XPProgressView), (r2v6 br.com.xp.components.XPProgressView) binds: [B:24:0x0025, B:21:0x001a] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static br.com.xp.dynamic.databinding.ViewDynamicSelectableTextViewBinding ColorUtilsCompanion(android.view.View r5) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xp.dynamic.databinding.ViewDynamicSelectableTextViewBinding.ColorUtils
            int r1 = r1 + 51
            int r2 = r1 % 128
            br.com.xp.dynamic.databinding.ViewDynamicSelectableTextViewBinding.Messages_gKt = r2
            int r1 = r1 % r0
            if (r1 != 0) goto L1d
            int r1 = br.com.xp.dynamic.R.id.IconCompatParcelizer
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r5, r1)
            br.com.xp.components.XPProgressView r2 = (br.com.xp.components.XPProgressView) r2
            r3 = 70
            int r3 = r3 / 0
            if (r2 == 0) goto L44
            goto L27
        L1d:
            int r1 = br.com.xp.dynamic.R.id.IconCompatParcelizer
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r5, r1)
            br.com.xp.components.XPProgressView r2 = (br.com.xp.components.XPProgressView) r2
            if (r2 == 0) goto L44
        L27:
            r1 = r5
            androidx.constraintlayout.widget.ConstraintLayout r1 = (androidx.constraintlayout.widget.ConstraintLayout) r1
            int r3 = br.com.xp.dynamic.R.id.AudioAttributesImplBaseParcelizer
            android.view.View r4 = androidx.viewbinding.ViewBindings.findChildViewById(r5, r3)
            android.widget.TextView r4 = (android.widget.TextView) r4
            if (r4 == 0) goto L43
            br.com.xp.dynamic.databinding.ViewDynamicSelectableTextViewBinding r5 = new br.com.xp.dynamic.databinding.ViewDynamicSelectableTextViewBinding
            r5.<init>(r1, r2, r1, r4)
            int r1 = br.com.xp.dynamic.databinding.ViewDynamicSelectableTextViewBinding.Messages_gKt
            int r1 = r1 + 115
            int r2 = r1 % 128
            br.com.xp.dynamic.databinding.ViewDynamicSelectableTextViewBinding.ColorUtils = r2
            int r1 = r1 % r0
            return r5
        L43:
            r1 = r3
        L44:
            android.content.res.Resources r5 = r5.getResources()
            java.lang.String r5 = r5.getResourceName(r1)
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "Missing required view with ID: "
            java.lang.String r5 = r1.concat(r5)
            r0.<init>(r5)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.dynamic.databinding.ViewDynamicSelectableTextViewBinding.ColorUtilsCompanion(android.view.View):br.com.xp.dynamic.databinding.ViewDynamicSelectableTextViewBinding");
    }

    private ConstraintLayout IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = ColorUtils + 47;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            return this.FlutterError;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}

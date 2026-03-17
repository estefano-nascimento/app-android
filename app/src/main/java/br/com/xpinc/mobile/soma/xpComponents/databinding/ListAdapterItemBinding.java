package br.com.xpinc.mobile.soma.xpComponents.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import br.com.xpinc.mobile.soma.xpComponents.R;

/* JADX INFO: loaded from: classes8.dex */
public final class ListAdapterItemBinding implements ViewBinding {
    private static int Messages_gKt = 0;
    private static int ToggleMessage = 1;
    public final TextView ColorUtils;
    public final LinearLayout ColorUtilsCompanion;
    public final ImageView FlutterError;
    public final FrameLayout IsEnabledMessage;
    private final ConstraintLayout IsEnabledMessageCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 115;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        ConstraintLayout constraintLayoutIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = Messages_gKt + 19;
        ToggleMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return constraintLayoutIsEnabledMessageCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private ListAdapterItemBinding(ConstraintLayout constraintLayout, LinearLayout linearLayout, FrameLayout frameLayout, ImageView imageView, TextView textView) {
        this.IsEnabledMessageCompanion = constraintLayout;
        this.ColorUtilsCompanion = linearLayout;
        this.IsEnabledMessage = frameLayout;
        this.FlutterError = imageView;
        this.ColorUtils = textView;
    }

    public static ListAdapterItemBinding IsEnabledMessageCompanion(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 1;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        View viewInflate = layoutInflater.inflate(R.layout.IsEnabledMessageCompanion, viewGroup, false);
        viewGroup.addView(viewInflate);
        ListAdapterItemBinding listAdapterItemBindingFlutterError = FlutterError(viewInflate);
        int i4 = ToggleMessage + 3;
        Messages_gKt = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 92 / 0;
        }
        return listAdapterItemBindingFlutterError;
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0046, code lost:
    
        if (r0 != null) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0051, code lost:
    
        if (r0 != null) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x005d, code lost:
    
        return new br.com.xpinc.mobile.soma.xpComponents.databinding.ListAdapterItemBinding((androidx.constraintlayout.widget.ConstraintLayout) r9, r5, r6, r7, r0);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static br.com.xpinc.mobile.soma.xpComponents.databinding.ListAdapterItemBinding FlutterError(android.view.View r9) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.mobile.soma.xpComponents.R.id.ColorUtilsCompanion
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r9, r1)
            r5 = r2
            android.widget.LinearLayout r5 = (android.widget.LinearLayout) r5
            if (r5 == 0) goto L6b
            int r1 = br.com.xpinc.mobile.soma.xpComponents.databinding.ListAdapterItemBinding.Messages_gKt
            int r1 = r1 + 43
            int r2 = r1 % 128
            br.com.xpinc.mobile.soma.xpComponents.databinding.ListAdapterItemBinding.ToggleMessage = r2
            int r1 = r1 % r0
            if (r1 == 0) goto L5e
            int r1 = br.com.xpinc.mobile.soma.xpComponents.R.id.ToggleMessageCompanion
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r9, r1)
            r6 = r2
            android.widget.FrameLayout r6 = (android.widget.FrameLayout) r6
            if (r6 == 0) goto L6b
            int r1 = br.com.xpinc.mobile.soma.xpComponents.R.id.ICustomTabsCallbackDefault
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r9, r1)
            r7 = r2
            android.widget.ImageView r7 = (android.widget.ImageView) r7
            if (r7 == 0) goto L6b
            int r1 = br.com.xpinc.mobile.soma.xpComponents.databinding.ListAdapterItemBinding.ToggleMessage
            int r1 = r1 + 3
            int r2 = r1 % 128
            br.com.xpinc.mobile.soma.xpComponents.databinding.ListAdapterItemBinding.Messages_gKt = r2
            int r1 = r1 % r0
            if (r1 == 0) goto L49
            int r1 = br.com.xpinc.mobile.soma.xpComponents.R.id.IPostMessageService_Parcel
            android.view.View r0 = androidx.viewbinding.ViewBindings.findChildViewById(r9, r1)
            android.widget.TextView r0 = (android.widget.TextView) r0
            r2 = 31
            int r2 = r2 / 0
            if (r0 == 0) goto L6b
            goto L53
        L49:
            int r1 = br.com.xpinc.mobile.soma.xpComponents.R.id.IPostMessageService_Parcel
            android.view.View r0 = androidx.viewbinding.ViewBindings.findChildViewById(r9, r1)
            android.widget.TextView r0 = (android.widget.TextView) r0
            if (r0 == 0) goto L6b
        L53:
            r8 = r0
            br.com.xpinc.mobile.soma.xpComponents.databinding.ListAdapterItemBinding r0 = new br.com.xpinc.mobile.soma.xpComponents.databinding.ListAdapterItemBinding
            r4 = r9
            androidx.constraintlayout.widget.ConstraintLayout r4 = (androidx.constraintlayout.widget.ConstraintLayout) r4
            r3 = r0
            r3.<init>(r4, r5, r6, r7, r8)
            return r0
        L5e:
            int r0 = br.com.xpinc.mobile.soma.xpComponents.R.id.ToggleMessageCompanion
            android.view.View r9 = androidx.viewbinding.ViewBindings.findChildViewById(r9, r0)
            android.widget.FrameLayout r9 = (android.widget.FrameLayout) r9
            r9 = 0
            r9.hashCode()
            throw r9
        L6b:
            android.content.res.Resources r9 = r9.getResources()
            java.lang.String r9 = r9.getResourceName(r1)
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "Missing required view with ID: "
            java.lang.String r9 = r1.concat(r9)
            r0.<init>(r9)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.mobile.soma.xpComponents.databinding.ListAdapterItemBinding.FlutterError(android.view.View):br.com.xpinc.mobile.soma.xpComponents.databinding.ListAdapterItemBinding");
    }

    public final ConstraintLayout IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = ToggleMessage;
        int i3 = i2 + 7;
        Messages_gKt = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        ConstraintLayout constraintLayout = this.IsEnabledMessageCompanion;
        int i4 = i2 + 35;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return constraintLayout;
    }
}

package br.com.xpinc.stock.searchasset.databinding;

import android.view.View;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;

/* JADX INFO: loaded from: classes4.dex */
public final class SearchViewBinding implements ViewBinding {
    private static int FlutterError = 0;
    private static int ToggleMessage = 1;
    private final ConstraintLayout ColorUtils;
    public final ImageView ColorUtilsCompanion;
    public final EditText IsEnabledMessage;
    public final ImageButton IsEnabledMessageCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 91;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        ConstraintLayout constraintLayoutIsEnabledMessage = IsEnabledMessage();
        int i4 = ToggleMessage + 49;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return constraintLayoutIsEnabledMessage;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private SearchViewBinding(ConstraintLayout constraintLayout, ImageButton imageButton, ImageView imageView, EditText editText) {
        this.ColorUtils = constraintLayout;
        this.IsEnabledMessageCompanion = imageButton;
        this.ColorUtilsCompanion = imageView;
        this.IsEnabledMessage = editText;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0027 A[PHI: r2
      0x0027: PHI (r2v3 android.widget.ImageButton) = (r2v2 android.widget.ImageButton), (r2v5 android.widget.ImageButton) binds: [B:8:0x0025, B:5:0x001a] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static br.com.xpinc.stock.searchasset.databinding.SearchViewBinding ColorUtilsCompanion(android.view.View r5) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.stock.searchasset.databinding.SearchViewBinding.FlutterError
            int r1 = r1 + 87
            int r2 = r1 % 128
            br.com.xpinc.stock.searchasset.databinding.SearchViewBinding.ToggleMessage = r2
            int r1 = r1 % r0
            if (r1 != 0) goto L1d
            int r1 = br.com.xpinc.stock.searchasset.R.id.ColorUtils
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r5, r1)
            android.widget.ImageButton r2 = (android.widget.ImageButton) r2
            r3 = 23
            int r3 = r3 / 0
            if (r2 == 0) goto L4c
            goto L27
        L1d:
            int r1 = br.com.xpinc.stock.searchasset.R.id.ColorUtils
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r5, r1)
            android.widget.ImageButton r2 = (android.widget.ImageButton) r2
            if (r2 == 0) goto L4c
        L27:
            int r1 = br.com.xpinc.stock.searchasset.R.id.CoroutineDebuggingKt
            android.view.View r3 = androidx.viewbinding.ViewBindings.findChildViewById(r5, r1)
            android.widget.ImageView r3 = (android.widget.ImageView) r3
            if (r3 == 0) goto L4c
            int r1 = br.com.xpinc.stock.searchasset.databinding.SearchViewBinding.ToggleMessage
            int r1 = r1 + 45
            int r4 = r1 % 128
            br.com.xpinc.stock.searchasset.databinding.SearchViewBinding.FlutterError = r4
            int r1 = r1 % r0
            int r1 = br.com.xpinc.stock.searchasset.R.id.ICustomTabsCallback_Parcel
            android.view.View r0 = androidx.viewbinding.ViewBindings.findChildViewById(r5, r1)
            android.widget.EditText r0 = (android.widget.EditText) r0
            if (r0 == 0) goto L4c
            br.com.xpinc.stock.searchasset.databinding.SearchViewBinding r1 = new br.com.xpinc.stock.searchasset.databinding.SearchViewBinding
            androidx.constraintlayout.widget.ConstraintLayout r5 = (androidx.constraintlayout.widget.ConstraintLayout) r5
            r1.<init>(r5, r2, r3, r0)
            return r1
        L4c:
            android.content.res.Resources r5 = r5.getResources()
            java.lang.String r5 = r5.getResourceName(r1)
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "Missing required view with ID: "
            java.lang.String r5 = r1.concat(r5)
            r0.<init>(r5)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.searchasset.databinding.SearchViewBinding.ColorUtilsCompanion(android.view.View):br.com.xpinc.stock.searchasset.databinding.SearchViewBinding");
    }

    private ConstraintLayout IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = FlutterError + 65;
        int i3 = i2 % 128;
        ToggleMessage = i3;
        int i4 = i2 % 2;
        ConstraintLayout constraintLayout = this.ColorUtils;
        int i5 = i3 + 69;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return constraintLayout;
    }
}

package br.com.xpinc.stock.home.content.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import br.com.xpinc.stock.home.content.R;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes3.dex */
public final class ContentFragmentBinding implements ViewBinding {
    private static int ToggleMessageCompanion = 0;
    private static int WakelockPlusApi = 1;
    public final RecyclerView ColorUtils;
    public final ContentErrorBinding ColorUtilsCompanion;
    private final ConstraintLayout FlutterError;
    public final ContentLoadingBinding IsEnabledMessage;
    public final SomaTextView IsEnabledMessageCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 7;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        ConstraintLayout constraintLayoutIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = ToggleMessageCompanion + 103;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
        return constraintLayoutIsEnabledMessageCompanion;
    }

    private ContentFragmentBinding(ConstraintLayout constraintLayout, RecyclerView recyclerView, ContentErrorBinding contentErrorBinding, ContentLoadingBinding contentLoadingBinding, SomaTextView somaTextView) {
        this.FlutterError = constraintLayout;
        this.ColorUtils = recyclerView;
        this.ColorUtilsCompanion = contentErrorBinding;
        this.IsEnabledMessage = contentLoadingBinding;
        this.IsEnabledMessageCompanion = somaTextView;
    }

    public static ContentFragmentBinding ColorUtils(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i;
        boolean z;
        int i2 = 2 % 2;
        int i3 = ToggleMessageCompanion + 39;
        WakelockPlusApi = i3 % 128;
        if (i3 % 2 == 0) {
            i = R.layout.FlutterError;
            z = true;
        } else {
            i = R.layout.FlutterError;
            z = false;
        }
        return FlutterError(layoutInflater.inflate(i, viewGroup, z));
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0027 A[PHI: r2
      0x0027: PHI (r2v3 androidx.recyclerview.widget.RecyclerView) = (r2v2 androidx.recyclerview.widget.RecyclerView), (r2v9 androidx.recyclerview.widget.RecyclerView) binds: [B:8:0x0025, B:5:0x001a] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static br.com.xpinc.stock.home.content.databinding.ContentFragmentBinding FlutterError(android.view.View r10) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.stock.home.content.databinding.ContentFragmentBinding.ToggleMessageCompanion
            int r1 = r1 + 23
            int r2 = r1 % 128
            br.com.xpinc.stock.home.content.databinding.ContentFragmentBinding.WakelockPlusApi = r2
            int r1 = r1 % r0
            if (r1 != 0) goto L1d
            int r1 = br.com.xpinc.stock.home.content.R.id.ColorUtilsCompanion
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r10, r1)
            androidx.recyclerview.widget.RecyclerView r2 = (androidx.recyclerview.widget.RecyclerView) r2
            r3 = 54
            int r3 = r3 / 0
            if (r2 == 0) goto L88
            goto L27
        L1d:
            int r1 = br.com.xpinc.stock.home.content.R.id.ColorUtilsCompanion
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r10, r1)
            androidx.recyclerview.widget.RecyclerView r2 = (androidx.recyclerview.widget.RecyclerView) r2
            if (r2 == 0) goto L88
        L27:
            r5 = r2
            int r1 = br.com.xpinc.stock.home.content.R.id.ColorUtils
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r10, r1)
            if (r2 == 0) goto L88
            int r1 = br.com.xpinc.stock.home.content.databinding.ContentFragmentBinding.WakelockPlusApi
            int r1 = r1 + 21
            int r3 = r1 % 128
            br.com.xpinc.stock.home.content.databinding.ContentFragmentBinding.ToggleMessageCompanion = r3
            int r1 = r1 % r0
            br.com.xpinc.stock.home.content.databinding.ContentErrorBinding r6 = br.com.xpinc.stock.home.content.databinding.ContentErrorBinding.IsEnabledMessageCompanion(r2)
            int r1 = br.com.xpinc.stock.home.content.R.id.FlutterError
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r10, r1)
            if (r2 == 0) goto L88
            int r1 = br.com.xpinc.stock.home.content.databinding.ContentFragmentBinding.WakelockPlusApi
            int r1 = r1 + 13
            int r3 = r1 % 128
            br.com.xpinc.stock.home.content.databinding.ContentFragmentBinding.ToggleMessageCompanion = r3
            int r1 = r1 % r0
            r9 = 0
            if (r1 != 0) goto L79
            br.com.xpinc.stock.home.content.databinding.ContentLoadingBinding r7 = br.com.xpinc.stock.home.content.databinding.ContentLoadingBinding.FlutterError(r2)
            int r1 = br.com.xpinc.stock.home.content.R.id.ToggleMessageCompanion
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r10, r1)
            r8 = r2
            com.xpinc.soma.typography.SomaTextView r8 = (com.xpinc.soma.typography.SomaTextView) r8
            if (r8 == 0) goto L88
            br.com.xpinc.stock.home.content.databinding.ContentFragmentBinding r1 = new br.com.xpinc.stock.home.content.databinding.ContentFragmentBinding
            r4 = r10
            androidx.constraintlayout.widget.ConstraintLayout r4 = (androidx.constraintlayout.widget.ConstraintLayout) r4
            r3 = r1
            r3.<init>(r4, r5, r6, r7, r8)
            int r10 = br.com.xpinc.stock.home.content.databinding.ContentFragmentBinding.ToggleMessageCompanion
            int r10 = r10 + 91
            int r2 = r10 % 128
            br.com.xpinc.stock.home.content.databinding.ContentFragmentBinding.WakelockPlusApi = r2
            int r10 = r10 % r0
            if (r10 == 0) goto L75
            return r1
        L75:
            r9.hashCode()
            throw r9
        L79:
            br.com.xpinc.stock.home.content.databinding.ContentLoadingBinding.FlutterError(r2)
            int r0 = br.com.xpinc.stock.home.content.R.id.ToggleMessageCompanion
            android.view.View r10 = androidx.viewbinding.ViewBindings.findChildViewById(r10, r0)
            com.xpinc.soma.typography.SomaTextView r10 = (com.xpinc.soma.typography.SomaTextView) r10
            r9.hashCode()
            throw r9
        L88:
            android.content.res.Resources r10 = r10.getResources()
            java.lang.String r10 = r10.getResourceName(r1)
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "Missing required view with ID: "
            java.lang.String r10 = r1.concat(r10)
            r0.<init>(r10)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.home.content.databinding.ContentFragmentBinding.FlutterError(android.view.View):br.com.xpinc.stock.home.content.databinding.ContentFragmentBinding");
    }

    public final ConstraintLayout IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi;
        int i3 = i2 + 91;
        ToggleMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        ConstraintLayout constraintLayout = this.FlutterError;
        int i5 = i2 + 35;
        ToggleMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 47 / 0;
        }
        return constraintLayout;
    }
}

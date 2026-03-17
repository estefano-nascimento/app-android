package br.com.xpinc.stock.home.quickaccess.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import br.com.xpinc.stock.home.quickaccess.R;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes3.dex */
public final class QuickAccessFragmentBinding implements ViewBinding {
    private static int ToggleMessage = 0;
    private static int WakelockPlusApi = 1;
    public final SomaTextView ColorUtils;
    public final RecyclerView ColorUtilsCompanion;
    public final QuickAccessLoadingBinding FlutterError;
    public final QuickAccessErrorBinding IsEnabledMessage;
    private final ConstraintLayout IsEnabledMessageCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 95;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        ConstraintLayout constraintLayoutColorUtils = ColorUtils();
        int i4 = WakelockPlusApi + 69;
        ToggleMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return constraintLayoutColorUtils;
        }
        throw null;
    }

    private QuickAccessFragmentBinding(ConstraintLayout constraintLayout, QuickAccessErrorBinding quickAccessErrorBinding, QuickAccessLoadingBinding quickAccessLoadingBinding, RecyclerView recyclerView, SomaTextView somaTextView) {
        this.IsEnabledMessageCompanion = constraintLayout;
        this.IsEnabledMessage = quickAccessErrorBinding;
        this.FlutterError = quickAccessLoadingBinding;
        this.ColorUtilsCompanion = recyclerView;
        this.ColorUtils = somaTextView;
    }

    public static QuickAccessFragmentBinding FlutterError(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 125;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        QuickAccessFragmentBinding quickAccessFragmentBindingColorUtilsCompanion = ColorUtilsCompanion(layoutInflater.inflate(R.layout.IsEnabledMessage, viewGroup, false));
        int i4 = WakelockPlusApi + 113;
        ToggleMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return quickAccessFragmentBindingColorUtilsCompanion;
        }
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0033 A[PHI: r1 r3
      0x0033: PHI (r1v8 br.com.xpinc.stock.home.quickaccess.databinding.QuickAccessErrorBinding) = 
      (r1v7 br.com.xpinc.stock.home.quickaccess.databinding.QuickAccessErrorBinding)
      (r1v16 br.com.xpinc.stock.home.quickaccess.databinding.QuickAccessErrorBinding)
     binds: [B:10:0x0031, B:7:0x0024] A[DONT_GENERATE, DONT_INLINE]
      0x0033: PHI (r3v2 android.view.View) = (r3v1 android.view.View), (r3v5 android.view.View) binds: [B:10:0x0031, B:7:0x0024] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0060 A[PHI: r0 r2
      0x0060: PHI (r0v3 br.com.xpinc.stock.home.quickaccess.databinding.QuickAccessLoadingBinding) = 
      (r0v2 br.com.xpinc.stock.home.quickaccess.databinding.QuickAccessLoadingBinding)
      (r0v6 br.com.xpinc.stock.home.quickaccess.databinding.QuickAccessLoadingBinding)
     binds: [B:17:0x005e, B:14:0x004f] A[DONT_GENERATE, DONT_INLINE]
      0x0060: PHI (r2v5 androidx.recyclerview.widget.RecyclerView) = (r2v4 androidx.recyclerview.widget.RecyclerView), (r2v7 androidx.recyclerview.widget.RecyclerView) binds: [B:17:0x005e, B:14:0x004f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0077 A[PHI: r2
      0x0077: PHI (r2v8 int) = (r2v1 int), (r2v9 int) binds: [B:10:0x0031, B:7:0x0024] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static br.com.xpinc.stock.home.quickaccess.databinding.QuickAccessFragmentBinding ColorUtilsCompanion(android.view.View r10) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.stock.home.quickaccess.R.id.IsEnabledMessage
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r10, r1)
            if (r2 == 0) goto L78
            int r1 = br.com.xpinc.stock.home.quickaccess.databinding.QuickAccessFragmentBinding.ToggleMessage
            int r1 = r1 + 105
            int r3 = r1 % 128
            br.com.xpinc.stock.home.quickaccess.databinding.QuickAccessFragmentBinding.WakelockPlusApi = r3
            int r1 = r1 % r0
            if (r1 != 0) goto L27
            br.com.xpinc.stock.home.quickaccess.databinding.QuickAccessErrorBinding r1 = br.com.xpinc.stock.home.quickaccess.databinding.QuickAccessErrorBinding.ColorUtilsCompanion(r2)
            int r2 = br.com.xpinc.stock.home.quickaccess.R.id.FlutterError
            android.view.View r3 = androidx.viewbinding.ViewBindings.findChildViewById(r10, r2)
            r4 = 69
            int r4 = r4 / 0
            if (r3 == 0) goto L77
            goto L33
        L27:
            br.com.xpinc.stock.home.quickaccess.databinding.QuickAccessErrorBinding r1 = br.com.xpinc.stock.home.quickaccess.databinding.QuickAccessErrorBinding.ColorUtilsCompanion(r2)
            int r2 = br.com.xpinc.stock.home.quickaccess.R.id.FlutterError
            android.view.View r3 = androidx.viewbinding.ViewBindings.findChildViewById(r10, r2)
            if (r3 == 0) goto L77
        L33:
            r6 = r1
            int r1 = br.com.xpinc.stock.home.quickaccess.databinding.QuickAccessFragmentBinding.WakelockPlusApi
            int r1 = r1 + 27
            int r2 = r1 % 128
            br.com.xpinc.stock.home.quickaccess.databinding.QuickAccessFragmentBinding.ToggleMessage = r2
            int r1 = r1 % r0
            if (r1 == 0) goto L52
            br.com.xpinc.stock.home.quickaccess.databinding.QuickAccessLoadingBinding r0 = br.com.xpinc.stock.home.quickaccess.databinding.QuickAccessLoadingBinding.FlutterError(r3)
            int r1 = br.com.xpinc.stock.home.quickaccess.R.id.ToggleMessageCompanion
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r10, r1)
            androidx.recyclerview.widget.RecyclerView r2 = (androidx.recyclerview.widget.RecyclerView) r2
            r3 = 97
            int r3 = r3 / 0
            if (r2 == 0) goto L78
            goto L60
        L52:
            br.com.xpinc.stock.home.quickaccess.databinding.QuickAccessLoadingBinding r0 = br.com.xpinc.stock.home.quickaccess.databinding.QuickAccessLoadingBinding.FlutterError(r3)
            int r1 = br.com.xpinc.stock.home.quickaccess.R.id.ToggleMessageCompanion
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r10, r1)
            androidx.recyclerview.widget.RecyclerView r2 = (androidx.recyclerview.widget.RecyclerView) r2
            if (r2 == 0) goto L78
        L60:
            r7 = r0
            r8 = r2
            int r1 = br.com.xpinc.stock.home.quickaccess.R.id.ToggleMessage
            android.view.View r0 = androidx.viewbinding.ViewBindings.findChildViewById(r10, r1)
            r9 = r0
            com.xpinc.soma.typography.SomaTextView r9 = (com.xpinc.soma.typography.SomaTextView) r9
            if (r9 == 0) goto L78
            br.com.xpinc.stock.home.quickaccess.databinding.QuickAccessFragmentBinding r0 = new br.com.xpinc.stock.home.quickaccess.databinding.QuickAccessFragmentBinding
            r5 = r10
            androidx.constraintlayout.widget.ConstraintLayout r5 = (androidx.constraintlayout.widget.ConstraintLayout) r5
            r4 = r0
            r4.<init>(r5, r6, r7, r8, r9)
            return r0
        L77:
            r1 = r2
        L78:
            android.content.res.Resources r10 = r10.getResources()
            java.lang.String r10 = r10.getResourceName(r1)
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "Missing required view with ID: "
            java.lang.String r10 = r1.concat(r10)
            r0.<init>(r10)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.home.quickaccess.databinding.QuickAccessFragmentBinding.ColorUtilsCompanion(android.view.View):br.com.xpinc.stock.home.quickaccess.databinding.QuickAccessFragmentBinding");
    }

    public final ConstraintLayout ColorUtils() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 9;
        int i3 = i2 % 128;
        ToggleMessage = i3;
        int i4 = i2 % 2;
        ConstraintLayout constraintLayout = this.IsEnabledMessageCompanion;
        int i5 = i3 + 53;
        WakelockPlusApi = i5 % 128;
        if (i5 % 2 != 0) {
            return constraintLayout;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}

package br.com.xpinc.acquisition.checkout.fixedincome.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ViewFlipper;
import androidx.viewbinding.ViewBinding;
import br.com.xpinc.acquisition.base.error.presentation.AcquisitionErrorView;
import br.com.xpinc.acquisition.checkout.fixedincome.R;

/* JADX INFO: loaded from: classes7.dex */
public final class FragmentFixedIncomeTermBinding implements ViewBinding {
    private static int ToggleMessageCompanion = 0;
    private static int WakelockPlusApiCompanion = 1;
    public final ViewFlipper ColorUtils;
    public final FixedIncomeConfirmationFragmentSkeletonBinding ColorUtilsCompanion;
    private final ViewFlipper FlutterError;
    public final FragmentFixedIncomeTermContentBinding IsEnabledMessage;
    public final AcquisitionErrorView IsEnabledMessageCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 101;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        ViewFlipper viewFlipperColorUtilsCompanion = ColorUtilsCompanion();
        int i4 = WakelockPlusApiCompanion + 29;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return viewFlipperColorUtilsCompanion;
    }

    private FragmentFixedIncomeTermBinding(ViewFlipper viewFlipper, FragmentFixedIncomeTermContentBinding fragmentFixedIncomeTermContentBinding, AcquisitionErrorView acquisitionErrorView, FixedIncomeConfirmationFragmentSkeletonBinding fixedIncomeConfirmationFragmentSkeletonBinding, ViewFlipper viewFlipper2) {
        this.FlutterError = viewFlipper;
        this.IsEnabledMessage = fragmentFixedIncomeTermContentBinding;
        this.IsEnabledMessageCompanion = acquisitionErrorView;
        this.ColorUtilsCompanion = fixedIncomeConfirmationFragmentSkeletonBinding;
        this.ColorUtils = viewFlipper2;
    }

    public static FragmentFixedIncomeTermBinding ColorUtils(LayoutInflater layoutInflater) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 109;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return IsEnabledMessage(layoutInflater);
        }
        IsEnabledMessage(layoutInflater);
        throw null;
    }

    private static FragmentFixedIncomeTermBinding IsEnabledMessage(LayoutInflater layoutInflater) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 23;
        ToggleMessageCompanion = i2 % 128;
        return IsEnabledMessage(layoutInflater.inflate(i2 % 2 != 0 ? R.layout.IsEnabledMessageCompanion : R.layout.IsEnabledMessageCompanion, (ViewGroup) null, false));
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0040 A[PHI: r1 r3
      0x0040: PHI (r1v10 br.com.xpinc.acquisition.checkout.fixedincome.databinding.FragmentFixedIncomeTermContentBinding) = 
      (r1v8 br.com.xpinc.acquisition.checkout.fixedincome.databinding.FragmentFixedIncomeTermContentBinding)
      (r1v15 br.com.xpinc.acquisition.checkout.fixedincome.databinding.FragmentFixedIncomeTermContentBinding)
     binds: [B:16:0x0051, B:12:0x003e] A[DONT_GENERATE, DONT_INLINE]
      0x0040: PHI (r3v3 br.com.xpinc.acquisition.base.error.presentation.AcquisitionErrorView) = 
      (r3v2 br.com.xpinc.acquisition.base.error.presentation.AcquisitionErrorView)
      (r3v5 br.com.xpinc.acquisition.base.error.presentation.AcquisitionErrorView)
     binds: [B:16:0x0051, B:12:0x003e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0043 A[PHI: r2
      0x0043: PHI (r2v4 int) = (r2v3 int), (r2v7 int) binds: [B:16:0x0051, B:12:0x003e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0023 A[PHI: r2
      0x0023: PHI (r2v2 android.view.View) = (r2v1 android.view.View), (r2v8 android.view.View) binds: [B:8:0x0021, B:5:0x0018] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static br.com.xpinc.acquisition.checkout.fixedincome.databinding.FragmentFixedIncomeTermBinding IsEnabledMessage(android.view.View r10) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.acquisition.checkout.fixedincome.databinding.FragmentFixedIncomeTermBinding.WakelockPlusApiCompanion
            int r1 = r1 + 35
            int r2 = r1 % 128
            br.com.xpinc.acquisition.checkout.fixedincome.databinding.FragmentFixedIncomeTermBinding.ToggleMessageCompanion = r2
            int r1 = r1 % r0
            if (r1 == 0) goto L1b
            int r1 = br.com.xpinc.acquisition.checkout.fixedincome.R.id.WakelockPlusApi
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r10, r1)
            r3 = 19
            int r3 = r3 / 0
            if (r2 == 0) goto L74
            goto L23
        L1b:
            int r1 = br.com.xpinc.acquisition.checkout.fixedincome.R.id.WakelockPlusApi
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r10, r1)
            if (r2 == 0) goto L74
        L23:
            int r1 = br.com.xpinc.acquisition.checkout.fixedincome.databinding.FragmentFixedIncomeTermBinding.ToggleMessageCompanion
            int r1 = r1 + 49
            int r3 = r1 % 128
            br.com.xpinc.acquisition.checkout.fixedincome.databinding.FragmentFixedIncomeTermBinding.WakelockPlusApiCompanion = r3
            int r1 = r1 % r0
            if (r1 != 0) goto L45
            br.com.xpinc.acquisition.checkout.fixedincome.databinding.FragmentFixedIncomeTermContentBinding r1 = br.com.xpinc.acquisition.checkout.fixedincome.databinding.FragmentFixedIncomeTermContentBinding.IsEnabledMessage(r2)
            int r2 = br.com.xpinc.acquisition.checkout.fixedincome.R.id.WakelockPlusApiCompanioncodec2
            android.view.View r3 = androidx.viewbinding.ViewBindings.findChildViewById(r10, r2)
            br.com.xpinc.acquisition.base.error.presentation.AcquisitionErrorView r3 = (br.com.xpinc.acquisition.base.error.presentation.AcquisitionErrorView) r3
            r4 = 83
            int r4 = r4 / 0
            if (r3 == 0) goto L43
        L40:
            r6 = r1
            r7 = r3
            goto L54
        L43:
            r1 = r2
            goto L74
        L45:
            br.com.xpinc.acquisition.checkout.fixedincome.databinding.FragmentFixedIncomeTermContentBinding r1 = br.com.xpinc.acquisition.checkout.fixedincome.databinding.FragmentFixedIncomeTermContentBinding.IsEnabledMessage(r2)
            int r2 = br.com.xpinc.acquisition.checkout.fixedincome.R.id.WakelockPlusApiCompanioncodec2
            android.view.View r3 = androidx.viewbinding.ViewBindings.findChildViewById(r10, r2)
            br.com.xpinc.acquisition.base.error.presentation.AcquisitionErrorView r3 = (br.com.xpinc.acquisition.base.error.presentation.AcquisitionErrorView) r3
            if (r3 == 0) goto L43
            goto L40
        L54:
            int r1 = br.com.xpinc.acquisition.checkout.fixedincome.R.id.ICustomTabsCallbackStubProxy
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r10, r1)
            if (r2 == 0) goto L74
            br.com.xpinc.acquisition.checkout.fixedincome.databinding.FixedIncomeConfirmationFragmentSkeletonBinding r8 = br.com.xpinc.acquisition.checkout.fixedincome.databinding.FixedIncomeConfirmationFragmentSkeletonBinding.ColorUtilsCompanion(r2)
            r9 = r10
            android.widget.ViewFlipper r9 = (android.widget.ViewFlipper) r9
            br.com.xpinc.acquisition.checkout.fixedincome.databinding.FragmentFixedIncomeTermBinding r10 = new br.com.xpinc.acquisition.checkout.fixedincome.databinding.FragmentFixedIncomeTermBinding
            r4 = r10
            r5 = r9
            r4.<init>(r5, r6, r7, r8, r9)
            int r1 = br.com.xpinc.acquisition.checkout.fixedincome.databinding.FragmentFixedIncomeTermBinding.ToggleMessageCompanion
            int r1 = r1 + 25
            int r2 = r1 % 128
            br.com.xpinc.acquisition.checkout.fixedincome.databinding.FragmentFixedIncomeTermBinding.WakelockPlusApiCompanion = r2
            int r1 = r1 % r0
            return r10
        L74:
            android.content.res.Resources r10 = r10.getResources()
            java.lang.String r10 = r10.getResourceName(r1)
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "Missing required view with ID: "
            java.lang.String r10 = r1.concat(r10)
            r0.<init>(r10)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.acquisition.checkout.fixedincome.databinding.FragmentFixedIncomeTermBinding.IsEnabledMessage(android.view.View):br.com.xpinc.acquisition.checkout.fixedincome.databinding.FragmentFixedIncomeTermBinding");
    }

    public final ViewFlipper ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion;
        int i3 = i2 + 15;
        WakelockPlusApiCompanion = i3 % 128;
        int i4 = i3 % 2;
        ViewFlipper viewFlipper = this.FlutterError;
        int i5 = i2 + 101;
        WakelockPlusApiCompanion = i5 % 128;
        int i6 = i5 % 2;
        return viewFlipper;
    }
}

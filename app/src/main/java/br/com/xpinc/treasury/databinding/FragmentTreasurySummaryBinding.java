package br.com.xpinc.treasury.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ViewFlipper;
import androidx.viewbinding.ViewBinding;
import br.com.xpinc.acquisition.base.error.presentation.AcquisitionErrorView;
import br.com.xpinc.treasury.R;

/* JADX INFO: loaded from: classes9.dex */
public final class FragmentTreasurySummaryBinding implements ViewBinding {
    private static int Messages_gKt = 1;
    private static int WakelockPlusApi;
    public final ViewFlipper ColorUtils;
    public final FragmentTreasurySummarySkeletonBinding ColorUtilsCompanion;
    private final ViewFlipper FlutterError;
    public final AcquisitionErrorView IsEnabledMessage;
    public final FragmentTreasurySummaryContentBinding IsEnabledMessageCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 39;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        ViewFlipper viewFlipperIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = Messages_gKt + 83;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 == 0) {
            return viewFlipperIsEnabledMessageCompanion;
        }
        throw null;
    }

    private FragmentTreasurySummaryBinding(ViewFlipper viewFlipper, FragmentTreasurySummaryContentBinding fragmentTreasurySummaryContentBinding, AcquisitionErrorView acquisitionErrorView, FragmentTreasurySummarySkeletonBinding fragmentTreasurySummarySkeletonBinding, ViewFlipper viewFlipper2) {
        this.FlutterError = viewFlipper;
        this.IsEnabledMessageCompanion = fragmentTreasurySummaryContentBinding;
        this.IsEnabledMessage = acquisitionErrorView;
        this.ColorUtilsCompanion = fragmentTreasurySummarySkeletonBinding;
        this.ColorUtils = viewFlipper2;
    }

    public static FragmentTreasurySummaryBinding ColorUtils(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 43;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        FragmentTreasurySummaryBinding fragmentTreasurySummaryBindingColorUtils = ColorUtils(layoutInflater.inflate(R.layout.ColorUtilsCompanion, viewGroup, false));
        int i4 = WakelockPlusApi + 93;
        Messages_gKt = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 69 / 0;
        }
        return fragmentTreasurySummaryBindingColorUtils;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0040 A[PHI: r0 r2
      0x0040: PHI (r0v4 br.com.xpinc.treasury.databinding.FragmentTreasurySummaryContentBinding) = 
      (r0v3 br.com.xpinc.treasury.databinding.FragmentTreasurySummaryContentBinding)
      (r0v6 br.com.xpinc.treasury.databinding.FragmentTreasurySummaryContentBinding)
     binds: [B:12:0x003e, B:9:0x002f] A[DONT_GENERATE, DONT_INLINE]
      0x0040: PHI (r2v4 br.com.xpinc.acquisition.base.error.presentation.AcquisitionErrorView) = 
      (r2v3 br.com.xpinc.acquisition.base.error.presentation.AcquisitionErrorView)
      (r2v6 br.com.xpinc.acquisition.base.error.presentation.AcquisitionErrorView)
     binds: [B:12:0x003e, B:9:0x002f] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static br.com.xpinc.treasury.databinding.FragmentTreasurySummaryBinding ColorUtils(android.view.View r9) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.treasury.databinding.FragmentTreasurySummaryBinding.WakelockPlusApi
            int r1 = r1 + 53
            int r2 = r1 % 128
            br.com.xpinc.treasury.databinding.FragmentTreasurySummaryBinding.Messages_gKt = r2
            int r1 = r1 % r0
            if (r1 == 0) goto L6d
            int r1 = br.com.xpinc.treasury.R.id.ToggleMessage
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r9, r1)
            if (r2 == 0) goto L59
            int r1 = br.com.xpinc.treasury.databinding.FragmentTreasurySummaryBinding.Messages_gKt
            int r1 = r1 + 75
            int r3 = r1 % 128
            br.com.xpinc.treasury.databinding.FragmentTreasurySummaryBinding.WakelockPlusApi = r3
            int r1 = r1 % r0
            if (r1 == 0) goto L32
            br.com.xpinc.treasury.databinding.FragmentTreasurySummaryContentBinding r0 = br.com.xpinc.treasury.databinding.FragmentTreasurySummaryContentBinding.ColorUtils(r2)
            int r1 = br.com.xpinc.treasury.R.id.WakelockPlusApi
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r9, r1)
            br.com.xpinc.acquisition.base.error.presentation.AcquisitionErrorView r2 = (br.com.xpinc.acquisition.base.error.presentation.AcquisitionErrorView) r2
            r3 = 0
            int r3 = r3 / r3
            if (r2 == 0) goto L59
            goto L40
        L32:
            br.com.xpinc.treasury.databinding.FragmentTreasurySummaryContentBinding r0 = br.com.xpinc.treasury.databinding.FragmentTreasurySummaryContentBinding.ColorUtils(r2)
            int r1 = br.com.xpinc.treasury.R.id.WakelockPlusApi
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r9, r1)
            br.com.xpinc.acquisition.base.error.presentation.AcquisitionErrorView r2 = (br.com.xpinc.acquisition.base.error.presentation.AcquisitionErrorView) r2
            if (r2 == 0) goto L59
        L40:
            r5 = r0
            r6 = r2
            int r1 = br.com.xpinc.treasury.R.id.CoroutineDebuggingKt
            android.view.View r0 = androidx.viewbinding.ViewBindings.findChildViewById(r9, r1)
            if (r0 == 0) goto L59
            br.com.xpinc.treasury.databinding.FragmentTreasurySummarySkeletonBinding r7 = br.com.xpinc.treasury.databinding.FragmentTreasurySummarySkeletonBinding.FlutterError(r0)
            r8 = r9
            android.widget.ViewFlipper r8 = (android.widget.ViewFlipper) r8
            br.com.xpinc.treasury.databinding.FragmentTreasurySummaryBinding r9 = new br.com.xpinc.treasury.databinding.FragmentTreasurySummaryBinding
            r3 = r9
            r4 = r8
            r3.<init>(r4, r5, r6, r7, r8)
            return r9
        L59:
            android.content.res.Resources r9 = r9.getResources()
            java.lang.String r9 = r9.getResourceName(r1)
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "Missing required view with ID: "
            java.lang.String r9 = r1.concat(r9)
            r0.<init>(r9)
            throw r0
        L6d:
            int r0 = br.com.xpinc.treasury.R.id.ToggleMessage
            androidx.viewbinding.ViewBindings.findChildViewById(r9, r0)
            r9 = 0
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.treasury.databinding.FragmentTreasurySummaryBinding.ColorUtils(android.view.View):br.com.xpinc.treasury.databinding.FragmentTreasurySummaryBinding");
    }

    public final ViewFlipper IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi;
        int i3 = i2 + 11;
        Messages_gKt = i3 % 128;
        int i4 = i3 % 2;
        ViewFlipper viewFlipper = this.FlutterError;
        int i5 = i2 + 77;
        Messages_gKt = i5 % 128;
        int i6 = i5 % 2;
        return viewFlipper;
    }
}

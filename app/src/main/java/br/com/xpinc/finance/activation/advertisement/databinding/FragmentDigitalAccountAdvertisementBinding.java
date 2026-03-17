package br.com.xpinc.finance.activation.advertisement.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ViewFlipper;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewpager2.widget.ViewPager2;
import br.com.xpinc.finance.activation.advertisement.R;
import com.google.android.material.tabs.TabLayout;
import com.xpinc.soma.buttons.SomaLoadingButton;

/* JADX INFO: loaded from: classes3.dex */
public final class FragmentDigitalAccountAdvertisementBinding implements ViewBinding {
    private static int ToggleMessageCompanion = 1;
    private static int WakelockPlusApiCompanion;
    public final ConstraintLayout ColorUtils;
    public final TabLayout ColorUtilsCompanion;
    public final SomaLoadingButton FlutterError;
    public final ViewFlipper IsEnabledMessage;
    public final AppCompatImageView IsEnabledMessageCompanion;
    public final ViewPager2 ToggleMessage;
    private final ConstraintLayout WakelockPlusApi;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        ConstraintLayout constraintLayoutIsEnabledMessage;
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 29;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            constraintLayoutIsEnabledMessage = IsEnabledMessage();
            int i3 = 7 / 0;
        } else {
            constraintLayoutIsEnabledMessage = IsEnabledMessage();
        }
        int i4 = ToggleMessageCompanion + 63;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return constraintLayoutIsEnabledMessage;
        }
        throw null;
    }

    private FragmentDigitalAccountAdvertisementBinding(ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, AppCompatImageView appCompatImageView, SomaLoadingButton somaLoadingButton, TabLayout tabLayout, ViewFlipper viewFlipper, ViewPager2 viewPager2) {
        this.WakelockPlusApi = constraintLayout;
        this.ColorUtils = constraintLayout2;
        this.IsEnabledMessageCompanion = appCompatImageView;
        this.FlutterError = somaLoadingButton;
        this.ColorUtilsCompanion = tabLayout;
        this.IsEnabledMessage = viewFlipper;
        this.ToggleMessage = viewPager2;
    }

    public static FragmentDigitalAccountAdvertisementBinding FlutterError(LayoutInflater layoutInflater) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 91;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return ColorUtils(layoutInflater);
        }
        ColorUtils(layoutInflater);
        throw null;
    }

    private static FragmentDigitalAccountAdvertisementBinding ColorUtils(LayoutInflater layoutInflater) {
        int i;
        boolean z;
        int i2 = 2 % 2;
        int i3 = ToggleMessageCompanion + 121;
        WakelockPlusApiCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            i = R.layout.WakelockPlusApiCompanion;
            z = true;
        } else {
            i = R.layout.WakelockPlusApiCompanion;
            z = false;
        }
        return ColorUtilsCompanion(layoutInflater.inflate(i, (ViewGroup) null, z));
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x002d A[PHI: r1 r3
      0x002d: PHI (r1v6 androidx.constraintlayout.widget.ConstraintLayout) = (r1v5 androidx.constraintlayout.widget.ConstraintLayout), (r1v15 androidx.constraintlayout.widget.ConstraintLayout) binds: [B:8:0x002b, B:5:0x001d] A[DONT_GENERATE, DONT_INLINE]
      0x002d: PHI (r3v2 androidx.appcompat.widget.AppCompatImageView) = (r3v1 androidx.appcompat.widget.AppCompatImageView), (r3v4 androidx.appcompat.widget.AppCompatImageView) binds: [B:8:0x002b, B:5:0x001d] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static br.com.xpinc.finance.activation.advertisement.databinding.FragmentDigitalAccountAdvertisementBinding ColorUtilsCompanion(android.view.View r12) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.finance.activation.advertisement.databinding.FragmentDigitalAccountAdvertisementBinding.WakelockPlusApiCompanion
            int r1 = r1 + 59
            int r2 = r1 % 128
            br.com.xpinc.finance.activation.advertisement.databinding.FragmentDigitalAccountAdvertisementBinding.ToggleMessageCompanion = r2
            int r1 = r1 % r0
            if (r1 != 0) goto L20
            r1 = r12
            androidx.constraintlayout.widget.ConstraintLayout r1 = (androidx.constraintlayout.widget.ConstraintLayout) r1
            int r2 = br.com.xpinc.finance.activation.advertisement.R.id.ColorUtilsCompanion
            android.view.View r3 = androidx.viewbinding.ViewBindings.findChildViewById(r12, r2)
            androidx.appcompat.widget.AppCompatImageView r3 = (androidx.appcompat.widget.AppCompatImageView) r3
            r4 = 55
            int r4 = r4 / 0
            if (r3 == 0) goto L78
            goto L2d
        L20:
            r1 = r12
            androidx.constraintlayout.widget.ConstraintLayout r1 = (androidx.constraintlayout.widget.ConstraintLayout) r1
            int r2 = br.com.xpinc.finance.activation.advertisement.R.id.ColorUtilsCompanion
            android.view.View r3 = androidx.viewbinding.ViewBindings.findChildViewById(r12, r2)
            androidx.appcompat.widget.AppCompatImageView r3 = (androidx.appcompat.widget.AppCompatImageView) r3
            if (r3 == 0) goto L78
        L2d:
            r6 = r1
            r7 = r3
            int r2 = br.com.xpinc.finance.activation.advertisement.R.id.IsEnabledMessageCompanion
            android.view.View r1 = androidx.viewbinding.ViewBindings.findChildViewById(r12, r2)
            r8 = r1
            com.xpinc.soma.buttons.SomaLoadingButton r8 = (com.xpinc.soma.buttons.SomaLoadingButton) r8
            if (r8 == 0) goto L78
            int r2 = br.com.xpinc.finance.activation.advertisement.R.id.ToggleMessageCompanion
            android.view.View r1 = androidx.viewbinding.ViewBindings.findChildViewById(r12, r2)
            r9 = r1
            com.google.android.material.tabs.TabLayout r9 = (com.google.android.material.tabs.TabLayout) r9
            if (r9 == 0) goto L78
            int r2 = br.com.xpinc.finance.activation.advertisement.R.id.WakelockPlusApi
            android.view.View r1 = androidx.viewbinding.ViewBindings.findChildViewById(r12, r2)
            r10 = r1
            android.widget.ViewFlipper r10 = (android.widget.ViewFlipper) r10
            if (r10 == 0) goto L78
            int r1 = br.com.xpinc.finance.activation.advertisement.databinding.FragmentDigitalAccountAdvertisementBinding.WakelockPlusApiCompanion
            int r1 = r1 + 121
            int r2 = r1 % 128
            br.com.xpinc.finance.activation.advertisement.databinding.FragmentDigitalAccountAdvertisementBinding.ToggleMessageCompanion = r2
            int r1 = r1 % r0
            if (r1 == 0) goto L6e
            int r2 = br.com.xpinc.finance.activation.advertisement.R.id.ToggleMessage
            android.view.View r0 = androidx.viewbinding.ViewBindings.findChildViewById(r12, r2)
            r11 = r0
            androidx.viewpager2.widget.ViewPager2 r11 = (androidx.viewpager2.widget.ViewPager2) r11
            if (r11 == 0) goto L78
            br.com.xpinc.finance.activation.advertisement.databinding.FragmentDigitalAccountAdvertisementBinding r12 = new br.com.xpinc.finance.activation.advertisement.databinding.FragmentDigitalAccountAdvertisementBinding
            r4 = r12
            r5 = r6
            r4.<init>(r5, r6, r7, r8, r9, r10, r11)
            return r12
        L6e:
            int r0 = br.com.xpinc.finance.activation.advertisement.R.id.ToggleMessage
            android.view.View r12 = androidx.viewbinding.ViewBindings.findChildViewById(r12, r0)
            androidx.viewpager2.widget.ViewPager2 r12 = (androidx.viewpager2.widget.ViewPager2) r12
            r12 = 0
            throw r12
        L78:
            android.content.res.Resources r12 = r12.getResources()
            java.lang.String r12 = r12.getResourceName(r2)
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "Missing required view with ID: "
            java.lang.String r12 = r1.concat(r12)
            r0.<init>(r12)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.finance.activation.advertisement.databinding.FragmentDigitalAccountAdvertisementBinding.ColorUtilsCompanion(android.view.View):br.com.xpinc.finance.activation.advertisement.databinding.FragmentDigitalAccountAdvertisementBinding");
    }

    public final ConstraintLayout IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 79;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        ConstraintLayout constraintLayout = this.WakelockPlusApi;
        if (i3 == 0) {
            int i4 = 46 / 0;
        }
        return constraintLayout;
    }
}

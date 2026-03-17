package br.com.xpinc.widgets.tabbar.databinding;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentContainerView;
import androidx.viewbinding.ViewBinding;
import com.xpinc.soma.bottomnavigation.SomaBottomNavigation;

/* JADX INFO: loaded from: classes4.dex */
public final class FragmentTabBarBinding implements ViewBinding {
    private static int ColorUtils = 0;
    private static int WakelockPlusApiCompanion = 1;
    private final ConstraintLayout ColorUtilsCompanion;
    public final SomaBottomNavigation FlutterError;
    public final ConstraintLayout IsEnabledMessage;
    public final FragmentContainerView IsEnabledMessageCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 51;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        ConstraintLayout constraintLayoutColorUtils = ColorUtils();
        int i4 = ColorUtils + 73;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return constraintLayoutColorUtils;
        }
        throw null;
    }

    private FragmentTabBarBinding(ConstraintLayout constraintLayout, SomaBottomNavigation somaBottomNavigation, ConstraintLayout constraintLayout2, FragmentContainerView fragmentContainerView) {
        this.ColorUtilsCompanion = constraintLayout;
        this.FlutterError = somaBottomNavigation;
        this.IsEnabledMessage = constraintLayout2;
        this.IsEnabledMessageCompanion = fragmentContainerView;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0027 A[PHI: r2
      0x0027: PHI (r2v3 com.xpinc.soma.bottomnavigation.SomaBottomNavigation) = 
      (r2v2 com.xpinc.soma.bottomnavigation.SomaBottomNavigation)
      (r2v6 com.xpinc.soma.bottomnavigation.SomaBottomNavigation)
     binds: [B:8:0x0025, B:5:0x001a] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static br.com.xpinc.widgets.tabbar.databinding.FragmentTabBarBinding ColorUtils(android.view.View r5) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.widgets.tabbar.databinding.FragmentTabBarBinding.ColorUtils
            int r1 = r1 + 75
            int r2 = r1 % 128
            br.com.xpinc.widgets.tabbar.databinding.FragmentTabBarBinding.WakelockPlusApiCompanion = r2
            int r1 = r1 % r0
            if (r1 != 0) goto L1d
            int r1 = br.com.xpinc.widgets.tabbar.R.id.IsEnabledMessageCompanion
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r5, r1)
            com.xpinc.soma.bottomnavigation.SomaBottomNavigation r2 = (com.xpinc.soma.bottomnavigation.SomaBottomNavigation) r2
            r3 = 87
            int r3 = r3 / 0
            if (r2 == 0) goto L4b
            goto L27
        L1d:
            int r1 = br.com.xpinc.widgets.tabbar.R.id.IsEnabledMessageCompanion
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r5, r1)
            com.xpinc.soma.bottomnavigation.SomaBottomNavigation r2 = (com.xpinc.soma.bottomnavigation.SomaBottomNavigation) r2
            if (r2 == 0) goto L4b
        L27:
            r1 = r5
            androidx.constraintlayout.widget.ConstraintLayout r1 = (androidx.constraintlayout.widget.ConstraintLayout) r1
            int r3 = br.com.xpinc.widgets.tabbar.R.id.FlutterError
            android.view.View r4 = androidx.viewbinding.ViewBindings.findChildViewById(r5, r3)
            androidx.fragment.app.FragmentContainerView r4 = (androidx.fragment.app.FragmentContainerView) r4
            if (r4 == 0) goto L4a
            br.com.xpinc.widgets.tabbar.databinding.FragmentTabBarBinding r5 = new br.com.xpinc.widgets.tabbar.databinding.FragmentTabBarBinding
            r5.<init>(r1, r2, r1, r4)
            int r1 = br.com.xpinc.widgets.tabbar.databinding.FragmentTabBarBinding.ColorUtils
            int r1 = r1 + 95
            int r2 = r1 % 128
            br.com.xpinc.widgets.tabbar.databinding.FragmentTabBarBinding.WakelockPlusApiCompanion = r2
            int r1 = r1 % r0
            if (r1 == 0) goto L45
            return r5
        L45:
            r5 = 0
            r5.hashCode()
            throw r5
        L4a:
            r1 = r3
        L4b:
            android.content.res.Resources r5 = r5.getResources()
            java.lang.String r5 = r5.getResourceName(r1)
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "Missing required view with ID: "
            java.lang.String r5 = r1.concat(r5)
            r0.<init>(r5)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.widgets.tabbar.databinding.FragmentTabBarBinding.ColorUtils(android.view.View):br.com.xpinc.widgets.tabbar.databinding.FragmentTabBarBinding");
    }

    private ConstraintLayout ColorUtils() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion;
        int i3 = i2 + 113;
        ColorUtils = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        ConstraintLayout constraintLayout = this.ColorUtilsCompanion;
        int i4 = i2 + 97;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return constraintLayout;
        }
        throw null;
    }
}

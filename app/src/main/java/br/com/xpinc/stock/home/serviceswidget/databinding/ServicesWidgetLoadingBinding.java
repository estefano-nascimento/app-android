package br.com.xpinc.stock.home.serviceswidget.databinding;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import com.facebook.shimmer.ShimmerFrameLayout;
import com.xpinc.soma.cards.SomaCardService;

/* JADX INFO: loaded from: classes3.dex */
public final class ServicesWidgetLoadingBinding implements ViewBinding {
    private static int ToggleMessage = 1;
    private static int ToggleMessageCompanion;
    public final SomaCardService ColorUtils;
    public final ConstraintLayout ColorUtilsCompanion;
    public final SomaCardService FlutterError;
    public final SomaCardService IsEnabledMessage;
    public final SomaCardService IsEnabledMessageCompanion;
    public final ShimmerFrameLayout Messages_gKt;
    private final ConstraintLayout WakelockPlusApi;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 105;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return FlutterError();
        }
        FlutterError();
        throw null;
    }

    private ServicesWidgetLoadingBinding(ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, SomaCardService somaCardService, SomaCardService somaCardService2, SomaCardService somaCardService3, SomaCardService somaCardService4, ShimmerFrameLayout shimmerFrameLayout) {
        this.WakelockPlusApi = constraintLayout;
        this.ColorUtilsCompanion = constraintLayout2;
        this.FlutterError = somaCardService;
        this.ColorUtils = somaCardService2;
        this.IsEnabledMessage = somaCardService3;
        this.IsEnabledMessageCompanion = somaCardService4;
        this.Messages_gKt = shimmerFrameLayout;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x002d A[PHI: r1 r3
      0x002d: PHI (r1v6 androidx.constraintlayout.widget.ConstraintLayout) = (r1v5 androidx.constraintlayout.widget.ConstraintLayout), (r1v17 androidx.constraintlayout.widget.ConstraintLayout) binds: [B:8:0x002b, B:5:0x001d] A[DONT_GENERATE, DONT_INLINE]
      0x002d: PHI (r3v2 com.xpinc.soma.cards.SomaCardService) = (r3v1 com.xpinc.soma.cards.SomaCardService), (r3v4 com.xpinc.soma.cards.SomaCardService) binds: [B:8:0x002b, B:5:0x001d] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static br.com.xpinc.stock.home.serviceswidget.databinding.ServicesWidgetLoadingBinding FlutterError(android.view.View r12) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.stock.home.serviceswidget.databinding.ServicesWidgetLoadingBinding.ToggleMessageCompanion
            int r1 = r1 + 115
            int r2 = r1 % 128
            br.com.xpinc.stock.home.serviceswidget.databinding.ServicesWidgetLoadingBinding.ToggleMessage = r2
            int r1 = r1 % r0
            if (r1 != 0) goto L20
            r1 = r12
            androidx.constraintlayout.widget.ConstraintLayout r1 = (androidx.constraintlayout.widget.ConstraintLayout) r1
            int r2 = br.com.xpinc.stock.home.serviceswidget.R.id.ColorUtils
            android.view.View r3 = androidx.viewbinding.ViewBindings.findChildViewById(r12, r2)
            com.xpinc.soma.cards.SomaCardService r3 = (com.xpinc.soma.cards.SomaCardService) r3
            r4 = 28
            int r4 = r4 / 0
            if (r3 == 0) goto L81
            goto L2d
        L20:
            r1 = r12
            androidx.constraintlayout.widget.ConstraintLayout r1 = (androidx.constraintlayout.widget.ConstraintLayout) r1
            int r2 = br.com.xpinc.stock.home.serviceswidget.R.id.ColorUtils
            android.view.View r3 = androidx.viewbinding.ViewBindings.findChildViewById(r12, r2)
            com.xpinc.soma.cards.SomaCardService r3 = (com.xpinc.soma.cards.SomaCardService) r3
            if (r3 == 0) goto L81
        L2d:
            r6 = r1
            r7 = r3
            int r2 = br.com.xpinc.stock.home.serviceswidget.R.id.ColorUtilsCompanion
            android.view.View r1 = androidx.viewbinding.ViewBindings.findChildViewById(r12, r2)
            r8 = r1
            com.xpinc.soma.cards.SomaCardService r8 = (com.xpinc.soma.cards.SomaCardService) r8
            if (r8 == 0) goto L81
            int r1 = br.com.xpinc.stock.home.serviceswidget.databinding.ServicesWidgetLoadingBinding.ToggleMessage
            int r1 = r1 + 61
            int r2 = r1 % 128
            br.com.xpinc.stock.home.serviceswidget.databinding.ServicesWidgetLoadingBinding.ToggleMessageCompanion = r2
            int r1 = r1 % r0
            int r2 = br.com.xpinc.stock.home.serviceswidget.R.id.IsEnabledMessageCompanion
            android.view.View r1 = androidx.viewbinding.ViewBindings.findChildViewById(r12, r2)
            r9 = r1
            com.xpinc.soma.cards.SomaCardService r9 = (com.xpinc.soma.cards.SomaCardService) r9
            if (r9 == 0) goto L81
            int r1 = br.com.xpinc.stock.home.serviceswidget.databinding.ServicesWidgetLoadingBinding.ToggleMessage
            int r1 = r1 + 75
            int r2 = r1 % 128
            br.com.xpinc.stock.home.serviceswidget.databinding.ServicesWidgetLoadingBinding.ToggleMessageCompanion = r2
            int r1 = r1 % r0
            if (r1 != 0) goto L77
            int r2 = br.com.xpinc.stock.home.serviceswidget.R.id.Messages_gKt
            android.view.View r0 = androidx.viewbinding.ViewBindings.findChildViewById(r12, r2)
            r10 = r0
            com.xpinc.soma.cards.SomaCardService r10 = (com.xpinc.soma.cards.SomaCardService) r10
            if (r10 == 0) goto L81
            int r2 = br.com.xpinc.stock.home.serviceswidget.R.id.WakelockPlusApiCodec
            android.view.View r0 = androidx.viewbinding.ViewBindings.findChildViewById(r12, r2)
            r11 = r0
            com.facebook.shimmer.ShimmerFrameLayout r11 = (com.facebook.shimmer.ShimmerFrameLayout) r11
            if (r11 == 0) goto L81
            br.com.xpinc.stock.home.serviceswidget.databinding.ServicesWidgetLoadingBinding r12 = new br.com.xpinc.stock.home.serviceswidget.databinding.ServicesWidgetLoadingBinding
            r4 = r12
            r5 = r6
            r4.<init>(r5, r6, r7, r8, r9, r10, r11)
            return r12
        L77:
            int r0 = br.com.xpinc.stock.home.serviceswidget.R.id.Messages_gKt
            android.view.View r12 = androidx.viewbinding.ViewBindings.findChildViewById(r12, r0)
            com.xpinc.soma.cards.SomaCardService r12 = (com.xpinc.soma.cards.SomaCardService) r12
            r12 = 0
            throw r12
        L81:
            android.content.res.Resources r12 = r12.getResources()
            java.lang.String r12 = r12.getResourceName(r2)
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "Missing required view with ID: "
            java.lang.String r12 = r1.concat(r12)
            r0.<init>(r12)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.home.serviceswidget.databinding.ServicesWidgetLoadingBinding.FlutterError(android.view.View):br.com.xpinc.stock.home.serviceswidget.databinding.ServicesWidgetLoadingBinding");
    }

    private ConstraintLayout FlutterError() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 19;
        int i3 = i2 % 128;
        ToggleMessageCompanion = i3;
        int i4 = i2 % 2;
        ConstraintLayout constraintLayout = this.WakelockPlusApi;
        int i5 = i3 + 5;
        ToggleMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return constraintLayout;
        }
        throw null;
    }
}

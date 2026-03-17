package br.com.xpinc.stock.searchasset.databinding;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import com.xpinc.soma.cells.cell.SomaCellSkeleton;

/* JADX INFO: loaded from: classes4.dex */
public final class SearchAssetLoadingBinding implements ViewBinding {
    private static int ToggleMessage = 1;
    private static int WakelockPlusApi;
    public final SomaCellSkeleton ColorUtils;
    public final ConstraintLayout ColorUtilsCompanion;
    public final SomaCellSkeleton FlutterError;
    public final SomaCellSkeleton IsEnabledMessage;
    public final SomaCellSkeleton IsEnabledMessageCompanion;
    private final ConstraintLayout Messages_gKt;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        ConstraintLayout constraintLayoutIsEnabledMessage;
        int i = 2 % 2;
        int i2 = ToggleMessage + 53;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            constraintLayoutIsEnabledMessage = IsEnabledMessage();
            int i3 = 98 / 0;
        } else {
            constraintLayoutIsEnabledMessage = IsEnabledMessage();
        }
        int i4 = ToggleMessage + 21;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
        return constraintLayoutIsEnabledMessage;
    }

    private SearchAssetLoadingBinding(ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, SomaCellSkeleton somaCellSkeleton, SomaCellSkeleton somaCellSkeleton2, SomaCellSkeleton somaCellSkeleton3, SomaCellSkeleton somaCellSkeleton4) {
        this.Messages_gKt = constraintLayout;
        this.ColorUtilsCompanion = constraintLayout2;
        this.ColorUtils = somaCellSkeleton;
        this.FlutterError = somaCellSkeleton2;
        this.IsEnabledMessage = somaCellSkeleton3;
        this.IsEnabledMessageCompanion = somaCellSkeleton4;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0049 A[PHI: r2
      0x0049: PHI (r2v6 com.xpinc.soma.cells.cell.SomaCellSkeleton) = (r2v5 com.xpinc.soma.cells.cell.SomaCellSkeleton), (r2v12 com.xpinc.soma.cells.cell.SomaCellSkeleton) binds: [B:12:0x0047, B:9:0x003c] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static br.com.xpinc.stock.searchasset.databinding.SearchAssetLoadingBinding ColorUtils(android.view.View r9) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.stock.searchasset.databinding.SearchAssetLoadingBinding.ToggleMessage
            int r1 = r1 + 71
            int r2 = r1 % 128
            br.com.xpinc.stock.searchasset.databinding.SearchAssetLoadingBinding.WakelockPlusApi = r2
            int r1 = r1 % r0
            r4 = r9
            androidx.constraintlayout.widget.ConstraintLayout r4 = (androidx.constraintlayout.widget.ConstraintLayout) r4
            int r1 = br.com.xpinc.stock.searchasset.R.id.ICustomTabsServiceDefault
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r9, r1)
            r5 = r2
            com.xpinc.soma.cells.cell.SomaCellSkeleton r5 = (com.xpinc.soma.cells.cell.SomaCellSkeleton) r5
            if (r5 == 0) goto L6f
            int r1 = br.com.xpinc.stock.searchasset.R.id.ICustomTabsService
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r9, r1)
            r6 = r2
            com.xpinc.soma.cells.cell.SomaCellSkeleton r6 = (com.xpinc.soma.cells.cell.SomaCellSkeleton) r6
            if (r6 == 0) goto L6f
            int r1 = br.com.xpinc.stock.searchasset.databinding.SearchAssetLoadingBinding.ToggleMessage
            int r1 = r1 + 57
            int r2 = r1 % 128
            br.com.xpinc.stock.searchasset.databinding.SearchAssetLoadingBinding.WakelockPlusApi = r2
            int r1 = r1 % r0
            if (r1 == 0) goto L3f
            int r1 = br.com.xpinc.stock.searchasset.R.id.ICustomTabsCallbackStub
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r9, r1)
            com.xpinc.soma.cells.cell.SomaCellSkeleton r2 = (com.xpinc.soma.cells.cell.SomaCellSkeleton) r2
            r3 = 76
            int r3 = r3 / 0
            if (r2 == 0) goto L6f
            goto L49
        L3f:
            int r1 = br.com.xpinc.stock.searchasset.R.id.ICustomTabsCallbackStub
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r9, r1)
            com.xpinc.soma.cells.cell.SomaCellSkeleton r2 = (com.xpinc.soma.cells.cell.SomaCellSkeleton) r2
            if (r2 == 0) goto L6f
        L49:
            r7 = r2
            int r1 = br.com.xpinc.stock.searchasset.databinding.SearchAssetLoadingBinding.ToggleMessage
            int r1 = r1 + 77
            int r2 = r1 % 128
            br.com.xpinc.stock.searchasset.databinding.SearchAssetLoadingBinding.WakelockPlusApi = r2
            int r1 = r1 % r0
            int r1 = br.com.xpinc.stock.searchasset.R.id.IEngagementSignalsCallback
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r9, r1)
            r8 = r2
            com.xpinc.soma.cells.cell.SomaCellSkeleton r8 = (com.xpinc.soma.cells.cell.SomaCellSkeleton) r8
            if (r8 == 0) goto L6f
            br.com.xpinc.stock.searchasset.databinding.SearchAssetLoadingBinding r9 = new br.com.xpinc.stock.searchasset.databinding.SearchAssetLoadingBinding
            r2 = r9
            r3 = r4
            r2.<init>(r3, r4, r5, r6, r7, r8)
            int r1 = br.com.xpinc.stock.searchasset.databinding.SearchAssetLoadingBinding.WakelockPlusApi
            int r1 = r1 + 49
            int r2 = r1 % 128
            br.com.xpinc.stock.searchasset.databinding.SearchAssetLoadingBinding.ToggleMessage = r2
            int r1 = r1 % r0
            return r9
        L6f:
            android.content.res.Resources r9 = r9.getResources()
            java.lang.String r9 = r9.getResourceName(r1)
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "Missing required view with ID: "
            java.lang.String r9 = r1.concat(r9)
            r0.<init>(r9)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.searchasset.databinding.SearchAssetLoadingBinding.ColorUtils(android.view.View):br.com.xpinc.stock.searchasset.databinding.SearchAssetLoadingBinding");
    }

    private ConstraintLayout IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 63;
        int i3 = i2 % 128;
        ToggleMessage = i3;
        Object obj = null;
        if (i2 % 2 == 0) {
            throw null;
        }
        ConstraintLayout constraintLayout = this.Messages_gKt;
        int i4 = i3 + 119;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 == 0) {
            return constraintLayout;
        }
        obj.hashCode();
        throw null;
    }
}

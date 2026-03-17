package br.com.xpinc.trading.orderdetail.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import br.com.xpinc.trading.orderdetail.R;
import com.xpinc.soma.toolbar.SomaToolbar;

/* JADX INFO: loaded from: classes4.dex */
public final class StockTradingOrderDetailActivityBinding implements ViewBinding {
    private static int Messages_gKt = 1;
    private static int WakelockPlusApi;
    private final ConstraintLayout ColorUtils;
    public final FrameLayout ColorUtilsCompanion;
    public final FrameLayout FlutterError;
    public final FrameLayout IsEnabledMessage;
    public final SomaToolbar IsEnabledMessageCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 93;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        ConstraintLayout constraintLayoutColorUtilsCompanion = ColorUtilsCompanion();
        int i4 = Messages_gKt + 45;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 47 / 0;
        }
        return constraintLayoutColorUtilsCompanion;
    }

    private StockTradingOrderDetailActivityBinding(ConstraintLayout constraintLayout, FrameLayout frameLayout, FrameLayout frameLayout2, FrameLayout frameLayout3, SomaToolbar somaToolbar) {
        this.ColorUtils = constraintLayout;
        this.ColorUtilsCompanion = frameLayout;
        this.IsEnabledMessage = frameLayout2;
        this.FlutterError = frameLayout3;
        this.IsEnabledMessageCompanion = somaToolbar;
    }

    public static StockTradingOrderDetailActivityBinding IsEnabledMessageCompanion(LayoutInflater layoutInflater) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 35;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        StockTradingOrderDetailActivityBinding stockTradingOrderDetailActivityBindingIsEnabledMessage = IsEnabledMessage(layoutInflater);
        if (i3 == 0) {
            int i4 = 73 / 0;
        }
        int i5 = WakelockPlusApi + 97;
        Messages_gKt = i5 % 128;
        int i6 = i5 % 2;
        return stockTradingOrderDetailActivityBindingIsEnabledMessage;
    }

    private static StockTradingOrderDetailActivityBinding IsEnabledMessage(LayoutInflater layoutInflater) {
        int i;
        boolean z;
        int i2 = 2 % 2;
        int i3 = WakelockPlusApi + 111;
        Messages_gKt = i3 % 128;
        if (i3 % 2 == 0) {
            i = R.layout.FlutterError;
            z = true;
        } else {
            i = R.layout.FlutterError;
            z = false;
        }
        return IsEnabledMessage(layoutInflater.inflate(i, (ViewGroup) null, z));
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0027 A[PHI: r2
      0x0027: PHI (r2v3 android.widget.FrameLayout) = (r2v2 android.widget.FrameLayout), (r2v10 android.widget.FrameLayout) binds: [B:8:0x0025, B:5:0x001a] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static br.com.xpinc.trading.orderdetail.databinding.StockTradingOrderDetailActivityBinding IsEnabledMessage(android.view.View r9) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.trading.orderdetail.databinding.StockTradingOrderDetailActivityBinding.Messages_gKt
            int r1 = r1 + 19
            int r2 = r1 % 128
            br.com.xpinc.trading.orderdetail.databinding.StockTradingOrderDetailActivityBinding.WakelockPlusApi = r2
            int r1 = r1 % r0
            if (r1 == 0) goto L1d
            int r1 = br.com.xpinc.trading.orderdetail.R.id.WakelockPlusApiCompanion
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r9, r1)
            android.widget.FrameLayout r2 = (android.widget.FrameLayout) r2
            r3 = 27
            int r3 = r3 / 0
            if (r2 == 0) goto L74
            goto L27
        L1d:
            int r1 = br.com.xpinc.trading.orderdetail.R.id.WakelockPlusApiCompanion
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r9, r1)
            android.widget.FrameLayout r2 = (android.widget.FrameLayout) r2
            if (r2 == 0) goto L74
        L27:
            r5 = r2
            int r1 = br.com.xpinc.trading.orderdetail.R.id.ArtificialStackFrames
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r9, r1)
            r6 = r2
            android.widget.FrameLayout r6 = (android.widget.FrameLayout) r6
            if (r6 == 0) goto L74
            int r1 = br.com.xpinc.trading.orderdetail.databinding.StockTradingOrderDetailActivityBinding.Messages_gKt
            int r1 = r1 + 29
            int r2 = r1 % 128
            br.com.xpinc.trading.orderdetail.databinding.StockTradingOrderDetailActivityBinding.WakelockPlusApi = r2
            int r1 = r1 % r0
            if (r1 != 0) goto L67
            int r1 = br.com.xpinc.trading.orderdetail.R.id.ICustomTabsCallbackDefault
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r9, r1)
            r7 = r2
            android.widget.FrameLayout r7 = (android.widget.FrameLayout) r7
            if (r7 == 0) goto L74
            int r1 = br.com.xpinc.trading.orderdetail.R.id.ICustomTabsCallback_Parcel
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r9, r1)
            r8 = r2
            com.xpinc.soma.toolbar.SomaToolbar r8 = (com.xpinc.soma.toolbar.SomaToolbar) r8
            if (r8 == 0) goto L74
            br.com.xpinc.trading.orderdetail.databinding.StockTradingOrderDetailActivityBinding r1 = new br.com.xpinc.trading.orderdetail.databinding.StockTradingOrderDetailActivityBinding
            r4 = r9
            androidx.constraintlayout.widget.ConstraintLayout r4 = (androidx.constraintlayout.widget.ConstraintLayout) r4
            r3 = r1
            r3.<init>(r4, r5, r6, r7, r8)
            int r9 = br.com.xpinc.trading.orderdetail.databinding.StockTradingOrderDetailActivityBinding.Messages_gKt
            int r9 = r9 + 7
            int r2 = r9 % 128
            br.com.xpinc.trading.orderdetail.databinding.StockTradingOrderDetailActivityBinding.WakelockPlusApi = r2
            int r9 = r9 % r0
            return r1
        L67:
            int r0 = br.com.xpinc.trading.orderdetail.R.id.ICustomTabsCallbackDefault
            android.view.View r9 = androidx.viewbinding.ViewBindings.findChildViewById(r9, r0)
            android.widget.FrameLayout r9 = (android.widget.FrameLayout) r9
            r9 = 0
            r9.hashCode()
            throw r9
        L74:
            android.content.res.Resources r9 = r9.getResources()
            java.lang.String r9 = r9.getResourceName(r1)
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "Missing required view with ID: "
            java.lang.String r9 = r1.concat(r9)
            r0.<init>(r9)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.trading.orderdetail.databinding.StockTradingOrderDetailActivityBinding.IsEnabledMessage(android.view.View):br.com.xpinc.trading.orderdetail.databinding.StockTradingOrderDetailActivityBinding");
    }

    public final ConstraintLayout ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = Messages_gKt;
        int i3 = i2 + 89;
        WakelockPlusApi = i3 % 128;
        int i4 = i3 % 2;
        ConstraintLayout constraintLayout = this.ColorUtils;
        int i5 = i2 + 93;
        WakelockPlusApi = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 70 / 0;
        }
        return constraintLayout;
    }
}

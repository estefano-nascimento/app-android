package br.com.xpinc.stock.widget.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.viewbinding.ViewBinding;
import br.com.xpinc.stock.widget.R;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes4.dex */
public final class TradingCountCardBinding implements ViewBinding {
    private static int IsEnabledMessageCompanion = 0;
    private static int ToggleMessageCompanion = 1;
    public final SomaTextView ColorUtils;
    public final SomaTextView ColorUtilsCompanion;
    private final LinearLayoutCompat FlutterError;
    public final AppCompatImageView IsEnabledMessage;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 93;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return ColorUtils();
        }
        ColorUtils();
        throw null;
    }

    private TradingCountCardBinding(LinearLayoutCompat linearLayoutCompat, SomaTextView somaTextView, AppCompatImageView appCompatImageView, SomaTextView somaTextView2) {
        this.FlutterError = linearLayoutCompat;
        this.ColorUtils = somaTextView;
        this.IsEnabledMessage = appCompatImageView;
        this.ColorUtilsCompanion = somaTextView2;
    }

    public static TradingCountCardBinding ColorUtils(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i;
        boolean z;
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion + 39;
        ToggleMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            i = R.layout.IPostMessageService;
            z = true;
        } else {
            i = R.layout.IPostMessageService;
            z = false;
        }
        View viewInflate = layoutInflater.inflate(i, viewGroup, z);
        viewGroup.addView(viewInflate);
        TradingCountCardBinding tradingCountCardBindingColorUtilsCompanion = ColorUtilsCompanion(viewInflate);
        int i4 = ToggleMessageCompanion + 35;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return tradingCountCardBindingColorUtilsCompanion;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0042, code lost:
    
        if (r4 != null) goto L13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0044, code lost:
    
        r1 = new br.com.xpinc.stock.widget.databinding.TradingCountCardBinding((androidx.appcompat.widget.LinearLayoutCompat) r6, r2, r3, r4);
        r6 = br.com.xpinc.stock.widget.databinding.TradingCountCardBinding.IsEnabledMessageCompanion + 119;
        br.com.xpinc.stock.widget.databinding.TradingCountCardBinding.ToggleMessageCompanion = r6 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0054, code lost:
    
        if ((r6 % 2) == 0) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0056, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0058, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0037, code lost:
    
        if (r4 != null) goto L13;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static br.com.xpinc.stock.widget.databinding.TradingCountCardBinding ColorUtilsCompanion(android.view.View r6) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.stock.widget.R.id.WakelockPlusApiCompanionExternalSyntheticLambda0
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r6, r1)
            com.xpinc.soma.typography.SomaTextView r2 = (com.xpinc.soma.typography.SomaTextView) r2
            if (r2 == 0) goto L59
            int r1 = br.com.xpinc.stock.widget.databinding.TradingCountCardBinding.ToggleMessageCompanion
            int r1 = r1 + 51
            int r3 = r1 % 128
            br.com.xpinc.stock.widget.databinding.TradingCountCardBinding.IsEnabledMessageCompanion = r3
            int r1 = r1 % r0
            int r1 = br.com.xpinc.stock.widget.R.id.IEngagementSignalsCallbackStubProxy
            android.view.View r3 = androidx.viewbinding.ViewBindings.findChildViewById(r6, r1)
            androidx.appcompat.widget.AppCompatImageView r3 = (androidx.appcompat.widget.AppCompatImageView) r3
            if (r3 == 0) goto L59
            int r1 = br.com.xpinc.stock.widget.databinding.TradingCountCardBinding.IsEnabledMessageCompanion
            int r1 = r1 + 45
            int r4 = r1 % 128
            br.com.xpinc.stock.widget.databinding.TradingCountCardBinding.ToggleMessageCompanion = r4
            int r1 = r1 % r0
            if (r1 != 0) goto L3a
            int r1 = br.com.xpinc.stock.widget.R.id.RatingCompatStarStyle
            android.view.View r4 = androidx.viewbinding.ViewBindings.findChildViewById(r6, r1)
            com.xpinc.soma.typography.SomaTextView r4 = (com.xpinc.soma.typography.SomaTextView) r4
            r5 = 19
            int r5 = r5 / 0
            if (r4 == 0) goto L59
            goto L44
        L3a:
            int r1 = br.com.xpinc.stock.widget.R.id.RatingCompatStarStyle
            android.view.View r4 = androidx.viewbinding.ViewBindings.findChildViewById(r6, r1)
            com.xpinc.soma.typography.SomaTextView r4 = (com.xpinc.soma.typography.SomaTextView) r4
            if (r4 == 0) goto L59
        L44:
            br.com.xpinc.stock.widget.databinding.TradingCountCardBinding r1 = new br.com.xpinc.stock.widget.databinding.TradingCountCardBinding
            androidx.appcompat.widget.LinearLayoutCompat r6 = (androidx.appcompat.widget.LinearLayoutCompat) r6
            r1.<init>(r6, r2, r3, r4)
            int r6 = br.com.xpinc.stock.widget.databinding.TradingCountCardBinding.IsEnabledMessageCompanion
            int r6 = r6 + 119
            int r2 = r6 % 128
            br.com.xpinc.stock.widget.databinding.TradingCountCardBinding.ToggleMessageCompanion = r2
            int r6 = r6 % r0
            if (r6 == 0) goto L57
            return r1
        L57:
            r6 = 0
            throw r6
        L59:
            android.content.res.Resources r6 = r6.getResources()
            java.lang.String r6 = r6.getResourceName(r1)
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "Missing required view with ID: "
            java.lang.String r6 = r1.concat(r6)
            r0.<init>(r6)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.widget.databinding.TradingCountCardBinding.ColorUtilsCompanion(android.view.View):br.com.xpinc.stock.widget.databinding.TradingCountCardBinding");
    }

    public final LinearLayoutCompat ColorUtils() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 75;
        ToggleMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        LinearLayoutCompat linearLayoutCompat = this.FlutterError;
        int i4 = i2 + 19;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return linearLayoutCompat;
    }
}

package br.com.xpinc.stock.management.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import br.com.xp.xpcharts.chart.bar.horizontal.BarHorizontalChart;
import br.com.xpinc.stock.management.R;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes3.dex */
public final class ItemPositionGraphBinding implements ViewBinding {
    private static int WakelockPlusApiCompanion = 0;
    private static int WakelockPlusApiCompanioncodec2 = 1;
    public final BarHorizontalChart ColorUtils;
    public final SomaTextView ColorUtilsCompanion;
    public final AppCompatImageView FlutterError;
    public final SomaTextView IsEnabledMessage;
    public final SomaTextView IsEnabledMessageCompanion;
    private final ConstraintLayout Messages_gKt;
    public final View ToggleMessage;
    public final View ToggleMessageCompanion;
    public final SomaTextView WakelockPlusApi;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 47;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        ConstraintLayout constraintLayoutFlutterError = FlutterError();
        int i4 = WakelockPlusApiCompanioncodec2 + 29;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return constraintLayoutFlutterError;
        }
        throw null;
    }

    private ItemPositionGraphBinding(ConstraintLayout constraintLayout, BarHorizontalChart barHorizontalChart, SomaTextView somaTextView, SomaTextView somaTextView2, SomaTextView somaTextView3, AppCompatImageView appCompatImageView, View view, SomaTextView somaTextView4, View view2) {
        this.Messages_gKt = constraintLayout;
        this.ColorUtils = barHorizontalChart;
        this.IsEnabledMessage = somaTextView;
        this.IsEnabledMessageCompanion = somaTextView2;
        this.ColorUtilsCompanion = somaTextView3;
        this.FlutterError = appCompatImageView;
        this.ToggleMessage = view;
        this.WakelockPlusApi = somaTextView4;
        this.ToggleMessageCompanion = view2;
    }

    public static ItemPositionGraphBinding ColorUtilsCompanion(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 101;
        WakelockPlusApiCompanion = i2 % 128;
        ItemPositionGraphBinding itemPositionGraphBindingColorUtils = ColorUtils(i2 % 2 != 0 ? layoutInflater.inflate(R.layout.ArtificialStackFrames, viewGroup, true) : layoutInflater.inflate(R.layout.ArtificialStackFrames, viewGroup, false));
        int i3 = WakelockPlusApiCompanioncodec2 + 71;
        WakelockPlusApiCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 55 / 0;
        }
        return itemPositionGraphBindingColorUtils;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0083 A[PHI: r2
      0x0083: PHI (r2v11 com.xpinc.soma.typography.SomaTextView) = (r2v10 com.xpinc.soma.typography.SomaTextView), (r2v14 com.xpinc.soma.typography.SomaTextView) binds: [B:22:0x0081, B:19:0x0076] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static br.com.xpinc.stock.management.databinding.ItemPositionGraphBinding ColorUtils(android.view.View r13) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.stock.management.R.id.WakelockPlusApi
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r13, r1)
            r5 = r2
            br.com.xp.xpcharts.chart.bar.horizontal.BarHorizontalChart r5 = (br.com.xp.xpcharts.chart.bar.horizontal.BarHorizontalChart) r5
            if (r5 == 0) goto Lb2
            int r1 = br.com.xpinc.stock.management.databinding.ItemPositionGraphBinding.WakelockPlusApiCompanioncodec2
            int r1 = r1 + 119
            int r2 = r1 % 128
            br.com.xpinc.stock.management.databinding.ItemPositionGraphBinding.WakelockPlusApiCompanion = r2
            int r1 = r1 % r0
            int r1 = br.com.xpinc.stock.management.R.id.WakelockPlusApiCodec
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r13, r1)
            r6 = r2
            com.xpinc.soma.typography.SomaTextView r6 = (com.xpinc.soma.typography.SomaTextView) r6
            if (r6 == 0) goto Lb2
            int r1 = br.com.xpinc.stock.management.R.id._BOUNDARY
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r13, r1)
            r7 = r2
            com.xpinc.soma.typography.SomaTextView r7 = (com.xpinc.soma.typography.SomaTextView) r7
            if (r7 == 0) goto Lb2
            int r1 = br.com.xpinc.stock.management.databinding.ItemPositionGraphBinding.WakelockPlusApiCompanioncodec2
            int r1 = r1 + 81
            int r2 = r1 % 128
            br.com.xpinc.stock.management.databinding.ItemPositionGraphBinding.WakelockPlusApiCompanion = r2
            int r1 = r1 % r0
            if (r1 != 0) goto La5
            int r1 = br.com.xpinc.stock.management.R.id.ICustomTabsCallback
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r13, r1)
            r8 = r2
            com.xpinc.soma.typography.SomaTextView r8 = (com.xpinc.soma.typography.SomaTextView) r8
            if (r8 == 0) goto Lb2
            int r1 = br.com.xpinc.stock.management.R.id.CoroutineDebuggingKt
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r13, r1)
            r9 = r2
            androidx.appcompat.widget.AppCompatImageView r9 = (androidx.appcompat.widget.AppCompatImageView) r9
            if (r9 == 0) goto Lb2
            int r1 = br.com.xpinc.stock.management.databinding.ItemPositionGraphBinding.WakelockPlusApiCompanion
            int r1 = r1 + 49
            int r2 = r1 % 128
            br.com.xpinc.stock.management.databinding.ItemPositionGraphBinding.WakelockPlusApiCompanioncodec2 = r2
            int r1 = r1 % r0
            int r1 = br.com.xpinc.stock.management.R.id.ICustomTabsService
            android.view.View r10 = androidx.viewbinding.ViewBindings.findChildViewById(r13, r1)
            if (r10 == 0) goto Lb2
            int r1 = br.com.xpinc.stock.management.databinding.ItemPositionGraphBinding.WakelockPlusApiCompanion
            int r1 = r1 + 69
            int r2 = r1 % 128
            br.com.xpinc.stock.management.databinding.ItemPositionGraphBinding.WakelockPlusApiCompanioncodec2 = r2
            int r1 = r1 % r0
            if (r1 != 0) goto L79
            int r1 = br.com.xpinc.stock.management.R.id.ITrustedWebActivityCallbackDefault
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r13, r1)
            com.xpinc.soma.typography.SomaTextView r2 = (com.xpinc.soma.typography.SomaTextView) r2
            r3 = 65
            int r3 = r3 / 0
            if (r2 == 0) goto Lb2
            goto L83
        L79:
            int r1 = br.com.xpinc.stock.management.R.id.ITrustedWebActivityCallbackDefault
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r13, r1)
            com.xpinc.soma.typography.SomaTextView r2 = (com.xpinc.soma.typography.SomaTextView) r2
            if (r2 == 0) goto Lb2
        L83:
            r11 = r2
            int r1 = br.com.xpinc.stock.management.R.id.IPostMessageServiceStub
            android.view.View r12 = androidx.viewbinding.ViewBindings.findChildViewById(r13, r1)
            if (r12 == 0) goto Lb2
            br.com.xpinc.stock.management.databinding.ItemPositionGraphBinding r1 = new br.com.xpinc.stock.management.databinding.ItemPositionGraphBinding
            r4 = r13
            androidx.constraintlayout.widget.ConstraintLayout r4 = (androidx.constraintlayout.widget.ConstraintLayout) r4
            r3 = r1
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11, r12)
            int r13 = br.com.xpinc.stock.management.databinding.ItemPositionGraphBinding.WakelockPlusApiCompanion
            int r13 = r13 + 101
            int r2 = r13 % 128
            br.com.xpinc.stock.management.databinding.ItemPositionGraphBinding.WakelockPlusApiCompanioncodec2 = r2
            int r13 = r13 % r0
            if (r13 != 0) goto La4
            r13 = 28
            int r13 = r13 / 0
        La4:
            return r1
        La5:
            int r0 = br.com.xpinc.stock.management.R.id.ICustomTabsCallback
            android.view.View r13 = androidx.viewbinding.ViewBindings.findChildViewById(r13, r0)
            com.xpinc.soma.typography.SomaTextView r13 = (com.xpinc.soma.typography.SomaTextView) r13
            r13 = 0
            r13.hashCode()
            throw r13
        Lb2:
            android.content.res.Resources r13 = r13.getResources()
            java.lang.String r13 = r13.getResourceName(r1)
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "Missing required view with ID: "
            java.lang.String r13 = r1.concat(r13)
            r0.<init>(r13)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.management.databinding.ItemPositionGraphBinding.ColorUtils(android.view.View):br.com.xpinc.stock.management.databinding.ItemPositionGraphBinding");
    }

    public final ConstraintLayout FlutterError() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 87;
        int i3 = i2 % 128;
        WakelockPlusApiCompanioncodec2 = i3;
        int i4 = i2 % 2;
        ConstraintLayout constraintLayout = this.Messages_gKt;
        int i5 = i3 + 59;
        WakelockPlusApiCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return constraintLayout;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}

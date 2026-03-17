package br.com.xpinc.stock.management.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.viewbinding.ViewBinding;
import br.com.xpinc.stock.management.R;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes3.dex */
public final class ItemPositionGraphHeaderBinding implements ViewBinding {
    private static int ColorUtilsCompanion = 0;
    private static int WakelockPlusApiCompanion = 1;
    public final View ColorUtils;
    public final SomaTextView FlutterError;
    public final SomaTextView IsEnabledMessage;
    private final LinearLayout IsEnabledMessageCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 119;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            ColorUtils();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        LinearLayout linearLayoutColorUtils = ColorUtils();
        int i3 = ColorUtilsCompanion + 93;
        WakelockPlusApiCompanion = i3 % 128;
        int i4 = i3 % 2;
        return linearLayoutColorUtils;
    }

    private ItemPositionGraphHeaderBinding(LinearLayout linearLayout, SomaTextView somaTextView, SomaTextView somaTextView2, View view) {
        this.IsEnabledMessageCompanion = linearLayout;
        this.IsEnabledMessage = somaTextView;
        this.FlutterError = somaTextView2;
        this.ColorUtils = view;
    }

    public static ItemPositionGraphHeaderBinding IsEnabledMessage(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 37;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        ItemPositionGraphHeaderBinding itemPositionGraphHeaderBindingFlutterError = FlutterError(layoutInflater.inflate(R.layout.WakelockPlusApiCompanionExternalSyntheticLambda1, viewGroup, false));
        int i4 = ColorUtilsCompanion + 57;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 61 / 0;
        }
        return itemPositionGraphHeaderBindingFlutterError;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0037, code lost:
    
        if (r0 != null) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0040, code lost:
    
        if (r0 != null) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0049, code lost:
    
        return new br.com.xpinc.stock.management.databinding.ItemPositionGraphHeaderBinding((android.widget.LinearLayout) r5, r2, r3, r0);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static br.com.xpinc.stock.management.databinding.ItemPositionGraphHeaderBinding FlutterError(android.view.View r5) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.stock.management.databinding.ItemPositionGraphHeaderBinding.ColorUtilsCompanion
            int r1 = r1 + 9
            int r2 = r1 % 128
            br.com.xpinc.stock.management.databinding.ItemPositionGraphHeaderBinding.WakelockPlusApiCompanion = r2
            int r1 = r1 % r0
            if (r1 == 0) goto L5e
            int r1 = br.com.xpinc.stock.management.R.id.WakelockPlusApiCodec
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r5, r1)
            com.xpinc.soma.typography.SomaTextView r2 = (com.xpinc.soma.typography.SomaTextView) r2
            if (r2 == 0) goto L4a
            int r1 = br.com.xpinc.stock.management.R.id._BOUNDARY
            android.view.View r3 = androidx.viewbinding.ViewBindings.findChildViewById(r5, r1)
            com.xpinc.soma.typography.SomaTextView r3 = (com.xpinc.soma.typography.SomaTextView) r3
            if (r3 == 0) goto L4a
            int r1 = br.com.xpinc.stock.management.databinding.ItemPositionGraphHeaderBinding.ColorUtilsCompanion
            int r1 = r1 + 19
            int r4 = r1 % 128
            br.com.xpinc.stock.management.databinding.ItemPositionGraphHeaderBinding.WakelockPlusApiCompanion = r4
            int r1 = r1 % r0
            if (r1 != 0) goto L3a
            int r1 = br.com.xpinc.stock.management.R.id.ICustomTabsCallbackDefault
            android.view.View r0 = androidx.viewbinding.ViewBindings.findChildViewById(r5, r1)
            r4 = 43
            int r4 = r4 / 0
            if (r0 == 0) goto L4a
            goto L42
        L3a:
            int r1 = br.com.xpinc.stock.management.R.id.ICustomTabsCallbackDefault
            android.view.View r0 = androidx.viewbinding.ViewBindings.findChildViewById(r5, r1)
            if (r0 == 0) goto L4a
        L42:
            br.com.xpinc.stock.management.databinding.ItemPositionGraphHeaderBinding r1 = new br.com.xpinc.stock.management.databinding.ItemPositionGraphHeaderBinding
            android.widget.LinearLayout r5 = (android.widget.LinearLayout) r5
            r1.<init>(r5, r2, r3, r0)
            return r1
        L4a:
            android.content.res.Resources r5 = r5.getResources()
            java.lang.String r5 = r5.getResourceName(r1)
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "Missing required view with ID: "
            java.lang.String r5 = r1.concat(r5)
            r0.<init>(r5)
            throw r0
        L5e:
            int r0 = br.com.xpinc.stock.management.R.id.WakelockPlusApiCodec
            android.view.View r5 = androidx.viewbinding.ViewBindings.findChildViewById(r5, r0)
            com.xpinc.soma.typography.SomaTextView r5 = (com.xpinc.soma.typography.SomaTextView) r5
            r5 = 0
            r5.hashCode()
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.management.databinding.ItemPositionGraphHeaderBinding.FlutterError(android.view.View):br.com.xpinc.stock.management.databinding.ItemPositionGraphHeaderBinding");
    }

    public final LinearLayout ColorUtils() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 31;
        WakelockPlusApiCompanion = i3 % 128;
        int i4 = i3 % 2;
        LinearLayout linearLayout = this.IsEnabledMessageCompanion;
        int i5 = i2 + 113;
        WakelockPlusApiCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return linearLayout;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}

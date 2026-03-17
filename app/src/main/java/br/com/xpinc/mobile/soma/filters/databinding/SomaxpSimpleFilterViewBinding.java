package br.com.xpinc.mobile.soma.filters.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.HorizontalScrollView;
import androidx.appcompat.widget.SearchView;
import androidx.viewbinding.ViewBinding;
import br.com.xpinc.mobile.soma.filters.R;
import com.google.android.material.chip.ChipGroup;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes3.dex */
public final class SomaxpSimpleFilterViewBinding implements ViewBinding {
    private static int IsEnabledMessageCompanion = 0;
    private static int WakelockPlusApiCompanion = 1;
    public final SomaTextView ColorUtils;
    public final ChipGroup ColorUtilsCompanion;
    public final SearchView FlutterError;
    private final HorizontalScrollView IsEnabledMessage;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 109;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        HorizontalScrollView horizontalScrollViewColorUtilsCompanion = ColorUtilsCompanion();
        int i4 = IsEnabledMessageCompanion + 55;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return horizontalScrollViewColorUtilsCompanion;
        }
        throw null;
    }

    private SomaxpSimpleFilterViewBinding(HorizontalScrollView horizontalScrollView, ChipGroup chipGroup, SearchView searchView, SomaTextView somaTextView) {
        this.IsEnabledMessage = horizontalScrollView;
        this.ColorUtilsCompanion = chipGroup;
        this.FlutterError = searchView;
        this.ColorUtils = somaTextView;
    }

    public static SomaxpSimpleFilterViewBinding ColorUtilsCompanion(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 109;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        View viewInflate = layoutInflater.inflate(R.layout.ArtificialStackFrames, viewGroup, false);
        viewGroup.addView(viewInflate);
        SomaxpSimpleFilterViewBinding somaxpSimpleFilterViewBindingColorUtilsCompanion = ColorUtilsCompanion(viewInflate);
        int i4 = IsEnabledMessageCompanion + 21;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
        return somaxpSimpleFilterViewBindingColorUtilsCompanion;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x003a A[PHI: r3
      0x003a: PHI (r3v3 androidx.appcompat.widget.SearchView) = (r3v2 androidx.appcompat.widget.SearchView), (r3v5 androidx.appcompat.widget.SearchView) binds: [B:10:0x0038, B:7:0x002d] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static br.com.xpinc.mobile.soma.filters.databinding.SomaxpSimpleFilterViewBinding ColorUtilsCompanion(android.view.View r5) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.mobile.soma.filters.databinding.SomaxpSimpleFilterViewBinding.IsEnabledMessageCompanion
            int r1 = r1 + 27
            int r2 = r1 % 128
            br.com.xpinc.mobile.soma.filters.databinding.SomaxpSimpleFilterViewBinding.WakelockPlusApiCompanion = r2
            int r1 = r1 % r0
            int r1 = br.com.xpinc.mobile.soma.filters.R.id.ColorUtils
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r5, r1)
            com.google.android.material.chip.ChipGroup r2 = (com.google.android.material.chip.ChipGroup) r2
            if (r2 == 0) goto L55
            int r1 = br.com.xpinc.mobile.soma.filters.databinding.SomaxpSimpleFilterViewBinding.IsEnabledMessageCompanion
            int r1 = r1 + 119
            int r3 = r1 % 128
            br.com.xpinc.mobile.soma.filters.databinding.SomaxpSimpleFilterViewBinding.WakelockPlusApiCompanion = r3
            int r1 = r1 % r0
            if (r1 != 0) goto L30
            int r1 = br.com.xpinc.mobile.soma.filters.R.id.WakelockPlusApi
            android.view.View r3 = androidx.viewbinding.ViewBindings.findChildViewById(r5, r1)
            androidx.appcompat.widget.SearchView r3 = (androidx.appcompat.widget.SearchView) r3
            r4 = 97
            int r4 = r4 / 0
            if (r3 == 0) goto L55
            goto L3a
        L30:
            int r1 = br.com.xpinc.mobile.soma.filters.R.id.WakelockPlusApi
            android.view.View r3 = androidx.viewbinding.ViewBindings.findChildViewById(r5, r1)
            androidx.appcompat.widget.SearchView r3 = (androidx.appcompat.widget.SearchView) r3
            if (r3 == 0) goto L55
        L3a:
            int r1 = br.com.xpinc.mobile.soma.filters.R.id.CoroutineDebuggingKt
            android.view.View r4 = androidx.viewbinding.ViewBindings.findChildViewById(r5, r1)
            com.xpinc.soma.typography.SomaTextView r4 = (com.xpinc.soma.typography.SomaTextView) r4
            if (r4 == 0) goto L55
            br.com.xpinc.mobile.soma.filters.databinding.SomaxpSimpleFilterViewBinding r1 = new br.com.xpinc.mobile.soma.filters.databinding.SomaxpSimpleFilterViewBinding
            android.widget.HorizontalScrollView r5 = (android.widget.HorizontalScrollView) r5
            r1.<init>(r5, r2, r3, r4)
            int r5 = br.com.xpinc.mobile.soma.filters.databinding.SomaxpSimpleFilterViewBinding.WakelockPlusApiCompanion
            int r5 = r5 + 77
            int r2 = r5 % 128
            br.com.xpinc.mobile.soma.filters.databinding.SomaxpSimpleFilterViewBinding.IsEnabledMessageCompanion = r2
            int r5 = r5 % r0
            return r1
        L55:
            android.content.res.Resources r5 = r5.getResources()
            java.lang.String r5 = r5.getResourceName(r1)
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "Missing required view with ID: "
            java.lang.String r5 = r1.concat(r5)
            r0.<init>(r5)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.mobile.soma.filters.databinding.SomaxpSimpleFilterViewBinding.ColorUtilsCompanion(android.view.View):br.com.xpinc.mobile.soma.filters.databinding.SomaxpSimpleFilterViewBinding");
    }

    private HorizontalScrollView ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion;
        int i3 = i2 + 19;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        HorizontalScrollView horizontalScrollView = this.IsEnabledMessage;
        int i4 = i2 + 91;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return horizontalScrollView;
    }
}

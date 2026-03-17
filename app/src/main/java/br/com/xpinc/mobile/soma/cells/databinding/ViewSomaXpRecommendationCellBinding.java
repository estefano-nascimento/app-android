package br.com.xpinc.mobile.soma.cells.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.viewbinding.ViewBinding;
import br.com.xpinc.mobile.soma.cells.R;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes8.dex */
public final class ViewSomaXpRecommendationCellBinding implements ViewBinding {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessageCompanion;
    public final SomaTextView ColorUtils;
    public final ImageView FlutterError;
    private final LinearLayout IsEnabledMessage;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 29;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        LinearLayout linearLayoutIsEnabledMessage = IsEnabledMessage();
        int i4 = IsEnabledMessageCompanion + 53;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return linearLayoutIsEnabledMessage;
    }

    private ViewSomaXpRecommendationCellBinding(LinearLayout linearLayout, ImageView imageView, SomaTextView somaTextView) {
        this.IsEnabledMessage = linearLayout;
        this.FlutterError = imageView;
        this.ColorUtils = somaTextView;
    }

    public static ViewSomaXpRecommendationCellBinding IsEnabledMessageCompanion(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i;
        boolean z;
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion + 91;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            i = R.layout.WakelockPlusApiCompanioncodec2;
            z = true;
        } else {
            i = R.layout.WakelockPlusApiCompanioncodec2;
            z = false;
        }
        View viewInflate = layoutInflater.inflate(i, viewGroup, z);
        viewGroup.addView(viewInflate);
        return IsEnabledMessage(viewInflate);
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0027 A[PHI: r2
      0x0027: PHI (r2v3 android.widget.ImageView) = (r2v2 android.widget.ImageView), (r2v6 android.widget.ImageView) binds: [B:8:0x0025, B:5:0x001a] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static br.com.xpinc.mobile.soma.cells.databinding.ViewSomaXpRecommendationCellBinding IsEnabledMessage(android.view.View r4) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.mobile.soma.cells.databinding.ViewSomaXpRecommendationCellBinding.IsEnabledMessageCompanion
            int r1 = r1 + 5
            int r2 = r1 % 128
            br.com.xpinc.mobile.soma.cells.databinding.ViewSomaXpRecommendationCellBinding.ColorUtilsCompanion = r2
            int r1 = r1 % r0
            if (r1 != 0) goto L1d
            int r1 = br.com.xpinc.mobile.soma.cells.R.id.ToggleMessageCompanion
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r4, r1)
            android.widget.ImageView r2 = (android.widget.ImageView) r2
            r3 = 82
            int r3 = r3 / 0
            if (r2 == 0) goto L42
            goto L27
        L1d:
            int r1 = br.com.xpinc.mobile.soma.cells.R.id.ToggleMessageCompanion
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r4, r1)
            android.widget.ImageView r2 = (android.widget.ImageView) r2
            if (r2 == 0) goto L42
        L27:
            int r1 = br.com.xpinc.mobile.soma.cells.R.id.IEngagementSignalsCallbackStub
            android.view.View r3 = androidx.viewbinding.ViewBindings.findChildViewById(r4, r1)
            com.xpinc.soma.typography.SomaTextView r3 = (com.xpinc.soma.typography.SomaTextView) r3
            if (r3 == 0) goto L42
            br.com.xpinc.mobile.soma.cells.databinding.ViewSomaXpRecommendationCellBinding r1 = new br.com.xpinc.mobile.soma.cells.databinding.ViewSomaXpRecommendationCellBinding
            android.widget.LinearLayout r4 = (android.widget.LinearLayout) r4
            r1.<init>(r4, r2, r3)
            int r4 = br.com.xpinc.mobile.soma.cells.databinding.ViewSomaXpRecommendationCellBinding.IsEnabledMessageCompanion
            int r4 = r4 + 113
            int r2 = r4 % 128
            br.com.xpinc.mobile.soma.cells.databinding.ViewSomaXpRecommendationCellBinding.ColorUtilsCompanion = r2
            int r4 = r4 % r0
            return r1
        L42:
            android.content.res.Resources r4 = r4.getResources()
            java.lang.String r4 = r4.getResourceName(r1)
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "Missing required view with ID: "
            java.lang.String r4 = r1.concat(r4)
            r0.<init>(r4)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.mobile.soma.cells.databinding.ViewSomaXpRecommendationCellBinding.IsEnabledMessage(android.view.View):br.com.xpinc.mobile.soma.cells.databinding.ViewSomaXpRecommendationCellBinding");
    }

    private LinearLayout IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 117;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.IsEnabledMessage;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}

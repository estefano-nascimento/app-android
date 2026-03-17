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
public final class ViewSomaXpHeaderSummaryCellBinding implements ViewBinding {
    private static int ArtificialStackFrames = 0;
    private static int WakelockPlusApiCompanioncodec2 = 1;
    public final SomaTextView ColorUtils;
    public final ImageView ColorUtilsCompanion;
    public final SomaTextView FlutterError;
    public final LinearLayout IsEnabledMessage;
    public final ImageView IsEnabledMessageCompanion;
    public final SomaTextView Messages_gKt;
    public final SomaTextView ToggleMessage;
    public final SomaTextView ToggleMessageCompanion;
    public final SomaTextView WakelockPlusApi;
    public final SomaTextView WakelockPlusApiCompanion;
    private final LinearLayout WakelockPlusApiCompanionExternalSyntheticLambda0;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 69;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        if (i2 % 2 != 0) {
            return IsEnabledMessageCompanion();
        }
        IsEnabledMessageCompanion();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private ViewSomaXpHeaderSummaryCellBinding(LinearLayout linearLayout, LinearLayout linearLayout2, ImageView imageView, ImageView imageView2, SomaTextView somaTextView, SomaTextView somaTextView2, SomaTextView somaTextView3, SomaTextView somaTextView4, SomaTextView somaTextView5, SomaTextView somaTextView6, SomaTextView somaTextView7) {
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = linearLayout;
        this.IsEnabledMessage = linearLayout2;
        this.ColorUtilsCompanion = imageView;
        this.IsEnabledMessageCompanion = imageView2;
        this.ColorUtils = somaTextView;
        this.FlutterError = somaTextView2;
        this.Messages_gKt = somaTextView3;
        this.ToggleMessage = somaTextView4;
        this.ToggleMessageCompanion = somaTextView5;
        this.WakelockPlusApi = somaTextView6;
        this.WakelockPlusApiCompanion = somaTextView7;
    }

    public static ViewSomaXpHeaderSummaryCellBinding FlutterError(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 69;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        View viewInflate = layoutInflater.inflate(R.layout.Messages_gKt, viewGroup, false);
        viewGroup.addView(viewInflate);
        return IsEnabledMessageCompanion(viewInflate);
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0082 A[PHI: r2
      0x0082: PHI (r2v17 com.xpinc.soma.typography.SomaTextView) = (r2v16 com.xpinc.soma.typography.SomaTextView), (r2v24 com.xpinc.soma.typography.SomaTextView) binds: [B:24:0x0080, B:21:0x0075] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:6:0x0021 A[PHI: r2 r4
      0x0021: PHI (r2v7 android.widget.LinearLayout) = (r2v5 android.widget.LinearLayout), (r2v26 android.widget.LinearLayout) binds: [B:8:0x002f, B:5:0x001f] A[DONT_GENERATE, DONT_INLINE]
      0x0021: PHI (r4v2 android.widget.ImageView) = (r4v1 android.widget.ImageView), (r4v6 android.widget.ImageView) binds: [B:8:0x002f, B:5:0x001f] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static br.com.xpinc.mobile.soma.cells.databinding.ViewSomaXpHeaderSummaryCellBinding IsEnabledMessageCompanion(android.view.View r17) {
        /*
            Method dump skipped, instruction units count: 202
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.mobile.soma.cells.databinding.ViewSomaXpHeaderSummaryCellBinding.IsEnabledMessageCompanion(android.view.View):br.com.xpinc.mobile.soma.cells.databinding.ViewSomaXpHeaderSummaryCellBinding");
    }

    private LinearLayout IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2;
        int i3 = i2 + 111;
        ArtificialStackFrames = i3 % 128;
        if (i3 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        LinearLayout linearLayout = this.WakelockPlusApiCompanionExternalSyntheticLambda0;
        int i4 = i2 + 19;
        ArtificialStackFrames = i4 % 128;
        int i5 = i4 % 2;
        return linearLayout;
    }
}

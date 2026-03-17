package br.com.xpinc.stock.widget.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ViewFlipper;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.cardview.widget.CardView;
import androidx.viewbinding.ViewBinding;
import br.com.xpinc.stock.widget.R;
import com.xpinc.soma.typography.LinkText;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes9.dex */
public final class CardValueBinding implements ViewBinding {
    private static int WakelockPlusApiCompanionExternalSyntheticLambda1 = 0;
    private static int WakelockPlusApiCompanioncodec2 = 1;
    public final ViewFlipper ArtificialStackFrames;
    public final AppCompatImageView ColorUtils;
    public final SomaTextView ColorUtilsCompanion;
    public final AppCompatImageView FlutterError;
    public final SomaTextView IsEnabledMessage;
    public final SomaTextView IsEnabledMessageCompanion;
    public final SomaTextView Messages_gKt;
    public final AppCompatImageView ToggleMessage;
    public final SomaTextView ToggleMessageCompanion;
    public final LinkText WakelockPlusApi;
    public final SomaTextView WakelockPlusApiCompanion;
    private final CardView WakelockPlusApiCompanionExternalSyntheticLambda0;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 27;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        if (i2 % 2 != 0) {
            return ColorUtilsCompanion();
        }
        ColorUtilsCompanion();
        throw null;
    }

    private CardValueBinding(CardView cardView, SomaTextView somaTextView, AppCompatImageView appCompatImageView, SomaTextView somaTextView2, SomaTextView somaTextView3, AppCompatImageView appCompatImageView2, SomaTextView somaTextView4, AppCompatImageView appCompatImageView3, LinkText linkText, SomaTextView somaTextView5, SomaTextView somaTextView6, ViewFlipper viewFlipper) {
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = cardView;
        this.IsEnabledMessageCompanion = somaTextView;
        this.FlutterError = appCompatImageView;
        this.IsEnabledMessage = somaTextView2;
        this.ColorUtilsCompanion = somaTextView3;
        this.ColorUtils = appCompatImageView2;
        this.WakelockPlusApiCompanion = somaTextView4;
        this.ToggleMessage = appCompatImageView3;
        this.WakelockPlusApi = linkText;
        this.ToggleMessageCompanion = somaTextView5;
        this.Messages_gKt = somaTextView6;
        this.ArtificialStackFrames = viewFlipper;
    }

    public static CardValueBinding IsEnabledMessageCompanion(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 125;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        View viewInflate = i2 % 2 == 0 ? layoutInflater.inflate(R.layout.ToggleMessageCompanion, viewGroup, true) : layoutInflater.inflate(R.layout.ToggleMessageCompanion, viewGroup, false);
        viewGroup.addView(viewInflate);
        CardValueBinding cardValueBindingIsEnabledMessage = IsEnabledMessage(viewInflate);
        int i3 = WakelockPlusApiCompanioncodec2 + 41;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i3 % 128;
        int i4 = i3 % 2;
        return cardValueBindingIsEnabledMessage;
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x00c1, code lost:
    
        if (r1 != null) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00cc, code lost:
    
        if (r1 != null) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00d9, code lost:
    
        return new br.com.xpinc.stock.widget.databinding.CardValueBinding((androidx.cardview.widget.CardView) r17, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r1);
     */
    /* JADX WARN: Removed duplicated region for block: B:27:0x009e A[PHI: r3
      0x009e: PHI (r3v14 com.xpinc.soma.typography.SomaTextView) = (r3v13 com.xpinc.soma.typography.SomaTextView), (r3v20 com.xpinc.soma.typography.SomaTextView) binds: [B:26:0x009c, B:23:0x0091] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static br.com.xpinc.stock.widget.databinding.CardValueBinding IsEnabledMessage(android.view.View r17) {
        /*
            Method dump skipped, instruction units count: 248
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.widget.databinding.CardValueBinding.IsEnabledMessage(android.view.View):br.com.xpinc.stock.widget.databinding.CardValueBinding");
    }

    private CardView ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2;
        int i3 = i2 + 9;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i3 % 128;
        int i4 = i3 % 2;
        CardView cardView = this.WakelockPlusApiCompanionExternalSyntheticLambda0;
        int i5 = i2 + 15;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i5 % 128;
        int i6 = i5 % 2;
        return cardView;
    }
}

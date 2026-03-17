package br.com.xpinc.mobile.soma.cards.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.cardview.widget.CardView;
import androidx.viewbinding.ViewBinding;
import br.com.xpinc.mobile.soma.cards.R;
import com.facebook.shimmer.ShimmerFrameLayout;

/* JADX INFO: loaded from: classes8.dex */
public final class SomaXpCardSkeletonBinding implements ViewBinding {
    private static int ICustomTabsCallbackDefault = 1;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda0;
    public final View ArtificialStackFrames;
    public final View ColorUtils;
    public final View ColorUtilsCompanion;
    public final View FlutterError;
    public final View IsEnabledMessage;
    public final View IsEnabledMessageCompanion;
    public final View Messages_gKt;
    public final View ToggleMessage;
    public final CardView ToggleMessageCompanion;
    public final View WakelockPlusApi;
    private final ShimmerFrameLayout WakelockPlusApiCodec;
    public final View WakelockPlusApiCompanion;
    public final View WakelockPlusApiCompanionExternalSyntheticLambda1;
    public final View WakelockPlusApiCompanioncodec2;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackDefault + 47;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        ShimmerFrameLayout shimmerFrameLayoutIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = ICustomTabsCallbackDefault + 95;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        if (i4 % 2 == 0) {
            return shimmerFrameLayoutIsEnabledMessageCompanion;
        }
        throw null;
    }

    private SomaXpCardSkeletonBinding(ShimmerFrameLayout shimmerFrameLayout, View view, View view2, View view3, View view4, View view5, View view6, View view7, View view8, CardView cardView, View view9, View view10, View view11, View view12) {
        this.WakelockPlusApiCodec = shimmerFrameLayout;
        this.IsEnabledMessageCompanion = view;
        this.IsEnabledMessage = view2;
        this.ColorUtilsCompanion = view3;
        this.ColorUtils = view4;
        this.FlutterError = view5;
        this.WakelockPlusApi = view6;
        this.Messages_gKt = view7;
        this.WakelockPlusApiCompanion = view8;
        this.ToggleMessageCompanion = cardView;
        this.ToggleMessage = view9;
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = view10;
        this.ArtificialStackFrames = view11;
        this.WakelockPlusApiCompanioncodec2 = view12;
    }

    public static SomaXpCardSkeletonBinding ColorUtilsCompanion(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackDefault + 89;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        View viewInflate = layoutInflater.inflate(R.layout.ToggleMessageCompanion, viewGroup, false);
        viewGroup.addView(viewInflate);
        SomaXpCardSkeletonBinding somaXpCardSkeletonBindingColorUtils = ColorUtils(viewInflate);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 57;
        ICustomTabsCallbackDefault = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 8 / 0;
        }
        return somaXpCardSkeletonBindingColorUtils;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x006e A[PHI: r3
      0x006e: PHI (r3v4 android.view.View) = (r3v3 android.view.View), (r3v13 android.view.View) binds: [B:22:0x006c, B:19:0x0063] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00b5 A[PHI: r3
      0x00b5: PHI (r3v9 android.view.View) = (r3v8 android.view.View), (r3v12 android.view.View) binds: [B:37:0x00b3, B:34:0x00aa] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static br.com.xpinc.mobile.soma.cards.databinding.SomaXpCardSkeletonBinding ColorUtils(android.view.View r18) {
        /*
            Method dump skipped, instruction units count: 240
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.mobile.soma.cards.databinding.SomaXpCardSkeletonBinding.ColorUtils(android.view.View):br.com.xpinc.mobile.soma.cards.databinding.SomaXpCardSkeletonBinding");
    }

    private ShimmerFrameLayout IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 103;
        ICustomTabsCallbackDefault = i2 % 128;
        int i3 = i2 % 2;
        ShimmerFrameLayout shimmerFrameLayout = this.WakelockPlusApiCodec;
        if (i3 == 0) {
            int i4 = 69 / 0;
        }
        return shimmerFrameLayout;
    }
}

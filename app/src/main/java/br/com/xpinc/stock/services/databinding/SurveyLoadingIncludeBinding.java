package br.com.xpinc.stock.services.databinding;

import android.view.View;
import androidx.viewbinding.ViewBinding;
import br.com.xpinc.stock.widget.xpviewcomponents.shimmer.ShimmerFrameLayout;

/* JADX INFO: loaded from: classes4.dex */
public final class SurveyLoadingIncludeBinding implements ViewBinding {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessageCompanion;
    private final ShimmerFrameLayout ColorUtils;
    public final ShimmerFrameLayout IsEnabledMessage;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 53;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        ShimmerFrameLayout shimmerFrameLayoutIsEnabledMessage = IsEnabledMessage();
        int i4 = IsEnabledMessageCompanion + 113;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return shimmerFrameLayoutIsEnabledMessage;
    }

    private SurveyLoadingIncludeBinding(ShimmerFrameLayout shimmerFrameLayout, ShimmerFrameLayout shimmerFrameLayout2) {
        this.ColorUtils = shimmerFrameLayout;
        this.IsEnabledMessage = shimmerFrameLayout2;
    }

    public static SurveyLoadingIncludeBinding ColorUtils(View view) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 31;
        ColorUtilsCompanion = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            obj.hashCode();
            throw null;
        }
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        ShimmerFrameLayout shimmerFrameLayout = (ShimmerFrameLayout) view;
        SurveyLoadingIncludeBinding surveyLoadingIncludeBinding = new SurveyLoadingIncludeBinding(shimmerFrameLayout, shimmerFrameLayout);
        int i3 = IsEnabledMessageCompanion + 21;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            return surveyLoadingIncludeBinding;
        }
        obj.hashCode();
        throw null;
    }

    private ShimmerFrameLayout IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 59;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        ShimmerFrameLayout shimmerFrameLayout = this.ColorUtils;
        int i5 = i3 + 75;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return shimmerFrameLayout;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}

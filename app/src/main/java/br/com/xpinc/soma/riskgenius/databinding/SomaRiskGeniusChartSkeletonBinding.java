package br.com.xpinc.soma.riskgenius.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import br.com.xpinc.soma.riskgenius.R;
import com.facebook.shimmer.ShimmerFrameLayout;

/* JADX INFO: loaded from: classes2.dex */
public final class SomaRiskGeniusChartSkeletonBinding implements ViewBinding {
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    public final View ColorUtils;
    private final ShimmerFrameLayout FlutterError;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 123;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return IsEnabledMessage();
        }
        IsEnabledMessage();
        throw null;
    }

    private SomaRiskGeniusChartSkeletonBinding(ShimmerFrameLayout shimmerFrameLayout, View view) {
        this.FlutterError = shimmerFrameLayout;
        this.ColorUtils = view;
    }

    public static SomaRiskGeniusChartSkeletonBinding IsEnabledMessage(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 117;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        View viewInflate = layoutInflater.inflate(R.layout.FlutterError, viewGroup, false);
        viewGroup.addView(viewInflate);
        SomaRiskGeniusChartSkeletonBinding somaRiskGeniusChartSkeletonBindingColorUtilsCompanion = ColorUtilsCompanion(viewInflate);
        int i4 = IsEnabledMessage + 31;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return somaRiskGeniusChartSkeletonBindingColorUtilsCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static SomaRiskGeniusChartSkeletonBinding ColorUtilsCompanion(View view) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 31;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        int i4 = R.id.ColorUtilsCompanion;
        View viewFindChildViewById = ViewBindings.findChildViewById(view, i4);
        if (viewFindChildViewById != null) {
            SomaRiskGeniusChartSkeletonBinding somaRiskGeniusChartSkeletonBinding = new SomaRiskGeniusChartSkeletonBinding((ShimmerFrameLayout) view, viewFindChildViewById);
            int i5 = IsEnabledMessageCompanion + 25;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            return somaRiskGeniusChartSkeletonBinding;
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i4)));
    }

    public final ShimmerFrameLayout IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 11;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.FlutterError;
        }
        throw null;
    }
}

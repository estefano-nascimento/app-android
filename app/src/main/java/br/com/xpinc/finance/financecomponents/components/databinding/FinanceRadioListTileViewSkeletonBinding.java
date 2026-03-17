package br.com.xpinc.finance.financecomponents.components.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import br.com.xpinc.finance.financecomponents.components.R;
import com.facebook.shimmer.ShimmerFrameLayout;

/* JADX INFO: loaded from: classes7.dex */
public final class FinanceRadioListTileViewSkeletonBinding implements ViewBinding {
    private static int IsEnabledMessage = 0;
    private static int ToggleMessageCompanion = 1;
    public final View ColorUtils;
    public final View ColorUtilsCompanion;
    public final View FlutterError;
    private final ShimmerFrameLayout IsEnabledMessageCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 77;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        ShimmerFrameLayout shimmerFrameLayoutIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = IsEnabledMessage + 33;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return shimmerFrameLayoutIsEnabledMessageCompanion;
    }

    private FinanceRadioListTileViewSkeletonBinding(ShimmerFrameLayout shimmerFrameLayout, View view, View view2, View view3) {
        this.IsEnabledMessageCompanion = shimmerFrameLayout;
        this.ColorUtilsCompanion = view;
        this.ColorUtils = view2;
        this.FlutterError = view3;
    }

    public static FinanceRadioListTileViewSkeletonBinding ColorUtils(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 25;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        View viewInflate = layoutInflater.inflate(R.layout.FlutterError, viewGroup, false);
        viewGroup.addView(viewInflate);
        return FlutterError(viewInflate);
    }

    private static FinanceRadioListTileViewSkeletonBinding FlutterError(View view) {
        View viewFindChildViewById;
        int i = 2 % 2;
        int i2 = R.id.IsEnabledMessage;
        View viewFindChildViewById2 = ViewBindings.findChildViewById(view, i2);
        if (viewFindChildViewById2 != null) {
            int i3 = ToggleMessageCompanion + 61;
            IsEnabledMessage = i3 % 128;
            Object obj = null;
            if (i3 % 2 == 0) {
                i2 = R.id.ColorUtils;
                View viewFindChildViewById3 = ViewBindings.findChildViewById(view, i2);
                if (viewFindChildViewById3 != null && (viewFindChildViewById = ViewBindings.findChildViewById(view, (i2 = R.id.Messages_gKt))) != null) {
                    FinanceRadioListTileViewSkeletonBinding financeRadioListTileViewSkeletonBinding = new FinanceRadioListTileViewSkeletonBinding((ShimmerFrameLayout) view, viewFindChildViewById2, viewFindChildViewById3, viewFindChildViewById);
                    int i4 = IsEnabledMessage + 33;
                    ToggleMessageCompanion = i4 % 128;
                    if (i4 % 2 != 0) {
                        return financeRadioListTileViewSkeletonBinding;
                    }
                    throw null;
                }
            } else {
                ViewBindings.findChildViewById(view, R.id.ColorUtils);
                obj.hashCode();
                throw null;
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    public final ShimmerFrameLayout IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 67;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        ShimmerFrameLayout shimmerFrameLayout = this.IsEnabledMessageCompanion;
        int i5 = i3 + 17;
        ToggleMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return shimmerFrameLayout;
    }
}

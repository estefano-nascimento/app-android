package br.com.xpinc.mobile.soma.xpComponents.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.viewbinding.ViewBinding;
import br.com.xpinc.mobile.soma.xpComponents.R;
import com.facebook.shimmer.ShimmerFrameLayout;

/* JADX INFO: loaded from: classes8.dex */
public final class ListAdapterHeaderSkeletonBinding implements ViewBinding {
    private static int ColorUtils = 0;
    private static int IsEnabledMessage = 1;
    private final ShimmerFrameLayout ColorUtilsCompanion;
    public final ShimmerFrameLayout FlutterError;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = ColorUtils + 93;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        ShimmerFrameLayout shimmerFrameLayoutIsEnabledMessage = IsEnabledMessage();
        int i4 = ColorUtils + 95;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return shimmerFrameLayoutIsEnabledMessage;
    }

    private ListAdapterHeaderSkeletonBinding(ShimmerFrameLayout shimmerFrameLayout, ShimmerFrameLayout shimmerFrameLayout2) {
        this.ColorUtilsCompanion = shimmerFrameLayout;
        this.FlutterError = shimmerFrameLayout2;
    }

    public static ListAdapterHeaderSkeletonBinding FlutterError(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 85;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        View viewInflate = layoutInflater.inflate(R.layout.FlutterError, viewGroup, false);
        viewGroup.addView(viewInflate);
        ListAdapterHeaderSkeletonBinding listAdapterHeaderSkeletonBindingIsEnabledMessageCompanion = IsEnabledMessageCompanion(viewInflate);
        int i4 = IsEnabledMessage + 97;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return listAdapterHeaderSkeletonBindingIsEnabledMessageCompanion;
    }

    private static ListAdapterHeaderSkeletonBinding IsEnabledMessageCompanion(View view) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 111;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        ShimmerFrameLayout shimmerFrameLayout = (ShimmerFrameLayout) view;
        ListAdapterHeaderSkeletonBinding listAdapterHeaderSkeletonBinding = new ListAdapterHeaderSkeletonBinding(shimmerFrameLayout, shimmerFrameLayout);
        int i4 = ColorUtils + 1;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return listAdapterHeaderSkeletonBinding;
    }

    public final ShimmerFrameLayout IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 41;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        ShimmerFrameLayout shimmerFrameLayout = this.ColorUtilsCompanion;
        int i5 = i3 + 41;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return shimmerFrameLayout;
    }
}

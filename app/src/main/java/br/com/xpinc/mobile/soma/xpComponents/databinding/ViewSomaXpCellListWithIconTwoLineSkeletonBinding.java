package br.com.xpinc.mobile.soma.xpComponents.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import br.com.xpinc.mobile.soma.xpComponents.R;
import com.facebook.shimmer.ShimmerFrameLayout;

/* JADX INFO: loaded from: classes3.dex */
public final class ViewSomaXpCellListWithIconTwoLineSkeletonBinding implements ViewBinding {
    private static int ColorUtils = 0;
    private static int ToggleMessageCompanion = 1;
    public final View ColorUtilsCompanion;
    private final ShimmerFrameLayout FlutterError;
    public final View IsEnabledMessage;
    public final View IsEnabledMessageCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 7;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        ShimmerFrameLayout shimmerFrameLayoutIsEnabledMessage = IsEnabledMessage();
        int i4 = ToggleMessageCompanion + 19;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return shimmerFrameLayoutIsEnabledMessage;
    }

    private ViewSomaXpCellListWithIconTwoLineSkeletonBinding(ShimmerFrameLayout shimmerFrameLayout, View view, View view2, View view3) {
        this.FlutterError = shimmerFrameLayout;
        this.IsEnabledMessage = view;
        this.IsEnabledMessageCompanion = view2;
        this.ColorUtilsCompanion = view3;
    }

    public static ViewSomaXpCellListWithIconTwoLineSkeletonBinding FlutterError(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 99;
        ColorUtils = i2 % 128;
        View viewInflate = i2 % 2 != 0 ? layoutInflater.inflate(R.layout.ICustomTabsCallbackStub, viewGroup, false) : layoutInflater.inflate(R.layout.ICustomTabsCallbackStub, viewGroup, false);
        viewGroup.addView(viewInflate);
        ViewSomaXpCellListWithIconTwoLineSkeletonBinding viewSomaXpCellListWithIconTwoLineSkeletonBindingFlutterError = FlutterError(viewInflate);
        int i3 = ColorUtils + 37;
        ToggleMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        return viewSomaXpCellListWithIconTwoLineSkeletonBindingFlutterError;
    }

    private static ViewSomaXpCellListWithIconTwoLineSkeletonBinding FlutterError(View view) {
        View viewFindChildViewById;
        View viewFindChildViewById2;
        int i = 2 % 2;
        int i2 = ColorUtils + 123;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = R.id.ICustomTabsService_Parcel;
            View viewFindChildViewById3 = ViewBindings.findChildViewById(view, i3);
            if (viewFindChildViewById3 != null && (viewFindChildViewById = ViewBindings.findChildViewById(view, (i3 = R.id.IEngagementSignalsCallbackStubProxy))) != null && (viewFindChildViewById2 = ViewBindings.findChildViewById(view, (i3 = R.id.IEngagementSignalsCallback_Parcel))) != null) {
                ViewSomaXpCellListWithIconTwoLineSkeletonBinding viewSomaXpCellListWithIconTwoLineSkeletonBinding = new ViewSomaXpCellListWithIconTwoLineSkeletonBinding((ShimmerFrameLayout) view, viewFindChildViewById3, viewFindChildViewById, viewFindChildViewById2);
                int i4 = ToggleMessageCompanion + 33;
                ColorUtils = i4 % 128;
                if (i4 % 2 != 0) {
                    int i5 = 41 / 0;
                }
                return viewSomaXpCellListWithIconTwoLineSkeletonBinding;
            }
            throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i3)));
        }
        ViewBindings.findChildViewById(view, R.id.ICustomTabsService_Parcel);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final ShimmerFrameLayout IsEnabledMessage() {
        ShimmerFrameLayout shimmerFrameLayout;
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion;
        int i3 = i2 + 111;
        ColorUtils = i3 % 128;
        if (i3 % 2 != 0) {
            shimmerFrameLayout = this.FlutterError;
            int i4 = 71 / 0;
        } else {
            shimmerFrameLayout = this.FlutterError;
        }
        int i5 = i2 + 55;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return shimmerFrameLayout;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}

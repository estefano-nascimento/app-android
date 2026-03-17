package br.com.xpinc.mobile.soma.xpComponents.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import br.com.xpinc.mobile.soma.xpComponents.R;
import com.facebook.shimmer.ShimmerFrameLayout;

/* JADX INFO: loaded from: classes8.dex */
public final class ListAdapterItemSkeletonBinding implements ViewBinding {
    private static int Messages_gKt = 1;
    private static int WakelockPlusApiCompanion;
    public final View ColorUtils;
    public final View ColorUtilsCompanion;
    public final View FlutterError;
    public final ShimmerFrameLayout IsEnabledMessage;
    public final View IsEnabledMessageCompanion;
    private final ShimmerFrameLayout ToggleMessage;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        ShimmerFrameLayout shimmerFrameLayoutIsEnabledMessageCompanion;
        int i = 2 % 2;
        int i2 = Messages_gKt + 17;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            shimmerFrameLayoutIsEnabledMessageCompanion = IsEnabledMessageCompanion();
            int i3 = 93 / 0;
        } else {
            shimmerFrameLayoutIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        }
        int i4 = Messages_gKt + 35;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return shimmerFrameLayoutIsEnabledMessageCompanion;
        }
        throw null;
    }

    private ListAdapterItemSkeletonBinding(ShimmerFrameLayout shimmerFrameLayout, ShimmerFrameLayout shimmerFrameLayout2, View view, View view2, View view3, View view4) {
        this.ToggleMessage = shimmerFrameLayout;
        this.IsEnabledMessage = shimmerFrameLayout2;
        this.IsEnabledMessageCompanion = view;
        this.ColorUtils = view2;
        this.ColorUtilsCompanion = view3;
        this.FlutterError = view4;
    }

    public static ListAdapterItemSkeletonBinding ColorUtilsCompanion(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 107;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        View viewInflate = layoutInflater.inflate(R.layout.ColorUtilsCompanion, viewGroup, false);
        viewGroup.addView(viewInflate);
        ListAdapterItemSkeletonBinding listAdapterItemSkeletonBindingIsEnabledMessage = IsEnabledMessage(viewInflate);
        int i4 = Messages_gKt + 73;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return listAdapterItemSkeletonBindingIsEnabledMessage;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static ListAdapterItemSkeletonBinding IsEnabledMessage(View view) {
        View viewFindChildViewById;
        View viewFindChildViewById2;
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 55;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        ShimmerFrameLayout shimmerFrameLayout = (ShimmerFrameLayout) view;
        int i4 = R.id.ICustomTabsCallbackStub;
        View viewFindChildViewById3 = ViewBindings.findChildViewById(view, i4);
        if (viewFindChildViewById3 != null && (viewFindChildViewById = ViewBindings.findChildViewById(view, (i4 = R.id.ICustomTabsServiceStub))) != null && (viewFindChildViewById2 = ViewBindings.findChildViewById(view, (i4 = R.id.ITrustedWebActivityCallback))) != null) {
            int i5 = WakelockPlusApiCompanion + 125;
            Messages_gKt = i5 % 128;
            if (i5 % 2 != 0) {
                i4 = R.id.read;
                View viewFindChildViewById4 = ViewBindings.findChildViewById(view, i4);
                if (viewFindChildViewById4 != null) {
                    return new ListAdapterItemSkeletonBinding(shimmerFrameLayout, shimmerFrameLayout, viewFindChildViewById3, viewFindChildViewById, viewFindChildViewById2, viewFindChildViewById4);
                }
            } else {
                ViewBindings.findChildViewById(view, R.id.read);
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i4)));
    }

    public final ShimmerFrameLayout IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 45;
        int i3 = i2 % 128;
        WakelockPlusApiCompanion = i3;
        int i4 = i2 % 2;
        ShimmerFrameLayout shimmerFrameLayout = this.ToggleMessage;
        int i5 = i3 + 67;
        Messages_gKt = i5 % 128;
        int i6 = i5 % 2;
        return shimmerFrameLayout;
    }
}

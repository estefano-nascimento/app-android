package br.com.xpinc.financecomponenents.databinding;

import android.view.View;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import br.com.xpinc.financecomponenents.R;
import com.facebook.shimmer.ShimmerFrameLayout;

/* JADX INFO: loaded from: classes3.dex */
public final class SkeletonHomeBinding implements ViewBinding {
    private static int Messages_gKt = 0;
    private static int WakelockPlusApiCompanion = 1;
    public final View ColorUtils;
    public final View ColorUtilsCompanion;
    public final SkeletonSomaXpCellListWithIconTwoLineDefaultBinding FlutterError;
    public final View IsEnabledMessage;
    public final View IsEnabledMessageCompanion;
    public final View ToggleMessageCompanion;
    private final ShimmerFrameLayout WakelockPlusApi;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 125;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            return ColorUtilsCompanion();
        }
        ColorUtilsCompanion();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private SkeletonHomeBinding(ShimmerFrameLayout shimmerFrameLayout, SkeletonSomaXpCellListWithIconTwoLineDefaultBinding skeletonSomaXpCellListWithIconTwoLineDefaultBinding, View view, View view2, View view3, View view4, View view5) {
        this.WakelockPlusApi = shimmerFrameLayout;
        this.FlutterError = skeletonSomaXpCellListWithIconTwoLineDefaultBinding;
        this.ColorUtils = view;
        this.ColorUtilsCompanion = view2;
        this.IsEnabledMessageCompanion = view3;
        this.IsEnabledMessage = view4;
        this.ToggleMessageCompanion = view5;
    }

    public static SkeletonHomeBinding ColorUtilsCompanion(View view) {
        View viewFindChildViewById;
        View viewFindChildViewById2;
        int i = 2 % 2;
        int i2 = R.id.ITrustedWebActivityCallbackStub;
        View viewFindChildViewById3 = ViewBindings.findChildViewById(view, i2);
        if (viewFindChildViewById3 != null) {
            int i3 = WakelockPlusApiCompanion + 45;
            Messages_gKt = i3 % 128;
            Object obj = null;
            if (i3 % 2 != 0) {
                SkeletonSomaXpCellListWithIconTwoLineDefaultBinding.IsEnabledMessage(viewFindChildViewById3);
                ViewBindings.findChildViewById(view, R.id.MediaBrowserCompatApi21Impl);
                throw null;
            }
            SkeletonSomaXpCellListWithIconTwoLineDefaultBinding skeletonSomaXpCellListWithIconTwoLineDefaultBindingIsEnabledMessage = SkeletonSomaXpCellListWithIconTwoLineDefaultBinding.IsEnabledMessage(viewFindChildViewById3);
            i2 = R.id.MediaBrowserCompatApi21Impl;
            View viewFindChildViewById4 = ViewBindings.findChildViewById(view, i2);
            if (viewFindChildViewById4 != null && (viewFindChildViewById = ViewBindings.findChildViewById(view, (i2 = R.id.MediaControllerCompatCallbackMessageHandler))) != null && (viewFindChildViewById2 = ViewBindings.findChildViewById(view, (i2 = R.id.MediaControllerCompatTransportControls))) != null) {
                int i4 = WakelockPlusApiCompanion + 7;
                Messages_gKt = i4 % 128;
                if (i4 % 2 != 0) {
                    ViewBindings.findChildViewById(view, R.id.MediaControllerCompatMediaControllerImplApi29);
                    obj.hashCode();
                    throw null;
                }
                i2 = R.id.MediaControllerCompatMediaControllerImplApi29;
                View viewFindChildViewById5 = ViewBindings.findChildViewById(view, i2);
                if (viewFindChildViewById5 != null) {
                    int i5 = WakelockPlusApiCompanion + 39;
                    Messages_gKt = i5 % 128;
                    if (i5 % 2 != 0) {
                        ViewBindings.findChildViewById(view, R.id.MediaControllerCompatMediaControllerImplBase);
                        throw null;
                    }
                    i2 = R.id.MediaControllerCompatMediaControllerImplBase;
                    View viewFindChildViewById6 = ViewBindings.findChildViewById(view, i2);
                    if (viewFindChildViewById6 != null) {
                        SkeletonHomeBinding skeletonHomeBinding = new SkeletonHomeBinding((ShimmerFrameLayout) view, skeletonSomaXpCellListWithIconTwoLineDefaultBindingIsEnabledMessage, viewFindChildViewById4, viewFindChildViewById, viewFindChildViewById2, viewFindChildViewById5, viewFindChildViewById6);
                        int i6 = WakelockPlusApiCompanion + 19;
                        Messages_gKt = i6 % 128;
                        if (i6 % 2 == 0) {
                            return skeletonHomeBinding;
                        }
                        obj.hashCode();
                        throw null;
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    private ShimmerFrameLayout ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = Messages_gKt;
        int i3 = i2 + 15;
        WakelockPlusApiCompanion = i3 % 128;
        int i4 = i3 % 2;
        ShimmerFrameLayout shimmerFrameLayout = this.WakelockPlusApi;
        int i5 = i2 + 11;
        WakelockPlusApiCompanion = i5 % 128;
        int i6 = i5 % 2;
        return shimmerFrameLayout;
    }
}

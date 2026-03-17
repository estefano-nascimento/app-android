package br.com.xpinc.finance.activation.databinding;

import android.view.View;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import br.com.xpinc.finance.activation.R;
import com.facebook.shimmer.ShimmerFrameLayout;

/* JADX INFO: loaded from: classes3.dex */
public final class ActivityDigitalAccountActivationSkeletonBinding implements ViewBinding {
    private static int WakelockPlusApiCodec = 1;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda1;
    private final ShimmerFrameLayout ArtificialStackFrames;
    public final View ColorUtils;
    public final View ColorUtilsCompanion;
    public final View FlutterError;
    public final View IsEnabledMessage;
    public final View IsEnabledMessageCompanion;
    public final View Messages_gKt;
    public final View ToggleMessage;
    public final View ToggleMessageCompanion;
    public final View WakelockPlusApi;
    public final View WakelockPlusApiCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 67;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        if (i2 % 2 == 0) {
            return ColorUtilsCompanion();
        }
        ColorUtilsCompanion();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private ActivityDigitalAccountActivationSkeletonBinding(ShimmerFrameLayout shimmerFrameLayout, View view, View view2, View view3, View view4, View view5, View view6, View view7, View view8, View view9, View view10) {
        this.ArtificialStackFrames = shimmerFrameLayout;
        this.ColorUtils = view;
        this.FlutterError = view2;
        this.ColorUtilsCompanion = view3;
        this.IsEnabledMessageCompanion = view4;
        this.IsEnabledMessage = view5;
        this.ToggleMessageCompanion = view6;
        this.Messages_gKt = view7;
        this.WakelockPlusApiCompanion = view8;
        this.WakelockPlusApi = view9;
        this.ToggleMessage = view10;
    }

    public static ActivityDigitalAccountActivationSkeletonBinding IsEnabledMessage(View view) {
        View viewFindChildViewById;
        View viewFindChildViewById2;
        View viewFindChildViewById3;
        View viewFindChildViewById4;
        View viewFindChildViewById5;
        View viewFindChildViewById6;
        View viewFindChildViewById7;
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 33;
        WakelockPlusApiCodec = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            int i3 = R.id.ColorUtils;
            View viewFindChildViewById8 = ViewBindings.findChildViewById(view, i3);
            if (viewFindChildViewById8 != null && (viewFindChildViewById = ViewBindings.findChildViewById(view, (i3 = R.id.ToggleMessageCompanion))) != null && (viewFindChildViewById2 = ViewBindings.findChildViewById(view, (i3 = R.id.Messages_gKt))) != null) {
                int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 41;
                WakelockPlusApiCodec = i4 % 128;
                if (i4 % 2 != 0) {
                    i3 = R.id.WakelockPlusApi;
                    View viewFindChildViewById9 = ViewBindings.findChildViewById(view, i3);
                    if (viewFindChildViewById9 != null && (viewFindChildViewById3 = ViewBindings.findChildViewById(view, (i3 = R.id.WakelockPlusApiCompanion))) != null && (viewFindChildViewById4 = ViewBindings.findChildViewById(view, (i3 = R.id.ToggleMessage))) != null && (viewFindChildViewById5 = ViewBindings.findChildViewById(view, (i3 = R.id.ICustomTabsCallbackStub))) != null) {
                        int i5 = WakelockPlusApiCodec + 71;
                        WakelockPlusApiCompanionExternalSyntheticLambda1 = i5 % 128;
                        if (i5 % 2 == 0) {
                            i3 = R.id.ICustomTabsService;
                            View viewFindChildViewById10 = ViewBindings.findChildViewById(view, i3);
                            if (viewFindChildViewById10 != null && (viewFindChildViewById6 = ViewBindings.findChildViewById(view, (i3 = R.id.ICustomTabsCallback_Parcel))) != null && (viewFindChildViewById7 = ViewBindings.findChildViewById(view, (i3 = R.id.ICustomTabsCallbackStubProxy))) != null) {
                                return new ActivityDigitalAccountActivationSkeletonBinding((ShimmerFrameLayout) view, viewFindChildViewById8, viewFindChildViewById, viewFindChildViewById2, viewFindChildViewById9, viewFindChildViewById3, viewFindChildViewById4, viewFindChildViewById5, viewFindChildViewById10, viewFindChildViewById6, viewFindChildViewById7);
                            }
                        } else {
                            ViewBindings.findChildViewById(view, R.id.ICustomTabsService);
                            obj.hashCode();
                            throw null;
                        }
                    }
                } else {
                    ViewBindings.findChildViewById(view, R.id.WakelockPlusApi);
                    obj.hashCode();
                    throw null;
                }
            }
            throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i3)));
        }
        ViewBindings.findChildViewById(view, R.id.ColorUtils);
        throw null;
    }

    private ShimmerFrameLayout ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 71;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        ShimmerFrameLayout shimmerFrameLayout = this.ArtificialStackFrames;
        if (i3 != 0) {
            int i4 = 79 / 0;
        }
        return shimmerFrameLayout;
    }
}

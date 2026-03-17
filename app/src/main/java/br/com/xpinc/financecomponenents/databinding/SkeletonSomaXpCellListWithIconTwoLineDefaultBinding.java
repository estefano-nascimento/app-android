package br.com.xpinc.financecomponenents.databinding;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import br.com.xpinc.financecomponenents.R;

/* JADX INFO: loaded from: classes3.dex */
public final class SkeletonSomaXpCellListWithIconTwoLineDefaultBinding implements ViewBinding {
    private static int Messages_gKt = 1;
    private static int WakelockPlusApiCompanion;
    public final View ColorUtils;
    public final View ColorUtilsCompanion;
    public final View FlutterError;
    public final View IsEnabledMessage;
    private final ConstraintLayout IsEnabledMessageCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 9;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        ConstraintLayout constraintLayoutColorUtilsCompanion = ColorUtilsCompanion();
        int i4 = WakelockPlusApiCompanion + 67;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return constraintLayoutColorUtilsCompanion;
    }

    private SkeletonSomaXpCellListWithIconTwoLineDefaultBinding(ConstraintLayout constraintLayout, View view, View view2, View view3, View view4) {
        this.IsEnabledMessageCompanion = constraintLayout;
        this.ColorUtils = view;
        this.FlutterError = view2;
        this.IsEnabledMessage = view3;
        this.ColorUtilsCompanion = view4;
    }

    public static SkeletonSomaXpCellListWithIconTwoLineDefaultBinding IsEnabledMessage(View view) {
        View viewFindChildViewById;
        View viewFindChildViewById2;
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 1;
        Messages_gKt = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            int i3 = R.id.MediaBrowserCompatApi21Impl;
            View viewFindChildViewById3 = ViewBindings.findChildViewById(view, i3);
            if (viewFindChildViewById3 != null && (viewFindChildViewById = ViewBindings.findChildViewById(view, (i3 = R.id.MediaControllerCompatCallbackMessageHandler))) != null && (viewFindChildViewById2 = ViewBindings.findChildViewById(view, (i3 = R.id.MediaControllerCompatTransportControlsApi21))) != null) {
                int i4 = Messages_gKt + 97;
                WakelockPlusApiCompanion = i4 % 128;
                if (i4 % 2 == 0) {
                    i3 = R.id.MediaControllerCompatPlaybackInfo;
                    View viewFindChildViewById4 = ViewBindings.findChildViewById(view, i3);
                    if (viewFindChildViewById4 != null) {
                        return new SkeletonSomaXpCellListWithIconTwoLineDefaultBinding((ConstraintLayout) view, viewFindChildViewById3, viewFindChildViewById, viewFindChildViewById2, viewFindChildViewById4);
                    }
                } else {
                    ViewBindings.findChildViewById(view, R.id.MediaControllerCompatPlaybackInfo);
                    throw null;
                }
            }
            throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i3)));
        }
        ViewBindings.findChildViewById(view, R.id.MediaBrowserCompatApi21Impl);
        obj.hashCode();
        throw null;
    }

    private ConstraintLayout ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion;
        int i3 = i2 + 35;
        Messages_gKt = i3 % 128;
        int i4 = i3 % 2;
        ConstraintLayout constraintLayout = this.IsEnabledMessageCompanion;
        int i5 = i2 + 77;
        Messages_gKt = i5 % 128;
        if (i5 % 2 != 0) {
            return constraintLayout;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}

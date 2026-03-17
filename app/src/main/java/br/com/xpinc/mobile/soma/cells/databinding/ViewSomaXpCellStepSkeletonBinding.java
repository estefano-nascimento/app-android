package br.com.xpinc.mobile.soma.cells.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.constraintlayout.widget.Guideline;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import br.com.xpinc.mobile.soma.cells.R;
import com.facebook.shimmer.ShimmerFrameLayout;

/* JADX INFO: loaded from: classes2.dex */
public final class ViewSomaXpCellStepSkeletonBinding implements ViewBinding {
    private static int ToggleMessage = 1;
    private static int WakelockPlusApiCompanion;
    public final View ColorUtils;
    private final ShimmerFrameLayout ColorUtilsCompanion;
    public final ImageView FlutterError;
    public final View IsEnabledMessage;
    public final Guideline IsEnabledMessageCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 35;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        ShimmerFrameLayout shimmerFrameLayoutIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        if (i3 != 0) {
            int i4 = 50 / 0;
        }
        return shimmerFrameLayoutIsEnabledMessageCompanion;
    }

    private ViewSomaXpCellStepSkeletonBinding(ShimmerFrameLayout shimmerFrameLayout, ImageView imageView, View view, View view2, Guideline guideline) {
        this.ColorUtilsCompanion = shimmerFrameLayout;
        this.FlutterError = imageView;
        this.ColorUtils = view;
        this.IsEnabledMessage = view2;
        this.IsEnabledMessageCompanion = guideline;
    }

    public static ViewSomaXpCellStepSkeletonBinding ColorUtils(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 121;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        View viewInflate = layoutInflater.inflate(R.layout.ToggleMessage, viewGroup, false);
        viewGroup.addView(viewInflate);
        return FlutterError(viewInflate);
    }

    private static ViewSomaXpCellStepSkeletonBinding FlutterError(View view) {
        int i = 2 % 2;
        int i2 = R.id.ICustomTabsServiceStubProxy;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i2);
        if (imageView != null) {
            int i3 = ToggleMessage + 19;
            WakelockPlusApiCompanion = i3 % 128;
            if (i3 % 2 != 0) {
                ViewBindings.findChildViewById(view, R.id.IPostMessageService);
                throw null;
            }
            i2 = R.id.IPostMessageService;
            View viewFindChildViewById = ViewBindings.findChildViewById(view, i2);
            if (viewFindChildViewById != null) {
                int i4 = WakelockPlusApiCompanion + 55;
                ToggleMessage = i4 % 128;
                int i5 = i4 % 2;
                i2 = R.id.IPostMessageServiceDefault;
                View viewFindChildViewById2 = ViewBindings.findChildViewById(view, i2);
                if (viewFindChildViewById2 != null) {
                    i2 = R.id.ITrustedWebActivityCallback_Parcel;
                    Guideline guideline = (Guideline) ViewBindings.findChildViewById(view, i2);
                    if (guideline != null) {
                        return new ViewSomaXpCellStepSkeletonBinding((ShimmerFrameLayout) view, imageView, viewFindChildViewById, viewFindChildViewById2, guideline);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    public final ShimmerFrameLayout IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 65;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        ShimmerFrameLayout shimmerFrameLayout = this.ColorUtilsCompanion;
        if (i3 != 0) {
            int i4 = 23 / 0;
        }
        return shimmerFrameLayout;
    }
}

package br.com.xpinc.global.quickaccess.databinding;

import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import br.com.xpinc.global.quickaccess.R;
import com.facebook.shimmer.ShimmerFrameLayout;

/* JADX INFO: loaded from: classes3.dex */
public final class LayoutQuickAccessSkeletonBinding implements ViewBinding {
    public static int ColorUtils = 0;
    public static int ColorUtilsCompanion = 0;
    private static int WakelockPlusApi = 1;
    private static int WakelockPlusApiCompanion;
    public final LinearLayout FlutterError;
    public final AppCompatImageView IsEnabledMessage;
    public final View IsEnabledMessageCompanion;
    private final ShimmerFrameLayout ToggleMessageCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 73;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        ShimmerFrameLayout shimmerFrameLayoutIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = WakelockPlusApiCompanion + 71;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 != 0) {
            return shimmerFrameLayoutIsEnabledMessageCompanion;
        }
        throw null;
    }

    private LayoutQuickAccessSkeletonBinding(ShimmerFrameLayout shimmerFrameLayout, LinearLayout linearLayout, AppCompatImageView appCompatImageView, View view) {
        this.ToggleMessageCompanion = shimmerFrameLayout;
        this.FlutterError = linearLayout;
        this.IsEnabledMessage = appCompatImageView;
        this.IsEnabledMessageCompanion = view;
    }

    public static LayoutQuickAccessSkeletonBinding IsEnabledMessageCompanion(View view) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 83;
        WakelockPlusApiCompanion = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            int i3 = R.id.IsEnabledMessage;
            LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i3);
            if (linearLayout != null) {
                i3 = R.id.Messages_gKt;
                AppCompatImageView appCompatImageView = (AppCompatImageView) ViewBindings.findChildViewById(view, i3);
                if (appCompatImageView != null) {
                    int i4 = WakelockPlusApi + 61;
                    WakelockPlusApiCompanion = i4 % 128;
                    if (i4 % 2 == 0) {
                        i3 = R.id.ToggleMessage;
                        View viewFindChildViewById = ViewBindings.findChildViewById(view, i3);
                        if (viewFindChildViewById != null) {
                            return new LayoutQuickAccessSkeletonBinding((ShimmerFrameLayout) view, linearLayout, appCompatImageView, viewFindChildViewById);
                        }
                    } else {
                        ViewBindings.findChildViewById(view, R.id.ToggleMessage);
                        obj.hashCode();
                        throw null;
                    }
                }
            }
            throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i3)));
        }
        throw null;
    }

    public static int FlutterError() {
        int i = ColorUtils;
        int i2 = i % 8480424;
        ColorUtils = i + 1;
        if (i2 != 0) {
            return ColorUtilsCompanion;
        }
        int i3 = ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getResources().getConfiguration().smallestScreenWidthDp;
        ColorUtilsCompanion = i3;
        return i3;
    }

    private ShimmerFrameLayout IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 15;
        int i3 = i2 % 128;
        WakelockPlusApiCompanion = i3;
        int i4 = i2 % 2;
        ShimmerFrameLayout shimmerFrameLayout = this.ToggleMessageCompanion;
        int i5 = i3 + 95;
        WakelockPlusApi = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 31 / 0;
        }
        return shimmerFrameLayout;
    }
}

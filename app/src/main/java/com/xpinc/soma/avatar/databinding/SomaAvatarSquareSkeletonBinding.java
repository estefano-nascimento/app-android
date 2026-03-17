package com.xpinc.soma.avatar.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.cardview.widget.CardView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.facebook.shimmer.ShimmerFrameLayout;
import com.xpinc.soma.avatar.R;

/* JADX INFO: loaded from: classes10.dex */
public final class SomaAvatarSquareSkeletonBinding implements ViewBinding {
    public final CardView ColorUtils;
    public final ShimmerFrameLayout ColorUtilsCompanion;
    public final LinearLayout FlutterError;
    public final CardView IsEnabledMessage;
    private final ShimmerFrameLayout IsEnabledMessageCompanion;

    private SomaAvatarSquareSkeletonBinding(ShimmerFrameLayout shimmerFrameLayout, ShimmerFrameLayout shimmerFrameLayout2, LinearLayout linearLayout, CardView cardView, CardView cardView2) {
        this.IsEnabledMessageCompanion = shimmerFrameLayout;
        this.ColorUtilsCompanion = shimmerFrameLayout2;
        this.FlutterError = linearLayout;
        this.IsEnabledMessage = cardView;
        this.ColorUtils = cardView2;
    }

    public static SomaAvatarSquareSkeletonBinding IsEnabledMessage(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        View viewInflate = layoutInflater.inflate(R.layout.IsEnabledMessageCompanion, viewGroup, false);
        viewGroup.addView(viewInflate);
        ShimmerFrameLayout shimmerFrameLayout = (ShimmerFrameLayout) viewInflate;
        int i = R.id.ToggleMessageCompanion;
        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(viewInflate, i);
        if (linearLayout != null) {
            i = R.id.WakelockPlusApiCompanion;
            CardView cardView = (CardView) ViewBindings.findChildViewById(viewInflate, i);
            if (cardView != null) {
                i = R.id.WakelockPlusApi;
                CardView cardView2 = (CardView) ViewBindings.findChildViewById(viewInflate, i);
                if (cardView2 != null) {
                    return new SomaAvatarSquareSkeletonBinding(shimmerFrameLayout, shimmerFrameLayout, linearLayout, cardView, cardView2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i)));
    }

    @Override // androidx.viewbinding.ViewBinding
    public final /* bridge */ /* synthetic */ View getRoot() {
        return this.IsEnabledMessageCompanion;
    }
}

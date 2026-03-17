package br.com.xpinc.soma.riskgenius.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import br.com.xpinc.soma.riskgenius.R;
import com.facebook.shimmer.ShimmerFrameLayout;

/* JADX INFO: loaded from: classes3.dex */
public final class SomaCardRiskSkeletonBinding implements ViewBinding {
    private static int CoroutineDebuggingKt = 1;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda0;
    public final View ArtificialStackFrames;
    public final View ColorUtils;
    public final View ColorUtilsCompanion;
    public final View FlutterError;
    public final ConstraintLayout IsEnabledMessage;
    public final ShimmerFrameLayout IsEnabledMessageCompanion;
    public final View Messages_gKt;
    public final View ToggleMessage;
    public final View ToggleMessageCompanion;
    public final View WakelockPlusApi;
    public final View WakelockPlusApiCodec;
    public final View WakelockPlusApiCompanion;
    private final ShimmerFrameLayout WakelockPlusApiCompanionExternalSyntheticLambda1;
    public final View WakelockPlusApiCompanioncodec2;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        ShimmerFrameLayout shimmerFrameLayoutIsEnabledMessage;
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 33;
        CoroutineDebuggingKt = i2 % 128;
        if (i2 % 2 == 0) {
            shimmerFrameLayoutIsEnabledMessage = IsEnabledMessage();
            int i3 = 5 / 0;
        } else {
            shimmerFrameLayoutIsEnabledMessage = IsEnabledMessage();
        }
        int i4 = CoroutineDebuggingKt + 109;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 66 / 0;
        }
        return shimmerFrameLayoutIsEnabledMessage;
    }

    private SomaCardRiskSkeletonBinding(ShimmerFrameLayout shimmerFrameLayout, ShimmerFrameLayout shimmerFrameLayout2, ConstraintLayout constraintLayout, View view, View view2, View view3, View view4, View view5, View view6, View view7, View view8, View view9, View view10, View view11) {
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = shimmerFrameLayout;
        this.IsEnabledMessageCompanion = shimmerFrameLayout2;
        this.IsEnabledMessage = constraintLayout;
        this.ColorUtils = view;
        this.FlutterError = view2;
        this.ColorUtilsCompanion = view3;
        this.WakelockPlusApi = view4;
        this.Messages_gKt = view5;
        this.WakelockPlusApiCompanion = view6;
        this.ToggleMessage = view7;
        this.ToggleMessageCompanion = view8;
        this.WakelockPlusApiCodec = view9;
        this.ArtificialStackFrames = view10;
        this.WakelockPlusApiCompanioncodec2 = view11;
    }

    public static SomaCardRiskSkeletonBinding IsEnabledMessage(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 41;
        CoroutineDebuggingKt = i2 % 128;
        int i3 = i2 % 2;
        View viewInflate = layoutInflater.inflate(R.layout.ColorUtils, viewGroup, false);
        viewGroup.addView(viewInflate);
        SomaCardRiskSkeletonBinding somaCardRiskSkeletonBindingIsEnabledMessage = IsEnabledMessage(viewInflate);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 11;
        CoroutineDebuggingKt = i4 % 128;
        int i5 = i4 % 2;
        return somaCardRiskSkeletonBindingIsEnabledMessage;
    }

    private static SomaCardRiskSkeletonBinding IsEnabledMessage(View view) {
        View viewFindChildViewById;
        View viewFindChildViewById2;
        View viewFindChildViewById3;
        View viewFindChildViewById4;
        View viewFindChildViewById5;
        View viewFindChildViewById6;
        View viewFindChildViewById7;
        View viewFindChildViewById8;
        int i = 2 % 2;
        ShimmerFrameLayout shimmerFrameLayout = (ShimmerFrameLayout) view;
        int i2 = R.id.IPostMessageService;
        ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(view, i2);
        if (constraintLayout != null) {
            int i3 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 91;
            CoroutineDebuggingKt = i3 % 128;
            int i4 = i3 % 2;
            i2 = R.id.IEngagementSignalsCallback_Parcel;
            View viewFindChildViewById9 = ViewBindings.findChildViewById(view, i2);
            if (viewFindChildViewById9 != null && (viewFindChildViewById = ViewBindings.findChildViewById(view, (i2 = R.id.IPostMessageServiceDefault))) != null && (viewFindChildViewById2 = ViewBindings.findChildViewById(view, (i2 = R.id.IPostMessageServiceStubProxy))) != null && (viewFindChildViewById3 = ViewBindings.findChildViewById(view, (i2 = R.id.IPostMessageService_Parcel))) != null) {
                int i5 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 121;
                CoroutineDebuggingKt = i5 % 128;
                int i6 = i5 % 2;
                i2 = R.id.ITrustedWebActivityCallback;
                View viewFindChildViewById10 = ViewBindings.findChildViewById(view, i2);
                if (viewFindChildViewById10 != null && (viewFindChildViewById4 = ViewBindings.findChildViewById(view, (i2 = R.id.ITrustedWebActivityCallbackDefault))) != null && (viewFindChildViewById5 = ViewBindings.findChildViewById(view, (i2 = R.id.IPostMessageServiceStub))) != null) {
                    int i7 = CoroutineDebuggingKt + 23;
                    WakelockPlusApiCompanionExternalSyntheticLambda0 = i7 % 128;
                    int i8 = i7 % 2;
                    i2 = R.id.ITrustedWebActivityCallbackStubProxy;
                    View viewFindChildViewById11 = ViewBindings.findChildViewById(view, i2);
                    if (viewFindChildViewById11 != null && (viewFindChildViewById6 = ViewBindings.findChildViewById(view, (i2 = R.id.ITrustedWebActivityServiceDefault))) != null && (viewFindChildViewById7 = ViewBindings.findChildViewById(view, (i2 = R.id.ITrustedWebActivityService))) != null && (viewFindChildViewById8 = ViewBindings.findChildViewById(view, (i2 = R.id.ITrustedWebActivityCallbackStub))) != null) {
                        SomaCardRiskSkeletonBinding somaCardRiskSkeletonBinding = new SomaCardRiskSkeletonBinding(shimmerFrameLayout, shimmerFrameLayout, constraintLayout, viewFindChildViewById9, viewFindChildViewById, viewFindChildViewById2, viewFindChildViewById3, viewFindChildViewById10, viewFindChildViewById4, viewFindChildViewById5, viewFindChildViewById11, viewFindChildViewById6, viewFindChildViewById7, viewFindChildViewById8);
                        int i9 = CoroutineDebuggingKt + 125;
                        WakelockPlusApiCompanionExternalSyntheticLambda0 = i9 % 128;
                        if (i9 % 2 != 0) {
                            int i10 = 30 / 0;
                        }
                        return somaCardRiskSkeletonBinding;
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    private ShimmerFrameLayout IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = CoroutineDebuggingKt + 35;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        ShimmerFrameLayout shimmerFrameLayout = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
        if (i3 != 0) {
            int i4 = 34 / 0;
        }
        return shimmerFrameLayout;
    }
}

package br.com.xpinc.stock.services.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ViewFlipper;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import br.com.xpinc.stock.services.R;
import com.xpinc.soma.progress.SomaProgressView;
import com.xpinc.soma.toolbar.SomaToolbar;

/* JADX INFO: loaded from: classes4.dex */
public final class CancellationActivityBinding implements ViewBinding {
    private static int ToggleMessage = 0;
    private static int WakelockPlusApiCodec = 1;
    public final NewServicesTabLandingPageLoadingIncludeBinding ColorUtils;
    public final CancellationReasonsIncludeBinding ColorUtilsCompanion;
    public final CancellationCheckboxIncludeBinding FlutterError;
    public final SomaProgressView IsEnabledMessage;
    public final FeedbackStateLayoutIncludeBinding IsEnabledMessageCompanion;
    public final ViewFlipper Messages_gKt;
    private final ConstraintLayout ToggleMessageCompanion;
    public final View WakelockPlusApi;
    public final SomaToolbar WakelockPlusApiCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 21;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        ConstraintLayout constraintLayoutFlutterError = FlutterError();
        int i4 = ToggleMessage + 19;
        WakelockPlusApiCodec = i4 % 128;
        int i5 = i4 % 2;
        return constraintLayoutFlutterError;
    }

    private CancellationActivityBinding(ConstraintLayout constraintLayout, CancellationReasonsIncludeBinding cancellationReasonsIncludeBinding, FeedbackStateLayoutIncludeBinding feedbackStateLayoutIncludeBinding, CancellationCheckboxIncludeBinding cancellationCheckboxIncludeBinding, NewServicesTabLandingPageLoadingIncludeBinding newServicesTabLandingPageLoadingIncludeBinding, SomaProgressView somaProgressView, View view, SomaToolbar somaToolbar, ViewFlipper viewFlipper) {
        this.ToggleMessageCompanion = constraintLayout;
        this.ColorUtilsCompanion = cancellationReasonsIncludeBinding;
        this.IsEnabledMessageCompanion = feedbackStateLayoutIncludeBinding;
        this.FlutterError = cancellationCheckboxIncludeBinding;
        this.ColorUtils = newServicesTabLandingPageLoadingIncludeBinding;
        this.IsEnabledMessage = somaProgressView;
        this.WakelockPlusApi = view;
        this.WakelockPlusApiCompanion = somaToolbar;
        this.Messages_gKt = viewFlipper;
    }

    public static CancellationActivityBinding ColorUtilsCompanion(LayoutInflater layoutInflater) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 39;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        CancellationActivityBinding cancellationActivityBindingFlutterError = FlutterError(layoutInflater);
        int i4 = ToggleMessage + 17;
        WakelockPlusApiCodec = i4 % 128;
        int i5 = i4 % 2;
        return cancellationActivityBindingFlutterError;
    }

    private static CancellationActivityBinding FlutterError(LayoutInflater layoutInflater) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 109;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        CancellationActivityBinding cancellationActivityBindingIsEnabledMessageCompanion = IsEnabledMessageCompanion(layoutInflater.inflate(R.layout.IsEnabledMessage, (ViewGroup) null, false));
        int i4 = WakelockPlusApiCodec + 117;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
        return cancellationActivityBindingIsEnabledMessageCompanion;
    }

    private static CancellationActivityBinding IsEnabledMessageCompanion(View view) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 109;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        int i4 = R.id.ColorUtilsCompanion;
        View viewFindChildViewById = ViewBindings.findChildViewById(view, i4);
        if (viewFindChildViewById != null) {
            CancellationReasonsIncludeBinding cancellationReasonsIncludeBindingIsEnabledMessage = CancellationReasonsIncludeBinding.IsEnabledMessage(viewFindChildViewById);
            i4 = R.id._BOUNDARY;
            View viewFindChildViewById2 = ViewBindings.findChildViewById(view, i4);
            if (viewFindChildViewById2 != null) {
                FeedbackStateLayoutIncludeBinding feedbackStateLayoutIncludeBindingIsEnabledMessage = FeedbackStateLayoutIncludeBinding.IsEnabledMessage(viewFindChildViewById2);
                i4 = R.id.ICustomTabsCallback;
                View viewFindChildViewById3 = ViewBindings.findChildViewById(view, i4);
                if (viewFindChildViewById3 != null) {
                    CancellationCheckboxIncludeBinding cancellationCheckboxIncludeBindingIsEnabledMessage = CancellationCheckboxIncludeBinding.IsEnabledMessage(viewFindChildViewById3);
                    i4 = R.id.ICustomTabsCallback_Parcel;
                    View viewFindChildViewById4 = ViewBindings.findChildViewById(view, i4);
                    if (viewFindChildViewById4 != null) {
                        int i5 = ToggleMessage + 19;
                        WakelockPlusApiCodec = i5 % 128;
                        int i6 = i5 % 2;
                        NewServicesTabLandingPageLoadingIncludeBinding newServicesTabLandingPageLoadingIncludeBindingIsEnabledMessage = NewServicesTabLandingPageLoadingIncludeBinding.IsEnabledMessage(viewFindChildViewById4);
                        i4 = R.id.IPostMessageServiceDefault;
                        SomaProgressView somaProgressView = (SomaProgressView) ViewBindings.findChildViewById(view, i4);
                        if (somaProgressView != null) {
                            int i7 = WakelockPlusApiCodec + 69;
                            ToggleMessage = i7 % 128;
                            int i8 = i7 % 2;
                            i4 = R.id.IPostMessageService_Parcel;
                            View viewFindChildViewById5 = ViewBindings.findChildViewById(view, i4);
                            if (viewFindChildViewById5 != null) {
                                i4 = R.id.INotificationSideChannelStubProxy;
                                SomaToolbar somaToolbar = (SomaToolbar) ViewBindings.findChildViewById(view, i4);
                                if (somaToolbar != null) {
                                    i4 = R.id.INotificationSideChannel_Parcel;
                                    ViewFlipper viewFlipper = (ViewFlipper) ViewBindings.findChildViewById(view, i4);
                                    if (viewFlipper != null) {
                                        CancellationActivityBinding cancellationActivityBinding = new CancellationActivityBinding((ConstraintLayout) view, cancellationReasonsIncludeBindingIsEnabledMessage, feedbackStateLayoutIncludeBindingIsEnabledMessage, cancellationCheckboxIncludeBindingIsEnabledMessage, newServicesTabLandingPageLoadingIncludeBindingIsEnabledMessage, somaProgressView, viewFindChildViewById5, somaToolbar, viewFlipper);
                                        int i9 = WakelockPlusApiCodec + 105;
                                        ToggleMessage = i9 % 128;
                                        if (i9 % 2 == 0) {
                                            return cancellationActivityBinding;
                                        }
                                        Object obj = null;
                                        obj.hashCode();
                                        throw null;
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i4)));
    }

    public final ConstraintLayout FlutterError() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 109;
        int i3 = i2 % 128;
        ToggleMessage = i3;
        int i4 = i2 % 2;
        ConstraintLayout constraintLayout = this.ToggleMessageCompanion;
        int i5 = i3 + 95;
        WakelockPlusApiCodec = i5 % 128;
        int i6 = i5 % 2;
        return constraintLayout;
    }
}

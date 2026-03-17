package br.com.xp.productoperations.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import android.widget.ViewFlipper;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import br.com.xp.base.databinding.ToolbarExpandableBinding;
import br.com.xp.productoperations.R;
import br.com.xp.xpviewcomponents.databinding.ContainerWalletErrorWhiteBinding;

/* JADX INFO: loaded from: classes3.dex */
public final class ActivityAcquisitionBinding implements ViewBinding {
    private static int ToggleMessage = 1;
    private static int ToggleMessageCompanion;
    public final ToolbarExpandableBinding ColorUtils;
    public final ContainerWalletErrorWhiteBinding ColorUtilsCompanion;
    public final ViewFlipper FlutterError;
    public final FrameLayout IsEnabledMessage;
    public final ContainerInternetErrorWhiteBinding IsEnabledMessageCompanion;
    private final RelativeLayout Messages_gKt;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 29;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        RelativeLayout relativeLayoutColorUtilsCompanion = ColorUtilsCompanion();
        int i4 = ToggleMessageCompanion + 51;
        ToggleMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return relativeLayoutColorUtilsCompanion;
        }
        throw null;
    }

    private ActivityAcquisitionBinding(RelativeLayout relativeLayout, ContainerWalletErrorWhiteBinding containerWalletErrorWhiteBinding, ContainerInternetErrorWhiteBinding containerInternetErrorWhiteBinding, FrameLayout frameLayout, ToolbarExpandableBinding toolbarExpandableBinding, ViewFlipper viewFlipper) {
        this.Messages_gKt = relativeLayout;
        this.ColorUtilsCompanion = containerWalletErrorWhiteBinding;
        this.IsEnabledMessageCompanion = containerInternetErrorWhiteBinding;
        this.IsEnabledMessage = frameLayout;
        this.ColorUtils = toolbarExpandableBinding;
        this.FlutterError = viewFlipper;
    }

    public static ActivityAcquisitionBinding IsEnabledMessage(LayoutInflater layoutInflater) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 41;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        ActivityAcquisitionBinding activityAcquisitionBindingFlutterError = FlutterError(layoutInflater);
        int i4 = ToggleMessage + 75;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return activityAcquisitionBindingFlutterError;
    }

    private static ActivityAcquisitionBinding FlutterError(LayoutInflater layoutInflater) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 3;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        ActivityAcquisitionBinding activityAcquisitionBindingFlutterError = FlutterError(layoutInflater.inflate(R.layout.IsEnabledMessageCompanion, (ViewGroup) null, false));
        int i4 = ToggleMessageCompanion + 115;
        ToggleMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return activityAcquisitionBindingFlutterError;
        }
        throw null;
    }

    private static ActivityAcquisitionBinding FlutterError(View view) {
        View viewFindChildViewById;
        int i = 2 % 2;
        int i2 = ToggleMessage + 57;
        ToggleMessageCompanion = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            int i3 = R.id.ICustomTabsCallback_Parcel;
            View viewFindChildViewById2 = ViewBindings.findChildViewById(view, i3);
            if (viewFindChildViewById2 != null) {
                int i4 = ToggleMessage + 117;
                ToggleMessageCompanion = i4 % 128;
                if (i4 % 2 == 0) {
                    ContainerWalletErrorWhiteBinding containerWalletErrorWhiteBindingIsEnabledMessage = ContainerWalletErrorWhiteBinding.IsEnabledMessage(viewFindChildViewById2);
                    i3 = R.id.ICustomTabsCallbackStubProxy;
                    View viewFindChildViewById3 = ViewBindings.findChildViewById(view, i3);
                    if (viewFindChildViewById3 != null) {
                        ContainerInternetErrorWhiteBinding containerInternetErrorWhiteBindingColorUtilsCompanion = ContainerInternetErrorWhiteBinding.ColorUtilsCompanion(viewFindChildViewById3);
                        i3 = R.id.IEngagementSignalsCallback_Parcel;
                        FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(view, i3);
                        if (frameLayout != null && (viewFindChildViewById = ViewBindings.findChildViewById(view, (i3 = R.id.ITrustedWebActivityCallbackStubProxy))) != null) {
                            ToolbarExpandableBinding toolbarExpandableBindingIsEnabledMessageCompanion = ToolbarExpandableBinding.IsEnabledMessageCompanion(viewFindChildViewById);
                            i3 = R.id.MediaBrowserCompatSubscriptionCallbackSubscriptionCallbackApi21;
                            ViewFlipper viewFlipper = (ViewFlipper) ViewBindings.findChildViewById(view, i3);
                            if (viewFlipper != null) {
                                ActivityAcquisitionBinding activityAcquisitionBinding = new ActivityAcquisitionBinding((RelativeLayout) view, containerWalletErrorWhiteBindingIsEnabledMessage, containerInternetErrorWhiteBindingColorUtilsCompanion, frameLayout, toolbarExpandableBindingIsEnabledMessageCompanion, viewFlipper);
                                int i5 = ToggleMessage + 125;
                                ToggleMessageCompanion = i5 % 128;
                                int i6 = i5 % 2;
                                return activityAcquisitionBinding;
                            }
                        }
                    }
                } else {
                    ContainerWalletErrorWhiteBinding.IsEnabledMessage(viewFindChildViewById2);
                    ViewBindings.findChildViewById(view, R.id.ICustomTabsCallbackStubProxy);
                    obj.hashCode();
                    throw null;
                }
            }
            throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i3)));
        }
        ViewBindings.findChildViewById(view, R.id.ICustomTabsCallback_Parcel);
        obj.hashCode();
        throw null;
    }

    public final RelativeLayout ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 115;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return this.Messages_gKt;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}

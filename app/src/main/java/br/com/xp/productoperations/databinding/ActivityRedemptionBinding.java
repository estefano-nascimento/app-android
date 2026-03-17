package br.com.xp.productoperations.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import br.com.xp.base.databinding.ToolbarExpandableBinding;
import br.com.xp.productoperations.R;

/* JADX INFO: loaded from: classes3.dex */
public final class ActivityRedemptionBinding implements ViewBinding {
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;
    public final FrameLayout ColorUtils;
    public final ToolbarExpandableBinding ColorUtilsCompanion;
    private final RelativeLayout FlutterError;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 55;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return ColorUtils();
        }
        ColorUtils();
        throw null;
    }

    private ActivityRedemptionBinding(RelativeLayout relativeLayout, FrameLayout frameLayout, ToolbarExpandableBinding toolbarExpandableBinding) {
        this.FlutterError = relativeLayout;
        this.ColorUtils = frameLayout;
        this.ColorUtilsCompanion = toolbarExpandableBinding;
    }

    public static ActivityRedemptionBinding FlutterError(LayoutInflater layoutInflater) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 5;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            IsEnabledMessageCompanion(layoutInflater);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        ActivityRedemptionBinding activityRedemptionBindingIsEnabledMessageCompanion = IsEnabledMessageCompanion(layoutInflater);
        int i3 = IsEnabledMessageCompanion + 45;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        return activityRedemptionBindingIsEnabledMessageCompanion;
    }

    private static ActivityRedemptionBinding IsEnabledMessageCompanion(LayoutInflater layoutInflater) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 37;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return IsEnabledMessage(layoutInflater.inflate(R.layout.ColorUtils, (ViewGroup) null, false));
    }

    private static ActivityRedemptionBinding IsEnabledMessage(View view) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 85;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        int i4 = R.id.IEngagementSignalsCallback_Parcel;
        FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(view, i4);
        if (frameLayout != null) {
            int i5 = IsEnabledMessageCompanion + 107;
            IsEnabledMessage = i5 % 128;
            if (i5 % 2 != 0) {
                i4 = R.id.ITrustedWebActivityCallbackStubProxy;
                View viewFindChildViewById = ViewBindings.findChildViewById(view, i4);
                if (viewFindChildViewById != null) {
                    return new ActivityRedemptionBinding((RelativeLayout) view, frameLayout, ToolbarExpandableBinding.IsEnabledMessageCompanion(viewFindChildViewById));
                }
            } else {
                ViewBindings.findChildViewById(view, R.id.ITrustedWebActivityCallbackStubProxy);
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i4)));
    }

    public final RelativeLayout ColorUtils() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 103;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        RelativeLayout relativeLayout = this.FlutterError;
        int i4 = i2 + 19;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 96 / 0;
        }
        return relativeLayout;
    }
}

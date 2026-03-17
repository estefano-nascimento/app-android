package br.com.xpinc.global.quickaccess.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ViewFlipper;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import br.com.xpinc.global.quickaccess.R;

/* JADX INFO: loaded from: classes7.dex */
public final class FragmentQuickAccessBinding implements ViewBinding {
    private static int Messages_gKt = 0;
    private static int ToggleMessageCompanion = 1;
    public final ViewFlipper ColorUtils;
    private final ViewFlipper ColorUtilsCompanion;
    public final LayoutQuickAccessErrorBinding FlutterError;
    public final LayoutQuickAccessNormalBinding IsEnabledMessage;
    public final LayoutQuickAccessSkeletonBinding IsEnabledMessageCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 29;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        ViewFlipper viewFlipperFlutterError = FlutterError();
        int i4 = Messages_gKt + 23;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 63 / 0;
        }
        return viewFlipperFlutterError;
    }

    private FragmentQuickAccessBinding(ViewFlipper viewFlipper, LayoutQuickAccessErrorBinding layoutQuickAccessErrorBinding, ViewFlipper viewFlipper2, LayoutQuickAccessNormalBinding layoutQuickAccessNormalBinding, LayoutQuickAccessSkeletonBinding layoutQuickAccessSkeletonBinding) {
        this.ColorUtilsCompanion = viewFlipper;
        this.FlutterError = layoutQuickAccessErrorBinding;
        this.ColorUtils = viewFlipper2;
        this.IsEnabledMessage = layoutQuickAccessNormalBinding;
        this.IsEnabledMessageCompanion = layoutQuickAccessSkeletonBinding;
    }

    public static FragmentQuickAccessBinding IsEnabledMessage(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 105;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        FragmentQuickAccessBinding fragmentQuickAccessBindingColorUtils = ColorUtils(layoutInflater.inflate(R.layout.FlutterError, viewGroup, false));
        int i4 = Messages_gKt + 75;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return fragmentQuickAccessBindingColorUtils;
    }

    private static FragmentQuickAccessBinding ColorUtils(View view) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 37;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        int i4 = R.id.ColorUtils;
        View viewFindChildViewById = ViewBindings.findChildViewById(view, i4);
        if (viewFindChildViewById != null) {
            LayoutQuickAccessErrorBinding layoutQuickAccessErrorBindingIsEnabledMessage = LayoutQuickAccessErrorBinding.IsEnabledMessage(viewFindChildViewById);
            ViewFlipper viewFlipper = (ViewFlipper) view;
            i4 = R.id.FlutterError;
            View viewFindChildViewById2 = ViewBindings.findChildViewById(view, i4);
            if (viewFindChildViewById2 != null) {
                int i5 = Messages_gKt + 61;
                ToggleMessageCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    LayoutQuickAccessNormalBinding layoutQuickAccessNormalBindingFlutterError = LayoutQuickAccessNormalBinding.FlutterError(viewFindChildViewById2);
                    i4 = R.id.ColorUtilsCompanion;
                    View viewFindChildViewById3 = ViewBindings.findChildViewById(view, i4);
                    if (viewFindChildViewById3 != null) {
                        return new FragmentQuickAccessBinding(viewFlipper, layoutQuickAccessErrorBindingIsEnabledMessage, viewFlipper, layoutQuickAccessNormalBindingFlutterError, LayoutQuickAccessSkeletonBinding.IsEnabledMessageCompanion(viewFindChildViewById3));
                    }
                } else {
                    LayoutQuickAccessNormalBinding.FlutterError(viewFindChildViewById2);
                    ViewBindings.findChildViewById(view, R.id.ColorUtilsCompanion);
                    throw null;
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i4)));
    }

    public final ViewFlipper FlutterError() {
        int i = 2 % 2;
        int i2 = Messages_gKt;
        int i3 = i2 + 57;
        ToggleMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        ViewFlipper viewFlipper = this.ColorUtilsCompanion;
        int i5 = i2 + 49;
        ToggleMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 68 / 0;
        }
        return viewFlipper;
    }
}

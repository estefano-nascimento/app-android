package br.com.xpinc.mobile.soma.xpComponents.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import br.com.xpinc.mobile.soma.xpComponents.R;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes3.dex */
public final class ViewSomaXpCellListWithIconTwoLineDefaultBinding implements ViewBinding {
    private static int ToggleMessageCompanion = 1;
    private static int WakelockPlusApi;
    public final SomaTextView ColorUtils;
    private final ConstraintLayout ColorUtilsCompanion;
    public final AppCompatImageView FlutterError;
    public final AppCompatImageView IsEnabledMessage;
    public final SomaTextView IsEnabledMessageCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 5;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            IsEnabledMessage();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        ConstraintLayout constraintLayoutIsEnabledMessage = IsEnabledMessage();
        int i3 = WakelockPlusApi + 25;
        ToggleMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        return constraintLayoutIsEnabledMessage;
    }

    private ViewSomaXpCellListWithIconTwoLineDefaultBinding(ConstraintLayout constraintLayout, AppCompatImageView appCompatImageView, AppCompatImageView appCompatImageView2, SomaTextView somaTextView, SomaTextView somaTextView2) {
        this.ColorUtilsCompanion = constraintLayout;
        this.FlutterError = appCompatImageView;
        this.IsEnabledMessage = appCompatImageView2;
        this.IsEnabledMessageCompanion = somaTextView;
        this.ColorUtils = somaTextView2;
    }

    public static ViewSomaXpCellListWithIconTwoLineDefaultBinding ColorUtilsCompanion(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 35;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        View viewInflate = layoutInflater.inflate(R.layout.ICustomTabsService, viewGroup, false);
        viewGroup.addView(viewInflate);
        ViewSomaXpCellListWithIconTwoLineDefaultBinding viewSomaXpCellListWithIconTwoLineDefaultBindingIsEnabledMessageCompanion = IsEnabledMessageCompanion(viewInflate);
        int i4 = WakelockPlusApi + 111;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 6 / 0;
        }
        return viewSomaXpCellListWithIconTwoLineDefaultBindingIsEnabledMessageCompanion;
    }

    private static ViewSomaXpCellListWithIconTwoLineDefaultBinding IsEnabledMessageCompanion(View view) {
        int i = 2 % 2;
        int i2 = R.id.ICustomTabsCallback;
        AppCompatImageView appCompatImageView = (AppCompatImageView) ViewBindings.findChildViewById(view, i2);
        if (appCompatImageView != null) {
            i2 = R.id.ICustomTabsCallbackDefault;
            AppCompatImageView appCompatImageView2 = (AppCompatImageView) ViewBindings.findChildViewById(view, i2);
            if (appCompatImageView2 != null) {
                int i3 = ToggleMessageCompanion + 85;
                WakelockPlusApi = i3 % 128;
                Object obj = null;
                if (i3 % 2 == 0) {
                    i2 = R.id.ITrustedWebActivityCallbackStubProxy;
                    SomaTextView somaTextView = (SomaTextView) ViewBindings.findChildViewById(view, i2);
                    if (somaTextView != null) {
                        i2 = R.id.ITrustedWebActivityService_Parcel;
                        SomaTextView somaTextView2 = (SomaTextView) ViewBindings.findChildViewById(view, i2);
                        if (somaTextView2 != null) {
                            ViewSomaXpCellListWithIconTwoLineDefaultBinding viewSomaXpCellListWithIconTwoLineDefaultBinding = new ViewSomaXpCellListWithIconTwoLineDefaultBinding((ConstraintLayout) view, appCompatImageView, appCompatImageView2, somaTextView, somaTextView2);
                            int i4 = WakelockPlusApi + 75;
                            ToggleMessageCompanion = i4 % 128;
                            if (i4 % 2 != 0) {
                                return viewSomaXpCellListWithIconTwoLineDefaultBinding;
                            }
                            obj.hashCode();
                            throw null;
                        }
                    }
                } else {
                    throw null;
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    public final ConstraintLayout IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 65;
        int i3 = i2 % 128;
        ToggleMessageCompanion = i3;
        int i4 = i2 % 2;
        ConstraintLayout constraintLayout = this.ColorUtilsCompanion;
        int i5 = i3 + 23;
        WakelockPlusApi = i5 % 128;
        int i6 = i5 % 2;
        return constraintLayout;
    }
}

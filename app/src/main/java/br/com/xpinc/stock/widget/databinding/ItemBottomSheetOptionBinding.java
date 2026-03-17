package br.com.xpinc.stock.widget.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import br.com.xpinc.stock.widget.R;
import com.xpinc.soma.toggles.SomaRadioButton;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes4.dex */
public final class ItemBottomSheetOptionBinding implements ViewBinding {
    private static int ToggleMessageCompanion = 0;
    private static int WakelockPlusApi = 1;
    public final AppCompatImageView ColorUtils;
    public final SomaTextView ColorUtilsCompanion;
    public final SomaTextView FlutterError;
    public final ConstraintLayout IsEnabledMessage;
    public final SomaRadioButton IsEnabledMessageCompanion;
    private final ConstraintLayout WakelockPlusApiCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 99;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        ConstraintLayout constraintLayoutFlutterError = FlutterError();
        int i4 = ToggleMessageCompanion + 125;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 35 / 0;
        }
        return constraintLayoutFlutterError;
    }

    private ItemBottomSheetOptionBinding(ConstraintLayout constraintLayout, SomaRadioButton somaRadioButton, ConstraintLayout constraintLayout2, AppCompatImageView appCompatImageView, SomaTextView somaTextView, SomaTextView somaTextView2) {
        this.WakelockPlusApiCompanion = constraintLayout;
        this.IsEnabledMessageCompanion = somaRadioButton;
        this.IsEnabledMessage = constraintLayout2;
        this.ColorUtils = appCompatImageView;
        this.FlutterError = somaTextView;
        this.ColorUtilsCompanion = somaTextView2;
    }

    public static ItemBottomSheetOptionBinding IsEnabledMessageCompanion(LayoutInflater layoutInflater) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 95;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        ItemBottomSheetOptionBinding itemBottomSheetOptionBindingIsEnabledMessage = IsEnabledMessage(layoutInflater);
        if (i3 != 0) {
            int i4 = 28 / 0;
        }
        int i5 = WakelockPlusApi + 63;
        ToggleMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return itemBottomSheetOptionBindingIsEnabledMessage;
    }

    private static ItemBottomSheetOptionBinding IsEnabledMessage(LayoutInflater layoutInflater) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 47;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Object obj = null;
        ItemBottomSheetOptionBinding itemBottomSheetOptionBindingIsEnabledMessage = IsEnabledMessage(layoutInflater.inflate(R.layout.ICustomTabsCallbackStub, (ViewGroup) null, false));
        int i4 = ToggleMessageCompanion + 13;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 != 0) {
            return itemBottomSheetOptionBindingIsEnabledMessage;
        }
        obj.hashCode();
        throw null;
    }

    private static ItemBottomSheetOptionBinding IsEnabledMessage(View view) {
        int i = 2 % 2;
        int i2 = R.id.Messages_gKt;
        SomaRadioButton somaRadioButton = (SomaRadioButton) ViewBindings.findChildViewById(view, i2);
        if (somaRadioButton != null) {
            i2 = R.id.WakelockPlusApiCompanionExternalSyntheticLambda1;
            ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(view, i2);
            if (constraintLayout != null) {
                int i3 = WakelockPlusApi + 105;
                ToggleMessageCompanion = i3 % 128;
                if (i3 % 2 != 0) {
                    throw null;
                }
                i2 = R.id.MediaBrowserCompatMediaBrowserImpl;
                AppCompatImageView appCompatImageView = (AppCompatImageView) ViewBindings.findChildViewById(view, i2);
                if (appCompatImageView != null) {
                    int i4 = ToggleMessageCompanion + 41;
                    WakelockPlusApi = i4 % 128;
                    int i5 = i4 % 2;
                    i2 = R.id.MediaBrowserCompatMediaBrowserImplBaseMediaServiceConnection1;
                    SomaTextView somaTextView = (SomaTextView) ViewBindings.findChildViewById(view, i2);
                    if (somaTextView != null) {
                        i2 = R.id.MediaBrowserCompatMediaBrowserImplBaseMediaServiceConnection;
                        SomaTextView somaTextView2 = (SomaTextView) ViewBindings.findChildViewById(view, i2);
                        if (somaTextView2 != null) {
                            return new ItemBottomSheetOptionBinding((ConstraintLayout) view, somaRadioButton, constraintLayout, appCompatImageView, somaTextView, somaTextView2);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    public final ConstraintLayout FlutterError() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 45;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        ConstraintLayout constraintLayout = this.WakelockPlusApiCompanion;
        if (i3 == 0) {
            int i4 = 42 / 0;
        }
        return constraintLayout;
    }
}

package br.com.xp.xpviewcomponents.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import br.com.xp.components.keyboard.view.KeyboardView;
import br.com.xp.xpviewcomponents.R;
import com.xpinc.soma.buttons.SomaButton;

/* JADX INFO: loaded from: classes3.dex */
public final class ElectronicSignatureBottomSheetBinding implements ViewBinding {
    private static int ToggleMessageCompanion = 1;
    private static int WakelockPlusApi;
    public final ImageView ColorUtils;
    public final TextView ColorUtilsCompanion;
    public final KeyboardView FlutterError;
    public final SomaButton IsEnabledMessage;
    public final SomaButton IsEnabledMessageCompanion;
    private final ConstraintLayout Messages_gKt;
    public final View ToggleMessage;
    public final TextView WakelockPlusApiCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 111;
        ToggleMessageCompanion = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            ColorUtils();
            throw null;
        }
        ConstraintLayout constraintLayoutColorUtils = ColorUtils();
        int i3 = WakelockPlusApi + 61;
        ToggleMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            return constraintLayoutColorUtils;
        }
        obj.hashCode();
        throw null;
    }

    private ElectronicSignatureBottomSheetBinding(ConstraintLayout constraintLayout, SomaButton somaButton, SomaButton somaButton2, TextView textView, ImageView imageView, KeyboardView keyboardView, TextView textView2, View view) {
        this.Messages_gKt = constraintLayout;
        this.IsEnabledMessage = somaButton;
        this.IsEnabledMessageCompanion = somaButton2;
        this.ColorUtilsCompanion = textView;
        this.ColorUtils = imageView;
        this.FlutterError = keyboardView;
        this.WakelockPlusApiCompanion = textView2;
        this.ToggleMessage = view;
    }

    public static ElectronicSignatureBottomSheetBinding ColorUtils(LayoutInflater layoutInflater) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 61;
        WakelockPlusApi = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            IsEnabledMessageCompanion(layoutInflater);
            throw null;
        }
        ElectronicSignatureBottomSheetBinding electronicSignatureBottomSheetBindingIsEnabledMessageCompanion = IsEnabledMessageCompanion(layoutInflater);
        int i3 = WakelockPlusApi + 17;
        ToggleMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            return electronicSignatureBottomSheetBindingIsEnabledMessageCompanion;
        }
        obj.hashCode();
        throw null;
    }

    private static ElectronicSignatureBottomSheetBinding IsEnabledMessageCompanion(LayoutInflater layoutInflater) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 107;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Object obj = null;
        ElectronicSignatureBottomSheetBinding electronicSignatureBottomSheetBindingColorUtilsCompanion = ColorUtilsCompanion(layoutInflater.inflate(R.layout.WakelockPlusApiCodec, (ViewGroup) null, false));
        int i4 = ToggleMessageCompanion + 21;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 == 0) {
            return electronicSignatureBottomSheetBindingColorUtilsCompanion;
        }
        obj.hashCode();
        throw null;
    }

    private static ElectronicSignatureBottomSheetBinding ColorUtilsCompanion(View view) {
        View viewFindChildViewById;
        int i = 2 % 2;
        int i2 = R.id.FlutterError;
        SomaButton somaButton = (SomaButton) ViewBindings.findChildViewById(view, i2);
        if (somaButton != null) {
            i2 = R.id.IsEnabledMessage;
            SomaButton somaButton2 = (SomaButton) ViewBindings.findChildViewById(view, i2);
            if (somaButton2 != null) {
                int i3 = WakelockPlusApi + 105;
                ToggleMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                i2 = R.id.WakelockPlusApiCompanionExternalSyntheticLambda0;
                TextView textView = (TextView) ViewBindings.findChildViewById(view, i2);
                if (textView != null) {
                    i2 = R.id.ICustomTabsCallback_Parcel;
                    ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i2);
                    if (imageView != null) {
                        int i5 = WakelockPlusApi + 83;
                        ToggleMessageCompanion = i5 % 128;
                        int i6 = i5 % 2;
                        i2 = R.id.ICustomTabsServiceStub;
                        KeyboardView keyboardView = (KeyboardView) ViewBindings.findChildViewById(view, i2);
                        if (keyboardView != null) {
                            i2 = R.id.INotificationSideChannel;
                            TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i2);
                            if (textView2 != null && (viewFindChildViewById = ViewBindings.findChildViewById(view, (i2 = R.id.MediaBrowserCompatItemCallbackItemCallbackApi23))) != null) {
                                return new ElectronicSignatureBottomSheetBinding((ConstraintLayout) view, somaButton, somaButton2, textView, imageView, keyboardView, textView2, viewFindChildViewById);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    public final ConstraintLayout ColorUtils() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 49;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            return this.Messages_gKt;
        }
        throw null;
    }
}

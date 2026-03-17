package br.com.xp.carteira.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import br.com.rico.mobile.R;
import com.xpinc.soma.buttons.SomaButton;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes2.dex */
public final class UnauthenticatedSessionBottomSheetBinding implements ViewBinding {
    private static int Messages_gKt = 0;
    private static int ToggleMessageCompanion = 1;
    public final ImageView ColorUtils;
    public final SomaButton ColorUtilsCompanion;
    public final SomaTextView FlutterError;
    private final ConstraintLayout IsEnabledMessage;
    public final SomaTextView IsEnabledMessageCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 23;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        ConstraintLayout constraintLayoutIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = Messages_gKt + 41;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 21 / 0;
        }
        return constraintLayoutIsEnabledMessageCompanion;
    }

    private UnauthenticatedSessionBottomSheetBinding(ConstraintLayout constraintLayout, SomaTextView somaTextView, SomaTextView somaTextView2, SomaButton somaButton, ImageView imageView) {
        this.IsEnabledMessage = constraintLayout;
        this.FlutterError = somaTextView;
        this.IsEnabledMessageCompanion = somaTextView2;
        this.ColorUtilsCompanion = somaButton;
        this.ColorUtils = imageView;
    }

    public static UnauthenticatedSessionBottomSheetBinding ColorUtilsCompanion(LayoutInflater layoutInflater) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 77;
        Messages_gKt = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            IsEnabledMessage(layoutInflater);
            obj.hashCode();
            throw null;
        }
        UnauthenticatedSessionBottomSheetBinding unauthenticatedSessionBottomSheetBindingIsEnabledMessage = IsEnabledMessage(layoutInflater);
        int i3 = ToggleMessageCompanion + 29;
        Messages_gKt = i3 % 128;
        if (i3 % 2 == 0) {
            return unauthenticatedSessionBottomSheetBindingIsEnabledMessage;
        }
        obj.hashCode();
        throw null;
    }

    private static UnauthenticatedSessionBottomSheetBinding IsEnabledMessage(LayoutInflater layoutInflater) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 11;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        UnauthenticatedSessionBottomSheetBinding unauthenticatedSessionBottomSheetBindingFlutterError = FlutterError(layoutInflater.inflate(R.layout.unauthenticated_session_bottom_sheet, (ViewGroup) null, false));
        int i4 = Messages_gKt + 95;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return unauthenticatedSessionBottomSheetBindingFlutterError;
        }
        throw null;
    }

    private static UnauthenticatedSessionBottomSheetBinding FlutterError(View view) {
        int i = 2 % 2;
        int i2 = R.id.warning_bottom_sheet_description;
        SomaTextView somaTextView = (SomaTextView) ViewBindings.findChildViewById(view, R.id.warning_bottom_sheet_description);
        if (somaTextView != null) {
            i2 = R.id.warning_bottom_sheet_title;
            SomaTextView somaTextView2 = (SomaTextView) ViewBindings.findChildViewById(view, R.id.warning_bottom_sheet_title);
            if (somaTextView2 != null) {
                int i3 = Messages_gKt + 111;
                ToggleMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                i2 = R.id.warning_close_button;
                SomaButton somaButton = (SomaButton) ViewBindings.findChildViewById(view, R.id.warning_close_button);
                if (somaButton != null) {
                    int i5 = Messages_gKt + 45;
                    ToggleMessageCompanion = i5 % 128;
                    int i6 = i5 % 2;
                    i2 = R.id.warning_icon;
                    ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, R.id.warning_icon);
                    if (imageView != null) {
                        return new UnauthenticatedSessionBottomSheetBinding((ConstraintLayout) view, somaTextView, somaTextView2, somaButton, imageView);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    public final ConstraintLayout IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 21;
        int i3 = i2 % 128;
        ToggleMessageCompanion = i3;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        ConstraintLayout constraintLayout = this.IsEnabledMessage;
        int i4 = i3 + 117;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return constraintLayout;
    }
}

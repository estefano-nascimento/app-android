package br.com.xpinc.mobile.soma.cards.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import br.com.xpinc.mobile.soma.cards.R;
import br.com.xpinc.mobile.soma.cards.xpcard.SomaXPIconView;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes8.dex */
public final class SomaXpCardHeaderBinding implements ViewBinding {
    private static int ToggleMessageCompanion = 1;
    private static int WakelockPlusApiCompanion;
    public final SomaTextView ColorUtils;
    private final ConstraintLayout ColorUtilsCompanion;
    public final LinearLayout FlutterError;
    public final SomaXPIconView IsEnabledMessage;
    public final View IsEnabledMessageCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 89;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return ColorUtilsCompanion();
        }
        ColorUtilsCompanion();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private SomaXpCardHeaderBinding(ConstraintLayout constraintLayout, LinearLayout linearLayout, SomaXPIconView somaXPIconView, View view, SomaTextView somaTextView) {
        this.ColorUtilsCompanion = constraintLayout;
        this.FlutterError = linearLayout;
        this.IsEnabledMessage = somaXPIconView;
        this.IsEnabledMessageCompanion = view;
        this.ColorUtils = somaTextView;
    }

    public static SomaXpCardHeaderBinding FlutterError(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 29;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        View viewInflate = layoutInflater.inflate(R.layout.Messages_gKt, viewGroup, false);
        viewGroup.addView(viewInflate);
        SomaXpCardHeaderBinding somaXpCardHeaderBindingIsEnabledMessage = IsEnabledMessage(viewInflate);
        int i4 = ToggleMessageCompanion + 81;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
        return somaXpCardHeaderBindingIsEnabledMessage;
    }

    private static SomaXpCardHeaderBinding IsEnabledMessage(View view) {
        int i = 2 % 2;
        int i2 = R.id.ICustomTabsCallback;
        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i2);
        if (linearLayout != null) {
            int i3 = ToggleMessageCompanion + 41;
            WakelockPlusApiCompanion = i3 % 128;
            int i4 = i3 % 2;
            i2 = R.id._BOUNDARY;
            SomaXPIconView somaXPIconView = (SomaXPIconView) ViewBindings.findChildViewById(view, i2);
            if (somaXPIconView != null) {
                int i5 = WakelockPlusApiCompanion + 103;
                ToggleMessageCompanion = i5 % 128;
                if (i5 % 2 == 0) {
                    ViewBindings.findChildViewById(view, R.id.ICustomTabsCallbackDefault);
                    throw null;
                }
                i2 = R.id.ICustomTabsCallbackDefault;
                View viewFindChildViewById = ViewBindings.findChildViewById(view, i2);
                if (viewFindChildViewById != null) {
                    i2 = R.id._CREATION;
                    SomaTextView somaTextView = (SomaTextView) ViewBindings.findChildViewById(view, i2);
                    if (somaTextView != null) {
                        SomaXpCardHeaderBinding somaXpCardHeaderBinding = new SomaXpCardHeaderBinding((ConstraintLayout) view, linearLayout, somaXPIconView, viewFindChildViewById, somaTextView);
                        int i6 = WakelockPlusApiCompanion + 61;
                        ToggleMessageCompanion = i6 % 128;
                        if (i6 % 2 == 0) {
                            int i7 = 15 / 0;
                        }
                        return somaXpCardHeaderBinding;
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    private ConstraintLayout ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 17;
        int i3 = i2 % 128;
        ToggleMessageCompanion = i3;
        int i4 = i2 % 2;
        ConstraintLayout constraintLayout = this.ColorUtilsCompanion;
        int i5 = i3 + 105;
        WakelockPlusApiCompanion = i5 % 128;
        int i6 = i5 % 2;
        return constraintLayout;
    }
}

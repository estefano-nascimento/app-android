package com.xpinc.soma.inputs.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.xpinc.soma.buttons.SomaValueActionButton;
import com.xpinc.soma.inputs.R;
import com.xpinc.soma.textfield.SomaCurrencyEditText;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes5.dex */
public final class SomaTransactionsBinding implements ViewBinding {
    public final View ColorUtils;
    public final AppCompatImageView ColorUtilsCompanion;
    public final ConstraintLayout FlutterError;
    public final SomaTextView IsEnabledMessage;
    public final SomaCurrencyEditText IsEnabledMessageCompanion;
    public final SomaValueActionButton Messages_gKt;
    public final SomaTextView ToggleMessage;
    public final SomaValueActionButton ToggleMessageCompanion;
    public final SomaValueActionButton WakelockPlusApi;
    public final SomaTextView WakelockPlusApiCompanion;
    private final View WakelockPlusApiCompanioncodec2;

    private SomaTransactionsBinding(View view, AppCompatImageView appCompatImageView, ConstraintLayout constraintLayout, View view2, SomaTextView somaTextView, SomaCurrencyEditText somaCurrencyEditText, SomaValueActionButton somaValueActionButton, SomaValueActionButton somaValueActionButton2, SomaValueActionButton somaValueActionButton3, SomaTextView somaTextView2, SomaTextView somaTextView3) {
        this.WakelockPlusApiCompanioncodec2 = view;
        this.ColorUtilsCompanion = appCompatImageView;
        this.FlutterError = constraintLayout;
        this.ColorUtils = view2;
        this.IsEnabledMessage = somaTextView;
        this.IsEnabledMessageCompanion = somaCurrencyEditText;
        this.ToggleMessageCompanion = somaValueActionButton;
        this.Messages_gKt = somaValueActionButton2;
        this.WakelockPlusApi = somaValueActionButton3;
        this.WakelockPlusApiCompanion = somaTextView2;
        this.ToggleMessage = somaTextView3;
    }

    public static SomaTransactionsBinding ColorUtilsCompanion(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        View viewFindChildViewById;
        if (viewGroup == null) {
            throw new NullPointerException("parent");
        }
        layoutInflater.inflate(R.layout.FlutterError, viewGroup);
        int i = R.id.ColorUtils;
        AppCompatImageView appCompatImageView = (AppCompatImageView) ViewBindings.findChildViewById(viewGroup, i);
        if (appCompatImageView != null) {
            i = R.id.ColorUtilsCompanion;
            ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(viewGroup, i);
            if (constraintLayout != null && (viewFindChildViewById = ViewBindings.findChildViewById(viewGroup, (i = R.id.IsEnabledMessage))) != null) {
                i = R.id.FlutterError;
                SomaTextView somaTextView = (SomaTextView) ViewBindings.findChildViewById(viewGroup, i);
                if (somaTextView != null) {
                    i = R.id.IsEnabledMessageCompanion;
                    SomaCurrencyEditText somaCurrencyEditText = (SomaCurrencyEditText) ViewBindings.findChildViewById(viewGroup, i);
                    if (somaCurrencyEditText != null) {
                        i = R.id.WakelockPlusApi;
                        SomaValueActionButton somaValueActionButton = (SomaValueActionButton) ViewBindings.findChildViewById(viewGroup, i);
                        if (somaValueActionButton != null) {
                            i = R.id.ToggleMessage;
                            SomaValueActionButton somaValueActionButton2 = (SomaValueActionButton) ViewBindings.findChildViewById(viewGroup, i);
                            if (somaValueActionButton2 != null) {
                                i = R.id.WakelockPlusApiCompanion;
                                SomaValueActionButton somaValueActionButton3 = (SomaValueActionButton) ViewBindings.findChildViewById(viewGroup, i);
                                if (somaValueActionButton3 != null) {
                                    i = R.id.ArtificialStackFrames;
                                    SomaTextView somaTextView2 = (SomaTextView) ViewBindings.findChildViewById(viewGroup, i);
                                    if (somaTextView2 != null) {
                                        i = R.id.WakelockPlusApiCompanioncodec2;
                                        SomaTextView somaTextView3 = (SomaTextView) ViewBindings.findChildViewById(viewGroup, i);
                                        if (somaTextView3 != null) {
                                            return new SomaTransactionsBinding(viewGroup, appCompatImageView, constraintLayout, viewFindChildViewById, somaTextView, somaCurrencyEditText, somaValueActionButton, somaValueActionButton2, somaValueActionButton3, somaTextView2, somaTextView3);
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewGroup.getResources().getResourceName(i)));
    }

    @Override // androidx.viewbinding.ViewBinding
    public final View getRoot() {
        return this.WakelockPlusApiCompanioncodec2;
    }
}

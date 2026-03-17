package com.xpinc.soma.inputtransaction.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.xpinc.soma.inputtransaction.R;
import com.xpinc.soma.textfield.SomaCurrencyEditText;

/* JADX INFO: loaded from: classes2.dex */
public final class ValueEditTextBinding implements ViewBinding {
    public final LinearLayout ColorUtils;
    public final View ColorUtilsCompanion;
    public final AppCompatTextView FlutterError;
    public final AppCompatTextView IsEnabledMessage;
    public final AppCompatImageView IsEnabledMessageCompanion;
    public final LinearLayout Messages_gKt;
    public final View ToggleMessage;
    public final AppCompatTextView ToggleMessageCompanion;
    public final LinearLayout WakelockPlusApi;
    public final SomaCurrencyEditText WakelockPlusApiCompanion;
    private final LinearLayout WakelockPlusApiCompanionExternalSyntheticLambda1;

    private ValueEditTextBinding(LinearLayout linearLayout, LinearLayout linearLayout2, View view, AppCompatImageView appCompatImageView, AppCompatTextView appCompatTextView, AppCompatTextView appCompatTextView2, LinearLayout linearLayout3, AppCompatTextView appCompatTextView3, View view2, LinearLayout linearLayout4, SomaCurrencyEditText somaCurrencyEditText) {
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = linearLayout;
        this.ColorUtils = linearLayout2;
        this.ColorUtilsCompanion = view;
        this.IsEnabledMessageCompanion = appCompatImageView;
        this.FlutterError = appCompatTextView;
        this.IsEnabledMessage = appCompatTextView2;
        this.Messages_gKt = linearLayout3;
        this.ToggleMessageCompanion = appCompatTextView3;
        this.ToggleMessage = view2;
        this.WakelockPlusApi = linearLayout4;
        this.WakelockPlusApiCompanion = somaCurrencyEditText;
    }

    public static ValueEditTextBinding ColorUtilsCompanion(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        View viewFindChildViewById;
        View viewFindChildViewById2;
        View viewInflate = layoutInflater.inflate(R.layout.FlutterError, viewGroup, false);
        viewGroup.addView(viewInflate);
        int i = R.id.IsEnabledMessageCompanion;
        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(viewInflate, i);
        if (linearLayout != null && (viewFindChildViewById = ViewBindings.findChildViewById(viewInflate, (i = R.id.FlutterError))) != null) {
            i = R.id.ColorUtils;
            AppCompatImageView appCompatImageView = (AppCompatImageView) ViewBindings.findChildViewById(viewInflate, i);
            if (appCompatImageView != null) {
                i = R.id.ColorUtilsCompanion;
                AppCompatTextView appCompatTextView = (AppCompatTextView) ViewBindings.findChildViewById(viewInflate, i);
                if (appCompatTextView != null) {
                    i = R.id.IsEnabledMessage;
                    AppCompatTextView appCompatTextView2 = (AppCompatTextView) ViewBindings.findChildViewById(viewInflate, i);
                    if (appCompatTextView2 != null) {
                        i = R.id.Messages_gKt;
                        LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(viewInflate, i);
                        if (linearLayout2 != null) {
                            i = R.id.WakelockPlusApiCompanion;
                            AppCompatTextView appCompatTextView3 = (AppCompatTextView) ViewBindings.findChildViewById(viewInflate, i);
                            if (appCompatTextView3 != null && (viewFindChildViewById2 = ViewBindings.findChildViewById(viewInflate, (i = R.id.ToggleMessageCompanion))) != null) {
                                i = R.id.WakelockPlusApi;
                                LinearLayout linearLayout3 = (LinearLayout) ViewBindings.findChildViewById(viewInflate, i);
                                if (linearLayout3 != null) {
                                    i = R.id.ToggleMessage;
                                    SomaCurrencyEditText somaCurrencyEditText = (SomaCurrencyEditText) ViewBindings.findChildViewById(viewInflate, i);
                                    if (somaCurrencyEditText != null) {
                                        return new ValueEditTextBinding((LinearLayout) viewInflate, linearLayout, viewFindChildViewById, appCompatImageView, appCompatTextView, appCompatTextView2, linearLayout2, appCompatTextView3, viewFindChildViewById2, linearLayout3, somaCurrencyEditText);
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i)));
    }

    @Override // androidx.viewbinding.ViewBinding
    public final /* bridge */ /* synthetic */ View getRoot() {
        return this.WakelockPlusApiCompanionExternalSyntheticLambda1;
    }
}

package com.xpinc.soma.cells.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.xpinc.soma.cells.R;
import com.xpinc.soma.typography.LinkText;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes10.dex */
public final class ViewSomaListNotificationBinding implements ViewBinding {
    public final SomaTextView ColorUtils;
    public final LinkText ColorUtilsCompanion;
    public final SomaTextView FlutterError;
    public final ConstraintLayout IsEnabledMessage;
    public final ImageView IsEnabledMessageCompanion;
    public final SomaTextView WakelockPlusApi;
    private final ConstraintLayout WakelockPlusApiCompanion;

    private ViewSomaListNotificationBinding(ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, ImageView imageView, LinkText linkText, SomaTextView somaTextView, SomaTextView somaTextView2, SomaTextView somaTextView3) {
        this.WakelockPlusApiCompanion = constraintLayout;
        this.IsEnabledMessage = constraintLayout2;
        this.IsEnabledMessageCompanion = imageView;
        this.ColorUtilsCompanion = linkText;
        this.FlutterError = somaTextView;
        this.ColorUtils = somaTextView2;
        this.WakelockPlusApi = somaTextView3;
    }

    public static ViewSomaListNotificationBinding ColorUtils(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        View viewInflate = layoutInflater.inflate(R.layout.ICustomTabsCallback, viewGroup, false);
        viewGroup.addView(viewInflate);
        ConstraintLayout constraintLayout = (ConstraintLayout) viewInflate;
        int i = R.id.WakelockPlusApiCompanion;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(viewInflate, i);
        if (imageView != null) {
            i = R.id.Messages_gKt;
            LinkText linkText = (LinkText) ViewBindings.findChildViewById(viewInflate, i);
            if (linkText != null) {
                i = R.id._CREATION;
                SomaTextView somaTextView = (SomaTextView) ViewBindings.findChildViewById(viewInflate, i);
                if (somaTextView != null) {
                    i = R.id.CoroutineDebuggingKt;
                    SomaTextView somaTextView2 = (SomaTextView) ViewBindings.findChildViewById(viewInflate, i);
                    if (somaTextView2 != null) {
                        i = R.id._BOUNDARY;
                        SomaTextView somaTextView3 = (SomaTextView) ViewBindings.findChildViewById(viewInflate, i);
                        if (somaTextView3 != null) {
                            return new ViewSomaListNotificationBinding(constraintLayout, constraintLayout, imageView, linkText, somaTextView, somaTextView2, somaTextView3);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i)));
    }

    @Override // androidx.viewbinding.ViewBinding
    public final /* bridge */ /* synthetic */ View getRoot() {
        return this.WakelockPlusApiCompanion;
    }
}

package com.xpinc.soma.cards.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.xpinc.soma.cards.R;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes5.dex */
public final class ViewSomaSuggestionInfoItemBinding implements ViewBinding {
    private final ConstraintLayout ColorUtils;
    public final AppCompatImageView FlutterError;
    public final AppCompatImageView IsEnabledMessage;
    public final SomaTextView IsEnabledMessageCompanion;

    private ViewSomaSuggestionInfoItemBinding(ConstraintLayout constraintLayout, AppCompatImageView appCompatImageView, SomaTextView somaTextView, AppCompatImageView appCompatImageView2) {
        this.ColorUtils = constraintLayout;
        this.FlutterError = appCompatImageView;
        this.IsEnabledMessageCompanion = somaTextView;
        this.IsEnabledMessage = appCompatImageView2;
    }

    public static ViewSomaSuggestionInfoItemBinding IsEnabledMessage(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        View viewInflate = layoutInflater.inflate(R.layout.INotificationSideChannelStub, viewGroup, false);
        viewGroup.addView(viewInflate);
        int i = R.id.ActivityViewModelLazyKtviewModelsfactoryPromise2;
        AppCompatImageView appCompatImageView = (AppCompatImageView) ViewBindings.findChildViewById(viewInflate, i);
        if (appCompatImageView != null) {
            i = R.id.ActivityViewModelLazyKtviewModels2;
            SomaTextView somaTextView = (SomaTextView) ViewBindings.findChildViewById(viewInflate, i);
            if (somaTextView != null) {
                i = R.id.ActivityViewModelLazyKtviewModels4;
                AppCompatImageView appCompatImageView2 = (AppCompatImageView) ViewBindings.findChildViewById(viewInflate, i);
                if (appCompatImageView2 != null) {
                    return new ViewSomaSuggestionInfoItemBinding((ConstraintLayout) viewInflate, appCompatImageView, somaTextView, appCompatImageView2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i)));
    }

    @Override // androidx.viewbinding.ViewBinding
    public final /* bridge */ /* synthetic */ View getRoot() {
        return this.ColorUtils;
    }
}

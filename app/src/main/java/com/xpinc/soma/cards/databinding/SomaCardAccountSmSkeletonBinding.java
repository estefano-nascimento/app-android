package com.xpinc.soma.cards.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.xpinc.soma.cards.R;

/* JADX INFO: loaded from: classes10.dex */
public final class SomaCardAccountSmSkeletonBinding implements ViewBinding {
    private final View ColorUtilsCompanion;
    public final ConstraintLayout IsEnabledMessage;

    private SomaCardAccountSmSkeletonBinding(View view, ConstraintLayout constraintLayout) {
        this.ColorUtilsCompanion = view;
        this.IsEnabledMessage = constraintLayout;
    }

    public static SomaCardAccountSmSkeletonBinding IsEnabledMessageCompanion(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        layoutInflater.inflate(R.layout.IsEnabledMessageCompanion, viewGroup);
        int i = R.id.MediaSessionCompatCallback;
        ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(viewGroup, i);
        if (constraintLayout != null) {
            return new SomaCardAccountSmSkeletonBinding(viewGroup, constraintLayout);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewGroup.getResources().getResourceName(i)));
    }

    @Override // androidx.viewbinding.ViewBinding
    public final View getRoot() {
        return this.ColorUtilsCompanion;
    }
}

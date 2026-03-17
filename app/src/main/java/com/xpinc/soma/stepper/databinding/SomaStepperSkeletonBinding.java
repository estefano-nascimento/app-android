package com.xpinc.soma.stepper.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.viewbinding.ViewBinding;
import com.xpinc.soma.stepper.R;

/* JADX INFO: loaded from: classes10.dex */
public final class SomaStepperSkeletonBinding implements ViewBinding {
    private final LinearLayoutCompat FlutterError;

    private SomaStepperSkeletonBinding(LinearLayoutCompat linearLayoutCompat) {
        this.FlutterError = linearLayoutCompat;
    }

    public static SomaStepperSkeletonBinding FlutterError(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        View viewInflate = layoutInflater.inflate(R.layout.ColorUtilsCompanion, viewGroup, false);
        viewGroup.addView(viewInflate);
        if (viewInflate == null) {
            throw new NullPointerException("rootView");
        }
        return new SomaStepperSkeletonBinding((LinearLayoutCompat) viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    public final /* bridge */ /* synthetic */ View getRoot() {
        return this.FlutterError;
    }
}

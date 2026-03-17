package com.xpinc.soma.infoview.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.viewbinding.ViewBinding;
import com.xpinc.soma.infoview.R;

/* JADX INFO: loaded from: classes2.dex */
public final class ViewSomaInfoviewBinding implements ViewBinding {
    public final LinearLayout ColorUtilsCompanion;
    public final LinearLayout IsEnabledMessageCompanion;

    private ViewSomaInfoviewBinding(LinearLayout linearLayout, LinearLayout linearLayout2) {
        this.IsEnabledMessageCompanion = linearLayout;
        this.ColorUtilsCompanion = linearLayout2;
    }

    public static ViewSomaInfoviewBinding ColorUtils(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        View viewInflate = layoutInflater.inflate(R.layout.IsEnabledMessageCompanion, viewGroup, false);
        if (viewInflate == null) {
            throw new NullPointerException("rootView");
        }
        LinearLayout linearLayout = (LinearLayout) viewInflate;
        return new ViewSomaInfoviewBinding(linearLayout, linearLayout);
    }

    @Override // androidx.viewbinding.ViewBinding
    public final /* bridge */ /* synthetic */ View getRoot() {
        return this.IsEnabledMessageCompanion;
    }
}

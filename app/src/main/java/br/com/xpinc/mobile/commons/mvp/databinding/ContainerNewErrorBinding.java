package br.com.xpinc.mobile.commons.mvp.databinding;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.databinding.ViewDataBinding;

/* JADX INFO: loaded from: classes3.dex */
public abstract class ContainerNewErrorBinding extends ViewDataBinding {
    public final LinearLayout ColorUtilsCompanion;
    public final TextView IsEnabledMessageCompanion;

    protected ContainerNewErrorBinding(Object obj, View view, LinearLayout linearLayout, TextView textView) {
        super(obj, view, 0);
        this.ColorUtilsCompanion = linearLayout;
        this.IsEnabledMessageCompanion = textView;
    }
}

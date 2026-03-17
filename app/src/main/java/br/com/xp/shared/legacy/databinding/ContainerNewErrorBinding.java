package br.com.xp.shared.legacy.databinding;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.databinding.ViewDataBinding;

/* JADX INFO: loaded from: classes3.dex */
public abstract class ContainerNewErrorBinding extends ViewDataBinding {
    public final LinearLayout ColorUtils;
    public final TextView IsEnabledMessage;

    protected ContainerNewErrorBinding(Object obj, View view, LinearLayout linearLayout, TextView textView) {
        super(obj, view, 0);
        this.ColorUtils = linearLayout;
        this.IsEnabledMessage = textView;
    }
}

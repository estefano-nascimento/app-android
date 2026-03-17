package br.com.xp.xpviewcomponents.databinding;

import android.view.View;
import android.widget.TextView;
import androidx.databinding.ViewDataBinding;

/* JADX INFO: loaded from: classes3.dex */
public abstract class ViewOrderHeaderBinding extends ViewDataBinding {
    public final TextView ColorUtils;
    public final TextView FlutterError;

    protected ViewOrderHeaderBinding(Object obj, View view, TextView textView, TextView textView2) {
        super(obj, view, 0);
        this.FlutterError = textView;
        this.ColorUtils = textView2;
    }
}

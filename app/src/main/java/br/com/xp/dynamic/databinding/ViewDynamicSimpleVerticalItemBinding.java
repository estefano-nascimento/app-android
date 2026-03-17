package br.com.xp.dynamic.databinding;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import br.com.xp.dynamic.data.model.SimpleVO;

/* JADX INFO: loaded from: classes2.dex */
public abstract class ViewDynamicSimpleVerticalItemBinding extends ViewDataBinding {
    public final TextView ColorUtilsCompanion;

    @Bindable
    protected SimpleVO FlutterError;
    public final LinearLayout IsEnabledMessage;
    public final TextView IsEnabledMessageCompanion;

    public abstract void ColorUtils(SimpleVO simpleVO);

    protected ViewDynamicSimpleVerticalItemBinding(Object obj, View view, LinearLayout linearLayout, TextView textView, TextView textView2) {
        super(obj, view, 0);
        this.IsEnabledMessage = linearLayout;
        this.IsEnabledMessageCompanion = textView;
        this.ColorUtilsCompanion = textView2;
    }
}

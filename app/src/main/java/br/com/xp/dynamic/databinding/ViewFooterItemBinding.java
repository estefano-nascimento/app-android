package br.com.xp.dynamic.databinding;

import android.view.View;
import android.widget.TextView;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import br.com.xp.dynamic.data.model.FooterItemVO;

/* JADX INFO: loaded from: classes2.dex */
public abstract class ViewFooterItemBinding extends ViewDataBinding {
    public final TextView ColorUtilsCompanion;
    public final TextView FlutterError;

    @Bindable
    protected FooterItemVO IsEnabledMessage;

    public abstract void ColorUtils(FooterItemVO footerItemVO);

    protected ViewFooterItemBinding(Object obj, View view, TextView textView, TextView textView2) {
        super(obj, view, 0);
        this.FlutterError = textView;
        this.ColorUtilsCompanion = textView2;
    }
}

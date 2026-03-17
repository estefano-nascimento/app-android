package br.com.xp.dynamic.databinding;

import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import br.com.xp.dynamic.data.model.SimpleVO;

/* JADX INFO: loaded from: classes2.dex */
public abstract class ViewDynamicSimpleHeaderItemBinding extends ViewDataBinding {

    @Bindable
    protected SimpleVO ColorUtils;
    public final RelativeLayout ColorUtilsCompanion;
    public final TextView FlutterError;

    public abstract void ColorUtils(SimpleVO simpleVO);

    protected ViewDynamicSimpleHeaderItemBinding(Object obj, View view, RelativeLayout relativeLayout, TextView textView) {
        super(obj, view, 0);
        this.ColorUtilsCompanion = relativeLayout;
        this.FlutterError = textView;
    }
}

package br.com.xp.dynamic.databinding;

import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import br.com.xp.dynamic.data.model.SimpleVO;

/* JADX INFO: loaded from: classes2.dex */
public abstract class ViewDynamicCenterValueHeaderItemBinding extends ViewDataBinding {

    @Bindable
    protected SimpleVO ColorUtils;
    public final RelativeLayout ColorUtilsCompanion;
    public final TextView IsEnabledMessage;
    public final TextView IsEnabledMessageCompanion;

    public abstract void IsEnabledMessageCompanion(SimpleVO simpleVO);

    protected ViewDynamicCenterValueHeaderItemBinding(Object obj, View view, RelativeLayout relativeLayout, TextView textView, TextView textView2) {
        super(obj, view, 0);
        this.ColorUtilsCompanion = relativeLayout;
        this.IsEnabledMessage = textView;
        this.IsEnabledMessageCompanion = textView2;
    }
}

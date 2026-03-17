package br.com.xp.dynamic.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import br.com.xp.dynamic.data.model.StackHeaderItemVO;
import br.com.xp.dynamic.domain.ActionControl;

/* JADX INFO: loaded from: classes2.dex */
public abstract class ViewDynamicWealthHeaderStackDatabindingItemBinding extends ViewDataBinding {

    @Bindable
    protected StackHeaderItemVO ColorUtils;
    public final TextView ColorUtilsCompanion;
    public final ImageView FlutterError;

    @Bindable
    protected ActionControl IsEnabledMessage;
    public final ImageView IsEnabledMessageCompanion;
    public final TextView WakelockPlusApiCompanion;

    public abstract void ColorUtilsCompanion(ActionControl actionControl);

    public abstract void IsEnabledMessage(StackHeaderItemVO stackHeaderItemVO);

    protected ViewDynamicWealthHeaderStackDatabindingItemBinding(Object obj, View view, ImageView imageView, ImageView imageView2, TextView textView, TextView textView2) {
        super(obj, view, 0);
        this.IsEnabledMessageCompanion = imageView;
        this.FlutterError = imageView2;
        this.ColorUtilsCompanion = textView;
        this.WakelockPlusApiCompanion = textView2;
    }
}

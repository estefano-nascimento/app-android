package br.com.xp.push.databinding;

import android.view.View;
import android.widget.CheckBox;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import br.com.xp.push.shoppingCart.presentation.fragment.sign.presentation.PushSignViewModel;

/* JADX INFO: loaded from: classes3.dex */
public abstract class FragmentPushSignBinding extends ViewDataBinding {

    @Bindable
    protected PushSignViewModel FlutterError;
    public final CheckBox IsEnabledMessageCompanion;

    public abstract void ColorUtilsCompanion(PushSignViewModel pushSignViewModel);

    protected FragmentPushSignBinding(Object obj, View view, CheckBox checkBox) {
        super(obj, view, 2);
        this.IsEnabledMessageCompanion = checkBox;
    }
}

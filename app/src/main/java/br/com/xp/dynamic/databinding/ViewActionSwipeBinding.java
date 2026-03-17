package br.com.xp.dynamic.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import br.com.xp.dynamic.data.model.ButtonVO;

/* JADX INFO: loaded from: classes2.dex */
public abstract class ViewActionSwipeBinding extends ViewDataBinding {

    @Bindable
    protected ButtonVO ColorUtils;
    public final ConstraintLayout ColorUtilsCompanion;
    public final ImageView FlutterError;
    public final TextView IsEnabledMessageCompanion;

    public abstract void ColorUtilsCompanion(ButtonVO buttonVO);

    protected ViewActionSwipeBinding(Object obj, View view, TextView textView, ImageView imageView, ConstraintLayout constraintLayout) {
        super(obj, view, 0);
        this.IsEnabledMessageCompanion = textView;
        this.FlutterError = imageView;
        this.ColorUtilsCompanion = constraintLayout;
    }
}

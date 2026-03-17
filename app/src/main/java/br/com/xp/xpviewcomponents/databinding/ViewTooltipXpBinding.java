package br.com.xp.xpviewcomponents.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;

/* JADX INFO: loaded from: classes3.dex */
public abstract class ViewTooltipXpBinding extends ViewDataBinding {
    public final TextView ColorUtils;
    public final ImageView ColorUtilsCompanion;
    public final ConstraintLayout FlutterError;
    public final CardView IsEnabledMessage;

    @Bindable
    protected String IsEnabledMessageCompanion;

    public abstract void ColorUtils(String str);

    protected ViewTooltipXpBinding(Object obj, View view, CardView cardView, ImageView imageView, ConstraintLayout constraintLayout, TextView textView) {
        super(obj, view, 0);
        this.IsEnabledMessage = cardView;
        this.ColorUtilsCompanion = imageView;
        this.FlutterError = constraintLayout;
        this.ColorUtils = textView;
    }
}

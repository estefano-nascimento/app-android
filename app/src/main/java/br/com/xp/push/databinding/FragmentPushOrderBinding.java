package br.com.xp.push.databinding;

import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xp.push.shoppingCart.presentation.fragment.order.presentation.PushOrderViewModel;

/* JADX INFO: loaded from: classes3.dex */
public abstract class FragmentPushOrderBinding extends ViewDataBinding {
    public final ConstraintLayout ColorUtils;
    public final TextView ColorUtilsCompanion;
    public final Group FlutterError;
    public final RecyclerView IsEnabledMessage;

    @Bindable
    protected PushOrderViewModel IsEnabledMessageCompanion;
    public final TextView Messages_gKt;
    public final TextView ToggleMessage;
    public final TextView ToggleMessageCompanion;

    public abstract void IsEnabledMessageCompanion(PushOrderViewModel pushOrderViewModel);

    protected FragmentPushOrderBinding(Object obj, View view, ConstraintLayout constraintLayout, Group group, RecyclerView recyclerView, TextView textView, TextView textView2, TextView textView3, TextView textView4) {
        super(obj, view, 4);
        this.ColorUtils = constraintLayout;
        this.FlutterError = group;
        this.IsEnabledMessage = recyclerView;
        this.ColorUtilsCompanion = textView;
        this.Messages_gKt = textView2;
        this.ToggleMessage = textView3;
        this.ToggleMessageCompanion = textView4;
    }
}

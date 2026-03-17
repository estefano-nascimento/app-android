package br.com.xp.dynamic.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import br.com.xp.dynamic.data.model.FeedItemVO;
import br.com.xp.dynamic.domain.ActionFeedControl;

/* JADX INFO: loaded from: classes2.dex */
public abstract class ViewDynamicFeedItemBinding extends ViewDataBinding {

    @Bindable
    protected FeedItemVO ColorUtils;

    @Bindable
    protected ActionFeedControl ColorUtilsCompanion;
    public final ConstraintLayout FlutterError;
    public final ImageView IsEnabledMessage;
    public final ImageView IsEnabledMessageCompanion;
    public final View ToggleMessage;
    public final TextView WakelockPlusApi;
    public final TextView WakelockPlusApiCompanion;

    public abstract void ColorUtils(ActionFeedControl actionFeedControl);

    public abstract void IsEnabledMessageCompanion(FeedItemVO feedItemVO);

    protected ViewDynamicFeedItemBinding(Object obj, View view, ImageView imageView, ImageView imageView2, ConstraintLayout constraintLayout, TextView textView, TextView textView2, View view2) {
        super(obj, view, 0);
        this.IsEnabledMessage = imageView;
        this.IsEnabledMessageCompanion = imageView2;
        this.FlutterError = constraintLayout;
        this.WakelockPlusApi = textView;
        this.WakelockPlusApiCompanion = textView2;
        this.ToggleMessage = view2;
    }
}

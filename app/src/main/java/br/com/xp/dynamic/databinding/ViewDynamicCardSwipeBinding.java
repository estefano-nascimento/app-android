package br.com.xp.dynamic.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.Barrier;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import br.com.xp.dynamic.component.ActionImageViewGroup;
import br.com.xp.dynamic.component.PopulateItemsViewGroup;
import br.com.xp.dynamic.component.XPDynamicButtonsViewGroup;
import br.com.xp.dynamic.data.model.CardVO;
import br.com.xp.dynamic.domain.ActionCardControl;
import br.com.xp.dynamic.domain.ClickCardControl;
import com.daimajia.swipe.SwipeLayout;

/* JADX INFO: loaded from: classes.dex */
public abstract class ViewDynamicCardSwipeBinding extends ViewDataBinding {
    public final TextView ArtificialStackFrames;
    public final Barrier ColorUtils;
    public final LinearLayout ColorUtilsCompanion;

    @Bindable
    protected ActionCardControl FlutterError;
    public final View ICustomTabsCallback;
    public final View ICustomTabsCallbackDefault;
    public final ImageView IsEnabledMessage;
    public final XPDynamicButtonsViewGroup IsEnabledMessageCompanion;
    public final ActionImageViewGroup Messages_gKt;
    public final ActionImageViewGroup ToggleMessage;

    @Bindable
    protected CardVO ToggleMessageCompanion;

    @Bindable
    protected ClickCardControl WakelockPlusApi;
    public final TextView WakelockPlusApiCodec;
    public final PopulateItemsViewGroup WakelockPlusApiCompanion;
    public final TextView WakelockPlusApiCompanionExternalSyntheticLambda0;
    public final SwipeLayout WakelockPlusApiCompanionExternalSyntheticLambda1;
    public final TextView WakelockPlusApiCompanioncodec2;
    public final TextView _BOUNDARY;

    public abstract void FlutterError(CardVO cardVO);

    public abstract void FlutterError(ActionCardControl actionCardControl);

    public abstract void IsEnabledMessage(ClickCardControl clickCardControl);

    protected ViewDynamicCardSwipeBinding(Object obj, View view, XPDynamicButtonsViewGroup xPDynamicButtonsViewGroup, LinearLayout linearLayout, Barrier barrier, ImageView imageView, PopulateItemsViewGroup populateItemsViewGroup, ActionImageViewGroup actionImageViewGroup, ActionImageViewGroup actionImageViewGroup2, SwipeLayout swipeLayout, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5, View view2, View view3) {
        super(obj, view, 0);
        this.IsEnabledMessageCompanion = xPDynamicButtonsViewGroup;
        this.ColorUtilsCompanion = linearLayout;
        this.ColorUtils = barrier;
        this.IsEnabledMessage = imageView;
        this.WakelockPlusApiCompanion = populateItemsViewGroup;
        this.ToggleMessage = actionImageViewGroup;
        this.Messages_gKt = actionImageViewGroup2;
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = swipeLayout;
        this.WakelockPlusApiCompanioncodec2 = textView;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = textView2;
        this.ArtificialStackFrames = textView3;
        this.WakelockPlusApiCodec = textView4;
        this._BOUNDARY = textView5;
        this.ICustomTabsCallbackDefault = view2;
        this.ICustomTabsCallback = view3;
    }
}

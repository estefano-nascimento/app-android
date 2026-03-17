package br.com.xpinc.stock.dynamic.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.Barrier;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.stock.dynamic.component.ActionImageViewGroup;
import br.com.xpinc.stock.dynamic.component.PopulateItemsViewGroup;
import br.com.xpinc.stock.dynamic.component.XPDynamicButtonsViewGroupStock;
import br.com.xpinc.stock.dynamic.data.model.CardVO;
import br.com.xpinc.stock.dynamic.domain.ActionCardControl;
import br.com.xpinc.stock.dynamic.domain.ClickCardControl;
import com.daimajia.swipe.SwipeLayout;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes3.dex */
public abstract class ViewDynamicCardSwipeStockBinding extends ViewDataBinding {
    public final SomaTextView ArtificialStackFrames;
    public final Barrier ColorUtils;
    public final ImageView ColorUtilsCompanion;

    @Bindable
    protected ActionCardControl FlutterError;
    public final SomaTextView ICustomTabsCallback;
    public final View ICustomTabsCallbackDefault;
    public final LinearLayout IsEnabledMessage;
    public final XPDynamicButtonsViewGroupStock IsEnabledMessageCompanion;
    public final PopulateItemsViewGroup Messages_gKt;
    public final ActionImageViewGroup ToggleMessage;

    @Bindable
    protected CardVO ToggleMessageCompanion;

    @Bindable
    protected ClickCardControl WakelockPlusApi;
    public final SwipeLayout WakelockPlusApiCodec;
    public final ActionImageViewGroup WakelockPlusApiCompanion;
    public final SomaTextView WakelockPlusApiCompanionExternalSyntheticLambda0;
    public final SomaTextView WakelockPlusApiCompanionExternalSyntheticLambda1;
    public final SomaTextView WakelockPlusApiCompanioncodec2;
    public final View _BOUNDARY;

    public abstract void IsEnabledMessage(ActionCardControl actionCardControl);

    public abstract void IsEnabledMessage(ClickCardControl clickCardControl);

    public abstract void IsEnabledMessageCompanion(CardVO cardVO);

    protected ViewDynamicCardSwipeStockBinding(Object obj, View view, XPDynamicButtonsViewGroupStock xPDynamicButtonsViewGroupStock, LinearLayout linearLayout, Barrier barrier, ImageView imageView, PopulateItemsViewGroup populateItemsViewGroup, ActionImageViewGroup actionImageViewGroup, ActionImageViewGroup actionImageViewGroup2, SwipeLayout swipeLayout, SomaTextView somaTextView, SomaTextView somaTextView2, SomaTextView somaTextView3, SomaTextView somaTextView4, SomaTextView somaTextView5, View view2, View view3) {
        super(obj, view, 0);
        this.IsEnabledMessageCompanion = xPDynamicButtonsViewGroupStock;
        this.IsEnabledMessage = linearLayout;
        this.ColorUtils = barrier;
        this.ColorUtilsCompanion = imageView;
        this.Messages_gKt = populateItemsViewGroup;
        this.WakelockPlusApiCompanion = actionImageViewGroup;
        this.ToggleMessage = actionImageViewGroup2;
        this.WakelockPlusApiCodec = swipeLayout;
        this.WakelockPlusApiCompanioncodec2 = somaTextView;
        this.ArtificialStackFrames = somaTextView2;
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = somaTextView3;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = somaTextView4;
        this.ICustomTabsCallback = somaTextView5;
        this.ICustomTabsCallbackDefault = view2;
        this._BOUNDARY = view3;
    }
}

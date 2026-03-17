package br.com.xp.push.databinding;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.ViewFlipper;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import br.com.xp.push.shoppingCart.presentation.ShoppingCartViewModel;
import br.com.xp.xpviewcomponents.databinding.ToolbarWhiteBinding;
import com.xpinc.soma.buttons.SomaButton;

/* JADX INFO: loaded from: classes3.dex */
public abstract class ActivityShoppingCartBinding extends ViewDataBinding {
    public final ViewFlipper ArtificialStackFrames;
    public final SomaButton ColorUtils;
    public final SomaButton ColorUtilsCompanion;
    public final ConstraintLayout FlutterError;
    public final SomaButton IsEnabledMessage;
    public final SomaButton IsEnabledMessageCompanion;
    public final TextView Messages_gKt;
    public final TextView ToggleMessage;

    @Bindable
    protected ShoppingCartViewModel ToggleMessageCompanion;
    public final ImageView WakelockPlusApi;
    public final ToolbarWhiteBinding WakelockPlusApiCodec;
    public final FrameLayout WakelockPlusApiCompanion;

    public abstract void FlutterError(ShoppingCartViewModel shoppingCartViewModel);

    protected ActivityShoppingCartBinding(Object obj, View view, SomaButton somaButton, SomaButton somaButton2, SomaButton somaButton3, ConstraintLayout constraintLayout, SomaButton somaButton4, FrameLayout frameLayout, ImageView imageView, TextView textView, TextView textView2, ToolbarWhiteBinding toolbarWhiteBinding, ViewFlipper viewFlipper) {
        super(obj, view, 8);
        this.ColorUtilsCompanion = somaButton;
        this.IsEnabledMessageCompanion = somaButton2;
        this.ColorUtils = somaButton3;
        this.FlutterError = constraintLayout;
        this.IsEnabledMessage = somaButton4;
        this.WakelockPlusApiCompanion = frameLayout;
        this.WakelockPlusApi = imageView;
        this.Messages_gKt = textView;
        this.ToggleMessage = textView2;
        this.WakelockPlusApiCodec = toolbarWhiteBinding;
        this.ArtificialStackFrames = viewFlipper;
    }
}

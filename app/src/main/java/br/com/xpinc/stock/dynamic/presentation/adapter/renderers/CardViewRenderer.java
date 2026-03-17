package br.com.xpinc.stock.dynamic.presentation.adapter.renderers;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xpinc.stock.commons.extensions.ViewExtensionsKt;
import br.com.xpinc.stock.dynamic.component.XPDynamicCardStock;
import br.com.xpinc.stock.dynamic.data.model.CardVO;
import br.com.xpinc.stock.dynamic.data.model.SimpleVO;
import br.com.xpinc.stock.dynamic.databinding.ViewDynamicCardSwipeStockBinding;
import br.com.xpinc.stock.dynamic.domain.ActionCardControl;
import br.com.xpinc.stock.dynamic.domain.ClickCardControl;
import br.com.xpinc.stock.dynamic.domain.FavoriteControl;
import com.dynatrace.android.callback.Callback;
import com.fasterxml.jackson.databind.ObjectMapper;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J/\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0016\u0010\u000e\u001a\u0004\u0018\u00010\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0011R\u0014\u0010\u0015\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\u000b\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0016\u0010\u0013\u001a\u0004\u0018\u00010\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0016\u0010\u0018\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u0016"}, d2 = {"Lbr/com/xpinc/stock/dynamic/presentation/adapter/renderers/CardViewRenderer;", "Lbr/com/xpinc/stock/dynamic/presentation/adapter/renderers/ViewRenderer;", "Lbr/com/xpinc/stock/dynamic/presentation/adapter/renderers/CardViewHolder;", "Lbr/com/xpinc/stock/dynamic/data/model/SimpleVO;", "p0", "p1", "", "p2", "", "p3", "", "ColorUtilsCompanion", "(Lbr/com/xpinc/stock/dynamic/data/model/SimpleVO;Lbr/com/xpinc/stock/dynamic/presentation/adapter/renderers/CardViewHolder;)V", "Landroid/view/ViewGroup;", "IsEnabledMessageCompanion", "(Landroid/view/ViewGroup;)Lbr/com/xpinc/stock/dynamic/presentation/adapter/renderers/CardViewHolder;", "Lbr/com/xpinc/stock/dynamic/domain/ActionCardControl;", "Lbr/com/xpinc/stock/dynamic/domain/ActionCardControl;", "Lbr/com/xpinc/stock/dynamic/domain/ClickCardControl;", "IsEnabledMessage", "Lbr/com/xpinc/stock/dynamic/domain/ClickCardControl;", "ColorUtils", "Z", "Lbr/com/xpinc/stock/dynamic/domain/FavoriteControl;", "FlutterError", "Lbr/com/xpinc/stock/dynamic/domain/FavoriteControl;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class CardViewRenderer extends ViewRenderer<CardViewHolder> {
    private static int ToggleMessage = 1;
    private static int WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final boolean ColorUtilsCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final ActionCardControl IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final FavoriteControl IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final ClickCardControl ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private boolean FlutterError;

    @Override // br.com.xpinc.stock.dynamic.presentation.adapter.renderers.ViewRenderer
    public final /* synthetic */ RecyclerView.ViewHolder FlutterError(ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 85;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        CardViewHolder cardViewHolderIsEnabledMessageCompanion = IsEnabledMessageCompanion(viewGroup);
        int i4 = WakelockPlusApiCompanion + 57;
        ToggleMessage = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 30 / 0;
        }
        return cardViewHolderIsEnabledMessageCompanion;
    }

    @Override // br.com.xpinc.stock.dynamic.presentation.adapter.renderers.ViewRenderer
    public final /* synthetic */ void IsEnabledMessageCompanion(SimpleVO simpleVO, RecyclerView.ViewHolder viewHolder, int i) {
        int i2 = 2 % 2;
        int i3 = ToggleMessage + 55;
        WakelockPlusApiCompanion = i3 % 128;
        int i4 = i3 % 2;
        ColorUtilsCompanion(simpleVO, (CardViewHolder) viewHolder);
        if (i4 != 0) {
            int i5 = 7 / 0;
        }
    }

    private static final void IsEnabledMessage(CardViewRenderer cardViewRenderer, CardVO cardVO, CardViewHolder cardViewHolder, View view) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 97;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(cardViewRenderer, "");
            Intrinsics.checkNotNullParameter(cardVO, "");
            Intrinsics.checkNotNullParameter(cardViewHolder, "");
            FavoriteControl favoriteControl = cardViewRenderer.IsEnabledMessage;
            throw null;
        }
        Intrinsics.checkNotNullParameter(cardViewRenderer, "");
        Intrinsics.checkNotNullParameter(cardVO, "");
        Intrinsics.checkNotNullParameter(cardViewHolder, "");
        if (cardViewRenderer.IsEnabledMessage != null) {
            int i3 = WakelockPlusApiCompanion + 1;
            ToggleMessage = i3 % 128;
            int i4 = i3 % 2;
            cardViewHolder.getAdapterPosition();
            int i5 = WakelockPlusApiCompanion + 79;
            ToggleMessage = i5 % 128;
            int i6 = i5 % 2;
        }
        Intrinsics.checkNotNull(view);
        ViewExtensionsKt.ColorUtils(view);
    }

    private static CardViewHolder IsEnabledMessageCompanion(ViewGroup p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Context context = p0.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "");
        CardViewHolder cardViewHolder = new CardViewHolder(new XPDynamicCardStock(context));
        int i2 = ToggleMessage + 105;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        return cardViewHolder;
    }

    private void ColorUtilsCompanion(SimpleVO simpleVO, final CardViewHolder cardViewHolder) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(simpleVO, "");
        Intrinsics.checkNotNullParameter(cardViewHolder, "");
        Object objConvertValue = new ObjectMapper().convertValue(simpleVO.getValue(), (Class<Object>) CardVO.class);
        if (objConvertValue == null) {
            throw new NullPointerException("null cannot be cast to non-null type br.com.xpinc.stock.dynamic.data.model.CardVO");
        }
        final CardVO cardVO = (CardVO) objConvertValue;
        Intrinsics.checkNotNull(cardVO, "");
        ViewDynamicCardSwipeStockBinding viewDynamicCardSwipeStockBindingFlutterError = cardViewHolder.IsEnabledMessage().FlutterError();
        viewDynamicCardSwipeStockBindingFlutterError.IsEnabledMessageCompanion(cardVO);
        viewDynamicCardSwipeStockBindingFlutterError.IsEnabledMessage(this.IsEnabledMessageCompanion);
        viewDynamicCardSwipeStockBindingFlutterError.IsEnabledMessage(this.ColorUtils);
        viewDynamicCardSwipeStockBindingFlutterError.IsEnabledMessage.setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.stock.dynamic.presentation.adapter.renderers.CardViewRenderer$$ExternalSyntheticLambda0
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 33;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                CardViewRenderer.FlutterError(this.ColorUtilsCompanion, cardVO, cardViewHolder, view);
                int i5 = IsEnabledMessageCompanion + 117;
                IsEnabledMessage = i5 % 128;
                if (i5 % 2 != 0) {
                    throw null;
                }
            }
        });
        if (!(!this.FlutterError) && this.ColorUtilsCompanion) {
            int i2 = WakelockPlusApiCompanion + 109;
            ToggleMessage = i2 % 128;
            int i3 = i2 % 2;
            cardViewHolder.IsEnabledMessage().IsEnabledMessageCompanion();
            this.FlutterError = false;
            int i4 = ToggleMessage + 65;
            WakelockPlusApiCompanion = i4 % 128;
            int i5 = i4 % 2;
        }
        int i6 = WakelockPlusApiCompanion + 15;
        ToggleMessage = i6 % 128;
        if (i6 % 2 == 0) {
            int i7 = 27 / 0;
        }
    }

    private static /* synthetic */ void ColorUtils(CardViewRenderer cardViewRenderer, CardVO cardVO, CardViewHolder cardViewHolder, View view) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 75;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            IsEnabledMessage(cardViewRenderer, cardVO, cardViewHolder, view);
            Callback.onClick_exit();
            int i4 = WakelockPlusApiCompanion + 31;
            ToggleMessage = i4 % 128;
            int i5 = i4 % 2;
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    public static /* synthetic */ void FlutterError(CardViewRenderer cardViewRenderer, CardVO cardVO, CardViewHolder cardViewHolder, View view) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 33;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        ColorUtils(cardViewRenderer, cardVO, cardViewHolder, view);
        int i4 = ToggleMessage + 21;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
    }
}

package br.com.xp.dynamic.presentation.adapter.renderers;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xp.dynamic.component.XPDynamicCard;
import br.com.xp.dynamic.data.model.CardVO;
import br.com.xp.dynamic.data.model.SimpleVO;
import br.com.xp.dynamic.databinding.ViewDynamicCardSwipeBinding;
import br.com.xp.dynamic.domain.ActionCardControl;
import br.com.xp.dynamic.domain.ClickCardControl;
import br.com.xp.dynamic.domain.DynamicComponent;
import br.com.xp.dynamic.domain.FavoriteControl;
import br.com.xp.shared.extensions.ViewExtensionsKt;
import com.dynatrace.android.callback.Callback;
import com.fasterxml.jackson.databind.ObjectMapper;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Deprecated(message = "Use AssetCardViewRenderer")
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B1\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJ/\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019R\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u001aR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u001bR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u001cR\u0016\u0010\n\u001a\u0004\u0018\u00010\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u001dR\u0016\u0010\u001e\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001c"}, d2 = {"Lbr/com/xp/dynamic/presentation/adapter/renderers/CardViewRenderer;", "Lbr/com/xp/dynamic/presentation/adapter/renderers/ViewRenderer;", "Lbr/com/xp/dynamic/presentation/adapter/renderers/CardViewHolder;", "Lbr/com/xp/dynamic/domain/ActionCardControl;", "cardControlListener", "Lbr/com/xp/dynamic/domain/ClickCardControl;", "clickCardListener", "", "needDoSampleSwipeAnimationFirstItem", "Lbr/com/xp/dynamic/domain/FavoriteControl;", "onFavoriteControl", "<init>", "(Lbr/com/xp/dynamic/domain/ActionCardControl;Lbr/com/xp/dynamic/domain/ClickCardControl;ZLbr/com/xp/dynamic/domain/FavoriteControl;)V", "Lbr/com/xp/dynamic/data/model/SimpleVO;", "model", "holder", "isHidden", "", "position", "", "bindView", "(Lbr/com/xp/dynamic/data/model/SimpleVO;Lbr/com/xp/dynamic/presentation/adapter/renderers/CardViewHolder;ZI)V", "Landroid/view/ViewGroup;", "parent", "createViewHolder", "(Landroid/view/ViewGroup;)Lbr/com/xp/dynamic/presentation/adapter/renderers/CardViewHolder;", "Lbr/com/xp/dynamic/domain/ActionCardControl;", "Lbr/com/xp/dynamic/domain/ClickCardControl;", "Z", "Lbr/com/xp/dynamic/domain/FavoriteControl;", "animate"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class CardViewRenderer extends ViewRenderer<CardViewHolder> {
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;
    private boolean animate;
    private final ActionCardControl cardControlListener;
    private final ClickCardControl clickCardListener;
    private final boolean needDoSampleSwipeAnimationFirstItem;
    private final FavoriteControl onFavoriteControl;

    @Override // br.com.xp.dynamic.presentation.adapter.renderers.ViewRenderer
    public final /* bridge */ /* synthetic */ void bindView(SimpleVO simpleVO, RecyclerView.ViewHolder viewHolder, boolean z, int i) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion + 83;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        bindView(simpleVO, (CardViewHolder) viewHolder, z, i);
        int i5 = IsEnabledMessageCompanion + 83;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            throw null;
        }
    }

    @Override // br.com.xp.dynamic.presentation.adapter.renderers.ViewRenderer
    public final /* bridge */ /* synthetic */ RecyclerView.ViewHolder createViewHolder(ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = FlutterError + 77;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        CardViewHolder cardViewHolderCreateViewHolder = createViewHolder(viewGroup);
        int i4 = IsEnabledMessageCompanion + 39;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return cardViewHolderCreateViewHolder;
        }
        throw null;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ CardViewRenderer(ActionCardControl actionCardControl, ClickCardControl clickCardControl, boolean z, FavoriteControl favoriteControl, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 1) != 0) {
            int i2 = 2 % 2;
            actionCardControl = null;
        }
        if ((i & 4) != 0) {
            int i3 = IsEnabledMessageCompanion + 87;
            FlutterError = i3 % 128;
            if (i3 % 2 == 0) {
                int i4 = 2 % 2;
            }
            z = false;
        }
        if ((i & 8) != 0) {
            int i5 = FlutterError + 25;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            int i7 = 2 % 2;
            favoriteControl = null;
        }
        this(actionCardControl, clickCardControl, z, favoriteControl);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CardViewRenderer(ActionCardControl actionCardControl, ClickCardControl clickCardControl, boolean z, FavoriteControl favoriteControl) {
        super(DynamicComponent.ASSETCARD.getType());
        Intrinsics.checkNotNullParameter(clickCardControl, "");
        this.cardControlListener = actionCardControl;
        this.clickCardListener = clickCardControl;
        this.needDoSampleSwipeAnimationFirstItem = z;
        this.onFavoriteControl = favoriteControl;
        this.animate = true;
    }

    private static final void bindView$lambda$1$lambda$0(CardViewRenderer cardViewRenderer, CardVO cardVO, CardViewHolder cardViewHolder, View view) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(cardViewRenderer, "");
        Intrinsics.checkNotNullParameter(cardVO, "");
        Intrinsics.checkNotNullParameter(cardViewHolder, "");
        FavoriteControl favoriteControl = cardViewRenderer.onFavoriteControl;
        if (favoriteControl != null) {
            int i2 = FlutterError + 5;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            favoriteControl.onFavoriteClicked(cardVO, cardViewHolder.getAdapterPosition());
            int i4 = FlutterError + 63;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
        }
        Intrinsics.checkNotNull(view);
        ViewExtensionsKt.FlutterError(view);
    }

    @Override // br.com.xp.dynamic.presentation.adapter.renderers.ViewRenderer
    public final CardViewHolder createViewHolder(ViewGroup parent) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(parent, "");
        Context context = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "");
        CardViewHolder cardViewHolder = new CardViewHolder(new XPDynamicCard(context));
        int i2 = IsEnabledMessageCompanion + 67;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return cardViewHolder;
    }

    public final void bindView(SimpleVO model, final CardViewHolder holder, boolean isHidden, int position) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(model, "");
        Intrinsics.checkNotNullParameter(holder, "");
        Object objConvertValue = new ObjectMapper().convertValue(model.getValue(), (Class<Object>) CardVO.class);
        if (objConvertValue == null) {
            throw new NullPointerException("null cannot be cast to non-null type br.com.xp.dynamic.data.model.CardVO");
        }
        final CardVO cardVO = (CardVO) objConvertValue;
        Intrinsics.checkNotNull(cardVO, "");
        ViewDynamicCardSwipeBinding binding = holder.getItem().getBinding();
        binding.FlutterError(cardVO);
        binding.FlutterError(this.cardControlListener);
        binding.IsEnabledMessage(this.clickCardListener);
        binding.ColorUtilsCompanion.setOnClickListener(new View.OnClickListener() { // from class: br.com.xp.dynamic.presentation.adapter.renderers.CardViewRenderer$$ExternalSyntheticLambda0
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 1;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                CardViewRenderer cardViewRenderer = this.f$0;
                if (i4 == 0) {
                    CardViewRenderer.m170$r8$lambda$E09OK2H8QJ_rkEqnaKnM7TO_I(cardViewRenderer, cardVO, holder, view);
                } else {
                    CardViewRenderer.m170$r8$lambda$E09OK2H8QJ_rkEqnaKnM7TO_I(cardViewRenderer, cardVO, holder, view);
                    throw null;
                }
            }
        });
        if (this.animate) {
            int i2 = FlutterError + 53;
            int i3 = i2 % 128;
            IsEnabledMessageCompanion = i3;
            int i4 = i2 % 2;
            if (!this.needDoSampleSwipeAnimationFirstItem) {
                return;
            }
            int i5 = i3 + 103;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            holder.getItem().swipe();
            this.animate = false;
        }
    }

    /* JADX INFO: renamed from: instrumented$0$bindView$-Lbr-com-xp-dynamic-data-model-SimpleVO-Lbr-com-xp-dynamic-presentation-adapter-renderers-CardViewHolder-ZI-V, reason: not valid java name */
    private static /* synthetic */ void m171xf89c2558(CardViewRenderer cardViewRenderer, CardVO cardVO, CardViewHolder cardViewHolder, View view) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 107;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            bindView$lambda$1$lambda$0(cardViewRenderer, cardVO, cardViewHolder, view);
            Callback.onClick_exit();
            int i4 = IsEnabledMessageCompanion + 3;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    /* JADX INFO: renamed from: $r8$lambda$E09OK2H8QJ_rkEqn-aKnM7T-O_I, reason: not valid java name */
    public static /* synthetic */ void m170$r8$lambda$E09OK2H8QJ_rkEqnaKnM7TO_I(CardViewRenderer cardViewRenderer, CardVO cardVO, CardViewHolder cardViewHolder, View view) {
        int i = 2 % 2;
        int i2 = FlutterError + 39;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        m171xf89c2558(cardViewRenderer, cardVO, cardViewHolder, view);
        int i4 = FlutterError + 73;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }
}

package br.com.xp.dynamic.presentation.adapter.renderers;

import android.content.Context;
import android.graphics.Color;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xp.dynamic.component.XPDynamicEmptyFavorite;
import br.com.xp.dynamic.data.model.EmptyStateActionVO;
import br.com.xp.dynamic.data.model.SimpleVO;
import br.com.xp.dynamic.databinding.ViewDynamicFavoriteAssetsEmptyBinding;
import br.com.xp.dynamic.domain.DynamicComponent;
import br.com.xpinc.mobile.soma.base.ExtentionsKt;
import com.dynatrace.android.callback.Callback;
import com.fasterxml.jackson.databind.ObjectMapper;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0017\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J/\u0010\u000f\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0015"}, d2 = {"Lbr/com/xp/dynamic/presentation/adapter/renderers/EmptyStateActionViewRenderer;", "Lbr/com/xp/dynamic/presentation/adapter/renderers/ViewRenderer;", "Lbr/com/xp/dynamic/presentation/adapter/renderers/EmptyFavoriteViewHolder;", "Lkotlin/Function0;", "", "onClick", "<init>", "(Lkotlin/jvm/functions/Function0;)V", "Lbr/com/xp/dynamic/data/model/SimpleVO;", "model", "holder", "", "isHidden", "", "position", "bindView", "(Lbr/com/xp/dynamic/data/model/SimpleVO;Lbr/com/xp/dynamic/presentation/adapter/renderers/EmptyFavoriteViewHolder;ZI)V", "Landroid/view/ViewGroup;", "parent", "createViewHolder", "(Landroid/view/ViewGroup;)Lbr/com/xp/dynamic/presentation/adapter/renderers/EmptyFavoriteViewHolder;", "Lkotlin/jvm/functions/Function0;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class EmptyStateActionViewRenderer extends ViewRenderer<EmptyFavoriteViewHolder> {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final Function0<Unit> onClick;

    @Override // br.com.xp.dynamic.presentation.adapter.renderers.ViewRenderer
    public final /* bridge */ /* synthetic */ void bindView(SimpleVO simpleVO, RecyclerView.ViewHolder viewHolder, boolean z, int i) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion + 43;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        bindView(simpleVO, (EmptyFavoriteViewHolder) viewHolder, z, i);
        int i5 = ColorUtilsCompanion + 5;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
    }

    @Override // br.com.xp.dynamic.presentation.adapter.renderers.ViewRenderer
    public final /* bridge */ /* synthetic */ RecyclerView.ViewHolder createViewHolder(ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 17;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        EmptyFavoriteViewHolder emptyFavoriteViewHolderCreateViewHolder = createViewHolder(viewGroup);
        int i4 = ColorUtilsCompanion + 35;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return emptyFavoriteViewHolderCreateViewHolder;
    }

    public EmptyStateActionViewRenderer(Function0<Unit> function0) {
        super(DynamicComponent.EMPTYSTATEACTION.getType());
        this.onClick = function0;
    }

    private static final void bindView$lambda$6$lambda$5$lambda$4(EmptyStateActionViewRenderer emptyStateActionViewRenderer, View view) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(emptyStateActionViewRenderer, "");
        Function0<Unit> function0 = emptyStateActionViewRenderer.onClick;
        if (function0 != null) {
            function0.invoke();
            int i2 = ColorUtilsCompanion + 103;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
        }
        int i4 = ColorUtilsCompanion + 113;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // br.com.xp.dynamic.presentation.adapter.renderers.ViewRenderer
    public final EmptyFavoriteViewHolder createViewHolder(ViewGroup parent) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(parent, "");
        Context context = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "");
        Object obj = null;
        XPDynamicEmptyFavorite xPDynamicEmptyFavorite = new XPDynamicEmptyFavorite(context, null, 2, null);
        xPDynamicEmptyFavorite.setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
        EmptyFavoriteViewHolder emptyFavoriteViewHolder = new EmptyFavoriteViewHolder(xPDynamicEmptyFavorite);
        int i2 = ColorUtilsCompanion + 7;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return emptyFavoriteViewHolder;
        }
        obj.hashCode();
        throw null;
    }

    public final void bindView(SimpleVO model, EmptyFavoriteViewHolder holder, boolean isHidden, int position) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(model, "");
        Intrinsics.checkNotNullParameter(holder, "");
        Object objConvertValue = new ObjectMapper().convertValue(model.getValue(), (Class<Object>) EmptyStateActionVO.class);
        if (objConvertValue == null) {
            throw new NullPointerException("null cannot be cast to non-null type br.com.xp.dynamic.data.model.EmptyStateActionVO");
        }
        int i2 = IsEnabledMessageCompanion + 95;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        EmptyStateActionVO emptyStateActionVO = (EmptyStateActionVO) objConvertValue;
        ViewDynamicFavoriteAssetsEmptyBinding binding = holder.getItem().getBinding();
        ImageView imageView = binding.ColorUtilsCompanion;
        Context context = imageView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "");
        imageView.setImageResource(ExtentionsKt.IsEnabledMessage(context, emptyStateActionVO.getIcon()));
        String iconColor = emptyStateActionVO.getIconColor();
        if (iconColor != null) {
            Intrinsics.checkNotNull(imageView);
            ExtentionsKt.ColorUtils(imageView, Color.parseColor(iconColor));
        }
        String backgroundDrawable = emptyStateActionVO.getBackgroundDrawable();
        if (backgroundDrawable != null) {
            Context context2 = imageView.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "");
            imageView.setBackgroundResource(ExtentionsKt.IsEnabledMessage(context2, backgroundDrawable));
            int i4 = ColorUtilsCompanion + 111;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
        }
        String backgroundDrawableColor = emptyStateActionVO.getBackgroundDrawableColor();
        if (backgroundDrawableColor != null) {
            Color.parseColor(backgroundDrawableColor);
            int i6 = IsEnabledMessageCompanion + 79;
            ColorUtilsCompanion = i6 % 128;
            if (i6 % 2 != 0) {
                int i7 = 4 / 2;
            }
        }
        binding.IsEnabledMessageCompanion.setText(emptyStateActionVO.getDescription());
        binding.ColorUtils.setOnClickListener(new View.OnClickListener() { // from class: br.com.xp.dynamic.presentation.adapter.renderers.EmptyStateActionViewRenderer$$ExternalSyntheticLambda0
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i8 = 2 % 2;
                int i9 = IsEnabledMessageCompanion + 85;
                ColorUtils = i9 % 128;
                int i10 = i9 % 2;
                EmptyStateActionViewRenderer.m174$r8$lambda$GK6f9WKetvg9UyJ50qGILrU7M(this.f$0, view);
                int i11 = ColorUtils + 3;
                IsEnabledMessageCompanion = i11 % 128;
                int i12 = i11 % 2;
            }
        });
        binding.FlutterError.setText(emptyStateActionVO.getTitle());
        binding.ColorUtils.setText(emptyStateActionVO.getActionDescription());
    }

    /* JADX INFO: renamed from: instrumented$0$bindView$-Lbr-com-xp-dynamic-data-model-SimpleVO-Lbr-com-xp-dynamic-presentation-adapter-renderers-EmptyFavoriteViewHolder-ZI-V, reason: not valid java name */
    private static /* synthetic */ void m175x834f857(EmptyStateActionViewRenderer emptyStateActionViewRenderer, View view) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 81;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            bindView$lambda$6$lambda$5$lambda$4(emptyStateActionViewRenderer, view);
            Callback.onClick_exit();
            int i4 = IsEnabledMessageCompanion + 39;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                throw null;
            }
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    /* JADX INFO: renamed from: $r8$lambda$GK6-f9WKetvg9Uy-J50qGILrU7M, reason: not valid java name */
    public static /* synthetic */ void m174$r8$lambda$GK6f9WKetvg9UyJ50qGILrU7M(EmptyStateActionViewRenderer emptyStateActionViewRenderer, View view) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 89;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        m175x834f857(emptyStateActionViewRenderer, view);
        int i4 = ColorUtilsCompanion + 9;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }
}

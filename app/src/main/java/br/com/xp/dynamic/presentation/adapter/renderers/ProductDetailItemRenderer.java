package br.com.xp.dynamic.presentation.adapter.renderers;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.transition.AutoTransition;
import androidx.transition.TransitionManager;
import br.com.xp.base.Actions;
import br.com.xp.components.SimpleAdditionalDataAdapter;
import br.com.xp.dynamic.data.model.ProductDetailItemVO;
import br.com.xp.dynamic.data.model.SimpleVO;
import br.com.xp.dynamic.databinding.ItemProductDetailBinding;
import br.com.xp.dynamic.domain.DynamicComponent;
import br.com.xp.shared.extensions.ContextExtensionKt;
import com.dynatrace.android.callback.Callback;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\r\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B+\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J/\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ/\u0010 \u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u00162\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u00162\u0006\u0010\u001f\u001a\u00020\u001cH\u0002¢\u0006\u0004\b \u0010!J\u0017\u0010\"\u001a\u00020\u00182\u0006\u0010\u0013\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\"\u0010#J\u0017\u0010$\u001a\u00020\u00182\u0006\u0010\u0013\u001a\u00020\u0002H\u0002¢\u0006\u0004\b$\u0010#R\u0017\u0010\u0004\u001a\u00020\u00038\u0007¢\u0006\f\n\u0004\b\u0004\u0010%\u001a\u0004\b&\u0010'R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\b\u0010(R\u0016\u0010\n\u001a\u0004\u0018\u00010\t8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\n\u0010)"}, d2 = {"Lbr/com/xp/dynamic/presentation/adapter/renderers/ProductDetailItemRenderer;", "Lbr/com/xp/dynamic/presentation/adapter/renderers/ViewRenderer;", "Lbr/com/xp/dynamic/presentation/adapter/renderers/ProductDetailItemHolder;", "Landroid/content/Context;", "context", "Lbr/com/xp/dynamic/domain/DynamicComponent;", "dynamicComponent", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "Lbr/com/xp/dynamic/presentation/adapter/renderers/OnProductDetailClickListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "<init>", "(Landroid/content/Context;Lbr/com/xp/dynamic/domain/DynamicComponent;Landroidx/recyclerview/widget/RecyclerView;Lbr/com/xp/dynamic/presentation/adapter/renderers/OnProductDetailClickListener;)V", "Landroid/view/ViewGroup;", "parent", "createViewHolder", "(Landroid/view/ViewGroup;)Lbr/com/xp/dynamic/presentation/adapter/renderers/ProductDetailItemHolder;", "Lbr/com/xp/dynamic/data/model/SimpleVO;", "model", "holder", "", "isHidden", "", "position", "", "bindView", "(Lbr/com/xp/dynamic/data/model/SimpleVO;Lbr/com/xp/dynamic/presentation/adapter/renderers/ProductDetailItemHolder;ZI)V", "action", "", "id", "productType", "nickname", "goActions", "(ILjava/lang/String;ILjava/lang/String;)V", "collapseCard", "(Lbr/com/xp/dynamic/presentation/adapter/renderers/ProductDetailItemHolder;)V", "expandCard", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "Landroidx/recyclerview/widget/RecyclerView;", "Lbr/com/xp/dynamic/presentation/adapter/renderers/OnProductDetailClickListener;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ProductDetailItemRenderer extends ViewRenderer<ProductDetailItemHolder> {
    private static int ColorUtils = 1;
    private static int IsEnabledMessageCompanion;
    private final Context context;
    private final OnProductDetailClickListener listener;
    private final RecyclerView recyclerView;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ ProductDetailItemRenderer(Context context, DynamicComponent dynamicComponent, RecyclerView recyclerView, OnProductDetailClickListener onProductDetailClickListener, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 8) != 0) {
            int i2 = ColorUtils;
            int i3 = i2 + 67;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            int i5 = i2 + 121;
            IsEnabledMessageCompanion = i5 % 128;
            if (i5 % 2 == 0) {
                int i6 = 2 % 2;
            }
            onProductDetailClickListener = null;
        }
        this(context, dynamicComponent, recyclerView, onProductDetailClickListener);
    }

    @Override // br.com.xp.dynamic.presentation.adapter.renderers.ViewRenderer
    public final /* bridge */ /* synthetic */ void bindView(SimpleVO simpleVO, RecyclerView.ViewHolder viewHolder, boolean z, int i) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion + 19;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        bindView(simpleVO, (ProductDetailItemHolder) viewHolder, z, i);
        if (i4 == 0) {
            throw null;
        }
        int i5 = ColorUtils + 105;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 99 / 0;
        }
    }

    @Override // br.com.xp.dynamic.presentation.adapter.renderers.ViewRenderer
    public final /* bridge */ /* synthetic */ RecyclerView.ViewHolder createViewHolder(ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 7;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        ProductDetailItemHolder productDetailItemHolderCreateViewHolder = createViewHolder(viewGroup);
        int i4 = IsEnabledMessageCompanion + 113;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return productDetailItemHolderCreateViewHolder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProductDetailItemRenderer(Context context, DynamicComponent dynamicComponent, RecyclerView recyclerView, OnProductDetailClickListener onProductDetailClickListener) {
        super(dynamicComponent.getType());
        Intrinsics.checkNotNullParameter(context, "");
        Intrinsics.checkNotNullParameter(dynamicComponent, "");
        Intrinsics.checkNotNullParameter(recyclerView, "");
        this.context = context;
        this.recyclerView = recyclerView;
        this.listener = onProductDetailClickListener;
    }

    @Override // br.com.xp.dynamic.presentation.adapter.renderers.ViewRenderer
    public final ProductDetailItemHolder createViewHolder(ViewGroup parent) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(parent, "");
        Context context = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "");
        ItemProductDetailBinding itemProductDetailBindingFlutterError = ItemProductDetailBinding.FlutterError(ContextExtensionKt.ColorUtils(context));
        Intrinsics.checkNotNullExpressionValue(itemProductDetailBindingFlutterError, "");
        ProductDetailItemHolder productDetailItemHolder = new ProductDetailItemHolder(itemProductDetailBindingFlutterError);
        int i2 = ColorUtils + 107;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return productDetailItemHolder;
        }
        throw null;
    }

    private static final void bindView$lambda$0(ProductDetailItemVO productDetailItemVO, ProductDetailItemRenderer productDetailItemRenderer, ProductDetailItemHolder productDetailItemHolder, View view) {
        int i = 2 % 2;
        int i2 = ColorUtils + 27;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(productDetailItemVO, "");
        Intrinsics.checkNotNullParameter(productDetailItemRenderer, "");
        Intrinsics.checkNotNullParameter(productDetailItemHolder, "");
        if (!productDetailItemVO.getOpenned()) {
            productDetailItemVO.setOpenned(true);
            productDetailItemRenderer.expandCard(productDetailItemHolder);
            return;
        }
        productDetailItemVO.setOpenned(false);
        productDetailItemRenderer.collapseCard(productDetailItemHolder);
        TransitionManager.ColorUtils(productDetailItemRenderer.recyclerView, new AutoTransition());
        int i4 = IsEnabledMessageCompanion + 45;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
    }

    private static final void bindView$lambda$3$lambda$1(ProductDetailItemRenderer productDetailItemRenderer, List list, int i, ProductDetailItemVO productDetailItemVO, View view) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion + 99;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        Intrinsics.checkNotNullParameter(productDetailItemRenderer, "");
        Intrinsics.checkNotNullParameter(list, "");
        Intrinsics.checkNotNullParameter(productDetailItemVO, "");
        productDetailItemRenderer.goActions(((Actions) list.get(i)).getAction(), productDetailItemVO.getId(), productDetailItemVO.getProductType(), productDetailItemVO.getNickname());
        int i5 = ColorUtils + 29;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
    }

    private static final void bindView$lambda$3$lambda$2(ProductDetailItemRenderer productDetailItemRenderer, List list, int i, ProductDetailItemVO productDetailItemVO, View view) {
        int i2 = 2 % 2;
        int i3 = ColorUtils + 75;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        Intrinsics.checkNotNullParameter(productDetailItemRenderer, "");
        Intrinsics.checkNotNullParameter(list, "");
        Intrinsics.checkNotNullParameter(productDetailItemVO, "");
        productDetailItemRenderer.goActions(((Actions) list.get(i)).getAction(), productDetailItemVO.getId(), productDetailItemVO.getProductType(), productDetailItemVO.getNickname());
        int i5 = IsEnabledMessageCompanion + 41;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            throw null;
        }
    }

    private final void goActions(int action, String id, int productType, String nickname) {
        OnProductDetailClickListener onProductDetailClickListener;
        int i = 2 % 2;
        if (action == 1) {
            OnProductDetailClickListener onProductDetailClickListener2 = this.listener;
            if (onProductDetailClickListener2 != null) {
                onProductDetailClickListener2.onGoToAcquisitionClicked(id, productType, nickname);
                return;
            }
            return;
        }
        int i2 = ColorUtils;
        int i3 = i2 + 95;
        int i4 = i3 % 128;
        IsEnabledMessageCompanion = i4;
        if (i3 % 2 == 0 ? action == 2 : action == 5) {
            OnProductDetailClickListener onProductDetailClickListener3 = this.listener;
            if (onProductDetailClickListener3 != null) {
                int i5 = i2 + 9;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                onProductDetailClickListener3.onGoToSeeMoreClicked(id, productType);
                return;
            }
            return;
        }
        if (action != 3 || (onProductDetailClickListener = this.listener) == null) {
            return;
        }
        int i7 = i4 + 11;
        ColorUtils = i7 % 128;
        int i8 = i7 % 2;
        onProductDetailClickListener.onGoToRedemptionFlowClicked(id, productType, nickname);
        int i9 = ColorUtils + 17;
        IsEnabledMessageCompanion = i9 % 128;
        int i10 = i9 % 2;
    }

    private final void collapseCard(ProductDetailItemHolder holder) {
        int i = 2 % 2;
        int i2 = ColorUtils + 73;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        holder.getBinding().ToggleMessage.setVisibility(8);
        holder.getBinding().FlutterError.animate().rotation(0.0f).start();
        int i4 = ColorUtils + 47;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    private final void expandCard(ProductDetailItemHolder holder) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 69;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        holder.getBinding().ToggleMessage.setVisibility(0);
        holder.getBinding().FlutterError.animate().rotation(180.0f).start();
        int i4 = ColorUtils + 109;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void bindView(SimpleVO model, final ProductDetailItemHolder holder, boolean isHidden, int position) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(model, "");
        Intrinsics.checkNotNullParameter(holder, "");
        Object objConvertValue = new ObjectMapper().convertValue(model.getValue(), (Class<Object>) ProductDetailItemVO.class);
        if (objConvertValue == null) {
            throw new NullPointerException("null cannot be cast to non-null type br.com.xp.dynamic.data.model.ProductDetailItemVO");
        }
        final ProductDetailItemVO productDetailItemVO = (ProductDetailItemVO) objConvertValue;
        if (productDetailItemVO.getOpenned()) {
            int i2 = IsEnabledMessageCompanion + 33;
            ColorUtils = i2 % 128;
            if (i2 % 2 == 0) {
                expandCard(holder);
                throw null;
            }
            expandCard(holder);
        } else {
            collapseCard(holder);
        }
        holder.getBinding().ColorUtils.setOnClickListener(new View.OnClickListener() { // from class: br.com.xp.dynamic.presentation.adapter.renderers.ProductDetailItemRenderer$$ExternalSyntheticLambda0
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i3 = 2 % 2;
                int i4 = ColorUtilsCompanion + 55;
                IsEnabledMessageCompanion = i4 % 128;
                int i5 = i4 % 2;
                ProductDetailItemRenderer.$r8$lambda$6sWScS_SViyhjsTOvxhYMxKPW7s(productDetailItemVO, this, holder, view);
                int i6 = ColorUtilsCompanion + 61;
                IsEnabledMessageCompanion = i6 % 128;
                if (i6 % 2 == 0) {
                    throw null;
                }
            }
        });
        holder.getBinding().ArtificialStackFrames.setText(productDetailItemVO.getTitle());
        holder.getBinding().WakelockPlusApiCodec.setText(productDetailItemVO.getNickname());
        holder.getBinding().Messages_gKt.setText(productDetailItemVO.getMainValue().get(0));
        holder.getBinding().WakelockPlusApi.setText(productDetailItemVO.getMainValue().get(1));
        SimpleAdditionalDataAdapter simpleAdditionalDataAdapter = new SimpleAdditionalDataAdapter(productDetailItemVO.getAdditionalData(), 0, 2, null);
        holder.getBinding().WakelockPlusApiCompanion.setLayoutManager(new LinearLayoutManager(holder.getBinding().ColorUtilsCompanion().getContext()));
        holder.getBinding().WakelockPlusApiCompanion.setAdapter(simpleAdditionalDataAdapter);
        simpleAdditionalDataAdapter.notifyDataSetChanged();
        final List<Actions> actions = productDetailItemVO.getActions();
        if (actions != null) {
            int size = actions.size();
            for (final int i3 = 0; i3 < size; i3++) {
                int i4 = ColorUtils + 117;
                IsEnabledMessageCompanion = i4 % 128;
                int i5 = i4 % 2;
                if (i3 == 0) {
                    holder.getBinding().ColorUtilsCompanion.setVisibility(0);
                    holder.getBinding().IsEnabledMessageCompanion.setVisibility(0);
                    holder.getBinding().IsEnabledMessageCompanion.setButtonText(actions.get(i3).getTitle());
                    holder.getBinding().IsEnabledMessageCompanion.setOnClickListener(new View.OnClickListener() { // from class: br.com.xp.dynamic.presentation.adapter.renderers.ProductDetailItemRenderer$$ExternalSyntheticLambda1
                        private static int FlutterError = 0;
                        private static int IsEnabledMessage = 1;

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            int i6 = 2 % 2;
                            int i7 = FlutterError + 125;
                            IsEnabledMessage = i7 % 128;
                            int i8 = i7 % 2;
                            ProductDetailItemRenderer productDetailItemRenderer = this.f$0;
                            if (i8 != 0) {
                                ProductDetailItemRenderer.m186$r8$lambda$1z451D8ksrPobqaL7U0avt4Kc0(productDetailItemRenderer, actions, i3, productDetailItemVO, view);
                                return;
                            }
                            ProductDetailItemRenderer.m186$r8$lambda$1z451D8ksrPobqaL7U0avt4Kc0(productDetailItemRenderer, actions, i3, productDetailItemVO, view);
                            Object obj = null;
                            obj.hashCode();
                            throw null;
                        }
                    });
                } else if (i3 == 1) {
                    holder.getBinding().ColorUtilsCompanion.setVisibility(0);
                    holder.getBinding().IsEnabledMessage.setVisibility(0);
                    holder.getBinding().IsEnabledMessage.setButtonText(actions.get(i3).getTitle());
                    holder.getBinding().IsEnabledMessage.setOnClickListener(new View.OnClickListener() { // from class: br.com.xp.dynamic.presentation.adapter.renderers.ProductDetailItemRenderer$$ExternalSyntheticLambda2
                        private static int FlutterError = 1;
                        private static int IsEnabledMessageCompanion;

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            int i6 = 2 % 2;
                            int i7 = IsEnabledMessageCompanion + 113;
                            FlutterError = i7 % 128;
                            if (i7 % 2 == 0) {
                                ProductDetailItemRenderer.m187$r8$lambda$L2PigSn4qjPegIbd1dteSabM28(this.f$0, actions, i3, productDetailItemVO, view);
                                throw null;
                            }
                            ProductDetailItemRenderer.m187$r8$lambda$L2PigSn4qjPegIbd1dteSabM28(this.f$0, actions, i3, productDetailItemVO, view);
                            int i8 = IsEnabledMessageCompanion + 75;
                            FlutterError = i8 % 128;
                            int i9 = i8 % 2;
                        }
                    });
                }
            }
        }
    }

    public final Context getContext() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 63;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        Context context = this.context;
        int i5 = i3 + 5;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 70 / 0;
        }
        return context;
    }

    /* JADX INFO: renamed from: instrumented$2$bindView$-Lbr-com-xp-dynamic-data-model-SimpleVO-Lbr-com-xp-dynamic-presentation-adapter-renderers-ProductDetailItemHolder-ZI-V, reason: not valid java name */
    private static /* synthetic */ void m190xf5a10a34(ProductDetailItemRenderer productDetailItemRenderer, List list, int i, ProductDetailItemVO productDetailItemVO, View view) {
        int i2 = 2 % 2;
        int i3 = ColorUtils + 29;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        Callback.onClick_enter(view);
        try {
            if (i4 == 0) {
                bindView$lambda$3$lambda$2(productDetailItemRenderer, list, i, productDetailItemVO, view);
                return;
            }
            bindView$lambda$3$lambda$2(productDetailItemRenderer, list, i, productDetailItemVO, view);
            Callback.onClick_exit();
            Object obj = null;
            obj.hashCode();
            throw null;
        } finally {
            Callback.onClick_exit();
        }
    }

    /* JADX INFO: renamed from: instrumented$1$bindView$-Lbr-com-xp-dynamic-data-model-SimpleVO-Lbr-com-xp-dynamic-presentation-adapter-renderers-ProductDetailItemHolder-ZI-V, reason: not valid java name */
    private static /* synthetic */ void m189x11e21a33(ProductDetailItemRenderer productDetailItemRenderer, List list, int i, ProductDetailItemVO productDetailItemVO, View view) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion + 53;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        Callback.onClick_enter(view);
        try {
            bindView$lambda$3$lambda$1(productDetailItemRenderer, list, i, productDetailItemVO, view);
            Callback.onClick_exit();
            int i5 = IsEnabledMessageCompanion + 19;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    /* JADX INFO: renamed from: instrumented$0$bindView$-Lbr-com-xp-dynamic-data-model-SimpleVO-Lbr-com-xp-dynamic-presentation-adapter-renderers-ProductDetailItemHolder-ZI-V, reason: not valid java name */
    private static /* synthetic */ void m188x2e232a32(ProductDetailItemVO productDetailItemVO, ProductDetailItemRenderer productDetailItemRenderer, ProductDetailItemHolder productDetailItemHolder, View view) {
        int i = 2 % 2;
        int i2 = ColorUtils + 13;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            bindView$lambda$0(productDetailItemVO, productDetailItemRenderer, productDetailItemHolder, view);
            Callback.onClick_exit();
            int i4 = ColorUtils + 67;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 19 / 0;
            }
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    /* JADX INFO: renamed from: $r8$lambda$L2PigSn4qj-PegIbd1dteSabM28, reason: not valid java name */
    public static /* synthetic */ void m187$r8$lambda$L2PigSn4qjPegIbd1dteSabM28(ProductDetailItemRenderer productDetailItemRenderer, List list, int i, ProductDetailItemVO productDetailItemVO, View view) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion + 73;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        m190xf5a10a34(productDetailItemRenderer, list, i, productDetailItemVO, view);
        if (i4 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i5 = ColorUtils + 75;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
    }

    public static /* synthetic */ void $r8$lambda$6sWScS_SViyhjsTOvxhYMxKPW7s(ProductDetailItemVO productDetailItemVO, ProductDetailItemRenderer productDetailItemRenderer, ProductDetailItemHolder productDetailItemHolder, View view) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 55;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        m188x2e232a32(productDetailItemVO, productDetailItemRenderer, productDetailItemHolder, view);
        int i4 = ColorUtils + 123;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX INFO: renamed from: $r8$lambda$1z4-51D8ksrPobqaL7U0avt4Kc0, reason: not valid java name */
    public static /* synthetic */ void m186$r8$lambda$1z451D8ksrPobqaL7U0avt4Kc0(ProductDetailItemRenderer productDetailItemRenderer, List list, int i, ProductDetailItemVO productDetailItemVO, View view) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion + 115;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        m189x11e21a33(productDetailItemRenderer, list, i, productDetailItemVO, view);
        if (i4 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i5 = IsEnabledMessageCompanion + 57;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
    }
}

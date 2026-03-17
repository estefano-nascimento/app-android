package br.com.xp.dynamic.presentation.adapter.renderers;

import android.content.Context;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import androidx.view.LifecycleOwner;
import br.com.xp.dynamic.component.XPDynamicHomeItemDataBindingView;
import br.com.xp.dynamic.data.model.HomeItemVO;
import br.com.xp.dynamic.data.model.SimpleVO;
import br.com.xp.dynamic.databinding.ViewDynamicTitleItemBinding;
import br.com.xp.dynamic.domain.DynamicComponent;
import com.fasterxml.jackson.databind.ObjectMapper;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J/\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0015"}, d2 = {"Lbr/com/xp/dynamic/presentation/adapter/renderers/HomeItemDataBindingViewRenderer;", "Lbr/com/xp/dynamic/presentation/adapter/renderers/ViewRenderer;", "Lbr/com/xp/dynamic/presentation/adapter/renderers/HomeItemDataBindingViewHolder;", "Lbr/com/xp/dynamic/presentation/adapter/renderers/HomeItemControl;", "homeItemControl", "<init>", "(Lbr/com/xp/dynamic/presentation/adapter/renderers/HomeItemControl;)V", "Lbr/com/xp/dynamic/data/model/SimpleVO;", "model", "holder", "", "isHidden", "", "position", "", "bindView", "(Lbr/com/xp/dynamic/data/model/SimpleVO;Lbr/com/xp/dynamic/presentation/adapter/renderers/HomeItemDataBindingViewHolder;ZI)V", "Landroid/view/ViewGroup;", "parent", "createViewHolder", "(Landroid/view/ViewGroup;)Lbr/com/xp/dynamic/presentation/adapter/renderers/HomeItemDataBindingViewHolder;", "Lbr/com/xp/dynamic/presentation/adapter/renderers/HomeItemControl;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class HomeItemDataBindingViewRenderer extends ViewRenderer<HomeItemDataBindingViewHolder> {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final HomeItemControl homeItemControl;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HomeItemDataBindingViewRenderer(HomeItemControl homeItemControl) {
        super(DynamicComponent.HOMEITEM.getType());
        Intrinsics.checkNotNullParameter(homeItemControl, "");
        this.homeItemControl = homeItemControl;
    }

    @Override // br.com.xp.dynamic.presentation.adapter.renderers.ViewRenderer
    public final /* bridge */ /* synthetic */ void bindView(SimpleVO simpleVO, RecyclerView.ViewHolder viewHolder, boolean z, int i) {
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion + 123;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        bindView(simpleVO, (HomeItemDataBindingViewHolder) viewHolder, z, i);
        int i5 = ColorUtilsCompanion + 105;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
    }

    @Override // br.com.xp.dynamic.presentation.adapter.renderers.ViewRenderer
    public final /* synthetic */ RecyclerView.ViewHolder createViewHolder(ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 9;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        HomeItemDataBindingViewHolder homeItemDataBindingViewHolderCreateViewHolder = createViewHolder(viewGroup);
        int i4 = ColorUtilsCompanion + 93;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return homeItemDataBindingViewHolderCreateViewHolder;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xp.dynamic.presentation.adapter.renderers.ViewRenderer
    public final HomeItemDataBindingViewHolder createViewHolder(ViewGroup parent) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(parent, "");
        Context context = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "");
        HomeItemDataBindingViewHolder homeItemDataBindingViewHolder = new HomeItemDataBindingViewHolder(new XPDynamicHomeItemDataBindingView(context, null, 2, null));
        int i2 = IsEnabledMessageCompanion + 37;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return homeItemDataBindingViewHolder;
    }

    public final void bindView(SimpleVO model, HomeItemDataBindingViewHolder holder, boolean isHidden, int position) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(model, "");
        Intrinsics.checkNotNullParameter(holder, "");
        ViewDynamicTitleItemBinding viewDynamicTitleItemBinding = holder.getItem().getViewDynamicTitleItemBinding();
        Object objConvertValue = new ObjectMapper().convertValue(model.getValue(), (Class<Object>) HomeItemVO.class);
        if (objConvertValue == null) {
            throw new NullPointerException("null cannot be cast to non-null type br.com.xp.dynamic.data.model.HomeItemVO");
        }
        int i2 = ColorUtilsCompanion + 115;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        viewDynamicTitleItemBinding.ColorUtilsCompanion((HomeItemVO) objConvertValue);
        holder.getItem().getViewDynamicTitleItemBinding().FlutterError(this.homeItemControl);
        ViewDynamicTitleItemBinding viewDynamicTitleItemBinding2 = holder.getItem().getViewDynamicTitleItemBinding();
        Object context = holder.getItem().getContext();
        Intrinsics.checkNotNull(context, "");
        viewDynamicTitleItemBinding2.setLifecycleOwner((LifecycleOwner) context);
        int i4 = ColorUtilsCompanion + 89;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}

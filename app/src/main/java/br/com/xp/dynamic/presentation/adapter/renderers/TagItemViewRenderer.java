package br.com.xp.dynamic.presentation.adapter.renderers;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xp.dynamic.R;
import br.com.xp.dynamic.component.XPAdditionallyInformationView;
import br.com.xp.dynamic.data.model.SimpleVO;
import br.com.xp.dynamic.data.model.TagItemVO;
import br.com.xp.dynamic.domain.DynamicComponent;
import com.fasterxml.jackson.databind.ObjectMapper;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ/\u0010\u0011\u001a\u00020\u00102\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0015\u0010\u0014J\u0017\u0010\u0018\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0004\u001a\u00020\u00038\u0007¢\u0006\f\n\u0004\b\u0004\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001e"}, d2 = {"Lbr/com/xp/dynamic/presentation/adapter/renderers/TagItemViewRenderer;", "Lbr/com/xp/dynamic/presentation/adapter/renderers/ViewRenderer;", "Lbr/com/xp/dynamic/presentation/adapter/renderers/TagItemViewHolder;", "Landroid/content/Context;", "context", "Lbr/com/xp/dynamic/domain/DynamicComponent;", "dynamicComponent", "<init>", "(Landroid/content/Context;Lbr/com/xp/dynamic/domain/DynamicComponent;)V", "Lbr/com/xp/dynamic/data/model/SimpleVO;", "model", "holder", "", "isHidden", "", "position", "", "bindView", "(Lbr/com/xp/dynamic/data/model/SimpleVO;Lbr/com/xp/dynamic/presentation/adapter/renderers/TagItemViewHolder;ZI)V", "hide", "()V", "show", "Landroid/view/ViewGroup;", "parent", "createViewHolder", "(Landroid/view/ViewGroup;)Lbr/com/xp/dynamic/presentation/adapter/renderers/TagItemViewHolder;", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "actualHolder", "Lbr/com/xp/dynamic/presentation/adapter/renderers/TagItemViewHolder;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class TagItemViewRenderer extends ViewRenderer<TagItemViewHolder> {
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;
    private TagItemViewHolder actualHolder;
    private final Context context;

    @Override // br.com.xp.dynamic.presentation.adapter.renderers.ViewRenderer
    public final /* bridge */ /* synthetic */ void bindView(SimpleVO simpleVO, RecyclerView.ViewHolder viewHolder, boolean z, int i) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage + 19;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        bindView(simpleVO, (TagItemViewHolder) viewHolder, z, i);
        int i5 = IsEnabledMessage + 17;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
    }

    @Override // br.com.xp.dynamic.presentation.adapter.renderers.ViewRenderer
    public final /* bridge */ /* synthetic */ RecyclerView.ViewHolder createViewHolder(ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 25;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        TagItemViewHolder tagItemViewHolderCreateViewHolder = createViewHolder(viewGroup);
        int i4 = IsEnabledMessageCompanion + 97;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return tagItemViewHolderCreateViewHolder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TagItemViewRenderer(Context context, DynamicComponent dynamicComponent) {
        super(dynamicComponent.getType());
        Intrinsics.checkNotNullParameter(context, "");
        Intrinsics.checkNotNullParameter(dynamicComponent, "");
        this.context = context;
    }

    @Override // br.com.xp.dynamic.presentation.adapter.renderers.ViewRenderer
    public final void hide() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 23;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        TagItemViewHolder tagItemViewHolder = this.actualHolder;
        if (tagItemViewHolder != null) {
            int i4 = i3 + 65;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            XPAdditionallyInformationView view = tagItemViewHolder.getView();
            if (view != null) {
                int i6 = IsEnabledMessageCompanion + 39;
                IsEnabledMessage = i6 % 128;
                int i7 = i6 % 2;
                view.hide();
                if (i7 == 0) {
                    throw null;
                }
            }
        }
        int i8 = IsEnabledMessage + 45;
        IsEnabledMessageCompanion = i8 % 128;
        int i9 = i8 % 2;
    }

    @Override // br.com.xp.dynamic.presentation.adapter.renderers.ViewRenderer
    public final void show() {
        int i = 2 % 2;
        TagItemViewHolder tagItemViewHolder = this.actualHolder;
        if (tagItemViewHolder != null) {
            int i2 = IsEnabledMessage + 59;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            XPAdditionallyInformationView view = tagItemViewHolder.getView();
            if (view != null) {
                view.show();
                int i4 = IsEnabledMessage + 85;
                IsEnabledMessageCompanion = i4 % 128;
                int i5 = i4 % 2;
            }
        }
    }

    @Override // br.com.xp.dynamic.presentation.adapter.renderers.ViewRenderer
    public final TagItemViewHolder createViewHolder(ViewGroup parent) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(parent, "");
        TagItemViewHolder tagItemViewHolder = new TagItemViewHolder(new XPAdditionallyInformationView(this.context));
        int i2 = IsEnabledMessageCompanion + 117;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 62 / 0;
        }
        return tagItemViewHolder;
    }

    public final void bindView(SimpleVO model, TagItemViewHolder holder, boolean isHidden, int position) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(model, "");
        Intrinsics.checkNotNullParameter(holder, "");
        this.actualHolder = holder;
        Object objConvertValue = new ObjectMapper().convertValue(model.getValue(), (Class<Object>) TagItemVO.class);
        if (objConvertValue == null) {
            throw new NullPointerException("null cannot be cast to non-null type br.com.xp.dynamic.data.model.TagItemVO");
        }
        int i2 = IsEnabledMessageCompanion + 101;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        TagItemVO tagItemVO = (TagItemVO) objConvertValue;
        holder.getView().setAdditionallyInformation(tagItemVO.getValue());
        holder.getView().setAdditionallyDrawable(tagItemVO.getTitle());
        ViewGroup.LayoutParams layoutParams = holder.getView().getBinding().IsEnabledMessage.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "");
        LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
        layoutParams2.setMargins(this.context.getResources().getDimensionPixelSize(R.dimen.ColorUtils), layoutParams2.topMargin, layoutParams2.rightMargin, layoutParams2.bottomMargin);
        holder.getView().getBinding().IsEnabledMessage.setLayoutParams(layoutParams2);
        TagItemViewRenderer tagItemViewRenderer = this;
        if (!isHidden) {
            tagItemViewRenderer.show();
            int i4 = IsEnabledMessage + 87;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            return;
        }
        tagItemViewRenderer.hide();
        int i6 = IsEnabledMessage + 35;
        IsEnabledMessageCompanion = i6 % 128;
        if (i6 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Context getContext() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 51;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        Context context = this.context;
        int i5 = i3 + 49;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return context;
    }
}

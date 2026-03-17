package br.com.xp.dynamic.presentation.adapter.renderers;

import android.content.Context;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import androidx.view.LifecycleOwner;
import androidx.view.MutableLiveData;
import br.com.xp.dynamic.component.XPDynamicOffshoreItemView;
import br.com.xp.dynamic.data.model.OffshoreItemVO;
import br.com.xp.dynamic.data.model.SimpleVO;
import br.com.xp.dynamic.databinding.ViewDynamicOffshoreItemViewBinding;
import br.com.xp.dynamic.domain.DynamicComponent;
import com.fasterxml.jackson.databind.ObjectMapper;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J/\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0017\u0010\u0016R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0018R\u001d\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\f0\u00198\u0007¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0014\u0010\u001e\u001a\u00020\f8\u0002X\u0083D¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0014\u0010 \u001a\u00020\f8\u0002X\u0083D¢\u0006\u0006\n\u0004\b \u0010\u001f"}, d2 = {"Lbr/com/xp/dynamic/presentation/adapter/renderers/OffshoreItemViewRenderer;", "Lbr/com/xp/dynamic/presentation/adapter/renderers/ViewRenderer;", "Lbr/com/xp/dynamic/presentation/adapter/renderers/OffshoreItemViewHolder;", "Lbr/com/xp/dynamic/presentation/adapter/renderers/OffshoreItemControl;", "control", "<init>", "(Lbr/com/xp/dynamic/presentation/adapter/renderers/OffshoreItemControl;)V", "Lbr/com/xp/dynamic/data/model/SimpleVO;", "model", "holder", "", "isHidden", "", "position", "", "bindView", "(Lbr/com/xp/dynamic/data/model/SimpleVO;Lbr/com/xp/dynamic/presentation/adapter/renderers/OffshoreItemViewHolder;ZI)V", "Landroid/view/ViewGroup;", "parent", "createViewHolder", "(Landroid/view/ViewGroup;)Lbr/com/xp/dynamic/presentation/adapter/renderers/OffshoreItemViewHolder;", "hide", "()V", "show", "Lbr/com/xp/dynamic/presentation/adapter/renderers/OffshoreItemControl;", "Landroidx/lifecycle/MutableLiveData;", "viewFlipperDisplayChild", "Landroidx/lifecycle/MutableLiveData;", "getViewFlipperDisplayChild", "()Landroidx/lifecycle/MutableLiveData;", "HIDE", "I", "SHOW"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class OffshoreItemViewRenderer extends ViewRenderer<OffshoreItemViewHolder> {
    private static int ColorUtils = 1;
    private static int IsEnabledMessageCompanion;
    private final int HIDE;
    private final int SHOW;
    private final OffshoreItemControl control;
    private final MutableLiveData<Integer> viewFlipperDisplayChild;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OffshoreItemViewRenderer(OffshoreItemControl offshoreItemControl) {
        super(DynamicComponent.OFFSHOREITEM.getType());
        Intrinsics.checkNotNullParameter(offshoreItemControl, "");
        this.control = offshoreItemControl;
        this.viewFlipperDisplayChild = new MutableLiveData<>();
        this.HIDE = 1;
    }

    @Override // br.com.xp.dynamic.presentation.adapter.renderers.ViewRenderer
    public final /* bridge */ /* synthetic */ void bindView(SimpleVO simpleVO, RecyclerView.ViewHolder viewHolder, boolean z, int i) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion + 115;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        bindView(simpleVO, (OffshoreItemViewHolder) viewHolder, z, i);
        int i5 = ColorUtils + 17;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 33 / 0;
        }
    }

    @Override // br.com.xp.dynamic.presentation.adapter.renderers.ViewRenderer
    public final /* synthetic */ RecyclerView.ViewHolder createViewHolder(ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 89;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Object obj = null;
        OffshoreItemViewHolder offshoreItemViewHolderCreateViewHolder = createViewHolder(viewGroup);
        if (i3 == 0) {
            obj.hashCode();
            throw null;
        }
        int i4 = IsEnabledMessageCompanion + 97;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return offshoreItemViewHolderCreateViewHolder;
        }
        throw null;
    }

    @Override // br.com.xp.dynamic.presentation.adapter.renderers.ViewRenderer
    public final OffshoreItemViewHolder createViewHolder(ViewGroup parent) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(parent, "");
        Context context = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "");
        OffshoreItemViewHolder offshoreItemViewHolder = new OffshoreItemViewHolder(new XPDynamicOffshoreItemView(context, null));
        int i2 = IsEnabledMessageCompanion + 47;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return offshoreItemViewHolder;
        }
        throw null;
    }

    @Override // br.com.xp.dynamic.presentation.adapter.renderers.ViewRenderer
    public final void hide() {
        int i = 2 % 2;
        int i2 = ColorUtils + 53;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            this.viewFlipperDisplayChild.setValue(Integer.valueOf(this.HIDE));
        } else {
            this.viewFlipperDisplayChild.setValue(Integer.valueOf(this.HIDE));
            throw null;
        }
    }

    @Override // br.com.xp.dynamic.presentation.adapter.renderers.ViewRenderer
    public final void show() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 1;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        this.viewFlipperDisplayChild.setValue(Integer.valueOf(this.SHOW));
        int i4 = ColorUtils + 91;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    public final void bindView(SimpleVO model, OffshoreItemViewHolder holder, boolean isHidden, int position) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(model, "");
        Intrinsics.checkNotNullParameter(holder, "");
        ViewDynamicOffshoreItemViewBinding binding = holder.getItem().getBinding();
        Object objConvertValue = new ObjectMapper().convertValue(model.getValue(), (Class<Object>) OffshoreItemVO.class);
        if (objConvertValue == null) {
            throw new NullPointerException("null cannot be cast to non-null type br.com.xp.dynamic.data.model.OffshoreItemVO");
        }
        int i2 = IsEnabledMessageCompanion + 95;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        binding.ColorUtilsCompanion((OffshoreItemVO) objConvertValue);
        holder.getItem().getBinding().ColorUtils(this.control);
        holder.getItem().getBinding().IsEnabledMessageCompanion(this);
        ViewDynamicOffshoreItemViewBinding binding2 = holder.getItem().getBinding();
        Object context = holder.getItem().getContext();
        Intrinsics.checkNotNull(context, "");
        binding2.setLifecycleOwner((LifecycleOwner) context);
        OffshoreItemViewRenderer offshoreItemViewRenderer = this;
        if (!isHidden) {
            offshoreItemViewRenderer.show();
            return;
        }
        int i4 = ColorUtils + 7;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            offshoreItemViewRenderer.hide();
            return;
        }
        offshoreItemViewRenderer.hide();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final MutableLiveData<Integer> getViewFlipperDisplayChild() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 49;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        MutableLiveData<Integer> mutableLiveData = this.viewFlipperDisplayChild;
        int i5 = i2 + 23;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return mutableLiveData;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}

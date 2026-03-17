package br.com.xp.dynamic.presentation.adapter.renderers;

import android.content.Context;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xp.dynamic.component.TedItemCopyedListener;
import br.com.xp.dynamic.component.XPDynamicHomeTedView;
import br.com.xp.dynamic.data.model.HomeTedVO;
import br.com.xp.dynamic.data.model.SimpleVO;
import br.com.xp.dynamic.domain.DynamicComponent;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B#\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ/\u0010\u0013\u001a\u00020\u00122\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u001a\u001a\u00020\u00122\u0006\u0010\u0019\u001a\u00020\u000b¢\u0006\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0004\u001a\u00020\u00038\u0007¢\u0006\f\n\u0004\b\u0004\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u001f\u001a\u0004\b \u0010!R$\u0010#\u001a\u0004\u0018\u00010\"8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010("}, d2 = {"Lbr/com/xp/dynamic/presentation/adapter/renderers/HomeTedViewRenderer;", "Lbr/com/xp/dynamic/presentation/adapter/renderers/ViewRenderer;", "Lbr/com/xp/dynamic/presentation/adapter/renderers/HomeTedViewHolder;", "Landroid/content/Context;", "context", "Lbr/com/xp/dynamic/domain/DynamicComponent;", "dynamicComponent", "Lbr/com/xp/dynamic/component/TedItemCopyedListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "<init>", "(Landroid/content/Context;Lbr/com/xp/dynamic/domain/DynamicComponent;Lbr/com/xp/dynamic/component/TedItemCopyedListener;)V", "Lbr/com/xp/dynamic/data/model/SimpleVO;", "model", "holder", "", "isHidden", "", "position", "", "bindView", "(Lbr/com/xp/dynamic/data/model/SimpleVO;Lbr/com/xp/dynamic/presentation/adapter/renderers/HomeTedViewHolder;ZI)V", "Landroid/view/ViewGroup;", "parent", "createViewHolder", "(Landroid/view/ViewGroup;)Lbr/com/xp/dynamic/presentation/adapter/renderers/HomeTedViewHolder;", "vo", "setTedInformation", "(Lbr/com/xp/dynamic/data/model/SimpleVO;)V", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "Lbr/com/xp/dynamic/component/TedItemCopyedListener;", "getListener", "()Lbr/com/xp/dynamic/component/TedItemCopyedListener;", "Lbr/com/xp/dynamic/data/model/HomeTedVO;", "information", "Lbr/com/xp/dynamic/data/model/HomeTedVO;", "getInformation", "()Lbr/com/xp/dynamic/data/model/HomeTedVO;", "setInformation", "(Lbr/com/xp/dynamic/data/model/HomeTedVO;)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class HomeTedViewRenderer extends ViewRenderer<HomeTedViewHolder> {
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private final Context context;
    private HomeTedVO information;
    private final TedItemCopyedListener listener;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HomeTedViewRenderer(Context context, DynamicComponent dynamicComponent, TedItemCopyedListener tedItemCopyedListener) {
        super(dynamicComponent.getType());
        Intrinsics.checkNotNullParameter(context, "");
        Intrinsics.checkNotNullParameter(dynamicComponent, "");
        this.context = context;
        this.listener = tedItemCopyedListener;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ HomeTedViewRenderer(Context context, DynamicComponent dynamicComponent, TedItemCopyedListener tedItemCopyedListener, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 4) != 0) {
            int i2 = IsEnabledMessage + 27;
            int i3 = i2 % 128;
            FlutterError = i3;
            if (i2 % 2 == 0) {
                throw null;
            }
            int i4 = i3 + 5;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 2 % 2;
            }
            tedItemCopyedListener = null;
        }
        this(context, dynamicComponent, tedItemCopyedListener);
    }

    @Override // br.com.xp.dynamic.presentation.adapter.renderers.ViewRenderer
    public final /* synthetic */ void bindView(SimpleVO simpleVO, RecyclerView.ViewHolder viewHolder, boolean z, int i) {
        int i2 = 2 % 2;
        int i3 = FlutterError + 81;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        bindView(simpleVO, (HomeTedViewHolder) viewHolder, z, i);
        int i5 = IsEnabledMessage + 11;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xp.dynamic.presentation.adapter.renderers.ViewRenderer
    public final /* bridge */ /* synthetic */ RecyclerView.ViewHolder createViewHolder(ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = FlutterError + 35;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        HomeTedViewHolder homeTedViewHolderCreateViewHolder = createViewHolder(viewGroup);
        int i4 = IsEnabledMessage + 25;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return homeTedViewHolderCreateViewHolder;
    }

    public final void bindView(SimpleVO model, HomeTedViewHolder holder, boolean isHidden, int position) {
        int i = 2 % 2;
        int i2 = FlutterError + 117;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(model, "");
        Intrinsics.checkNotNullParameter(holder, "");
        HomeTedVO homeTedVO = this.information;
        if (homeTedVO != null) {
            int i4 = IsEnabledMessage + 23;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            holder.getView().setHomeTedVO(homeTedVO);
            holder.getView().setListener(this.listener);
        }
    }

    @Override // br.com.xp.dynamic.presentation.adapter.renderers.ViewRenderer
    public final HomeTedViewHolder createViewHolder(ViewGroup parent) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(parent, "");
        HomeTedViewHolder homeTedViewHolder = new HomeTedViewHolder(new XPDynamicHomeTedView(this.context, null));
        int i2 = IsEnabledMessage + 23;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return homeTedViewHolder;
    }

    public final void setTedInformation(SimpleVO vo) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(vo, "");
        Object objConvertValue = new ObjectMapper().convertValue(vo.getValue(), (Class<Object>) HomeTedVO.class);
        if (objConvertValue == null) {
            throw new NullPointerException("null cannot be cast to non-null type br.com.xp.dynamic.data.model.HomeTedVO");
        }
        int i2 = FlutterError;
        int i3 = i2 + 59;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        this.information = (HomeTedVO) objConvertValue;
        int i5 = i2 + 109;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void setInformation(HomeTedVO homeTedVO) {
        int i = 2 % 2;
        int i2 = FlutterError + 115;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        this.information = homeTedVO;
        if (i3 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final TedItemCopyedListener getListener() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 1;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        TedItemCopyedListener tedItemCopyedListener = this.listener;
        if (i3 == 0) {
            int i4 = 51 / 0;
        }
        return tedItemCopyedListener;
    }

    public final HomeTedVO getInformation() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 43;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        HomeTedVO homeTedVO = this.information;
        int i5 = i2 + 55;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return homeTedVO;
    }

    public final Context getContext() {
        Context context;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 103;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 == 0) {
            context = this.context;
            int i4 = 26 / 0;
        } else {
            context = this.context;
        }
        int i5 = i3 + 15;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return context;
    }
}

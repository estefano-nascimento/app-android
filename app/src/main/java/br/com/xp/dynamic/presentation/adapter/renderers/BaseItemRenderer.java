package br.com.xp.dynamic.presentation.adapter.renderers;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xp.dynamic.component.XPDynamicItemView;
import br.com.xp.dynamic.data.model.SimpleVO;
import br.com.xp.dynamic.domain.DynamicComponent;
import com.dynatrace.android.callback.Callback;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b&\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ/\u0010\u0013\u001a\u00020\u00122\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0004\u001a\u00020\u00038\u0007¢\u0006\f\n\u0004\b\u0004\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001a\u0010\b\u001a\u00020\u00078\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e"}, d2 = {"Lbr/com/xp/dynamic/presentation/adapter/renderers/BaseItemRenderer;", "Lbr/com/xp/dynamic/presentation/adapter/renderers/ViewRenderer;", "Lbr/com/xp/dynamic/presentation/adapter/renderers/ItemViewHolder;", "Landroid/content/Context;", "context", "Lbr/com/xp/dynamic/domain/DynamicComponent;", "dynamicComponent", "Lbr/com/xp/dynamic/presentation/adapter/renderers/DynamicItemClickListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "<init>", "(Landroid/content/Context;Lbr/com/xp/dynamic/domain/DynamicComponent;Lbr/com/xp/dynamic/presentation/adapter/renderers/DynamicItemClickListener;)V", "Lbr/com/xp/dynamic/data/model/SimpleVO;", "model", "holder", "", "isHidden", "", "position", "", "bindView", "(Lbr/com/xp/dynamic/data/model/SimpleVO;Lbr/com/xp/dynamic/presentation/adapter/renderers/ItemViewHolder;ZI)V", "Landroid/view/ViewGroup;", "parent", "createViewHolder", "(Landroid/view/ViewGroup;)Lbr/com/xp/dynamic/presentation/adapter/renderers/ItemViewHolder;", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "Lbr/com/xp/dynamic/presentation/adapter/renderers/DynamicItemClickListener;", "getListener", "()Lbr/com/xp/dynamic/presentation/adapter/renderers/DynamicItemClickListener;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class BaseItemRenderer extends ViewRenderer<ItemViewHolder> {
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final Context context;
    private final DynamicItemClickListener listener;

    @Override // br.com.xp.dynamic.presentation.adapter.renderers.ViewRenderer
    public /* bridge */ /* synthetic */ void bindView(SimpleVO simpleVO, RecyclerView.ViewHolder viewHolder, boolean z, int i) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage + 97;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        bindView(simpleVO, (ItemViewHolder) viewHolder, z, i);
        int i5 = IsEnabledMessage + 9;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 24 / 0;
        }
    }

    @Override // br.com.xp.dynamic.presentation.adapter.renderers.ViewRenderer
    public /* bridge */ /* synthetic */ RecyclerView.ViewHolder createViewHolder(ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 77;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        ItemViewHolder itemViewHolderCreateViewHolder = createViewHolder(viewGroup);
        int i4 = IsEnabledMessageCompanion + 89;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return itemViewHolderCreateViewHolder;
        }
        throw null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseItemRenderer(Context context, DynamicComponent dynamicComponent, DynamicItemClickListener dynamicItemClickListener) {
        super(dynamicComponent.getType());
        Intrinsics.checkNotNullParameter(context, "");
        Intrinsics.checkNotNullParameter(dynamicComponent, "");
        Intrinsics.checkNotNullParameter(dynamicItemClickListener, "");
        this.context = context;
        this.listener = dynamicItemClickListener;
    }

    private static final void bindView$lambda$0(SimpleVO simpleVO, BaseItemRenderer baseItemRenderer, View view) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 115;
        IsEnabledMessageCompanion = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(simpleVO, "");
            Intrinsics.checkNotNullParameter(baseItemRenderer, "");
            boolean z = simpleVO.getValue() instanceof List;
            throw null;
        }
        Intrinsics.checkNotNullParameter(simpleVO, "");
        Intrinsics.checkNotNullParameter(baseItemRenderer, "");
        if (simpleVO.getValue() instanceof List) {
            DynamicItemClickListener dynamicItemClickListener = baseItemRenderer.listener;
            String title = simpleVO.getTitle();
            if (title == null) {
                int i3 = IsEnabledMessage + 121;
                IsEnabledMessageCompanion = i3 % 128;
                if (i3 % 2 == 0) {
                    obj.hashCode();
                    throw null;
                }
                title = "";
            }
            Object value = simpleVO.getValue();
            Intrinsics.checkNotNull(value, "");
            dynamicItemClickListener.onDynamicItemClick(title, (List) value);
        }
    }

    @Override // br.com.xp.dynamic.presentation.adapter.renderers.ViewRenderer
    public ItemViewHolder createViewHolder(ViewGroup parent) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(parent, "");
        Object obj = null;
        ItemViewHolder itemViewHolder = new ItemViewHolder(new XPDynamicItemView(this.context, null));
        int i2 = IsEnabledMessage + 99;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return itemViewHolder;
        }
        obj.hashCode();
        throw null;
    }

    public void bindView(final SimpleVO model, ItemViewHolder holder, boolean isHidden, int position) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(model, "");
        Intrinsics.checkNotNullParameter(holder, "");
        holder.getItem().setSimpleVO(model);
        holder.getItem().setOnClickListener(new View.OnClickListener() { // from class: br.com.xp.dynamic.presentation.adapter.renderers.BaseItemRenderer$$ExternalSyntheticLambda0
            private static int ColorUtils = 0;
            private static int FlutterError = 1;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 61;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                BaseItemRenderer.$r8$lambda$aiZZLypcNJPrdd1IE_NHs90ICUM(model, this, view);
                int i5 = FlutterError + 107;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
            }
        });
        BaseItemRenderer baseItemRenderer = this;
        if (isHidden) {
            int i2 = IsEnabledMessage + 41;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            baseItemRenderer.hide();
            return;
        }
        baseItemRenderer.show();
        int i4 = IsEnabledMessage + 57;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    public final DynamicItemClickListener getListener() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 7;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return this.listener;
        }
        throw null;
    }

    public final Context getContext() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 111;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Context context = this.context;
        if (i3 == 0) {
            int i4 = 10 / 0;
        }
        return context;
    }

    /* JADX INFO: renamed from: instrumented$0$bindView$-Lbr-com-xp-dynamic-data-model-SimpleVO-Lbr-com-xp-dynamic-presentation-adapter-renderers-ItemViewHolder-ZI-V, reason: not valid java name */
    private static /* synthetic */ void m167x36eebef5(SimpleVO simpleVO, BaseItemRenderer baseItemRenderer, View view) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 103;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            bindView$lambda$0(simpleVO, baseItemRenderer, view);
            Callback.onClick_exit();
            int i4 = IsEnabledMessageCompanion + 31;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 == 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    public static /* synthetic */ void $r8$lambda$aiZZLypcNJPrdd1IE_NHs90ICUM(SimpleVO simpleVO, BaseItemRenderer baseItemRenderer, View view) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 35;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        m167x36eebef5(simpleVO, baseItemRenderer, view);
        int i4 = IsEnabledMessage + 23;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 31 / 0;
        }
    }
}

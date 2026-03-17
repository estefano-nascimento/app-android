package br.com.xp.dynamic.presentation.adapter.renderers;

import android.content.Context;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xp.dynamic.component.XPDynamicHomeItemView;
import br.com.xp.dynamic.data.model.HomeItemVO;
import br.com.xp.dynamic.data.model.SimpleVO;
import br.com.xp.dynamic.domain.DynamicComponent;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ/\u0010\u0013\u001a\u00020\u00122\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u001b\u0010\u001aR\u0017\u0010\u0004\u001a\u00020\u00038\u0007¢\u0006\f\n\u0004\b\u0004\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u001a\u0010\b\u001a\u00020\u00078\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u001f\u001a\u0004\b \u0010!R&\u0010$\u001a\u0012\u0012\u0004\u0012\u00020\u00020\"j\b\u0012\u0004\u0012\u00020\u0002`#8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b$\u0010%"}, d2 = {"Lbr/com/xp/dynamic/presentation/adapter/renderers/HomeItemViewRenderer;", "Lbr/com/xp/dynamic/presentation/adapter/renderers/ViewRenderer;", "Lbr/com/xp/dynamic/presentation/adapter/renderers/HomeItemViewHolder;", "Landroid/content/Context;", "context", "Lbr/com/xp/dynamic/domain/DynamicComponent;", "dynamicComponent", "Lbr/com/xp/dynamic/component/XPDynamicHomeItemView$HomeItemClickListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "<init>", "(Landroid/content/Context;Lbr/com/xp/dynamic/domain/DynamicComponent;Lbr/com/xp/dynamic/component/XPDynamicHomeItemView$HomeItemClickListener;)V", "Lbr/com/xp/dynamic/data/model/SimpleVO;", "model", "holder", "", "isHidden", "", "position", "", "bindView", "(Lbr/com/xp/dynamic/data/model/SimpleVO;Lbr/com/xp/dynamic/presentation/adapter/renderers/HomeItemViewHolder;ZI)V", "Landroid/view/ViewGroup;", "parent", "createViewHolder", "(Landroid/view/ViewGroup;)Lbr/com/xp/dynamic/presentation/adapter/renderers/HomeItemViewHolder;", "hide", "()V", "show", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "Lbr/com/xp/dynamic/component/XPDynamicHomeItemView$HomeItemClickListener;", "getListener", "()Lbr/com/xp/dynamic/component/XPDynamicHomeItemView$HomeItemClickListener;", "Ljava/util/ArrayList;", "Lkotlin/collections/ColorUtilsCompanion;", "actualHolderItem", "Ljava/util/ArrayList;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class HomeItemViewRenderer extends ViewRenderer<HomeItemViewHolder> {
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;
    private ArrayList<HomeItemViewHolder> actualHolderItem;
    private final Context context;
    private final XPDynamicHomeItemView.HomeItemClickListener listener;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HomeItemViewRenderer(Context context, DynamicComponent dynamicComponent, XPDynamicHomeItemView.HomeItemClickListener homeItemClickListener) {
        super(dynamicComponent.getType());
        Intrinsics.checkNotNullParameter(context, "");
        Intrinsics.checkNotNullParameter(dynamicComponent, "");
        Intrinsics.checkNotNullParameter(homeItemClickListener, "");
        this.context = context;
        this.listener = homeItemClickListener;
        this.actualHolderItem = new ArrayList<>();
    }

    @Override // br.com.xp.dynamic.presentation.adapter.renderers.ViewRenderer
    public final /* bridge */ /* synthetic */ void bindView(SimpleVO simpleVO, RecyclerView.ViewHolder viewHolder, boolean z, int i) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion + 51;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        bindView(simpleVO, (HomeItemViewHolder) viewHolder, z, i);
        int i5 = FlutterError + 83;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 4 / 0;
        }
    }

    @Override // br.com.xp.dynamic.presentation.adapter.renderers.ViewRenderer
    public final /* bridge */ /* synthetic */ RecyclerView.ViewHolder createViewHolder(ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 91;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        HomeItemViewHolder homeItemViewHolderCreateViewHolder = createViewHolder(viewGroup);
        int i4 = IsEnabledMessageCompanion + 25;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return homeItemViewHolderCreateViewHolder;
    }

    @Override // br.com.xp.dynamic.presentation.adapter.renderers.ViewRenderer
    public final HomeItemViewHolder createViewHolder(ViewGroup parent) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(parent, "");
        HomeItemViewHolder homeItemViewHolder = new HomeItemViewHolder(new XPDynamicHomeItemView(this.context, null));
        int i2 = FlutterError + 27;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return homeItemViewHolder;
        }
        throw null;
    }

    @Override // br.com.xp.dynamic.presentation.adapter.renderers.ViewRenderer
    public final void hide() {
        int i = 2 % 2;
        Iterator<T> it = this.actualHolderItem.iterator();
        int i2 = IsEnabledMessageCompanion + 107;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        while (it.hasNext()) {
            int i4 = FlutterError + 89;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                ((HomeItemViewHolder) it.next()).getItem().hide();
                throw null;
            }
            ((HomeItemViewHolder) it.next()).getItem().hide();
        }
        int i5 = FlutterError + 7;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 35 / 0;
        }
    }

    @Override // br.com.xp.dynamic.presentation.adapter.renderers.ViewRenderer
    public final void show() {
        Iterator it;
        int i = 2 % 2;
        int i2 = FlutterError + 29;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            it = this.actualHolderItem.iterator();
            int i3 = 32 / 0;
        } else {
            it = this.actualHolderItem.iterator();
        }
        while (it.hasNext()) {
            int i4 = FlutterError + 87;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                ((HomeItemViewHolder) it.next()).getItem().show();
                int i5 = 27 / 0;
            } else {
                ((HomeItemViewHolder) it.next()).getItem().show();
            }
        }
        int i6 = IsEnabledMessageCompanion + 89;
        FlutterError = i6 % 128;
        int i7 = i6 % 2;
    }

    public final void bindView(SimpleVO model, HomeItemViewHolder holder, boolean isHidden, int position) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(model, "");
        Intrinsics.checkNotNullParameter(holder, "");
        this.actualHolderItem.add(holder);
        XPDynamicHomeItemView item = holder.getItem();
        Object objConvertValue = new ObjectMapper().convertValue(model.getValue(), (Class<Object>) HomeItemVO.class);
        if (objConvertValue == null) {
            throw new NullPointerException("null cannot be cast to non-null type br.com.xp.dynamic.data.model.HomeItemVO");
        }
        int i2 = IsEnabledMessageCompanion + 103;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        item.setHomeItemVO((HomeItemVO) objConvertValue);
        holder.getItem().setListener(this.listener);
        HomeItemViewRenderer homeItemViewRenderer = this;
        if (isHidden) {
            int i4 = IsEnabledMessageCompanion + 35;
            FlutterError = i4 % 128;
            if (i4 % 2 != 0) {
                homeItemViewRenderer.hide();
                return;
            } else {
                homeItemViewRenderer.hide();
                int i5 = 64 / 0;
                return;
            }
        }
        homeItemViewRenderer.show();
        int i6 = IsEnabledMessageCompanion + 89;
        FlutterError = i6 % 128;
        if (i6 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final XPDynamicHomeItemView.HomeItemClickListener getListener() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 123;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return this.listener;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Context getContext() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 31;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        Context context = this.context;
        int i5 = i2 + 119;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 86 / 0;
        }
        return context;
    }
}

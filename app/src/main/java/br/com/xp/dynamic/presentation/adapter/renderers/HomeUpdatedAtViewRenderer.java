package br.com.xp.dynamic.presentation.adapter.renderers;

import android.content.Context;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xp.dynamic.component.XPDynamicHomeUpdatedAt;
import br.com.xp.dynamic.data.model.HomeUpdatedAtVO;
import br.com.xp.dynamic.data.model.SimpleVO;
import br.com.xp.dynamic.domain.DynamicComponent;
import com.fasterxml.jackson.databind.ObjectMapper;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ/\u0010\u0013\u001a\u00020\u00122\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0015\u001a\u00020\u0012¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0019\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0004\u001a\u00020\u00038\u0007¢\u0006\f\n\u0004\b\u0004\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u001a\u0010\b\u001a\u00020\u00078\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u001e\u001a\u0004\b\u001f\u0010 R$\u0010!\u001a\u0004\u0018\u00010\u00028\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&"}, d2 = {"Lbr/com/xp/dynamic/presentation/adapter/renderers/HomeUpdatedAtViewRenderer;", "Lbr/com/xp/dynamic/presentation/adapter/renderers/ViewRenderer;", "Lbr/com/xp/dynamic/presentation/adapter/renderers/HomeUpdatedAtViewHolder;", "Landroid/content/Context;", "context", "Lbr/com/xp/dynamic/domain/DynamicComponent;", "dynamicComponent", "Lbr/com/xp/dynamic/component/XPDynamicHomeUpdatedAt$RefreshClickListener;", "refreshClickListener", "<init>", "(Landroid/content/Context;Lbr/com/xp/dynamic/domain/DynamicComponent;Lbr/com/xp/dynamic/component/XPDynamicHomeUpdatedAt$RefreshClickListener;)V", "Lbr/com/xp/dynamic/data/model/SimpleVO;", "model", "holder", "", "isHidden", "", "position", "", "bindView", "(Lbr/com/xp/dynamic/data/model/SimpleVO;Lbr/com/xp/dynamic/presentation/adapter/renderers/HomeUpdatedAtViewHolder;ZI)V", "hideLoading", "()V", "Landroid/view/ViewGroup;", "parent", "createViewHolder", "(Landroid/view/ViewGroup;)Lbr/com/xp/dynamic/presentation/adapter/renderers/HomeUpdatedAtViewHolder;", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "Lbr/com/xp/dynamic/component/XPDynamicHomeUpdatedAt$RefreshClickListener;", "getRefreshClickListener", "()Lbr/com/xp/dynamic/component/XPDynamicHomeUpdatedAt$RefreshClickListener;", "actualHoder", "Lbr/com/xp/dynamic/presentation/adapter/renderers/HomeUpdatedAtViewHolder;", "getActualHoder", "()Lbr/com/xp/dynamic/presentation/adapter/renderers/HomeUpdatedAtViewHolder;", "setActualHoder", "(Lbr/com/xp/dynamic/presentation/adapter/renderers/HomeUpdatedAtViewHolder;)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class HomeUpdatedAtViewRenderer extends ViewRenderer<HomeUpdatedAtViewHolder> {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private HomeUpdatedAtViewHolder actualHoder;
    private final Context context;
    private final XPDynamicHomeUpdatedAt.RefreshClickListener refreshClickListener;

    @Override // br.com.xp.dynamic.presentation.adapter.renderers.ViewRenderer
    public final /* bridge */ /* synthetic */ void bindView(SimpleVO simpleVO, RecyclerView.ViewHolder viewHolder, boolean z, int i) {
        int i2 = 2 % 2;
        int i3 = FlutterError + 103;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        bindView(simpleVO, (HomeUpdatedAtViewHolder) viewHolder, z, i);
        int i5 = IsEnabledMessage + 9;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 72 / 0;
        }
    }

    @Override // br.com.xp.dynamic.presentation.adapter.renderers.ViewRenderer
    public final /* bridge */ /* synthetic */ RecyclerView.ViewHolder createViewHolder(ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 21;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        HomeUpdatedAtViewHolder homeUpdatedAtViewHolderCreateViewHolder = createViewHolder(viewGroup);
        int i4 = IsEnabledMessage + 15;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return homeUpdatedAtViewHolderCreateViewHolder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HomeUpdatedAtViewRenderer(Context context, DynamicComponent dynamicComponent, XPDynamicHomeUpdatedAt.RefreshClickListener refreshClickListener) {
        super(dynamicComponent.getType());
        Intrinsics.checkNotNullParameter(context, "");
        Intrinsics.checkNotNullParameter(dynamicComponent, "");
        Intrinsics.checkNotNullParameter(refreshClickListener, "");
        this.context = context;
        this.refreshClickListener = refreshClickListener;
    }

    public final void hideLoading() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 27;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        HomeUpdatedAtViewHolder homeUpdatedAtViewHolder = this.actualHoder;
        if (homeUpdatedAtViewHolder != null) {
            int i5 = i2 + 19;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            XPDynamicHomeUpdatedAt updatedAtView = homeUpdatedAtViewHolder.getUpdatedAtView();
            if (i6 == 0) {
                int i7 = 79 / 0;
                if (updatedAtView == null) {
                    return;
                }
            } else if (updatedAtView == null) {
                return;
            }
            updatedAtView.hideLoading();
        }
    }

    @Override // br.com.xp.dynamic.presentation.adapter.renderers.ViewRenderer
    public final HomeUpdatedAtViewHolder createViewHolder(ViewGroup parent) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(parent, "");
        HomeUpdatedAtViewHolder homeUpdatedAtViewHolder = new HomeUpdatedAtViewHolder(new XPDynamicHomeUpdatedAt(this.context, null));
        int i2 = FlutterError + 107;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return homeUpdatedAtViewHolder;
    }

    public final void bindView(SimpleVO model, HomeUpdatedAtViewHolder holder, boolean isHidden, int position) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(model, "");
        Intrinsics.checkNotNullParameter(holder, "");
        this.actualHoder = holder;
        XPDynamicHomeUpdatedAt updatedAtView = holder.getUpdatedAtView();
        Object objConvertValue = new ObjectMapper().convertValue(model.getValue(), (Class<Object>) HomeUpdatedAtVO.class);
        if (objConvertValue == null) {
            throw new NullPointerException("null cannot be cast to non-null type br.com.xp.dynamic.data.model.HomeUpdatedAtVO");
        }
        updatedAtView.setHomeUpdatedAt((HomeUpdatedAtVO) objConvertValue);
        holder.getUpdatedAtView().setListener(this.refreshClickListener);
        HomeUpdatedAtViewRenderer homeUpdatedAtViewRenderer = this;
        if (!isHidden) {
            homeUpdatedAtViewRenderer.show();
            return;
        }
        int i2 = IsEnabledMessage + 73;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            homeUpdatedAtViewRenderer.hide();
            throw null;
        }
        homeUpdatedAtViewRenderer.hide();
        int i3 = IsEnabledMessage + 25;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
    }

    public final void setActualHoder(HomeUpdatedAtViewHolder homeUpdatedAtViewHolder) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 107;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        this.actualHoder = homeUpdatedAtViewHolder;
        if (i3 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final XPDynamicHomeUpdatedAt.RefreshClickListener getRefreshClickListener() {
        int i = 2 % 2;
        int i2 = FlutterError + 105;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return this.refreshClickListener;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Context getContext() {
        Context context;
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 1;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            context = this.context;
            int i4 = 58 / 0;
        } else {
            context = this.context;
        }
        int i5 = i2 + 115;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return context;
    }

    public final HomeUpdatedAtViewHolder getActualHoder() {
        int i = 2 % 2;
        int i2 = FlutterError + 79;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        HomeUpdatedAtViewHolder homeUpdatedAtViewHolder = this.actualHoder;
        int i4 = i3 + 111;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return homeUpdatedAtViewHolder;
    }
}

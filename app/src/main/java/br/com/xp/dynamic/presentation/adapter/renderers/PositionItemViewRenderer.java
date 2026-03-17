package br.com.xp.dynamic.presentation.adapter.renderers;

import android.content.Context;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xp.dynamic.component.XPDynamicItemPositionView;
import br.com.xp.dynamic.data.model.PositionVO;
import br.com.xp.dynamic.data.model.SimpleVO;
import br.com.xp.dynamic.domain.DynamicComponent;
import com.fasterxml.jackson.databind.ObjectMapper;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0013\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ/\u0010\u0013\u001a\u00020\u00122\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u001b\u0010\u001aJ\r\u0010\u001c\u001a\u00020\u0012¢\u0006\u0004\b\u001c\u0010\u001aR\u0017\u0010\u0004\u001a\u00020\u00038\u0007¢\u0006\f\n\u0004\b\u0004\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u001a\u0010\b\u001a\u00020\u00078\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010 \u001a\u0004\b!\u0010\"R$\u0010#\u001a\u0004\u0018\u00010\u00028\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010("}, d2 = {"Lbr/com/xp/dynamic/presentation/adapter/renderers/PositionItemViewRenderer;", "Lbr/com/xp/dynamic/presentation/adapter/renderers/ViewRenderer;", "Lbr/com/xp/dynamic/presentation/adapter/renderers/PositionItemViewHolder;", "Landroid/content/Context;", "context", "Lbr/com/xp/dynamic/domain/DynamicComponent;", "dynamicComponent", "Lbr/com/xp/dynamic/component/XPDynamicItemPositionView$HideListener;", "hideListener", "<init>", "(Landroid/content/Context;Lbr/com/xp/dynamic/domain/DynamicComponent;Lbr/com/xp/dynamic/component/XPDynamicItemPositionView$HideListener;)V", "Lbr/com/xp/dynamic/data/model/SimpleVO;", "model", "holder", "", "isHidden", "", "position", "", "bindView", "(Lbr/com/xp/dynamic/data/model/SimpleVO;Lbr/com/xp/dynamic/presentation/adapter/renderers/PositionItemViewHolder;ZI)V", "Landroid/view/ViewGroup;", "parent", "createViewHolder", "(Landroid/view/ViewGroup;)Lbr/com/xp/dynamic/presentation/adapter/renderers/PositionItemViewHolder;", "hide", "()V", "show", "animateText", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "Lbr/com/xp/dynamic/component/XPDynamicItemPositionView$HideListener;", "getHideListener", "()Lbr/com/xp/dynamic/component/XPDynamicItemPositionView$HideListener;", "actualHolder", "Lbr/com/xp/dynamic/presentation/adapter/renderers/PositionItemViewHolder;", "getActualHolder", "()Lbr/com/xp/dynamic/presentation/adapter/renderers/PositionItemViewHolder;", "setActualHolder", "(Lbr/com/xp/dynamic/presentation/adapter/renderers/PositionItemViewHolder;)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PositionItemViewRenderer extends ViewRenderer<PositionItemViewHolder> {
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;
    private PositionItemViewHolder actualHolder;
    private final Context context;
    private final XPDynamicItemPositionView.HideListener hideListener;

    @Override // br.com.xp.dynamic.presentation.adapter.renderers.ViewRenderer
    public final /* bridge */ /* synthetic */ void bindView(SimpleVO simpleVO, RecyclerView.ViewHolder viewHolder, boolean z, int i) {
        int i2 = 2 % 2;
        int i3 = FlutterError + 89;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        bindView(simpleVO, (PositionItemViewHolder) viewHolder, z, i);
        if (i4 != 0) {
            throw null;
        }
    }

    @Override // br.com.xp.dynamic.presentation.adapter.renderers.ViewRenderer
    public final /* bridge */ /* synthetic */ RecyclerView.ViewHolder createViewHolder(ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 7;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        PositionItemViewHolder positionItemViewHolderCreateViewHolder = createViewHolder(viewGroup);
        if (i3 == 0) {
            int i4 = 72 / 0;
        }
        int i5 = IsEnabledMessageCompanion + 121;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return positionItemViewHolderCreateViewHolder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PositionItemViewRenderer(Context context, DynamicComponent dynamicComponent, XPDynamicItemPositionView.HideListener hideListener) {
        super(dynamicComponent.getType());
        Intrinsics.checkNotNullParameter(context, "");
        Intrinsics.checkNotNullParameter(dynamicComponent, "");
        Intrinsics.checkNotNullParameter(hideListener, "");
        this.context = context;
        this.hideListener = hideListener;
    }

    @Override // br.com.xp.dynamic.presentation.adapter.renderers.ViewRenderer
    public final PositionItemViewHolder createViewHolder(ViewGroup parent) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(parent, "");
        PositionItemViewHolder positionItemViewHolder = new PositionItemViewHolder(new XPDynamicItemPositionView(this.context, null));
        int i2 = FlutterError + 49;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 9 / 0;
        }
        return positionItemViewHolder;
    }

    @Override // br.com.xp.dynamic.presentation.adapter.renderers.ViewRenderer
    public final void hide() {
        XPDynamicItemPositionView item;
        int i = 2 % 2;
        int i2 = FlutterError + 33;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
        PositionItemViewHolder positionItemViewHolder = this.actualHolder;
        if (positionItemViewHolder == null || (item = positionItemViewHolder.getItem()) == null) {
            return;
        }
        int i3 = FlutterError + 9;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        item.hide();
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0023 A[PHI: r1
      0x0023: PHI (r1v8 br.com.xp.dynamic.component.XPDynamicItemPositionView) = 
      (r1v7 br.com.xp.dynamic.component.XPDynamicItemPositionView)
      (r1v9 br.com.xp.dynamic.component.XPDynamicItemPositionView)
     binds: [B:10:0x0021, B:7:0x001a] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // br.com.xp.dynamic.presentation.adapter.renderers.ViewRenderer
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void show() {
        /*
            r4 = this;
            r0 = 2
            int r1 = r0 % r0
            br.com.xp.dynamic.presentation.adapter.renderers.PositionItemViewHolder r1 = r4.actualHolder
            if (r1 == 0) goto L2f
            int r2 = br.com.xp.dynamic.presentation.adapter.renderers.PositionItemViewRenderer.FlutterError
            int r2 = r2 + 109
            int r3 = r2 % 128
            br.com.xp.dynamic.presentation.adapter.renderers.PositionItemViewRenderer.IsEnabledMessageCompanion = r3
            int r2 = r2 % r0
            if (r2 == 0) goto L1d
            br.com.xp.dynamic.component.XPDynamicItemPositionView r1 = r1.getItem()
            r2 = 55
            int r2 = r2 / 0
            if (r1 == 0) goto L2f
            goto L23
        L1d:
            br.com.xp.dynamic.component.XPDynamicItemPositionView r1 = r1.getItem()
            if (r1 == 0) goto L2f
        L23:
            int r2 = br.com.xp.dynamic.presentation.adapter.renderers.PositionItemViewRenderer.FlutterError
            int r2 = r2 + 45
            int r3 = r2 % 128
            br.com.xp.dynamic.presentation.adapter.renderers.PositionItemViewRenderer.IsEnabledMessageCompanion = r3
            int r2 = r2 % r0
            r1.show()
        L2f:
            br.com.xp.dynamic.presentation.adapter.renderers.PositionItemViewHolder r1 = r4.actualHolder
            if (r1 == 0) goto L56
            br.com.xp.dynamic.component.XPDynamicItemPositionView r1 = r1.getItem()
            if (r1 == 0) goto L56
            int r2 = br.com.xp.dynamic.presentation.adapter.renderers.PositionItemViewRenderer.FlutterError
            int r2 = r2 + 33
            int r3 = r2 % 128
            br.com.xp.dynamic.presentation.adapter.renderers.PositionItemViewRenderer.IsEnabledMessageCompanion = r3
            int r2 = r2 % r0
            if (r2 != 0) goto L51
            r1.animateText()
            int r1 = br.com.xp.dynamic.presentation.adapter.renderers.PositionItemViewRenderer.FlutterError
            int r1 = r1 + 53
            int r2 = r1 % 128
            br.com.xp.dynamic.presentation.adapter.renderers.PositionItemViewRenderer.IsEnabledMessageCompanion = r2
            int r1 = r1 % r0
            goto L56
        L51:
            r1.animateText()
            r0 = 0
            throw r0
        L56:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.dynamic.presentation.adapter.renderers.PositionItemViewRenderer.show():void");
    }

    public final void animateText() {
        XPDynamicItemPositionView item;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 73;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        PositionItemViewHolder positionItemViewHolder = this.actualHolder;
        if (positionItemViewHolder != null && (item = positionItemViewHolder.getItem()) != null) {
            int i4 = IsEnabledMessageCompanion + 33;
            FlutterError = i4 % 128;
            if (i4 % 2 == 0) {
                item.prepareToAnimate();
                int i5 = 89 / 0;
            } else {
                item.prepareToAnimate();
            }
        }
        PositionItemViewHolder positionItemViewHolder2 = this.actualHolder;
        if (positionItemViewHolder2 != null) {
            int i6 = FlutterError + 51;
            IsEnabledMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
            XPDynamicItemPositionView item2 = positionItemViewHolder2.getItem();
            if (item2 != null) {
                item2.animateText();
            }
        }
    }

    public final void bindView(SimpleVO model, PositionItemViewHolder holder, boolean isHidden, int position) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(model, "");
        Intrinsics.checkNotNullParameter(holder, "");
        this.actualHolder = holder;
        XPDynamicItemPositionView item = holder.getItem();
        Object objConvertValue = new ObjectMapper().convertValue(model.getValue(), (Class<Object>) PositionVO.class);
        if (objConvertValue == null) {
            throw new NullPointerException("null cannot be cast to non-null type br.com.xp.dynamic.data.model.PositionVO");
        }
        int i2 = FlutterError + 85;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        item.setPositionVO((PositionVO) objConvertValue);
        holder.getItem().setHideListener(this.hideListener);
        PositionItemViewRenderer positionItemViewRenderer = this;
        if (!isHidden) {
            positionItemViewRenderer.show();
            return;
        }
        int i4 = FlutterError + 7;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            positionItemViewRenderer.hide();
        } else {
            positionItemViewRenderer.hide();
            throw null;
        }
    }

    public final void setActualHolder(PositionItemViewHolder positionItemViewHolder) {
        int i = 2 % 2;
        int i2 = FlutterError + 59;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        this.actualHolder = positionItemViewHolder;
        if (i3 != 0) {
            int i4 = 27 / 0;
        }
    }

    public final XPDynamicItemPositionView.HideListener getHideListener() {
        XPDynamicItemPositionView.HideListener hideListener;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 45;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 == 0) {
            hideListener = this.hideListener;
            int i4 = 63 / 0;
        } else {
            hideListener = this.hideListener;
        }
        int i5 = i3 + 89;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return hideListener;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Context getContext() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 57;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        Context context = this.context;
        int i5 = i2 + 57;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return context;
    }

    public final PositionItemViewHolder getActualHolder() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 81;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return this.actualHolder;
        }
        throw null;
    }
}

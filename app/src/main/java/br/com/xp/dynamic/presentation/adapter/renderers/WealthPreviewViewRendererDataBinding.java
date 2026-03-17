package br.com.xp.dynamic.presentation.adapter.renderers;

import android.content.Context;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import androidx.view.MutableLiveData;
import br.com.xp.dynamic.component.XPDynamicOptionPreviewDataBindingView;
import br.com.xp.dynamic.data.model.SimpleVO;
import br.com.xp.dynamic.data.model.WealthPreviewVO;
import br.com.xp.dynamic.domain.DynamicComponent;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B)\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0018\u0010\b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u00060\u0005¢\u0006\u0004\b\t\u0010\nJ/\u0010\u0013\u001a\u00020\u00122\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0019R&\u0010\b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u00060\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u001a"}, d2 = {"Lbr/com/xp/dynamic/presentation/adapter/renderers/WealthPreviewViewRendererDataBinding;", "Lbr/com/xp/dynamic/presentation/adapter/renderers/ViewRenderer;", "Lbr/com/xp/dynamic/presentation/adapter/renderers/WealthPreviewDataBindingDataBindingViewHolder;", "Lbr/com/xp/dynamic/presentation/adapter/renderers/WealthOptionPreviewControl;", "control", "Landroidx/lifecycle/MutableLiveData;", "Lkotlin/Pair;", "", "titleLiveData", "<init>", "(Lbr/com/xp/dynamic/presentation/adapter/renderers/WealthOptionPreviewControl;Landroidx/lifecycle/MutableLiveData;)V", "Lbr/com/xp/dynamic/data/model/SimpleVO;", "model", "holder", "", "isHidden", "", "position", "", "bindView", "(Lbr/com/xp/dynamic/data/model/SimpleVO;Lbr/com/xp/dynamic/presentation/adapter/renderers/WealthPreviewDataBindingDataBindingViewHolder;ZI)V", "Landroid/view/ViewGroup;", "parent", "createViewHolder", "(Landroid/view/ViewGroup;)Lbr/com/xp/dynamic/presentation/adapter/renderers/WealthPreviewDataBindingDataBindingViewHolder;", "Lbr/com/xp/dynamic/presentation/adapter/renderers/WealthOptionPreviewControl;", "Landroidx/lifecycle/MutableLiveData;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class WealthPreviewViewRendererDataBinding extends ViewRenderer<WealthPreviewDataBindingDataBindingViewHolder> {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion;
    private final WealthOptionPreviewControl control;
    private final MutableLiveData<Pair<String, String>> titleLiveData;

    @Override // br.com.xp.dynamic.presentation.adapter.renderers.ViewRenderer
    public final /* bridge */ /* synthetic */ void bindView(SimpleVO simpleVO, RecyclerView.ViewHolder viewHolder, boolean z, int i) {
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion + 51;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        bindView(simpleVO, (WealthPreviewDataBindingDataBindingViewHolder) viewHolder, z, i);
        int i5 = ColorUtils + 93;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
    }

    @Override // br.com.xp.dynamic.presentation.adapter.renderers.ViewRenderer
    public final /* bridge */ /* synthetic */ RecyclerView.ViewHolder createViewHolder(ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = ColorUtils + 85;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        WealthPreviewDataBindingDataBindingViewHolder wealthPreviewDataBindingDataBindingViewHolderCreateViewHolder = createViewHolder(viewGroup);
        int i4 = ColorUtilsCompanion + 13;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return wealthPreviewDataBindingDataBindingViewHolderCreateViewHolder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WealthPreviewViewRendererDataBinding(WealthOptionPreviewControl wealthOptionPreviewControl, MutableLiveData<Pair<String, String>> mutableLiveData) {
        super(DynamicComponent.OPTIONPREVIEW.getType());
        Intrinsics.checkNotNullParameter(wealthOptionPreviewControl, "");
        Intrinsics.checkNotNullParameter(mutableLiveData, "");
        this.control = wealthOptionPreviewControl;
        this.titleLiveData = mutableLiveData;
    }

    private static final Unit bindView$lambda$1(WealthPreviewVO wealthPreviewVO, WealthPreviewDataBindingDataBindingViewHolder wealthPreviewDataBindingDataBindingViewHolder, Pair pair) {
        int i = 2 % 2;
        int i2 = ColorUtils + 109;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(wealthPreviewVO, "");
            Intrinsics.checkNotNullParameter(wealthPreviewDataBindingDataBindingViewHolder, "");
            Intrinsics.areEqual(pair.getFirst(), wealthPreviewVO.getAction());
            throw null;
        }
        Intrinsics.checkNotNullParameter(wealthPreviewVO, "");
        Intrinsics.checkNotNullParameter(wealthPreviewDataBindingDataBindingViewHolder, "");
        if (!(!Intrinsics.areEqual(pair.getFirst(), wealthPreviewVO.getAction()))) {
            wealthPreviewDataBindingDataBindingViewHolder.getItem().getBinding().IsEnabledMessageCompanion.setText((CharSequence) pair.getSecond());
            int i3 = ColorUtils + 91;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
        }
        return Unit.INSTANCE;
    }

    @Override // br.com.xp.dynamic.presentation.adapter.renderers.ViewRenderer
    public final WealthPreviewDataBindingDataBindingViewHolder createViewHolder(ViewGroup parent) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(parent, "");
        Context context = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "");
        WealthPreviewDataBindingDataBindingViewHolder wealthPreviewDataBindingDataBindingViewHolder = new WealthPreviewDataBindingDataBindingViewHolder(new XPDynamicOptionPreviewDataBindingView(context, null));
        int i2 = ColorUtilsCompanion + 35;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return wealthPreviewDataBindingDataBindingViewHolder;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x00b4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void bindView(br.com.xp.dynamic.data.model.SimpleVO r8, final br.com.xp.dynamic.presentation.adapter.renderers.WealthPreviewDataBindingDataBindingViewHolder r9, boolean r10, int r11) {
        /*
            Method dump skipped, instruction units count: 236
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.dynamic.presentation.adapter.renderers.WealthPreviewViewRendererDataBinding.bindView(br.com.xp.dynamic.data.model.SimpleVO, br.com.xp.dynamic.presentation.adapter.renderers.WealthPreviewDataBindingDataBindingViewHolder, boolean, int):void");
    }

    /* JADX INFO: renamed from: $r8$lambda$hcdP7SyFHueNWxvc-nmaoak2G7M, reason: not valid java name */
    public static /* synthetic */ Unit m200$r8$lambda$hcdP7SyFHueNWxvcnmaoak2G7M(WealthPreviewVO wealthPreviewVO, WealthPreviewDataBindingDataBindingViewHolder wealthPreviewDataBindingDataBindingViewHolder, Pair pair) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 117;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return bindView$lambda$1(wealthPreviewVO, wealthPreviewDataBindingDataBindingViewHolder, pair);
        }
        bindView$lambda$1(wealthPreviewVO, wealthPreviewDataBindingDataBindingViewHolder, pair);
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}

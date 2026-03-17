package br.com.xp.dynamic.presentation.adapter.renderers;

import android.content.Context;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xp.dynamic.component.XPDynamicStatisticDetailView;
import br.com.xp.dynamic.data.model.SimpleVO;
import br.com.xp.dynamic.data.model.StatisticsVO;
import br.com.xp.dynamic.domain.DynamicComponent;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0017\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0006\u0010\u0007J/\u0010\u000f\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u001d\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0007¢\u0006\f\n\u0004\b\u0005\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017"}, d2 = {"Lbr/com/xp/dynamic/presentation/adapter/renderers/StatisticDetailRenderer;", "Lbr/com/xp/dynamic/presentation/adapter/renderers/ViewRenderer;", "Lbr/com/xp/dynamic/presentation/adapter/renderers/StatisticDetailViewHolder;", "Lkotlin/Function0;", "", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "<init>", "(Lkotlin/jvm/functions/Function0;)V", "Lbr/com/xp/dynamic/data/model/SimpleVO;", "model", "holder", "", "isHidden", "", "position", "bindView", "(Lbr/com/xp/dynamic/data/model/SimpleVO;Lbr/com/xp/dynamic/presentation/adapter/renderers/StatisticDetailViewHolder;ZI)V", "Landroid/view/ViewGroup;", "parent", "createViewHolder", "(Landroid/view/ViewGroup;)Lbr/com/xp/dynamic/presentation/adapter/renderers/StatisticDetailViewHolder;", "Lkotlin/jvm/functions/Function0;", "getListener", "()Lkotlin/jvm/functions/Function0;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class StatisticDetailRenderer extends ViewRenderer<StatisticDetailViewHolder> {
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;
    private final Function0<Unit> listener;

    @Override // br.com.xp.dynamic.presentation.adapter.renderers.ViewRenderer
    public final /* bridge */ /* synthetic */ void bindView(SimpleVO simpleVO, RecyclerView.ViewHolder viewHolder, boolean z, int i) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion + 17;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        bindView(simpleVO, (StatisticDetailViewHolder) viewHolder, z, i);
        int i5 = FlutterError + 49;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
    }

    @Override // br.com.xp.dynamic.presentation.adapter.renderers.ViewRenderer
    public final /* bridge */ /* synthetic */ RecyclerView.ViewHolder createViewHolder(ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 123;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        StatisticDetailViewHolder statisticDetailViewHolderCreateViewHolder = createViewHolder(viewGroup);
        int i4 = FlutterError + 5;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return statisticDetailViewHolderCreateViewHolder;
    }

    public /* synthetic */ StatisticDetailRenderer(Function0 function0, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 1) != 0) {
            function0 = new Function0() { // from class: br.com.xp.dynamic.presentation.adapter.renderers.StatisticDetailRenderer$$ExternalSyntheticLambda0
                private static int ColorUtils = 0;
                private static int IsEnabledMessage = 1;

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    int i2 = 2 % 2;
                    int i3 = IsEnabledMessage + 57;
                    ColorUtils = i3 % 128;
                    int i4 = i3 % 2;
                    Unit unit$r8$lambda$feFUMYlmozaw7OV_XTbh4GLGyFc = StatisticDetailRenderer.$r8$lambda$feFUMYlmozaw7OV_XTbh4GLGyFc();
                    int i5 = ColorUtils + 21;
                    IsEnabledMessage = i5 % 128;
                    int i6 = i5 % 2;
                    return unit$r8$lambda$feFUMYlmozaw7OV_XTbh4GLGyFc;
                }
            };
            int i2 = IsEnabledMessageCompanion + 43;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            int i4 = 2 % 2;
        }
        this(function0);
    }

    private static final Unit _init_$lambda$0() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 29;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            Unit unit = Unit.INSTANCE;
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Unit unit2 = Unit.INSTANCE;
        int i3 = FlutterError + 61;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        return unit2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StatisticDetailRenderer(Function0<Unit> function0) {
        super(DynamicComponent.STATISTICS.getType());
        Intrinsics.checkNotNullParameter(function0, "");
        this.listener = function0;
    }

    @Override // br.com.xp.dynamic.presentation.adapter.renderers.ViewRenderer
    public final StatisticDetailViewHolder createViewHolder(ViewGroup parent) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(parent, "");
        Context context = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "");
        StatisticDetailViewHolder statisticDetailViewHolder = new StatisticDetailViewHolder(new XPDynamicStatisticDetailView(context));
        int i2 = IsEnabledMessageCompanion + 7;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return statisticDetailViewHolder;
        }
        throw null;
    }

    public final void bindView(SimpleVO model, StatisticDetailViewHolder holder, boolean isHidden, int position) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(model, "");
        Intrinsics.checkNotNullParameter(holder, "");
        Object objConvertValue = new ObjectMapper().convertValue(model.getValue(), (Class<Object>) StatisticsVO.class);
        if (objConvertValue == null) {
            throw new NullPointerException("null cannot be cast to non-null type br.com.xp.dynamic.data.model.StatisticsVO");
        }
        int i2 = IsEnabledMessageCompanion + 57;
        FlutterError = i2 % 128;
        StatisticsVO statisticsVO = (StatisticsVO) objConvertValue;
        if (i2 % 2 == 0) {
            holder.getView().bind(statisticsVO.getStacks());
            int i3 = 96 / 0;
        } else {
            holder.getView().bind(statisticsVO.getStacks());
        }
        int i4 = IsEnabledMessageCompanion + 105;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    public final Function0<Unit> getListener() {
        int i = 2 % 2;
        int i2 = FlutterError + 85;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        Function0<Unit> function0 = this.listener;
        int i5 = i3 + 117;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return function0;
    }

    public StatisticDetailRenderer() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ Unit $r8$lambda$feFUMYlmozaw7OV_XTbh4GLGyFc() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 37;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Unit unit_init_$lambda$0 = _init_$lambda$0();
        if (i3 == 0) {
            int i4 = 27 / 0;
        }
        return unit_init_$lambda$0;
    }
}

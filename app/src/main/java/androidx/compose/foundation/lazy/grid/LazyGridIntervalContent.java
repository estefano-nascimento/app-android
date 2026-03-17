package androidx.compose.foundation.lazy.grid;

import androidx.compose.foundation.lazy.layout.LazyLayoutIntervalContent;
import androidx.compose.foundation.lazy.layout.MutableIntervalList;
import androidx.compose.runtime.Composer;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000 $2\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002:\u0001$B \u0012\u0017\u0010\u0007\u001a\u0013\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0002\b\u0006¢\u0006\u0004\b\b\u0010\tJ\u0097\u0001\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\n2\u0019\u0010\r\u001a\u0015\u0012\t\u0012\u00070\n¢\u0006\u0002\b\u000b\u0012\u0004\u0012\u00020\f\u0018\u00010\u00042\u001f\u0010\u0011\u001a\u001b\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000e¢\u0006\u0002\b\u00062\u0019\u0010\u0012\u001a\u0015\u0012\t\u0012\u00070\n¢\u0006\u0002\b\u000b\u0012\u0006\u0012\u0004\u0018\u00010\f0\u00042'\u0010\u0015\u001a#\u0012\u0004\u0012\u00020\u0013\u0012\t\u0012\u00070\n¢\u0006\u0002\b\u000b\u0012\u0004\u0012\u00020\u00050\u000e¢\u0006\u0002\b\u0014¢\u0006\u0002\b\u0006H\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\u0016\u0010\u0016\u001a\u00020\u00188\u0001@\u0000X\u0080\f¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR \u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00030\u001b8\u0017X\u0096\u0004¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u0019\u0010\u001eR\u001a\u0010#\u001a\u00020 8\u0001X\u0081\u0004¢\u0006\f\n\u0004\b\u001f\u0010!\u001a\u0004\b\u0016\u0010\""}, d2 = {"Landroidx/compose/foundation/lazy/grid/LazyGridIntervalContent;", "Landroidx/compose/foundation/lazy/grid/LazyGridScope;", "Landroidx/compose/foundation/lazy/layout/LazyLayoutIntervalContent;", "Landroidx/compose/foundation/lazy/grid/LazyGridInterval;", "Lkotlin/Function1;", "", "Lkotlin/ExtensionFunctionType;", "p0", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "", "Lkotlin/ParameterName;", "", "p1", "Lkotlin/Function2;", "Landroidx/compose/foundation/lazy/grid/LazyGridItemSpanScope;", "Landroidx/compose/foundation/lazy/grid/GridItemSpan;", "p2", "p3", "Landroidx/compose/foundation/lazy/grid/LazyGridItemScope;", "Landroidx/compose/runtime/Composable;", "p4", "FlutterError", "(ILkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function4;)V", "", "IsEnabledMessage", "Z", "Landroidx/compose/foundation/lazy/layout/MutableIntervalList;", "ColorUtilsCompanion", "Landroidx/compose/foundation/lazy/layout/MutableIntervalList;", "()Landroidx/compose/foundation/lazy/layout/MutableIntervalList;", "IsEnabledMessageCompanion", "Landroidx/compose/foundation/lazy/grid/LazyGridSpanLayoutProvider;", "Landroidx/compose/foundation/lazy/grid/LazyGridSpanLayoutProvider;", "()Landroidx/compose/foundation/lazy/grid/LazyGridSpanLayoutProvider;", "ColorUtils", "Companion"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class LazyGridIntervalContent extends LazyLayoutIntervalContent<LazyGridInterval> implements LazyGridScope {

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    boolean FlutterError;
    private static final Companion Companion = new Companion(null);
    public static final int ColorUtils = 8;
    private static final Function2<LazyGridItemSpanScope, Integer, GridItemSpan> FlutterError = new Function2<LazyGridItemSpanScope, Integer, GridItemSpan>() { // from class: androidx.compose.foundation.lazy.grid.LazyGridIntervalContent$Companion$DefaultSpan$1
        public final long IsEnabledMessage(LazyGridItemSpanScope lazyGridItemSpanScope, int i) {
            return LazyGridSpanKt.ColorUtilsCompanion(1);
        }

        @Override // kotlin.jvm.functions.Function2
        public final /* synthetic */ GridItemSpan invoke(LazyGridItemSpanScope lazyGridItemSpanScope, Integer num) {
            return GridItemSpan.FlutterError(IsEnabledMessage(lazyGridItemSpanScope, num.intValue()));
        }
    };

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final LazyGridSpanLayoutProvider ColorUtils = new LazyGridSpanLayoutProvider(this);

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final MutableIntervalList<LazyGridInterval> IsEnabledMessageCompanion = new MutableIntervalList<>();

    public LazyGridIntervalContent(Function1<? super LazyGridScope, Unit> function1) {
        function1.invoke(this);
    }

    @Override // androidx.compose.foundation.lazy.grid.LazyGridScope
    public final void FlutterError(int p0, Function1<? super Integer, ? extends Object> p1, Function2<? super LazyGridItemSpanScope, ? super Integer, GridItemSpan> p2, Function1<? super Integer, ? extends Object> p3, Function4<? super LazyGridItemScope, ? super Integer, ? super Composer, ? super Integer, Unit> p4) {
        ColorUtilsCompanion().ColorUtilsCompanion(p0, new LazyGridInterval(null, FlutterError, p3, p4));
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R(\u0010\u000b\u001a\u0019\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0004¢\u0006\u0002\b\b8\u0006¢\u0006\u0006\n\u0004\b\t\u0010\n"}, d2 = {"Landroidx/compose/foundation/lazy/grid/LazyGridIntervalContent$Companion;", "", "<init>", "()V", "Lkotlin/Function2;", "Landroidx/compose/foundation/lazy/grid/LazyGridItemSpanScope;", "", "Landroidx/compose/foundation/lazy/grid/GridItemSpan;", "Lkotlin/ExtensionFunctionType;", "FlutterError", "Lkotlin/jvm/functions/Function2;", "IsEnabledMessage"}, k = 1, mv = {1, 8, 0}, xi = 48)
    static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: FlutterError, reason: from getter */
    public final LazyGridSpanLayoutProvider getColorUtils() {
        return this.ColorUtils;
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutIntervalContent
    /* JADX INFO: renamed from: IsEnabledMessage, reason: merged with bridge method [inline-methods] */
    public final MutableIntervalList<LazyGridInterval> ColorUtilsCompanion() {
        return this.IsEnabledMessageCompanion;
    }
}

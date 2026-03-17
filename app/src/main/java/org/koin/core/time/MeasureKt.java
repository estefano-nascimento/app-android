package org.koin.core.time;

import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.time.Duration;
import kotlin.time.TimeMark;
import kotlin.time.TimeSource;

/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u001b\u0010\u0004\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a-\u0010\b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00030\u0007\"\u0004\b\u0000\u0010\u00062\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00000\u0000¢\u0006\u0004\b\b\u0010\t"}, d2 = {"Lkotlin/Function0;", "", "p0", "", "FlutterError", "(Lkotlin/jvm/functions/Function0;)D", "T", "Lkotlin/Pair;", "ColorUtilsCompanion", "(Lkotlin/jvm/functions/Function0;)Lkotlin/Pair;"}, k = 2, mv = {2, 2, 0})
public final class MeasureKt {
    public static final double FlutterError(Function0<Unit> function0) {
        TimeMark timeMarkMarkNow = TimeSource.Monotonic.INSTANCE.markNow();
        function0.invoke();
        return Duration.getInMilliseconds-impl(timeMarkMarkNow.elapsedNow());
    }

    public static final <T> Pair<T, Double> ColorUtilsCompanion(Function0<? extends T> function0) {
        return new Pair<>(function0.invoke(), Double.valueOf(Duration.getInMilliseconds-impl(TimeSource.Monotonic.INSTANCE.markNow().elapsedNow())));
    }
}

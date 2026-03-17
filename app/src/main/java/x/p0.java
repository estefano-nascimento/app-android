package x;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.time.Duration;
import kotlin.time.TimeSource;

/* JADX INFO: loaded from: classes6.dex */
public final class p0 implements n0 {
    public final List<p> ColorUtils;
    public final v ColorUtilsCompanion;
    public final List<o2> FlutterError;
    public final AtomicBoolean IsEnabledMessage;

    @Override // x.x4
    public final Unit IsEnabledMessageCompanion(Unit unit) {
        Object objM1872constructorimpl;
        Intrinsics.checkNotNullParameter(unit, "");
        if (this.IsEnabledMessage.compareAndSet(false, true)) {
            Iterator<T> it = this.FlutterError.iterator();
            while (it.hasNext()) {
                ((o2) it.next()).IsEnabledMessage();
            }
            List<p> listSortedWith = CollectionsKt.sortedWith(this.ColorUtils, new o0());
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSortedWith, 10));
            for (p pVar : listSortedWith) {
                try {
                    Result.Companion companion = Result.INSTANCE;
                    long jM3357markNowz9LOYto = TimeSource.Monotonic.INSTANCE.m3357markNowz9LOYto();
                    h2 h2VarIsEnabledMessageCompanion = pVar.IsEnabledMessageCompanion();
                    h2VarIsEnabledMessageCompanion.put("ms", Long.valueOf(Duration.m3236getInWholeMillisecondsimpl(TimeSource.Monotonic.ValueTimeMark.m3362elapsedNowUwyO8pc(jM3357markNowz9LOYto))));
                    this.ColorUtilsCompanion.FlutterError(h2VarIsEnabledMessageCompanion.CoroutineDebuggingKt, h2VarIsEnabledMessageCompanion);
                    objM1872constructorimpl = Result.m1872constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.INSTANCE;
                    objM1872constructorimpl = Result.m1872constructorimpl(ResultKt.createFailure(th));
                }
                Result.m1875exceptionOrNullimpl(objM1872constructorimpl);
                arrayList.add(Result.m1871boximpl(objM1872constructorimpl));
            }
            this.IsEnabledMessage.set(false);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public p0(List<? extends p> list, List<? extends o2> list2, v vVar) {
        Intrinsics.checkNotNullParameter(list, "");
        Intrinsics.checkNotNullParameter(list2, "");
        Intrinsics.checkNotNullParameter(vVar, "");
        this.ColorUtils = list;
        this.FlutterError = list2;
        this.ColorUtilsCompanion = vVar;
        this.IsEnabledMessage = new AtomicBoolean(false);
    }
}

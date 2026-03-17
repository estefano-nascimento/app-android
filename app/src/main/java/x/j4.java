package x;

import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.Unit;
import kotlin.concurrent.ThreadsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes6.dex */
public final class j4 implements k, f {
    public final v ColorUtilsCompanion;
    public final List<p> FlutterError;
    public final AtomicLong IsEnabledMessageCompanion;

    public static final class a extends Lambda implements Function0<Unit> {
        @Override // kotlin.jvm.functions.Function0
        public final Unit invoke() {
            j4 j4Var = j4.this;
            Iterator<T> it = j4Var.FlutterError.iterator();
            while (it.hasNext()) {
                h2 h2VarIsEnabledMessageCompanion = ((p) it.next()).IsEnabledMessageCompanion();
                j4Var.ColorUtilsCompanion.FlutterError(h2VarIsEnabledMessageCompanion.CoroutineDebuggingKt, h2VarIsEnabledMessageCompanion);
            }
            return Unit.INSTANCE;
        }

        public a() {
            super(0);
        }
    }

    @Override // x.k
    public final void ColorUtilsCompanion() {
    }

    @Override // x.f
    public final void IsEnabledMessageCompanion() {
    }

    @Override // x.k
    public final void FlutterError() {
        this.IsEnabledMessageCompanion.set(System.currentTimeMillis());
    }

    @Override // x.k
    public final void IsEnabledMessage() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j = this.IsEnabledMessageCompanion.get();
        if (jCurrentTimeMillis - j < 300000 || !this.IsEnabledMessageCompanion.compareAndSet(j, jCurrentTimeMillis)) {
            return;
        }
        ThreadsKt.thread$default(false, false, null, null, 0, new a(), 31, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public j4(v vVar, List<? extends p> list) {
        Intrinsics.checkNotNullParameter(vVar, "");
        Intrinsics.checkNotNullParameter(list, "");
        this.ColorUtilsCompanion = vVar;
        this.FlutterError = list;
        this.IsEnabledMessageCompanion = new AtomicLong(0L);
    }
}

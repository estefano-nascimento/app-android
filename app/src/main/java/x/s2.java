package x;

import android.content.Context;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;

/* JADX INFO: loaded from: classes6.dex */
public final class s2 implements r2, CoroutineScope {
    public final List<k> ColorUtils;
    public final Context ColorUtilsCompanion;
    public final AtomicBoolean FlutterError;
    public final MainCoroutineDispatcher IsEnabledMessage;
    public final List<f> IsEnabledMessageCompanion;

    @Override // x.x4
    public final Unit IsEnabledMessageCompanion(Unit unit) {
        Intrinsics.checkNotNullParameter(unit, "");
        if (this.FlutterError.compareAndSet(false, true)) {
            BuildersKt__Builders_commonKt.ColorUtilsCompanion$default(this, null, null, new br.com.xpinc.xmd.domain.usecase.a(this, null), 3, null);
        }
        return Unit.INSTANCE;
    }

    @Override // kotlinx.coroutines.CoroutineScope
    public final CoroutineContext getCoroutineContext() {
        return this.IsEnabledMessage;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public s2(Context context, List<? extends k> list, List<? extends f> list2) {
        Intrinsics.checkNotNullParameter(context, "");
        Intrinsics.checkNotNullParameter(list, "");
        Intrinsics.checkNotNullParameter(list2, "");
        this.ColorUtilsCompanion = context;
        this.ColorUtils = list;
        this.IsEnabledMessageCompanion = list2;
        this.FlutterError = new AtomicBoolean(false);
        this.IsEnabledMessage = Dispatchers.FlutterError();
    }
}

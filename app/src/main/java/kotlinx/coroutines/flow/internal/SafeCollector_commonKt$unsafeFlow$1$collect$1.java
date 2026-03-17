package kotlinx.coroutines.flow.internal;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 176)
public final class SafeCollector_commonKt$unsafeFlow$1$collect$1 extends ContinuationImpl {
    /* synthetic */ Object ColorUtilsCompanion;
    int FlutterError;
    final /* synthetic */ SafeCollector_commonKt$unsafeFlow$1 IsEnabledMessage;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.ColorUtilsCompanion = obj;
        this.FlutterError |= Integer.MIN_VALUE;
        return this.IsEnabledMessage.collect(null, this);
    }
}

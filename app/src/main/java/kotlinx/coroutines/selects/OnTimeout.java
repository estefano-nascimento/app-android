package kotlinx.coroutines.selects;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.DelayKt;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0005\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0006\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007"}, d2 = {"Lkotlinx/coroutines/selects/OnTimeout;", "", "", "p0", "<init>", "(J)V", "ColorUtilsCompanion", "J"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class OnTimeout {
    private final long ColorUtilsCompanion;

    public OnTimeout(long j) {
        this.ColorUtilsCompanion = j;
    }

    public static final /* synthetic */ void IsEnabledMessage(final OnTimeout onTimeout, final SelectInstance selectInstance, Object obj) {
        if (onTimeout.ColorUtilsCompanion <= 0) {
            selectInstance.IsEnabledMessage(Unit.INSTANCE);
            return;
        }
        Runnable runnable = new Runnable() { // from class: kotlinx.coroutines.selects.OnTimeout$register$$inlined$Runnable$1
            @Override // java.lang.Runnable
            public final void run() {
                selectInstance.ColorUtilsCompanion(onTimeout, Unit.INSTANCE);
            }
        };
        Intrinsics.checkNotNull(selectInstance, "");
        CoroutineContext isEnabledMessage = selectInstance.getIsEnabledMessage();
        selectInstance.FlutterError(DelayKt.ColorUtilsCompanion(isEnabledMessage).IsEnabledMessageCompanion(onTimeout.ColorUtilsCompanion, runnable, isEnabledMessage));
    }
}

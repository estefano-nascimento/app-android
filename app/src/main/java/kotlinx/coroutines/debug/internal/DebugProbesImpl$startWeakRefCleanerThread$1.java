package kotlinx.coroutines.debug.internal;

import java.lang.ref.Reference;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.debug.internal.ConcurrentWeakMap;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "ColorUtilsCompanion", "()V"}, k = 3, mv = {1, 8, 0}, xi = 48)
final class DebugProbesImpl$startWeakRefCleanerThread$1 extends Lambda implements Function0<Unit> {
    public static final DebugProbesImpl$startWeakRefCleanerThread$1 IsEnabledMessage = new DebugProbesImpl$startWeakRefCleanerThread$1();

    @Override // kotlin.jvm.functions.Function0
    public final /* synthetic */ Unit invoke() {
        ColorUtilsCompanion();
        return Unit.INSTANCE;
    }

    public final void ColorUtilsCompanion() {
        ConcurrentWeakMap concurrentWeakMap = DebugProbesImpl.IsEnabledMessage;
        if (concurrentWeakMap.ColorUtils == null) {
            throw new IllegalStateException("Must be created with weakRefQueue = true".toString());
        }
        while (true) {
            try {
                Reference referenceRemove = concurrentWeakMap.ColorUtils.remove();
                Intrinsics.checkNotNull(referenceRemove, "");
                HashedWeakRef hashedWeakRef = (HashedWeakRef) referenceRemove;
                ConcurrentWeakMap.Core core = (ConcurrentWeakMap.Core) ConcurrentWeakMap.ColorUtilsCompanion.get(concurrentWeakMap);
                int i = (hashedWeakRef.FlutterError * (-1640531527)) >>> core.ColorUtils;
                while (true) {
                    HashedWeakRef hashedWeakRef2 = (HashedWeakRef) core.IsEnabledMessageCompanion.get(i);
                    if (hashedWeakRef2 == null) {
                        break;
                    }
                    if (hashedWeakRef2 == hashedWeakRef) {
                        core.ColorUtils(i);
                        break;
                    } else {
                        if (i == 0) {
                            i = core.FlutterError;
                        }
                        i--;
                    }
                }
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
                return;
            }
        }
    }

    DebugProbesImpl$startWeakRefCleanerThread$1() {
        super(0);
    }
}

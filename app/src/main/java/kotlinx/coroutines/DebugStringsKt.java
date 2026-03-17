package kotlinx.coroutines;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.internal.DispatchedContinuation;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u001a\u0017\u0010\u0002\u001a\u00020\u0001*\u0006\u0012\u0002\b\u00030\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\"\u0018\u0010\u0006\u001a\u00020\u0001*\u00020\u00048AX\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0002\u0010\u0005\"\u0018\u0010\b\u001a\u00020\u0001*\u00020\u00048AX\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\u0005"}, d2 = {"Lkotlin/coroutines/Continuation;", "", "FlutterError", "(Lkotlin/coroutines/Continuation;)Ljava/lang/String;", "", "(Ljava/lang/Object;)Ljava/lang/String;", "IsEnabledMessageCompanion", "IsEnabledMessage", "ColorUtilsCompanion"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class DebugStringsKt {
    public static final String IsEnabledMessage(Object obj) {
        return Integer.toHexString(System.identityHashCode(obj));
    }

    public static final String FlutterError(Continuation<?> continuation) {
        Object objM1872constructorimpl;
        if (continuation instanceof DispatchedContinuation) {
            return continuation.toString();
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            StringBuilder sb = new StringBuilder();
            sb.append(continuation);
            sb.append('@');
            sb.append(Integer.toHexString(System.identityHashCode(continuation)));
            objM1872constructorimpl = Result.m1872constructorimpl(sb.toString());
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM1872constructorimpl = Result.m1872constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m1875exceptionOrNullimpl(objM1872constructorimpl) != null) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(continuation.getClass().getName());
            sb2.append('@');
            sb2.append(Integer.toHexString(System.identityHashCode(continuation)));
            objM1872constructorimpl = sb2.toString();
        }
        return (String) objM1872constructorimpl;
    }

    public static final String FlutterError(Object obj) {
        return obj.getClass().getSimpleName();
    }
}

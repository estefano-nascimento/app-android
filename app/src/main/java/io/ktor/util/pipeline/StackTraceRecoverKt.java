package io.ktor.util.pipeline;

import io.flutter.plugins.firebase.crashlytics.Constants;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.CoroutineStackFrame;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.DebugKt;
import kotlinx.coroutines.internal.StackTraceRecoveryKt;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a#\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002H\u0000¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", Constants.EXCEPTION, "Lkotlin/coroutines/Continuation;", "continuation", "recoverStackTraceBridge", "(Ljava/lang/Throwable;Lkotlin/coroutines/Continuation;)Ljava/lang/Throwable;"}, k = 2, mv = {1, 4, 1})
public final class StackTraceRecoverKt {
    public static final Throwable recoverStackTraceBridge(Throwable th, Continuation<?> continuation) {
        Intrinsics.checkNotNullParameter(th, "");
        Intrinsics.checkNotNullParameter(continuation, "");
        try {
            return StackTraceRecoverJvmKt.withCause((DebugKt.ColorUtilsCompanion() && (continuation instanceof CoroutineStackFrame)) ? StackTraceRecoveryKt.ColorUtilsCompanion(th, (CoroutineStackFrame) continuation) : th, th.getCause());
        } catch (Throwable unused) {
            return th;
        }
    }
}

package kotlinx.coroutines.debug.internal;

import java.io.Serializable;
import java.lang.Thread;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.ContinuationInterceptor;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CoroutineId;
import kotlinx.coroutines.CoroutineName;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0013\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f8\u0006¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\u0006\n\u0004\b\u000b\u0010\u000eR\u0013\u0010\u0013\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\u0006\n\u0004\b\u0013\u0010\u000eR\u0013\u0010\u0015\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\u0006\n\u0004\b\u0014\u0010\u000eR\u0011\u0010\u0018\u001a\u00020\b8\u0006¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0016\u001a\u00020\f8\u0006¢\u0006\u0006\n\u0004\b\u0019\u0010\u000e"}, d2 = {"Lkotlinx/coroutines/debug/internal/DebuggerInfo;", "Ljava/io/Serializable;", "Lkotlinx/coroutines/debug/internal/DebugCoroutineInfoImpl;", "p0", "Lkotlin/coroutines/CoroutineContext;", "p1", "<init>", "(Lkotlinx/coroutines/debug/internal/DebugCoroutineInfoImpl;Lkotlin/coroutines/CoroutineContext;)V", "", "IsEnabledMessageCompanion", "Ljava/lang/Long;", "ColorUtils", "", "IsEnabledMessage", "Ljava/lang/String;", "", "Ljava/lang/StackTraceElement;", "FlutterError", "Ljava/util/List;", "ColorUtilsCompanion", "ToggleMessageCompanion", "WakelockPlusApi", "WakelockPlusApiCompanion", "J", "ToggleMessage", "Messages_gKt"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class DebuggerInfo implements Serializable {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final String FlutterError;
    private final String ColorUtilsCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final List<StackTraceElement> IsEnabledMessageCompanion;
    private final String IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final Long ColorUtils;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private final String WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private final String WakelockPlusApi;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private final long ToggleMessage;

    public DebuggerInfo(DebugCoroutineInfoImpl debugCoroutineInfoImpl, CoroutineContext coroutineContext) {
        Thread.State state;
        CoroutineId coroutineId = (CoroutineId) coroutineContext.get(CoroutineId.INSTANCE);
        this.ColorUtils = coroutineId != null ? Long.valueOf(coroutineId.FlutterError) : null;
        ContinuationInterceptor continuationInterceptor = (ContinuationInterceptor) coroutineContext.get(ContinuationInterceptor.INSTANCE);
        this.IsEnabledMessage = continuationInterceptor != null ? continuationInterceptor.toString() : null;
        CoroutineName coroutineName = (CoroutineName) coroutineContext.get(CoroutineName.INSTANCE);
        this.WakelockPlusApi = coroutineName != null ? coroutineName.IsEnabledMessageCompanion : null;
        this.WakelockPlusApiCompanion = debugCoroutineInfoImpl._state;
        Thread thread = debugCoroutineInfoImpl.lastObservedThread;
        this.ColorUtilsCompanion = (thread == null || (state = thread.getState()) == null) ? null : state.toString();
        Thread thread2 = debugCoroutineInfoImpl.lastObservedThread;
        this.FlutterError = thread2 != null ? thread2.getName() : null;
        this.IsEnabledMessageCompanion = debugCoroutineInfoImpl.ColorUtilsCompanion();
        this.ToggleMessage = debugCoroutineInfoImpl.FlutterError;
    }
}

package kotlinx.coroutines.debug.internal;

import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.CoroutineStackFrame;
import kotlin.sequences.SequencesKt;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\n\u001a\u00020\u00048\u0006¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0013\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0017\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e8\u0006¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0013\u0010\b\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\u0006\n\u0004\b\n\u0010\rR\u0017\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e8G¢\u0006\u0006\n\u0004\b\u0012\u0010\u0011R\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0006¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0017\u001a\u00020\u00168\u0006¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0011\u0010\u001c\u001a\u00020\u00198\u0006¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b"}, d2 = {"Lkotlinx/coroutines/debug/internal/DebugCoroutineInfo;", "", "Lkotlinx/coroutines/debug/internal/DebugCoroutineInfoImpl;", "p0", "Lkotlin/coroutines/CoroutineContext;", "p1", "<init>", "(Lkotlinx/coroutines/debug/internal/DebugCoroutineInfoImpl;Lkotlin/coroutines/CoroutineContext;)V", "ColorUtilsCompanion", "Lkotlin/coroutines/CoroutineContext;", "FlutterError", "Lkotlin/coroutines/jvm/internal/CoroutineStackFrame;", "IsEnabledMessageCompanion", "Lkotlin/coroutines/jvm/internal/CoroutineStackFrame;", "", "Ljava/lang/StackTraceElement;", "IsEnabledMessage", "Ljava/util/List;", "ColorUtils", "Ljava/lang/Thread;", "WakelockPlusApi", "Ljava/lang/Thread;", "", "Messages_gKt", "J", "", "ToggleMessage", "Ljava/lang/String;", "WakelockPlusApiCompanion"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class DebugCoroutineInfo {
    private final List<StackTraceElement> ColorUtils;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final CoroutineContext FlutterError;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final CoroutineStackFrame ColorUtilsCompanion;
    private final List<StackTraceElement> IsEnabledMessage;
    private final CoroutineStackFrame IsEnabledMessageCompanion;
    private final long Messages_gKt;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private final String WakelockPlusApiCompanion;
    private final Thread WakelockPlusApi;

    public DebugCoroutineInfo(DebugCoroutineInfoImpl debugCoroutineInfoImpl, CoroutineContext coroutineContext) {
        List<StackTraceElement> list;
        this.FlutterError = coroutineContext;
        this.IsEnabledMessageCompanion = debugCoroutineInfoImpl.ColorUtils;
        this.Messages_gKt = debugCoroutineInfoImpl.FlutterError;
        StackTraceFrame stackTraceFrame = debugCoroutineInfoImpl.ColorUtils;
        if (stackTraceFrame == null) {
            list = CollectionsKt.emptyList();
        } else {
            list = SequencesKt.toList(SequencesKt.sequence(new DebugCoroutineInfoImpl$creationStackTrace$1(debugCoroutineInfoImpl, stackTraceFrame, null)));
        }
        this.IsEnabledMessage = list;
        this.WakelockPlusApiCompanion = debugCoroutineInfoImpl._state;
        this.WakelockPlusApi = debugCoroutineInfoImpl.lastObservedThread;
        WeakReference<CoroutineStackFrame> weakReference = debugCoroutineInfoImpl._lastObservedFrame;
        this.ColorUtilsCompanion = weakReference != null ? weakReference.get() : null;
        this.ColorUtils = debugCoroutineInfoImpl.ColorUtilsCompanion();
    }
}

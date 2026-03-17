package kotlinx.coroutines.scheduling;

import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.internal.SystemPropsKt;
import kotlinx.coroutines.internal.SystemPropsKt__SystemProps_commonKt;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\"\u0014\u0010\u0001\u001a\u00020\u00008\u0000X\u0080\u0004¢\u0006\u0006\n\u0004\b\u0001\u0010\u0002\"\u0014\u0010\u0004\u001a\u00020\u00038\u0000X\u0080\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0005\"\u0014\u0010\t\u001a\u00020\u00068\u0000X\u0080\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\b\"\u0014\u0010\u000b\u001a\u00020\n8\u0000X\u0080\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f\"\u0014\u0010\u0007\u001a\u00020\u00038\u0000X\u0080\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0005\"\u0014\u0010\r\u001a\u00020\u00008\u0000X\u0080\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0002\"\u0014\u0010\u000f\u001a\u00020\n8\u0000X\u0080\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\f\"\u0016\u0010\u0012\u001a\u00020\u00108\u0000@\u0000X\u0080\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0011"}, d2 = {"Lkotlinx/coroutines/scheduling/TaskContext;", "IsEnabledMessage", "Lkotlinx/coroutines/scheduling/TaskContext;", "", "IsEnabledMessageCompanion", "I", "", "ColorUtils", "Ljava/lang/String;", "ColorUtilsCompanion", "", "FlutterError", "J", "Messages_gKt", "ToggleMessageCompanion", "WakelockPlusApi", "Lkotlinx/coroutines/scheduling/SchedulerTimeSource;", "Lkotlinx/coroutines/scheduling/SchedulerTimeSource;", "ToggleMessage"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class TasksKt {
    public static final String ColorUtils = SystemPropsKt.IsEnabledMessageCompanion("kotlinx.coroutines.scheduler.default.name", "DefaultDispatcher");
    public static final long ToggleMessageCompanion = SystemPropsKt__SystemProps_commonKt.IsEnabledMessageCompanion$default("kotlinx.coroutines.scheduler.resolution.ns", 100000, 0, 0, 12, null);
    public static final int IsEnabledMessageCompanion = SystemPropsKt__SystemProps_commonKt.FlutterError$default("kotlinx.coroutines.scheduler.core.pool.size", RangesKt.coerceAtLeast(SystemPropsKt.FlutterError(), 2), 1, 0, 8, null);
    public static final int ColorUtilsCompanion = SystemPropsKt__SystemProps_commonKt.FlutterError$default("kotlinx.coroutines.scheduler.max.pool.size", 2097150, 0, 2097150, 4, null);
    public static final long FlutterError = TimeUnit.SECONDS.toNanos(SystemPropsKt__SystemProps_commonKt.IsEnabledMessageCompanion$default("kotlinx.coroutines.scheduler.keep.alive.sec", 60, 0, 0, 12, null));
    public static SchedulerTimeSource WakelockPlusApi = NanoTimeSource.INSTANCE;
    public static final TaskContext Messages_gKt = new TaskContextImpl(0);
    public static final TaskContext IsEnabledMessage = new TaskContextImpl(1);
}

package kotlinx.coroutines;

import kotlin.Metadata;
import kotlinx.coroutines.internal.Symbol;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a\u0017\u0010\u0001\u001a\u0004\u0018\u00010\u0000*\u0004\u0018\u00010\u0000H\u0000¢\u0006\u0004\b\u0001\u0010\u0002\u001a\u0017\u0010\u0003\u001a\u0004\u0018\u00010\u0000*\u0004\u0018\u00010\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0002\"\u0014\u0010\u0003\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006\"\u0014\u0010\u0001\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0006\"\u0014\u0010\u0005\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\u0006\n\u0004\b\u0001\u0010\u0006\"\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\t\"\u0014\u0010\n\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\t\"\u0014\u0010\f\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0006\"\u0014\u0010\r\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0006"}, d2 = {"", "FlutterError", "(Ljava/lang/Object;)Ljava/lang/Object;", "ColorUtilsCompanion", "Lkotlinx/coroutines/internal/Symbol;", "ColorUtils", "Lkotlinx/coroutines/internal/Symbol;", "Lkotlinx/coroutines/Empty;", "IsEnabledMessageCompanion", "Lkotlinx/coroutines/Empty;", "IsEnabledMessage", "Messages_gKt", "WakelockPlusApiCompanion", "ToggleMessage"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class JobSupportKt {
    private static final Symbol ColorUtils = new Symbol("COMPLETING_ALREADY");
    public static final Symbol FlutterError = new Symbol("COMPLETING_WAITING_CHILDREN");
    private static final Symbol ColorUtilsCompanion = new Symbol("COMPLETING_RETRY");
    private static final Symbol WakelockPlusApiCompanion = new Symbol("TOO_LATE_TO_CANCEL");
    private static final Symbol Messages_gKt = new Symbol("SEALED");
    private static final Empty IsEnabledMessage = new Empty(false);
    private static final Empty IsEnabledMessageCompanion = new Empty(true);

    public static final Object FlutterError(Object obj) {
        return obj instanceof Incomplete ? new IncompleteStateBox((Incomplete) obj) : obj;
    }

    public static final Object ColorUtilsCompanion(Object obj) {
        Incomplete incomplete;
        IncompleteStateBox incompleteStateBox = obj instanceof IncompleteStateBox ? (IncompleteStateBox) obj : null;
        return (incompleteStateBox == null || (incomplete = incompleteStateBox.FlutterError) == null) ? obj : incomplete;
    }
}

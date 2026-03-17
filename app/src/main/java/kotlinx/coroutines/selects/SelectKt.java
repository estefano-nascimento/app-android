package kotlinx.coroutines.selects;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.internal.Symbol;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\"E\u0010\u0006\u001a3\u0012\t\u0012\u00070\u0001¢\u0006\u0002\b\u0002\u0012\u000b\u0012\t\u0018\u00010\u0001¢\u0006\u0002\b\u0002\u0012\u000b\u0012\t\u0018\u00010\u0001¢\u0006\u0002\b\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0000j\u0002`\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0005\"\u0014\u0010\n\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\t\"\u001a\u0010\r\u001a\u00020\u00078\u0001X\u0080\u0004¢\u0006\f\n\u0004\b\n\u0010\t\u001a\u0004\b\u000b\u0010\f\"\u0014\u0010\u0004\u001a\u00020\u00078\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\t\"\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\r\u0010\t\"\u0014\u0010\u000e\u001a\u00020\u00078\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\t*\u0080\u0001\u0010\u0013\"=\u0012\r\u0012\u000b\u0012\u0002\b\u00030\u000f¢\u0006\u0002\b\u0002\u0012\u000b\u0012\t\u0018\u00010\u0001¢\u0006\u0002\b\u0002\u0012\u000b\u0012\t\u0018\u00010\u0001¢\u0006\u0002\b\u0002\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00120\u00100\u00002=\u0012\r\u0012\u000b\u0012\u0002\b\u00030\u000f¢\u0006\u0002\b\u0002\u0012\u000b\u0012\t\u0018\u00010\u0001¢\u0006\u0002\b\u0002\u0012\u000b\u0012\t\u0018\u00010\u0001¢\u0006\u0002\b\u0002\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00120\u00100\u0000*d\u0010\u0014\"/\u0012\t\u0012\u00070\u0001¢\u0006\u0002\b\u0002\u0012\u000b\u0012\t\u0018\u00010\u0001¢\u0006\u0002\b\u0002\u0012\u000b\u0012\t\u0018\u00010\u0001¢\u0006\u0002\b\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00002/\u0012\t\u0012\u00070\u0001¢\u0006\u0002\b\u0002\u0012\u000b\u0012\t\u0018\u00010\u0001¢\u0006\u0002\b\u0002\u0012\u000b\u0012\t\u0018\u00010\u0001¢\u0006\u0002\b\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0000*d\u0010\u0015\"/\u0012\t\u0012\u00070\u0001¢\u0006\u0002\b\u0002\u0012\r\u0012\u000b\u0012\u0002\b\u00030\u000f¢\u0006\u0002\b\u0002\u0012\u000b\u0012\t\u0018\u00010\u0001¢\u0006\u0002\b\u0002\u0012\u0004\u0012\u00020\u00120\u00002/\u0012\t\u0012\u00070\u0001¢\u0006\u0002\b\u0002\u0012\r\u0012\u000b\u0012\u0002\b\u00030\u000f¢\u0006\u0002\b\u0002\u0012\u000b\u0012\t\u0018\u00010\u0001¢\u0006\u0002\b\u0002\u0012\u0004\u0012\u00020\u00120\u0000"}, d2 = {"Lkotlin/Function3;", "", "Lkotlin/ParameterName;", "Lkotlinx/coroutines/selects/ProcessResultFunction;", "IsEnabledMessageCompanion", "Lkotlin/jvm/functions/Function3;", "FlutterError", "Lkotlinx/coroutines/internal/Symbol;", "IsEnabledMessage", "Lkotlinx/coroutines/internal/Symbol;", "ColorUtils", "WakelockPlusApiCompanion", "()Lkotlinx/coroutines/internal/Symbol;", "ColorUtilsCompanion", "ToggleMessage", "Lkotlinx/coroutines/selects/SelectInstance;", "Lkotlin/Function1;", "", "", "OnCancellationConstructor", "ProcessResultFunction", "RegistrationFunction"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class SelectKt {
    private static final Function3<Object, Object, Object, Object> IsEnabledMessageCompanion = new Function3() { // from class: kotlinx.coroutines.selects.SelectKt$DUMMY_PROCESS_RESULT_FUNCTION$1
        @Override // kotlin.jvm.functions.Function3
        /* JADX INFO: renamed from: ColorUtils, reason: merged with bridge method [inline-methods] */
        public final Void invoke(Object obj, Object obj2, Object obj3) {
            return null;
        }
    };
    private static final Symbol WakelockPlusApiCompanion = new Symbol("STATE_REG");
    private static final Symbol ColorUtilsCompanion = new Symbol("STATE_COMPLETED");
    private static final Symbol FlutterError = new Symbol("STATE_CANCELLED");
    private static final Symbol IsEnabledMessage = new Symbol("NO_RESULT");
    private static final Symbol ColorUtils = new Symbol("PARAM_CLAUSE_0");

    public static final /* synthetic */ TrySelectDetailedResult IsEnabledMessageCompanion(int i) {
        if (i == 0) {
            return TrySelectDetailedResult.SUCCESSFUL;
        }
        if (i == 1) {
            return TrySelectDetailedResult.REREGISTER;
        }
        if (i == 2) {
            return TrySelectDetailedResult.CANCELLED;
        }
        if (i == 3) {
            return TrySelectDetailedResult.ALREADY_SELECTED;
        }
        StringBuilder sb = new StringBuilder("Unexpected internal result: ");
        sb.append(i);
        throw new IllegalStateException(sb.toString().toString());
    }

    public static final /* synthetic */ boolean ColorUtils(CancellableContinuation cancellableContinuation, Function1 function1) {
        Object objIsEnabledMessageCompanion = cancellableContinuation.IsEnabledMessageCompanion(Unit.INSTANCE, null, function1);
        if (objIsEnabledMessageCompanion == null) {
            return false;
        }
        cancellableContinuation.IsEnabledMessage(objIsEnabledMessageCompanion);
        return true;
    }

    public static final Symbol WakelockPlusApiCompanion() {
        return ColorUtils;
    }
}

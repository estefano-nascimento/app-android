package androidx.paging;

import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.flow.MutableStateFlow;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b&\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0001J\u000f\u0010\u0004\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0004\u0010\u0005JO\u0010\u0010\u001a\u0004\u0018\u00010\u000b2\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u00062\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH¦@ø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\t0\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0013R\u0014\u0010\u0018\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0016\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u001aR\u0014\u0010\u0010\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u001cR\u0016\u0010\u0004\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0016\u0010!\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 R&\u0010\u001d\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u000e0#0\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010$R\u0014\u0010'\u001a\u00020%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010&R\u001c\u0010\u001f\u001a\b\u0012\u0004\u0012\u00028\u00000(8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010*R\u001a\u0010)\u001a\b\u0012\u0004\u0012\u00028\u00000+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010,R\u0018\u00100\u001a\u0004\u0018\u00010-8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010/\u0082\u0002\u0004\n\u0002\b\u0019"}, d2 = {"Landroidx/paging/PagingDataDiffer;", "", "T", "", "ColorUtils", "()Z", "Landroidx/paging/NullPaddedList;", "p0", "p1", "Landroidx/paging/CombinedLoadStates;", "p2", "", "p3", "Lkotlin/Function0;", "", "p4", "ColorUtilsCompanion", "(Landroidx/paging/NullPaddedList;Landroidx/paging/NullPaddedList;Landroidx/paging/CombinedLoadStates;ILkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lkotlinx/coroutines/flow/MutableStateFlow;", "IsEnabledMessageCompanion", "Landroidx/paging/SingleRunner;", "FlutterError", "Landroidx/paging/SingleRunner;", "IsEnabledMessage", "Landroidx/paging/MutableLoadStateCollection;", "Landroidx/paging/MutableLoadStateCollection;", "Landroidx/paging/DifferCallback;", "Landroidx/paging/DifferCallback;", "ToggleMessage", "I", "WakelockPlusApi", "Z", "Messages_gKt", "Ljava/util/concurrent/CopyOnWriteArrayList;", "Lkotlin/Function1;", "Ljava/util/concurrent/CopyOnWriteArrayList;", "Lkotlinx/coroutines/CoroutineDispatcher;", "Lkotlinx/coroutines/CoroutineDispatcher;", "ToggleMessageCompanion", "Landroidx/paging/PagePresenter;", "WakelockPlusApiCompanion", "Landroidx/paging/PagePresenter;", "Landroidx/paging/PagingDataDiffer$processPageEventCallback$1;", "Landroidx/paging/PagingDataDiffer$processPageEventCallback$1;", "Landroidx/paging/UiReceiver;", "ArtificialStackFrames", "Landroidx/paging/UiReceiver;", "WakelockPlusApiCompanionExternalSyntheticLambda0"}, k = 1, mv = {1, 4, 2})
public abstract class PagingDataDiffer<T> {

    /* JADX INFO: renamed from: ArtificialStackFrames, reason: from kotlin metadata */
    private UiReceiver WakelockPlusApiCompanionExternalSyntheticLambda0;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final MutableStateFlow<CombinedLoadStates> IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    final CopyOnWriteArrayList<Function1<CombinedLoadStates, Unit>> ToggleMessage;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    final SingleRunner IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final DifferCallback ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final MutableLoadStateCollection FlutterError;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private final CoroutineDispatcher ToggleMessageCompanion;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private volatile int ColorUtils;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private final PagingDataDiffer$processPageEventCallback$1 WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private volatile boolean Messages_gKt;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private PagePresenter<T> WakelockPlusApi;

    public boolean ColorUtils() {
        return false;
    }

    public abstract Object ColorUtilsCompanion(NullPaddedList<T> nullPaddedList, NullPaddedList<T> nullPaddedList2, CombinedLoadStates combinedLoadStates, int i, Function0<Unit> function0, Continuation<? super Integer> continuation);

    /* JADX INFO: renamed from: androidx.paging.PagingDataDiffer$1, reason: invalid class name */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004\"\b\b\u0000\u0010\u0001*\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"", "T", "Landroidx/paging/CombinedLoadStates;", "p0", "", "ColorUtils", "(Landroidx/paging/CombinedLoadStates;)V"}, k = 3, mv = {1, 4, 2})
    static final class AnonymousClass1 extends Lambda implements Function1<CombinedLoadStates, Unit> {
        final /* synthetic */ PagingDataDiffer FlutterError;

        @Override // kotlin.jvm.functions.Function1
        public final /* synthetic */ Unit invoke(CombinedLoadStates combinedLoadStates) {
            ColorUtils(combinedLoadStates);
            return Unit.INSTANCE;
        }

        public final void ColorUtils(CombinedLoadStates combinedLoadStates) {
            Intrinsics.checkNotNullParameter(combinedLoadStates, "");
            this.FlutterError.IsEnabledMessageCompanion.ColorUtilsCompanion(combinedLoadStates);
        }
    }

    public static final /* synthetic */ void IsEnabledMessageCompanion(PagingDataDiffer pagingDataDiffer, CombinedLoadStates combinedLoadStates) {
        MutableLoadStateCollection mutableLoadStateCollection = pagingDataDiffer.FlutterError;
        if (Intrinsics.areEqual(new CombinedLoadStates(mutableLoadStateCollection.ColorUtils, mutableLoadStateCollection.ColorUtilsCompanion, mutableLoadStateCollection.FlutterError, mutableLoadStateCollection.IsEnabledMessageCompanion, mutableLoadStateCollection.IsEnabledMessage), combinedLoadStates)) {
            return;
        }
        pagingDataDiffer.FlutterError.ColorUtilsCompanion(combinedLoadStates);
        Iterator<T> it = pagingDataDiffer.ToggleMessage.iterator();
        while (it.hasNext()) {
            ((Function1) it.next()).invoke(combinedLoadStates);
        }
    }
}

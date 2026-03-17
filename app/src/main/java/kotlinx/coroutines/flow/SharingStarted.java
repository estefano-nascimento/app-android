package kotlinx.coroutines.flow;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bæ\u0080\u0001\u0018\u0000 \t2\u00020\u0001:\u0001\tJ#\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H&¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lkotlinx/coroutines/flow/SharingStarted;", "", "Lkotlinx/coroutines/flow/StateFlow;", "", "p0", "Lkotlinx/coroutines/flow/Flow;", "Lkotlinx/coroutines/flow/SharingCommand;", "IsEnabledMessageCompanion", "(Lkotlinx/coroutines/flow/StateFlow;)Lkotlinx/coroutines/flow/Flow;", "Companion"}, k = 1, mv = {1, 8, 0}, xi = 48)
public interface SharingStarted {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.IsEnabledMessageCompanion;

    Flow<SharingCommand> IsEnabledMessageCompanion(StateFlow<Integer> p0);

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0007\u001a\u00020\u00048\u0007¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001a\u0010\n\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0006\u001a\u0004\b\t\u0010\b"}, d2 = {"Lkotlinx/coroutines/flow/SharingStarted$Companion;", "", "<init>", "()V", "Lkotlinx/coroutines/flow/SharingStarted;", "ColorUtilsCompanion", "Lkotlinx/coroutines/flow/SharingStarted;", "IsEnabledMessage", "()Lkotlinx/coroutines/flow/SharingStarted;", "FlutterError", "IsEnabledMessageCompanion"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion IsEnabledMessageCompanion = new Companion();

        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
        private static final SharingStarted IsEnabledMessage = new StartedEagerly();

        /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
        private static final SharingStarted IsEnabledMessageCompanion = new StartedLazily();

        private Companion() {
        }

        public static /* synthetic */ SharingStarted IsEnabledMessageCompanion() {
            return new StartedWhileSubscribed(0L, Long.MAX_VALUE);
        }

        public static SharingStarted FlutterError() {
            return IsEnabledMessageCompanion;
        }

        public static SharingStarted IsEnabledMessage() {
            return IsEnabledMessage;
        }
    }
}

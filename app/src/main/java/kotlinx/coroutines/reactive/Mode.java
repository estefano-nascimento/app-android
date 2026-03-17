package kotlinx.coroutines.reactive;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\f\b\u0082\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\n\u001a\u00020\u00028\u0006¢\u0006\u0006\n\u0004\b\b\u0010\tj\u0002\b\u000bj\u0002\b\nj\u0002\b\fj\u0002\b\rj\u0002\b\u000e"}, d2 = {"Lkotlinx/coroutines/reactive/Mode;", "", "", "p0", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "toString", "()Ljava/lang/String;", "ToggleMessageCompanion", "Ljava/lang/String;", "ColorUtilsCompanion", "IsEnabledMessageCompanion", "IsEnabledMessage", "FlutterError", "ColorUtils"}, k = 1, mv = {1, 8, 0}, xi = 48)
enum Mode {
    FIRST("awaitFirst"),
    FIRST_OR_DEFAULT("awaitFirstOrDefault"),
    LAST("awaitLast"),
    SINGLE("awaitSingle"),
    SINGLE_OR_DEFAULT("awaitSingleOrDefault");


    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private final String ColorUtilsCompanion;

    Mode(String str) {
        this.ColorUtilsCompanion = str;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return this.ColorUtilsCompanion;
    }
}

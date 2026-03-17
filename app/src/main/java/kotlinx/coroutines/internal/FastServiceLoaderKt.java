package kotlinx.coroutines.internal;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0010\u000b\n\u0002\b\u0004\"\u001a\u0010\u0004\u001a\u00020\u00008\u0001X\u0080\u0004¢\u0006\f\n\u0004\b\u0001\u0010\u0002\u001a\u0004\b\u0001\u0010\u0003"}, d2 = {"", "IsEnabledMessageCompanion", "Z", "()Z", "ColorUtils"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class FastServiceLoaderKt {
    private static final boolean IsEnabledMessageCompanion;

    static {
        Object objM1872constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            objM1872constructorimpl = Result.m1872constructorimpl(Class.forName("android.os.Build"));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM1872constructorimpl = Result.m1872constructorimpl(ResultKt.createFailure(th));
        }
        IsEnabledMessageCompanion = Result.m1879isSuccessimpl(objM1872constructorimpl);
    }

    public static final boolean IsEnabledMessageCompanion() {
        return IsEnabledMessageCompanion;
    }
}

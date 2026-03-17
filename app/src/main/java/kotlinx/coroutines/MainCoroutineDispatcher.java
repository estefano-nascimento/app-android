package kotlinx.coroutines;

import kotlin.Metadata;
import kotlinx.coroutines.internal.LimitedDispatcherKt;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u0011\u0010\u000b\u001a\u0004\u0018\u00010\bH\u0004¢\u0006\u0004\b\u000b\u0010\nR\u0014\u0010\u000e\u001a\u00020\u00008'X¦\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\r"}, d2 = {"Lkotlinx/coroutines/MainCoroutineDispatcher;", "Lkotlinx/coroutines/CoroutineDispatcher;", "<init>", "()V", "", "p0", "limitedParallelism", "(I)Lkotlinx/coroutines/CoroutineDispatcher;", "", "toString", "()Ljava/lang/String;", "FlutterError", "IsEnabledMessageCompanion", "()Lkotlinx/coroutines/MainCoroutineDispatcher;", "ColorUtilsCompanion"}, k = 1, mv = {1, 8, 0}, xi = 48)
public abstract class MainCoroutineDispatcher extends CoroutineDispatcher {
    public abstract MainCoroutineDispatcher IsEnabledMessageCompanion();

    @Override // kotlinx.coroutines.CoroutineDispatcher
    public String toString() {
        String strFlutterError = FlutterError();
        if (strFlutterError != null) {
            return strFlutterError;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(DebugStringsKt.FlutterError(this));
        sb.append('@');
        sb.append(DebugStringsKt.IsEnabledMessage(this));
        return sb.toString();
    }

    @Override // kotlinx.coroutines.CoroutineDispatcher
    public CoroutineDispatcher limitedParallelism(int p0) {
        LimitedDispatcherKt.IsEnabledMessageCompanion(p0);
        return this;
    }

    protected final String FlutterError() {
        MainCoroutineDispatcher mainCoroutineDispatcherIsEnabledMessageCompanion;
        MainCoroutineDispatcher mainCoroutineDispatcherFlutterError = Dispatchers.FlutterError();
        if (this == mainCoroutineDispatcherFlutterError) {
            return "Dispatchers.Main";
        }
        try {
            mainCoroutineDispatcherIsEnabledMessageCompanion = mainCoroutineDispatcherFlutterError.IsEnabledMessageCompanion();
        } catch (UnsupportedOperationException unused) {
            mainCoroutineDispatcherIsEnabledMessageCompanion = null;
        }
        if (this == mainCoroutineDispatcherIsEnabledMessageCompanion) {
            return "Dispatchers.Main.immediate";
        }
        return null;
    }
}

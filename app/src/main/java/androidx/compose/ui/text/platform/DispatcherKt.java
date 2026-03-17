package androidx.compose.ui.text.platform;

import kotlin.Metadata;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0004\"\u001a\u0010\u0004\u001a\u00020\u00008\u0001X\u0080\u0004¢\u0006\f\n\u0004\b\u0001\u0010\u0002\u001a\u0004\b\u0001\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/CoroutineDispatcher;", "ColorUtilsCompanion", "Lkotlinx/coroutines/CoroutineDispatcher;", "()Lkotlinx/coroutines/CoroutineDispatcher;", "FlutterError"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class DispatcherKt {
    private static final CoroutineDispatcher ColorUtilsCompanion = Dispatchers.FlutterError();

    public static final CoroutineDispatcher ColorUtilsCompanion() {
        return ColorUtilsCompanion;
    }
}

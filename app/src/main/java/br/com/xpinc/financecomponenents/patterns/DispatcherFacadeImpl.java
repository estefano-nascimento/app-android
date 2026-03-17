package br.com.xpinc.financecomponenents.patterns;

import javax.inject.Inject;
import kotlin.Metadata;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\t\u001a\u00020\u00048\u0017X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/financecomponenents/patterns/DispatcherFacadeImpl;", "Lbr/com/xpinc/financecomponenents/patterns/DispatcherFacade;", "<init>", "()V", "Lkotlinx/coroutines/CoroutineDispatcher;", "IsEnabledMessage", "Lkotlinx/coroutines/CoroutineDispatcher;", "ColorUtils", "()Lkotlinx/coroutines/CoroutineDispatcher;", "FlutterError"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class DispatcherFacadeImpl implements DispatcherFacade {
    private static int ColorUtils = 1;
    private static int IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final CoroutineDispatcher FlutterError = Dispatchers.IsEnabledMessageCompanion();

    @Inject
    public DispatcherFacadeImpl() {
    }

    @Override // br.com.xpinc.financecomponenents.patterns.DispatcherFacade
    public final CoroutineDispatcher ColorUtils() {
        CoroutineDispatcher coroutineDispatcher;
        int i = 2 % 2;
        int i2 = ColorUtils + 61;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 != 0) {
            coroutineDispatcher = this.FlutterError;
            int i4 = 28 / 0;
        } else {
            coroutineDispatcher = this.FlutterError;
        }
        int i5 = i3 + 105;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return coroutineDispatcher;
        }
        throw null;
    }
}

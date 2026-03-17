package kotlinx.coroutines;

import kotlin.Metadata;
import kotlinx.coroutines.internal.MainDispatcherLoader;
import kotlinx.coroutines.scheduling.DefaultIoScheduler;
import kotlinx.coroutines.scheduling.DefaultScheduler;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\b\u001a\u00020\u00048\u0007¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0005\u0010\u0007R\u001a\u0010\t\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0006\u001a\u0004\b\b\u0010\u0007R\u0011\u0010\r\u001a\u00020\n8G¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0006\u001a\u0004\b\t\u0010\u0007"}, d2 = {"Lkotlinx/coroutines/Dispatchers;", "", "<init>", "()V", "Lkotlinx/coroutines/CoroutineDispatcher;", "ColorUtilsCompanion", "Lkotlinx/coroutines/CoroutineDispatcher;", "()Lkotlinx/coroutines/CoroutineDispatcher;", "IsEnabledMessageCompanion", "ColorUtils", "Lkotlinx/coroutines/MainCoroutineDispatcher;", "FlutterError", "()Lkotlinx/coroutines/MainCoroutineDispatcher;", "IsEnabledMessage"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class Dispatchers {
    public static final Dispatchers INSTANCE = new Dispatchers();

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private static final CoroutineDispatcher IsEnabledMessageCompanion = DefaultScheduler.INSTANCE;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private static final CoroutineDispatcher ColorUtilsCompanion = Unconfined.INSTANCE;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private static final CoroutineDispatcher ColorUtils = DefaultIoScheduler.INSTANCE;

    private Dispatchers() {
    }

    public static final MainCoroutineDispatcher FlutterError() {
        return MainDispatcherLoader.ColorUtils;
    }

    public static final CoroutineDispatcher ColorUtils() {
        return ColorUtilsCompanion;
    }

    public static final CoroutineDispatcher IsEnabledMessageCompanion() {
        return ColorUtils;
    }

    public static final CoroutineDispatcher ColorUtilsCompanion() {
        return IsEnabledMessageCompanion;
    }
}

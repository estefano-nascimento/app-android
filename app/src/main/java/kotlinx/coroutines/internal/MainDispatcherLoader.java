package kotlinx.coroutines.internal;

import java.util.Iterator;
import java.util.List;
import java.util.ServiceLoader;
import kotlin.Metadata;
import kotlin.sequences.SequencesKt;
import kotlinx.coroutines.MainCoroutineDispatcher;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\n\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0011\u0010\b\u001a\u00020\u00048\u0006¢\u0006\u0006\n\u0004\b\u000b\u0010\f"}, d2 = {"Lkotlinx/coroutines/internal/MainDispatcherLoader;", "", "<init>", "()V", "Lkotlinx/coroutines/MainCoroutineDispatcher;", "IsEnabledMessageCompanion", "()Lkotlinx/coroutines/MainCoroutineDispatcher;", "", "ColorUtils", "Z", "IsEnabledMessage", "FlutterError", "Lkotlinx/coroutines/MainCoroutineDispatcher;"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class MainDispatcherLoader {
    public static final MainDispatcherLoader INSTANCE = new MainDispatcherLoader();

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private static final boolean IsEnabledMessage = SystemPropsKt.ColorUtils("kotlinx.coroutines.fast.service.loader", true);

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    public static final MainCoroutineDispatcher ColorUtils = IsEnabledMessageCompanion();

    private MainDispatcherLoader() {
    }

    private static MainCoroutineDispatcher IsEnabledMessageCompanion() {
        Object next;
        MainCoroutineDispatcher mainCoroutineDispatcherFlutterError;
        try {
            List<MainDispatcherFactory> listIsEnabledMessage = IsEnabledMessage ? FastServiceLoader.INSTANCE.IsEnabledMessage() : SequencesKt.toList(SequencesKt.asSequence(ServiceLoader.load(MainDispatcherFactory.class, MainDispatcherFactory.class.getClassLoader()).iterator()));
            Iterator<T> it = listIsEnabledMessage.iterator();
            if (it.hasNext()) {
                next = it.next();
                if (it.hasNext()) {
                    int loadPriority = ((MainDispatcherFactory) next).getLoadPriority();
                    do {
                        Object next2 = it.next();
                        int loadPriority2 = ((MainDispatcherFactory) next2).getLoadPriority();
                        if (loadPriority < loadPriority2) {
                            next = next2;
                            loadPriority = loadPriority2;
                        }
                    } while (it.hasNext());
                }
            } else {
                next = null;
            }
            MainDispatcherFactory mainDispatcherFactory = (MainDispatcherFactory) next;
            return (mainDispatcherFactory == null || (mainCoroutineDispatcherFlutterError = MainDispatchersKt.FlutterError(mainDispatcherFactory, listIsEnabledMessage)) == null) ? MainDispatchersKt.FlutterError((Throwable) null, 3) : mainCoroutineDispatcherFlutterError;
        } catch (Throwable th) {
            return MainDispatchersKt.FlutterError(th, 2);
        }
    }
}

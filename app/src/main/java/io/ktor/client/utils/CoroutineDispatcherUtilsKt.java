package io.ktor.client.utils;

import io.ktor.util.InternalAPI;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u000f\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0001\u0010\u0002\u001a%\u0010\t\u001a\u00020\b*\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\n\u001a%\u0010\u000b\u001a\u00020\b*\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u000b\u0010\n"}, d2 = {"", "checkCoroutinesVersion", "()V", "Lkotlinx/coroutines/Dispatchers;", "", "threadCount", "", "dispatcherName", "Lkotlinx/coroutines/CoroutineDispatcher;", "clientDispatcher", "(Lkotlinx/coroutines/Dispatchers;ILjava/lang/String;)Lkotlinx/coroutines/CoroutineDispatcher;", "fixedThreadPoolDispatcher"}, k = 2, mv = {1, 4, 1})
public final class CoroutineDispatcherUtilsKt {
    public static final void checkCoroutinesVersion() {
    }

    @InternalAPI
    public static final CoroutineDispatcher clientDispatcher(Dispatchers dispatchers, int i, String str) {
        Intrinsics.checkNotNullParameter(dispatchers, "");
        Intrinsics.checkNotNullParameter(str, "");
        return new ClosableBlockingDispatcher(i, str);
    }

    public static /* synthetic */ CoroutineDispatcher fixedThreadPoolDispatcher$default(Dispatchers dispatchers, int i, String str, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            str = "client-dispatcher";
        }
        return fixedThreadPoolDispatcher(dispatchers, i, str);
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility")
    public static final /* synthetic */ CoroutineDispatcher fixedThreadPoolDispatcher(Dispatchers dispatchers, int i, String str) {
        Intrinsics.checkNotNullParameter(dispatchers, "");
        Intrinsics.checkNotNullParameter(str, "");
        return clientDispatcher(dispatchers, i, str);
    }

    public static /* synthetic */ CoroutineDispatcher clientDispatcher$default(Dispatchers dispatchers, int i, String str, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            str = "ktor-client-dispatcher";
        }
        return clientDispatcher(dispatchers, i, str);
    }
}

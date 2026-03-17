package io.ktor.utils.io;

import io.ktor.utils.io.core.internal.DangerousInternalIoApi;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0007¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0013\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\u0007¢\u0006\u0004\b\u0004\u0010\u0003"}, d2 = {"", "", "makeShared", "(Ljava/lang/Object;)V", "preventFreeze"}, k = 2, mv = {1, 4, 1})
public final class NativeUtilsJvmKt {
    @DangerousInternalIoApi
    public static final void preventFreeze(Object obj) {
        Intrinsics.checkNotNullParameter(obj, "");
    }

    @DangerousInternalIoApi
    public static final void makeShared(Object obj) {
        Intrinsics.checkNotNullParameter(obj, "");
    }
}

package io.ktor.utils.io;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0001\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u0003\u0010\u0004\"\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007\"\u0014\u0010\t\u001a\u00020\b8\u0000X\u0080T¢\u0006\u0006\n\u0004\b\t\u0010\n"}, d2 = {"", "cause", "", "rethrowClosed", "(Ljava/lang/Throwable;)Ljava/lang/Void;", "", "BYTE_BUFFER_CAPACITY", "I", "", "DEFAULT_CLOSE_MESSAGE", "Ljava/lang/String;"}, k = 2, mv = {1, 4, 1})
public final class ByteBufferChannelKt {
    private static final int BYTE_BUFFER_CAPACITY = 4088;
    public static final String DEFAULT_CLOSE_MESSAGE = "Byte channel was closed";

    /* JADX INFO: Access modifiers changed from: private */
    public static final Void rethrowClosed(Throwable th) throws Throwable {
        Throwable thTryCopyException = ExceptionUtilsJvmKt.tryCopyException(th, th);
        if (thTryCopyException != null) {
            throw thTryCopyException;
        }
        throw th;
    }
}

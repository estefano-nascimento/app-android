package io.ktor.utils.io;

import io.ktor.utils.io.core.IoBuffer;
import kotlin.Deprecated;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Deprecated(message = "Use read { } instead.")
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\bg\u0018\u00002\u00020\u0001J\u0017\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\u0006\u001a\u00020\u0002H&¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\f\u001a\u00020\u00028'X¦\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000b"}, d2 = {"Lio/ktor/utils/io/ReadSession;", "", "", "n", "discard", "(I)I", "atLeast", "Lio/ktor/utils/io/core/IoBuffer;", "request", "(I)Lio/ktor/utils/io/core/IoBuffer;", "getAvailableForRead", "()I", "availableForRead"}, k = 1, mv = {1, 4, 1})
public interface ReadSession {
    int discard(int n);

    int getAvailableForRead();

    IoBuffer request(int atLeast);

    @Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 4, 1})
    public static final class DefaultImpls {
        public static /* synthetic */ IoBuffer request$default(ReadSession readSession, int i, int i2, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: request");
            }
            if ((i2 & 1) != 0) {
                i = 1;
            }
            return readSession.request(i);
        }
    }
}

package io.ktor.utils.io;

import io.ktor.utils.io.core.IoBuffer;
import kotlin.Deprecated;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Deprecated(message = "Use writeMemory instead.")
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\bg\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0006\u001a\u00020\u0005H&¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\u000b\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u0005H&¢\u0006\u0004\b\u000b\u0010\f"}, d2 = {"Lio/ktor/utils/io/WriterSession;", "", "", "flush", "()V", "", "min", "Lio/ktor/utils/io/core/IoBuffer;", "request", "(I)Lio/ktor/utils/io/core/IoBuffer;", "n", "written", "(I)V"}, k = 1, mv = {1, 4, 1})
public interface WriterSession {
    void flush();

    IoBuffer request(int min);

    void written(int n);
}

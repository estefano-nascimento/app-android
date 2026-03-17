package io.ktor.utils.io.streams;

import io.ktor.utils.io.core.Output;
import io.ktor.utils.io.core.internal.ChunkBuffer;
import java.io.OutputStream;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Ljava/io/OutputStream;", "Lio/ktor/utils/io/core/Output;", "asOutput", "(Ljava/io/OutputStream;)Lio/ktor/utils/io/core/Output;"}, k = 2, mv = {1, 4, 1})
public final class OutputKt {
    public static final Output asOutput(OutputStream outputStream) {
        Intrinsics.checkNotNullParameter(outputStream, "");
        return new OutputStreamAdapter(ChunkBuffer.INSTANCE.getPool(), outputStream);
    }
}

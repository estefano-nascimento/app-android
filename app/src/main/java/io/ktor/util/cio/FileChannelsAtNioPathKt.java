package io.ktor.util.cio;

import io.ktor.utils.io.ByteReadChannel;
import java.io.File;
import java.nio.file.Path;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a!\u0010\u0002\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0002\u0010\u0007"}, d2 = {"Ljava/nio/file/Path;", "Lio/ktor/utils/io/ByteReadChannel;", "readChannel", "(Ljava/nio/file/Path;)Lio/ktor/utils/io/ByteReadChannel;", "", "start", "endInclusive", "(Ljava/nio/file/Path;JJ)Lio/ktor/utils/io/ByteReadChannel;"}, k = 2, mv = {1, 4, 1})
public final class FileChannelsAtNioPathKt {
    public static final ByteReadChannel readChannel(Path path, long j, long j2) {
        Intrinsics.checkNotNullParameter(path, "");
        File file = path.toFile();
        Intrinsics.checkNotNullExpressionValue(file, "");
        return FileChannelsKt.readChannel$default(file, j, j2, null, 4, null);
    }

    public static final ByteReadChannel readChannel(Path path) {
        Intrinsics.checkNotNullParameter(path, "");
        File file = path.toFile();
        Intrinsics.checkNotNullExpressionValue(file, "");
        return FileChannelsKt.readChannel$default(file, 0L, 0L, null, 7, null);
    }
}

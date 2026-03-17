package io.ktor.http.cio.internals;

import io.ktor.utils.io.core.ByteReadPacket;
import io.ktor.utils.io.core.StringsKt;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lio/ktor/utils/io/core/ByteReadPacket;", "", "data", "", "endsWith", "(Lio/ktor/utils/io/core/ByteReadPacket;[B)Z"}, k = 2, mv = {1, 4, 1})
public final class BytePacketUtilsKt {
    public static final boolean endsWith(ByteReadPacket byteReadPacket, byte[] bArr) {
        Intrinsics.checkNotNullParameter(byteReadPacket, "");
        Intrinsics.checkNotNullParameter(bArr, "");
        ByteReadPacket byteReadPacketCopy = byteReadPacket.copy();
        byteReadPacketCopy.discard(byteReadPacketCopy.getRemaining() - ((long) bArr.length));
        return Arrays.equals(StringsKt.readBytes$default(byteReadPacketCopy, 0, 1, null), bArr);
    }
}

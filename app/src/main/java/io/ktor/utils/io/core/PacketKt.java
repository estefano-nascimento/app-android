package io.ktor.utils.io.core;

import io.ktor.utils.io.core.internal.ChunkBuffer;
import io.ktor.utils.io.core.internal.UnsafeKt;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\"\u001c\u0010\u0002\u001a\u00020\u0001*\u00020\u00008Ç\u0002¢\u0006\f\u0012\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0002\u0010\u0003\"\u001f\u0010\u0002\u001a\u00020\u0001*\u00020\u00068Ç\u0002X\u0087\u0004¢\u0006\f\u0012\u0004\b\u0004\u0010\b\u001a\u0004\b\u0002\u0010\u0007\"\u001c\u0010\t\u001a\u00020\u0001*\u00020\u00008Ç\u0002¢\u0006\f\u0012\u0004\b\n\u0010\u0005\u001a\u0004\b\t\u0010\u0003\"\u001e\u0010\t\u001a\u00020\u0001*\u00020\u00068GX\u0087\u0004¢\u0006\f\u0012\u0004\b\n\u0010\b\u001a\u0004\b\t\u0010\u0007"}, d2 = {"Lio/ktor/utils/io/core/ByteReadPacket;", "", "isEmpty", "(Lio/ktor/utils/io/core/ByteReadPacket;)Z", "isEmpty$annotations", "(Lio/ktor/utils/io/core/ByteReadPacket;)V", "Lio/ktor/utils/io/core/Input;", "(Lio/ktor/utils/io/core/Input;)Z", "(Lio/ktor/utils/io/core/Input;)V", "isNotEmpty", "isNotEmpty$annotations"}, k = 2, mv = {1, 4, 1})
public final class PacketKt {
    public static /* synthetic */ void isEmpty$annotations(ByteReadPacket byteReadPacket) {
    }

    @Deprecated(message = "Use endOfInput property instead", replaceWith = @ReplaceWith(expression = "endOfInput", imports = {}))
    public static /* synthetic */ void isEmpty$annotations(Input input) {
    }

    public static /* synthetic */ void isNotEmpty$annotations(ByteReadPacket byteReadPacket) {
    }

    @Deprecated(message = "This makes no sense for streaming inputs. Some use-cases are covered by endOfInput property", replaceWith = @ReplaceWith(expression = "!endOfInput", imports = {}))
    public static /* synthetic */ void isNotEmpty$annotations(Input input) {
    }

    public static final boolean isEmpty(Input input) {
        Intrinsics.checkNotNullParameter(input, "");
        return input.isEmpty();
    }

    public static final boolean isNotEmpty(Input input) {
        ChunkBuffer chunkBufferM1863prepareReadFirstHead;
        Intrinsics.checkNotNullParameter(input, "");
        if (input.isEmpty() || (chunkBufferM1863prepareReadFirstHead = UnsafeKt.m1863prepareReadFirstHead(input, 1)) == null) {
            return false;
        }
        UnsafeKt.completeReadHead(input, chunkBufferM1863prepareReadFirstHead);
        return true;
    }

    public static final boolean isEmpty(ByteReadPacket byteReadPacket) {
        Intrinsics.checkNotNullParameter(byteReadPacket, "");
        return byteReadPacket.isEmpty();
    }

    public static final boolean isNotEmpty(ByteReadPacket byteReadPacket) {
        Intrinsics.checkNotNullParameter(byteReadPacket, "");
        return !byteReadPacket.isEmpty();
    }
}

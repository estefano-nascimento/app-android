package io.ktor.utils.io.core;

import java.nio.ByteBuffer;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a,\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u0002H\u0086\b¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"", "array", "", "offset", "length", "Lio/ktor/utils/io/core/ByteReadPacket;", "ByteReadPacket", "([BII)Lio/ktor/utils/io/core/ByteReadPacket;"}, k = 2, mv = {1, 4, 1})
public final class ByteReadPacketKt {
    public static /* synthetic */ ByteReadPacket ByteReadPacket$default(final byte[] bArr, int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = bArr.length;
        }
        Intrinsics.checkNotNullParameter(bArr, "");
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr, i, i2);
        Intrinsics.checkNotNullExpressionValue(byteBufferWrap, "");
        return ByteReadPacketExtensionsKt.ByteReadPacket(byteBufferWrap, new Function1<ByteBuffer, Unit>() { // from class: io.ktor.utils.io.core.ByteReadPacketKt$ByteReadPacket$$inlined$ByteReadPacket$2
            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(ByteBuffer byteBuffer) {
                Intrinsics.checkNotNullParameter(byteBuffer, "");
            }

            @Override // kotlin.jvm.functions.Function1
            public final /* bridge */ /* synthetic */ Unit invoke(ByteBuffer byteBuffer) {
                invoke2(byteBuffer);
                return Unit.INSTANCE;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }
        });
    }

    public static final ByteReadPacket ByteReadPacket(final byte[] bArr, int i, int i2) {
        Intrinsics.checkNotNullParameter(bArr, "");
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr, i, i2);
        Intrinsics.checkNotNullExpressionValue(byteBufferWrap, "");
        return ByteReadPacketExtensionsKt.ByteReadPacket(byteBufferWrap, new Function1<ByteBuffer, Unit>() { // from class: io.ktor.utils.io.core.ByteReadPacketKt$ByteReadPacket$$inlined$ByteReadPacket$1
            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(ByteBuffer byteBuffer) {
                Intrinsics.checkNotNullParameter(byteBuffer, "");
            }

            @Override // kotlin.jvm.functions.Function1
            public final /* bridge */ /* synthetic */ Unit invoke(ByteBuffer byteBuffer) {
                invoke2(byteBuffer);
                return Unit.INSTANCE;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }
        });
    }
}

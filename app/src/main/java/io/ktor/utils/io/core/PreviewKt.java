package io.ktor.utils.io.core;

import com.adobe.marketing.mobile.internal.CoreConstants;
import io.ktor.utils.io.core.internal.ChunkBuffer;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.InlineMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001aC\u0010\u0002\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0004*\u00020\u00002\u0017\u0010\u0007\u001a\u0013\u0012\t\u0012\u00070\u0001¢\u0006\u0002\b\u0006\u0012\u0004\u0012\u00028\u00000\u0005H\u0086\bø\u0001\u0000\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0001 \u0001¢\u0006\u0004\b\u0002\u0010\b\u0082\u0002\u0007\n\u0005\b\u009920\u0001"}, d2 = {"Lio/ktor/utils/io/core/BytePacketBuilder;", "Lio/ktor/utils/io/core/ByteReadPacket;", "preview", "(Lio/ktor/utils/io/core/BytePacketBuilder;)Lio/ktor/utils/io/core/ByteReadPacket;", CoreConstants.Wrapper.Type.REACT_NATIVE, "Lkotlin/Function1;", "Lkotlin/ParameterName;", "block", "(Lio/ktor/utils/io/core/BytePacketBuilder;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;"}, k = 2, mv = {1, 4, 1})
public final class PreviewKt {
    public static final <R> R preview(BytePacketBuilder bytePacketBuilder, Function1<? super ByteReadPacket, ? extends R> function1) {
        Intrinsics.checkNotNullParameter(bytePacketBuilder, "");
        Intrinsics.checkNotNullParameter(function1, "");
        ByteReadPacket byteReadPacketPreview = preview(bytePacketBuilder);
        try {
            return function1.invoke(byteReadPacketPreview);
        } finally {
            InlineMarker.finallyStart(1);
            byteReadPacketPreview.release();
            InlineMarker.finallyEnd(1);
        }
    }

    public static final ByteReadPacket preview(BytePacketBuilder bytePacketBuilder) {
        Intrinsics.checkNotNullParameter(bytePacketBuilder, "");
        ChunkBuffer head$ktor_io = bytePacketBuilder.getHead$ktor_io();
        return head$ktor_io == ChunkBuffer.INSTANCE.getEmpty() ? ByteReadPacket.INSTANCE.getEmpty() : new ByteReadPacket(BuffersKt.copyAll(head$ktor_io), bytePacketBuilder.get_pool());
    }
}

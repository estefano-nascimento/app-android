package io.ktor.client.request.forms;

import com.appsflyer.AppsFlyerProperties;
import io.ktor.http.ContentType;
import io.ktor.http.HttpHeaders;
import io.ktor.http.content.OutgoingContent;
import io.ktor.http.content.PartData;
import io.ktor.utils.io.charsets.CharsetJVMKt;
import io.ktor.utils.io.core.BytePacketBuilder;
import io.ktor.utils.io.core.ByteReadPacket;
import io.ktor.utils.io.core.Output;
import io.ktor.utils.io.core.OutputKt;
import io.ktor.utils.io.core.PacketJVMKt;
import io.ktor.utils.io.core.StringsKt;
import java.nio.charset.Charset;
import java.nio.charset.CharsetEncoder;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u001b\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0096@ø\u0001\u0000¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0012\u001a\u00020\u000f8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0011R\u0014\u0010\u0013\u001a\u00020\f8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u000eR\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u001c\u0010\u0018\u001a\u0004\u0018\u00010\u00178\u0017X\u0097\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001a\u0010\u001d\u001a\u00020\u001c8\u0017X\u0097\u0004¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u001a\u0010\"\u001a\b\u0012\u0004\u0012\u00020!0\u00028\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\"\u0010#\u0082\u0002\u0004\n\u0002\b\u0019"}, d2 = {"Lio/ktor/client/request/forms/MultiPartFormDataContent;", "Lio/ktor/http/content/OutgoingContent$WriteChannelContent;", "", "Lio/ktor/http/content/PartData;", "parts", "<init>", "(Ljava/util/List;)V", "Lio/ktor/utils/io/ByteWriteChannel;", AppsFlyerProperties.CHANNEL, "", "writeTo", "(Lio/ktor/utils/io/ByteWriteChannel;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "BODY_OVERHEAD_SIZE", "I", "", "BOUNDARY_BYTES", "[B", "LAST_BOUNDARY_BYTES", "PART_OVERHEAD_SIZE", "", "boundary", "Ljava/lang/String;", "", "contentLength", "Ljava/lang/Long;", "getContentLength", "()Ljava/lang/Long;", "Lio/ktor/http/ContentType;", "contentType", "Lio/ktor/http/ContentType;", "getContentType", "()Lio/ktor/http/ContentType;", "Lio/ktor/client/request/forms/PreparedPart;", "rawParts", "Ljava/util/List;"}, k = 1, mv = {1, 4, 1})
public final class MultiPartFormDataContent extends OutgoingContent.WriteChannelContent {
    private final int BODY_OVERHEAD_SIZE;
    private final byte[] BOUNDARY_BYTES;
    private final byte[] LAST_BOUNDARY_BYTES;
    private final int PART_OVERHEAD_SIZE;
    private final String boundary;
    private final Long contentLength;
    private final ContentType contentType;
    private final List<PreparedPart> rawParts;

    public MultiPartFormDataContent(List<? extends PartData> list) {
        PreparedPart preparedPart;
        Intrinsics.checkNotNullParameter(list, "");
        String strGenerateBoundary = FormDataContentKt.generateBoundary();
        this.boundary = strGenerateBoundary;
        StringBuilder sb = new StringBuilder("--");
        sb.append(strGenerateBoundary);
        sb.append("\r\n");
        String string = sb.toString();
        CharsetEncoder charsetEncoderNewEncoder = Charsets.UTF_8.newEncoder();
        Intrinsics.checkNotNullExpressionValue(charsetEncoderNewEncoder, "");
        byte[] bArrEncodeToByteArray = CharsetJVMKt.encodeToByteArray(charsetEncoderNewEncoder, string, 0, string.length());
        this.BOUNDARY_BYTES = bArrEncodeToByteArray;
        StringBuilder sb2 = new StringBuilder("--");
        sb2.append(strGenerateBoundary);
        sb2.append("--\r\n\r\n");
        String string2 = sb2.toString();
        CharsetEncoder charsetEncoderNewEncoder2 = Charsets.UTF_8.newEncoder();
        Intrinsics.checkNotNullExpressionValue(charsetEncoderNewEncoder2, "");
        byte[] bArrEncodeToByteArray2 = CharsetJVMKt.encodeToByteArray(charsetEncoderNewEncoder2, string2, 0, string2.length());
        this.LAST_BOUNDARY_BYTES = bArrEncodeToByteArray2;
        this.BODY_OVERHEAD_SIZE = bArrEncodeToByteArray2.length;
        this.PART_OVERHEAD_SIZE = (FormDataContentKt.RN_BYTES.length * 2) + bArrEncodeToByteArray.length;
        List<? extends PartData> list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        Iterator<T> it = list2.iterator();
        while (true) {
            if (it.hasNext()) {
                PartData partData = (PartData) it.next();
                BytePacketBuilder bytePacketBuilderBytePacketBuilder$default = PacketJVMKt.BytePacketBuilder$default(0, 1, null);
                for (Map.Entry<String, List<String>> entry : partData.getHeaders().entries()) {
                    String key = entry.getKey();
                    List<String> value = entry.getValue();
                    BytePacketBuilder bytePacketBuilder = bytePacketBuilderBytePacketBuilder$default;
                    StringBuilder sb3 = new StringBuilder();
                    sb3.append(key);
                    sb3.append(": ");
                    sb3.append(CollectionsKt.joinToString$default(value, "; ", null, null, 0, null, null, 62, null));
                    StringsKt.writeText$default(bytePacketBuilder, sb3.toString(), 0, 0, (Charset) null, 14, (Object) null);
                    OutputKt.writeFully$default((Output) bytePacketBuilder, FormDataContentKt.RN_BYTES, 0, 0, 6, (Object) null);
                }
                String str = partData.getHeaders().get(HttpHeaders.INSTANCE.getContentLength());
                Long lValueOf = str != null ? Long.valueOf(Long.parseLong(str)) : null;
                if (partData instanceof PartData.FileItem) {
                    byte[] bytes$default = StringsKt.readBytes$default(bytePacketBuilderBytePacketBuilder$default.build(), 0, 1, null);
                    preparedPart = new PreparedPart(bytes$default, ((PartData.FileItem) partData).getProvider(), lValueOf != null ? Long.valueOf(lValueOf.longValue() + ((long) this.PART_OVERHEAD_SIZE) + ((long) bytes$default.length)) : null);
                } else if (partData instanceof PartData.BinaryItem) {
                    byte[] bytes$default2 = StringsKt.readBytes$default(bytePacketBuilderBytePacketBuilder$default.build(), 0, 1, null);
                    preparedPart = new PreparedPart(bytes$default2, ((PartData.BinaryItem) partData).getProvider(), lValueOf != null ? Long.valueOf(lValueOf.longValue() + ((long) this.PART_OVERHEAD_SIZE) + ((long) bytes$default2.length)) : null);
                } else {
                    if (!(partData instanceof PartData.FormItem)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    BytePacketBuilder BytePacketBuilder = PacketJVMKt.BytePacketBuilder(0);
                    try {
                        StringsKt.writeText$default(BytePacketBuilder, ((PartData.FormItem) partData).getValue(), 0, 0, (Charset) null, 14, (Object) null);
                        final byte[] bytes$default3 = StringsKt.readBytes$default(BytePacketBuilder.build(), 0, 1, null);
                        Function0<ByteReadPacket> function0 = new Function0<ByteReadPacket>() { // from class: io.ktor.client.request.forms.MultiPartFormDataContent$rawParts$1$provider$1
                            /* JADX WARN: Can't rename method to resolve collision */
                            @Override // kotlin.jvm.functions.Function0
                            public final ByteReadPacket invoke() {
                                BytePacketBuilder BytePacketBuilder2 = PacketJVMKt.BytePacketBuilder(0);
                                try {
                                    OutputKt.writeFully$default((Output) BytePacketBuilder2, bytes$default3, 0, 0, 6, (Object) null);
                                    return BytePacketBuilder2.build();
                                } catch (Throwable th) {
                                    BytePacketBuilder2.release();
                                    throw th;
                                }
                            }

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }
                        };
                        if (lValueOf == null) {
                            BytePacketBuilder bytePacketBuilder2 = bytePacketBuilderBytePacketBuilder$default;
                            StringBuilder sb4 = new StringBuilder();
                            sb4.append(HttpHeaders.INSTANCE.getContentLength());
                            sb4.append(": ");
                            sb4.append(bytes$default3.length);
                            StringsKt.writeText$default(bytePacketBuilder2, sb4.toString(), 0, 0, (Charset) null, 14, (Object) null);
                            OutputKt.writeFully$default((Output) bytePacketBuilder2, FormDataContentKt.RN_BYTES, 0, 0, 6, (Object) null);
                        }
                        preparedPart = new PreparedPart(StringsKt.readBytes$default(bytePacketBuilderBytePacketBuilder$default.build(), 0, 1, null), function0, Long.valueOf(bytes$default3.length + this.PART_OVERHEAD_SIZE + r4.length));
                    } catch (Throwable th) {
                        BytePacketBuilder.release();
                        throw th;
                    }
                }
                arrayList.add(preparedPart);
            } else {
                ArrayList arrayList2 = arrayList;
                this.rawParts = arrayList2;
                this.contentType = ContentType.MultiPart.INSTANCE.getFormData().withParameter("boundary", this.boundary);
                Long lValueOf2 = 0L;
                Iterator it2 = arrayList2.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        l = lValueOf2;
                        break;
                    }
                    Long size = ((PreparedPart) it2.next()).getSize();
                    if (size == null) {
                        break;
                    } else {
                        lValueOf2 = lValueOf2 != null ? Long.valueOf(lValueOf2.longValue() + size.longValue()) : null;
                    }
                }
                this.contentLength = l != null ? Long.valueOf(l.longValue() + ((long) this.BODY_OVERHEAD_SIZE)) : l;
                return;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00bf A[Catch: all -> 0x0047, TRY_LEAVE, TryCatch #3 {all -> 0x0047, blocks: (B:16:0x0042, B:40:0x00b9, B:42:0x00bf, B:71:0x0155), top: B:88:0x0042 }] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00f3 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0109 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0125 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0144 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0155 A[Catch: all -> 0x0047, TRY_ENTER, TRY_LEAVE, TryCatch #3 {all -> 0x0047, blocks: (B:16:0x0042, B:40:0x00b9, B:42:0x00bf, B:71:0x0155), top: B:88:0x0042 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    @Override // io.ktor.http.content.OutgoingContent.WriteChannelContent
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object writeTo(io.ktor.utils.io.ByteWriteChannel r9, kotlin.coroutines.Continuation<? super kotlin.Unit> r10) {
        /*
            Method dump skipped, instruction units count: 394
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.client.request.forms.MultiPartFormDataContent.writeTo(io.ktor.utils.io.ByteWriteChannel, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: renamed from: io.ktor.client.request.forms.MultiPartFormDataContent$writeTo$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0096@¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"Lio/ktor/utils/io/ByteWriteChannel;", AppsFlyerProperties.CHANNEL, "Lkotlin/coroutines/Continuation;", "", "continuation", "", "writeTo", "(Lio/ktor/utils/io/ByteWriteChannel;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;"}, k = 3, mv = {1, 4, 1})
    @DebugMetadata(ColorUtils = "writeTo", ColorUtilsCompanion = "FormDataContent.kt", FlutterError = "io.ktor.client.request.forms.MultiPartFormDataContent", IsEnabledMessage = {0, 0, 0, 1, 1, 1, 2, 2, 2, 3, 3, 3, 4, 4, 5}, IsEnabledMessageCompanion = {110, 111, 112, 115, 118, 121}, ToggleMessage = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$0", "L$1", "L$3", "L$0", "L$1", "L$0"}, ToggleMessageCompanion = {"this", AppsFlyerProperties.CHANNEL, "part", "this", AppsFlyerProperties.CHANNEL, "part", "this", AppsFlyerProperties.CHANNEL, "part", "this", AppsFlyerProperties.CHANNEL, "$this$use$iv", "this", AppsFlyerProperties.CHANNEL, AppsFlyerProperties.CHANNEL})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MultiPartFormDataContent.this.writeTo(null, this);
        }

        AnonymousClass1(Continuation continuation) {
            super(continuation);
        }
    }

    @Override // io.ktor.http.content.OutgoingContent
    public final ContentType getContentType() {
        return this.contentType;
    }

    @Override // io.ktor.http.content.OutgoingContent
    public final Long getContentLength() {
        return this.contentLength;
    }
}

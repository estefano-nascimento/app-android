package io.ktor.client.engine.mock;

import com.google.firebase.analytics.FirebaseAnalytics;
import io.ktor.client.request.HttpResponseData;
import io.ktor.http.Headers;
import io.ktor.http.HeadersKt;
import io.ktor.http.HttpHeaders;
import io.ktor.http.HttpProtocolVersion;
import io.ktor.http.HttpStatusCode;
import io.ktor.util.date.DateJvmKt;
import io.ktor.utils.io.ByteChannelCtorKt;
import io.ktor.utils.io.ByteReadChannel;
import io.ktor.utils.io.charsets.CharsetJVMKt;
import java.nio.charset.CharsetEncoder;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u001a-\u0010\b\u001a\u00020\u0007*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\t\u001a-\u0010\b\u001a\u00020\u0007*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\n2\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\u000b\u001a-\u0010\b\u001a\u00020\u0007*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\f2\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\r\u001a\u0011\u0010\u000e\u001a\u00020\u0007*\u00020\u0000¢\u0006\u0004\b\u000e\u0010\u000f\u001a-\u0010\u0010\u001a\u00020\u0007*\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0002\u001a\u00020\f2\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u001b\u0010\u0012\u001a\u00020\u0007*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\f¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u001b\u0010\u0015\u001a\u00020\u0007*\u00020\u00002\b\b\u0002\u0010\u0014\u001a\u00020\f¢\u0006\u0004\b\u0015\u0010\u0013\u001a\u0017\u0010\u0017\u001a\u00020\n*\u00020\u0016H\u0087@ø\u0001\u0000¢\u0006\u0004\b\u0017\u0010\u0018\u001a\u0017\u0010\u001a\u001a\u00020\u0019*\u00020\u0016H\u0087@ø\u0001\u0000¢\u0006\u0004\b\u001a\u0010\u0018\u0082\u0002\u0004\n\u0002\b\u0019"}, d2 = {"Lio/ktor/client/engine/mock/MockRequestHandleScope;", "Lio/ktor/utils/io/ByteReadChannel;", "content", "Lio/ktor/http/HttpStatusCode;", "status", "Lio/ktor/http/Headers;", "headers", "Lio/ktor/client/request/HttpResponseData;", "respond", "(Lio/ktor/client/engine/mock/MockRequestHandleScope;Lio/ktor/utils/io/ByteReadChannel;Lio/ktor/http/HttpStatusCode;Lio/ktor/http/Headers;)Lio/ktor/client/request/HttpResponseData;", "", "(Lio/ktor/client/engine/mock/MockRequestHandleScope;[BLio/ktor/http/HttpStatusCode;Lio/ktor/http/Headers;)Lio/ktor/client/request/HttpResponseData;", "", "(Lio/ktor/client/engine/mock/MockRequestHandleScope;Ljava/lang/String;Lio/ktor/http/HttpStatusCode;Lio/ktor/http/Headers;)Lio/ktor/client/request/HttpResponseData;", "respondBadRequest", "(Lio/ktor/client/engine/mock/MockRequestHandleScope;)Lio/ktor/client/request/HttpResponseData;", "respondError", "(Lio/ktor/client/engine/mock/MockRequestHandleScope;Lio/ktor/http/HttpStatusCode;Ljava/lang/String;Lio/ktor/http/Headers;)Lio/ktor/client/request/HttpResponseData;", "respondOk", "(Lio/ktor/client/engine/mock/MockRequestHandleScope;Ljava/lang/String;)Lio/ktor/client/request/HttpResponseData;", FirebaseAnalytics.Param.LOCATION, "respondRedirect", "Lio/ktor/http/content/OutgoingContent;", "toByteArray", "(Lio/ktor/http/content/OutgoingContent;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lio/ktor/utils/io/core/ByteReadPacket;", "toByteReadPacket"}, k = 2, mv = {1, 4, 1})
public final class MockUtilsKt {
    /* JADX WARN: Removed duplicated region for block: B:35:0x0090 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    @io.ktor.util.KtorExperimentalAPI
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object toByteArray(io.ktor.http.content.OutgoingContent r7, kotlin.coroutines.Continuation<? super byte[]> r8) {
        /*
            boolean r0 = r8 instanceof io.ktor.client.engine.mock.MockUtilsKt.AnonymousClass1
            if (r0 == 0) goto L14
            r0 = r8
            io.ktor.client.engine.mock.MockUtilsKt$toByteArray$1 r0 = (io.ktor.client.engine.mock.MockUtilsKt.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r8 = r0.label
            int r8 = r8 + r2
            r0.label = r8
            goto L19
        L14:
            io.ktor.client.engine.mock.MockUtilsKt$toByteArray$1 r0 = new io.ktor.client.engine.mock.MockUtilsKt$toByteArray$1
            r0.<init>(r8)
        L19:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 3
            r5 = 2
            r6 = 1
            if (r2 == 0) goto L45
            if (r2 == r6) goto L41
            if (r2 == r5) goto L39
            if (r2 != r4) goto L31
            kotlin.ResultKt.throwOnFailure(r8)
            goto L91
        L31:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L39:
            java.lang.Object r7 = r0.L$0
            io.ktor.utils.io.ByteChannel r7 = (io.ktor.utils.io.ByteChannel) r7
            kotlin.ResultKt.throwOnFailure(r8)
            goto L84
        L41:
            kotlin.ResultKt.throwOnFailure(r8)
            goto L66
        L45:
            kotlin.ResultKt.throwOnFailure(r8)
            boolean r8 = r7 instanceof io.ktor.http.content.OutgoingContent.ByteArrayContent
            if (r8 == 0) goto L53
            io.ktor.http.content.OutgoingContent$ByteArrayContent r7 = (io.ktor.http.content.OutgoingContent.ByteArrayContent) r7
            byte[] r7 = r7.getBytes()
            goto L97
        L53:
            boolean r8 = r7 instanceof io.ktor.http.content.OutgoingContent.ReadChannelContent
            if (r8 == 0) goto L6a
            io.ktor.http.content.OutgoingContent$ReadChannelContent r7 = (io.ktor.http.content.OutgoingContent.ReadChannelContent) r7
            io.ktor.utils.io.ByteReadChannel r7 = r7.getChannel()
            r0.label = r6
            java.lang.Object r8 = io.ktor.util.ByteChannelsKt.toByteArray(r7, r0)
            if (r8 != r1) goto L66
            return r1
        L66:
            r7 = r8
            byte[] r7 = (byte[]) r7
            goto L97
        L6a:
            boolean r8 = r7 instanceof io.ktor.http.content.OutgoingContent.WriteChannelContent
            r2 = 0
            if (r8 == 0) goto L95
            io.ktor.utils.io.ByteChannel r8 = io.ktor.utils.io.ByteChannelKt.ByteChannel$default(r2, r6, r3)
            io.ktor.http.content.OutgoingContent$WriteChannelContent r7 = (io.ktor.http.content.OutgoingContent.WriteChannelContent) r7
            r2 = r8
            io.ktor.utils.io.ByteWriteChannel r2 = (io.ktor.utils.io.ByteWriteChannel) r2
            r0.L$0 = r8
            r0.label = r5
            java.lang.Object r7 = r7.writeTo(r2, r0)
            if (r7 != r1) goto L83
            return r1
        L83:
            r7 = r8
        L84:
            io.ktor.utils.io.ByteReadChannel r7 = (io.ktor.utils.io.ByteReadChannel) r7
            r0.L$0 = r3
            r0.label = r4
            java.lang.Object r8 = io.ktor.util.ByteChannelsKt.toByteArray(r7, r0)
            if (r8 != r1) goto L91
            return r1
        L91:
            r7 = r8
            byte[] r7 = (byte[]) r7
            goto L97
        L95:
            byte[] r7 = new byte[r2]
        L97:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.client.engine.mock.MockUtilsKt.toByteArray(io.ktor.http.content.OutgoingContent, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x00a6 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    @io.ktor.util.KtorExperimentalAPI
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object toByteReadPacket(io.ktor.http.content.OutgoingContent r7, kotlin.coroutines.Continuation<? super io.ktor.utils.io.core.ByteReadPacket> r8) {
        /*
            boolean r0 = r8 instanceof io.ktor.client.engine.mock.MockUtilsKt.C03991
            if (r0 == 0) goto L14
            r0 = r8
            io.ktor.client.engine.mock.MockUtilsKt$toByteReadPacket$1 r0 = (io.ktor.client.engine.mock.MockUtilsKt.C03991) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r8 = r0.label
            int r8 = r8 + r2
            r0.label = r8
            goto L19
        L14:
            io.ktor.client.engine.mock.MockUtilsKt$toByteReadPacket$1 r0 = new io.ktor.client.engine.mock.MockUtilsKt$toByteReadPacket$1
            r0.<init>(r8)
        L19:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 3
            r5 = 2
            r6 = 1
            if (r2 == 0) goto L46
            if (r2 == r6) goto L42
            if (r2 == r5) goto L3a
            if (r2 != r4) goto L32
            kotlin.ResultKt.throwOnFailure(r8)
            goto La7
        L32:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L3a:
            java.lang.Object r7 = r0.L$0
            io.ktor.utils.io.ByteChannel r7 = (io.ktor.utils.io.ByteChannel) r7
            kotlin.ResultKt.throwOnFailure(r8)
            goto L9a
        L42:
            kotlin.ResultKt.throwOnFailure(r8)
            goto L7d
        L46:
            kotlin.ResultKt.throwOnFailure(r8)
            boolean r8 = r7 instanceof io.ktor.http.content.OutgoingContent.ByteArrayContent
            r2 = 0
            if (r8 == 0) goto L6a
            io.ktor.http.content.OutgoingContent$ByteArrayContent r7 = (io.ktor.http.content.OutgoingContent.ByteArrayContent) r7
            byte[] r7 = r7.getBytes()
            int r8 = r7.length
            java.nio.ByteBuffer r8 = java.nio.ByteBuffer.wrap(r7, r2, r8)
            java.lang.String r0 = ""
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r8, r0)
            io.ktor.client.engine.mock.MockUtilsKt$toByteReadPacket$$inlined$ByteReadPacket$1 r0 = new io.ktor.client.engine.mock.MockUtilsKt$toByteReadPacket$$inlined$ByteReadPacket$1
            r0.<init>()
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
            io.ktor.utils.io.core.ByteReadPacket r7 = io.ktor.utils.io.core.ByteReadPacketExtensionsKt.ByteReadPacket(r8, r0)
            goto Lb1
        L6a:
            boolean r8 = r7 instanceof io.ktor.http.content.OutgoingContent.ReadChannelContent
            if (r8 == 0) goto L81
            io.ktor.http.content.OutgoingContent$ReadChannelContent r7 = (io.ktor.http.content.OutgoingContent.ReadChannelContent) r7
            io.ktor.utils.io.ByteReadChannel r7 = r7.getChannel()
            r0.label = r6
            java.lang.Object r8 = io.ktor.utils.io.ByteReadChannelKt.readRemaining(r7, r0)
            if (r8 != r1) goto L7d
            return r1
        L7d:
            r7 = r8
            io.ktor.utils.io.core.ByteReadPacket r7 = (io.ktor.utils.io.core.ByteReadPacket) r7
            goto Lb1
        L81:
            boolean r8 = r7 instanceof io.ktor.http.content.OutgoingContent.WriteChannelContent
            if (r8 == 0) goto Lab
            io.ktor.utils.io.ByteChannel r8 = io.ktor.utils.io.ByteChannelKt.ByteChannel$default(r2, r6, r3)
            io.ktor.http.content.OutgoingContent$WriteChannelContent r7 = (io.ktor.http.content.OutgoingContent.WriteChannelContent) r7
            r2 = r8
            io.ktor.utils.io.ByteWriteChannel r2 = (io.ktor.utils.io.ByteWriteChannel) r2
            r0.L$0 = r8
            r0.label = r5
            java.lang.Object r7 = r7.writeTo(r2, r0)
            if (r7 != r1) goto L99
            return r1
        L99:
            r7 = r8
        L9a:
            io.ktor.utils.io.ByteReadChannel r7 = (io.ktor.utils.io.ByteReadChannel) r7
            r0.L$0 = r3
            r0.label = r4
            java.lang.Object r8 = io.ktor.utils.io.ByteReadChannelKt.readRemaining(r7, r0)
            if (r8 != r1) goto La7
            return r1
        La7:
            r7 = r8
            io.ktor.utils.io.core.ByteReadPacket r7 = (io.ktor.utils.io.core.ByteReadPacket) r7
            goto Lb1
        Lab:
            io.ktor.utils.io.core.ByteReadPacket$Companion r7 = io.ktor.utils.io.core.ByteReadPacket.INSTANCE
            io.ktor.utils.io.core.ByteReadPacket r7 = r7.getEmpty()
        Lb1:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.client.engine.mock.MockUtilsKt.toByteReadPacket(io.ktor.http.content.OutgoingContent, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static /* synthetic */ HttpResponseData respondError$default(MockRequestHandleScope mockRequestHandleScope, HttpStatusCode httpStatusCode, String str, Headers headers, int i, Object obj) {
        if ((i & 2) != 0) {
            str = httpStatusCode.getDescription();
        }
        if ((i & 4) != 0) {
            headers = HeadersKt.headersOf();
        }
        return respondError(mockRequestHandleScope, httpStatusCode, str, headers);
    }

    public static final HttpResponseData respondError(MockRequestHandleScope mockRequestHandleScope, HttpStatusCode httpStatusCode, String str, Headers headers) {
        Intrinsics.checkNotNullParameter(mockRequestHandleScope, "");
        Intrinsics.checkNotNullParameter(httpStatusCode, "");
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(headers, "");
        return respond(mockRequestHandleScope, str, httpStatusCode, headers);
    }

    public static /* synthetic */ HttpResponseData respondOk$default(MockRequestHandleScope mockRequestHandleScope, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = "";
        }
        return respondOk(mockRequestHandleScope, str);
    }

    public static final HttpResponseData respondOk(MockRequestHandleScope mockRequestHandleScope, String str) {
        Intrinsics.checkNotNullParameter(mockRequestHandleScope, "");
        Intrinsics.checkNotNullParameter(str, "");
        return respond$default(mockRequestHandleScope, str, HttpStatusCode.INSTANCE.getOK(), (Headers) null, 4, (Object) null);
    }

    public static /* synthetic */ HttpResponseData respondRedirect$default(MockRequestHandleScope mockRequestHandleScope, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = "";
        }
        return respondRedirect(mockRequestHandleScope, str);
    }

    public static final HttpResponseData respondRedirect(MockRequestHandleScope mockRequestHandleScope, String str) {
        Intrinsics.checkNotNullParameter(mockRequestHandleScope, "");
        Intrinsics.checkNotNullParameter(str, "");
        return respond(mockRequestHandleScope, "", HttpStatusCode.INSTANCE.getTemporaryRedirect(), HeadersKt.headersOf(HttpHeaders.INSTANCE.getLocation(), str));
    }

    public static final HttpResponseData respondBadRequest(MockRequestHandleScope mockRequestHandleScope) {
        Intrinsics.checkNotNullParameter(mockRequestHandleScope, "");
        return respond$default(mockRequestHandleScope, "Bad Request", HttpStatusCode.INSTANCE.getBadRequest(), (Headers) null, 4, (Object) null);
    }

    public static /* synthetic */ HttpResponseData respond$default(MockRequestHandleScope mockRequestHandleScope, String str, HttpStatusCode httpStatusCode, Headers headers, int i, Object obj) {
        if ((i & 2) != 0) {
            httpStatusCode = HttpStatusCode.INSTANCE.getOK();
        }
        if ((i & 4) != 0) {
            headers = HeadersKt.headersOf();
        }
        return respond(mockRequestHandleScope, str, httpStatusCode, headers);
    }

    public static final HttpResponseData respond(MockRequestHandleScope mockRequestHandleScope, String str, HttpStatusCode httpStatusCode, Headers headers) {
        Intrinsics.checkNotNullParameter(mockRequestHandleScope, "");
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(httpStatusCode, "");
        Intrinsics.checkNotNullParameter(headers, "");
        CharsetEncoder charsetEncoderNewEncoder = Charsets.UTF_8.newEncoder();
        Intrinsics.checkNotNullExpressionValue(charsetEncoderNewEncoder, "");
        return respond(mockRequestHandleScope, ByteChannelCtorKt.ByteReadChannel(CharsetJVMKt.encodeToByteArray(charsetEncoderNewEncoder, str, 0, str.length())), httpStatusCode, headers);
    }

    public static /* synthetic */ HttpResponseData respond$default(MockRequestHandleScope mockRequestHandleScope, byte[] bArr, HttpStatusCode httpStatusCode, Headers headers, int i, Object obj) {
        if ((i & 2) != 0) {
            httpStatusCode = HttpStatusCode.INSTANCE.getOK();
        }
        if ((i & 4) != 0) {
            headers = HeadersKt.headersOf();
        }
        return respond(mockRequestHandleScope, bArr, httpStatusCode, headers);
    }

    public static final HttpResponseData respond(MockRequestHandleScope mockRequestHandleScope, byte[] bArr, HttpStatusCode httpStatusCode, Headers headers) {
        Intrinsics.checkNotNullParameter(mockRequestHandleScope, "");
        Intrinsics.checkNotNullParameter(bArr, "");
        Intrinsics.checkNotNullParameter(httpStatusCode, "");
        Intrinsics.checkNotNullParameter(headers, "");
        return respond(mockRequestHandleScope, ByteChannelCtorKt.ByteReadChannel(bArr), httpStatusCode, headers);
    }

    public static /* synthetic */ HttpResponseData respond$default(MockRequestHandleScope mockRequestHandleScope, ByteReadChannel byteReadChannel, HttpStatusCode httpStatusCode, Headers headers, int i, Object obj) {
        if ((i & 2) != 0) {
            httpStatusCode = HttpStatusCode.INSTANCE.getOK();
        }
        if ((i & 4) != 0) {
            headers = HeadersKt.headersOf();
        }
        return respond(mockRequestHandleScope, byteReadChannel, httpStatusCode, headers);
    }

    public static final HttpResponseData respond(MockRequestHandleScope mockRequestHandleScope, ByteReadChannel byteReadChannel, HttpStatusCode httpStatusCode, Headers headers) {
        Intrinsics.checkNotNullParameter(mockRequestHandleScope, "");
        Intrinsics.checkNotNullParameter(byteReadChannel, "");
        Intrinsics.checkNotNullParameter(httpStatusCode, "");
        Intrinsics.checkNotNullParameter(headers, "");
        return new HttpResponseData(httpStatusCode, DateJvmKt.GMTDate$default(null, 1, null), headers, HttpProtocolVersion.INSTANCE.getHTTP_1_1(), byteReadChannel, mockRequestHandleScope.getCallContext());
    }

    /* JADX INFO: renamed from: io.ktor.client.engine.mock.MockUtilsKt$toByteArray$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004*\u00020\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\u0087@¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lio/ktor/http/content/OutgoingContent;", "Lkotlin/coroutines/Continuation;", "", "continuation", "", "toByteArray", "(Lio/ktor/http/content/OutgoingContent;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;"}, k = 3, mv = {1, 4, 1})
    @DebugMetadata(ColorUtils = "toByteArray", ColorUtilsCompanion = "MockUtils.kt", FlutterError = "io.ktor.client.engine.mock.MockUtilsKt", IsEnabledMessage = {}, IsEnabledMessageCompanion = {20, 22, 22}, ToggleMessage = {}, ToggleMessageCompanion = {})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MockUtilsKt.toByteArray(null, this);
        }

        AnonymousClass1(Continuation continuation) {
            super(continuation);
        }
    }

    /* JADX INFO: renamed from: io.ktor.client.engine.mock.MockUtilsKt$toByteReadPacket$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004*\u00020\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\u0087@¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lio/ktor/http/content/OutgoingContent;", "Lkotlin/coroutines/Continuation;", "Lio/ktor/utils/io/core/ByteReadPacket;", "continuation", "", "toByteReadPacket", "(Lio/ktor/http/content/OutgoingContent;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;"}, k = 3, mv = {1, 4, 1})
    @DebugMetadata(ColorUtils = "toByteReadPacket", ColorUtilsCompanion = "MockUtils.kt", FlutterError = "io.ktor.client.engine.mock.MockUtilsKt", IsEnabledMessage = {}, IsEnabledMessageCompanion = {31, 33, 33}, ToggleMessage = {}, ToggleMessageCompanion = {})
    static final class C03991 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MockUtilsKt.toByteReadPacket(null, this);
        }

        C03991(Continuation continuation) {
            super(continuation);
        }
    }
}

package io.ktor.client.statement;

import java.nio.charset.Charset;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\u001a)\u0010\u0005\u001a\u00020\u0004*\u00020\u00002\u0010\b\u0002\u0010\u0003\u001a\n\u0018\u00010\u0001j\u0004\u0018\u0001`\u0002H\u0086@ø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001aE\u0010\u000f\u001a\u00020\u000e\"\u0004\b\u0000\u0010\u0007*\u00020\b2'\u0010\r\u001a#\b\u0001\u0012\t\u0012\u00070\u0000¢\u0006\u0002\b\n\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u000b\u0012\u0006\u0012\u0004\u0018\u00010\f0\tH\u0007ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0010\"\u001e\u0010\u0015\u001a\u00020\u0000*\u00020\b8GX\u0087\u0004¢\u0006\f\u0012\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0012\u0082\u0002\u0004\n\u0002\b\u0019"}, d2 = {"Lio/ktor/client/statement/HttpResponse;", "Ljava/nio/charset/Charset;", "Lio/ktor/utils/io/charsets/FlutterError;", "fallbackCharset", "", "readText", "(Lio/ktor/client/statement/HttpResponse;Ljava/nio/charset/Charset;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "T", "Lio/ktor/client/statement/HttpStatement;", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "Lkotlin/coroutines/Continuation;", "", "block", "", "use", "(Lio/ktor/client/statement/HttpStatement;Lkotlin/jvm/functions/Function2;)V", "getResponse", "(Lio/ktor/client/statement/HttpStatement;)Lio/ktor/client/statement/HttpResponse;", "getResponse$annotations", "(Lio/ktor/client/statement/HttpStatement;)V", "response"}, k = 2, mv = {1, 4, 1})
public final class HttpStatementKt {
    @Deprecated(level = DeprecationLevel.ERROR, message = "Unbound [HttpResponse] is deprecated. Consider using [execute()] instead.", replaceWith = @ReplaceWith(expression = "this.execute()", imports = {}))
    public static /* synthetic */ void getResponse$annotations(HttpStatement httpStatement) {
    }

    public static final HttpResponse getResponse(HttpStatement httpStatement) {
        Intrinsics.checkNotNullParameter(httpStatement, "");
        throw new IllegalStateException("Unbound [HttpClientCall] is deprecated. Consider using [HttpResponse] instead.".toString());
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object readText(io.ktor.client.statement.HttpResponse r7, java.nio.charset.Charset r8, kotlin.coroutines.Continuation<? super java.lang.String> r9) {
        /*
            boolean r0 = r9 instanceof io.ktor.client.statement.HttpStatementKt.AnonymousClass1
            if (r0 == 0) goto L14
            r0 = r9
            io.ktor.client.statement.HttpStatementKt$readText$1 r0 = (io.ktor.client.statement.HttpStatementKt.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r9 = r0.label
            int r9 = r9 + r2
            r0.label = r9
            goto L19
        L14:
            io.ktor.client.statement.HttpStatementKt$readText$1 r0 = new io.ktor.client.statement.HttpStatementKt$readText$1
            r0.<init>(r9)
        L19:
            java.lang.Object r9 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            java.lang.String r3 = ""
            r4 = 1
            if (r2 == 0) goto L38
            if (r2 != r4) goto L30
            java.lang.Object r7 = r0.L$0
            java.nio.charset.CharsetDecoder r7 = (java.nio.charset.CharsetDecoder) r7
            kotlin.ResultKt.throwOnFailure(r9)
            goto L92
        L30:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L38:
            kotlin.ResultKt.throwOnFailure(r9)
            r9 = r7
            io.ktor.http.HttpMessage r9 = (io.ktor.http.HttpMessage) r9
            java.nio.charset.Charset r9 = io.ktor.http.HttpMessagePropertiesKt.charset(r9)
            if (r9 == 0) goto L45
            r8 = r9
        L45:
            if (r8 != 0) goto L49
            java.nio.charset.Charset r8 = kotlin.text.Charsets.UTF_8
        L49:
            java.nio.charset.CharsetDecoder r8 = r8.newDecoder()
            io.ktor.client.call.HttpClientCall r7 = r7.getCall()
            io.ktor.client.statement.HttpStatementKt$readText$$inlined$receive$1 r9 = new io.ktor.client.statement.HttpStatementKt$readText$$inlined$receive$1
            r9.<init>()
            java.lang.Class r9 = r9.getClass()
            java.lang.reflect.Type r9 = r9.getGenericSuperclass()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r9)
            if (r9 == 0) goto La9
            java.lang.reflect.ParameterizedType r9 = (java.lang.reflect.ParameterizedType) r9
            java.lang.reflect.Type[] r9 = r9.getActualTypeArguments()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r9, r3)
            java.lang.Object r9 = kotlin.collections.ArraysKt.first(r9)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r9)
            java.lang.reflect.Type r9 = (java.lang.reflect.Type) r9
            io.ktor.client.call.TypeInfo r2 = new io.ktor.client.call.TypeInfo
            java.lang.Class<io.ktor.utils.io.core.Input> r5 = io.ktor.utils.io.core.Input.class
            kotlin.reflect.KClass r5 = kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(r5)
            java.lang.Class<io.ktor.utils.io.core.Input> r6 = io.ktor.utils.io.core.Input.class
            kotlin.reflect.KType r6 = kotlin.jvm.internal.Reflection.typeOf(r6)
            r2.<init>(r5, r9, r6)
            r0.L$0 = r8
            r0.label = r4
            java.lang.Object r9 = r7.receive(r2, r0)
            if (r9 != r1) goto L91
            return r1
        L91:
            r7 = r8
        L92:
            if (r9 == 0) goto La1
            io.ktor.utils.io.core.Input r9 = (io.ktor.utils.io.core.Input) r9
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r7, r3)
            r8 = 2
            r0 = 0
            r1 = 0
            java.lang.String r7 = io.ktor.utils.io.charsets.EncodingKt.decode$default(r7, r9, r1, r8, r0)
            return r7
        La1:
            java.lang.NullPointerException r7 = new java.lang.NullPointerException
            java.lang.String r8 = "null cannot be cast to non-null type io.ktor.utils.io.core.Input"
            r7.<init>(r8)
            throw r7
        La9:
            java.lang.NullPointerException r7 = new java.lang.NullPointerException
            java.lang.String r8 = "null cannot be cast to non-null type java.lang.reflect.ParameterizedType"
            r7.<init>(r8)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.client.statement.HttpStatementKt.readText(io.ktor.client.statement.HttpResponse, java.nio.charset.Charset, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static /* synthetic */ Object readText$default(HttpResponse httpResponse, Charset charset, Continuation continuation, int i, Object obj) {
        if ((i & 1) != 0) {
            charset = null;
        }
        return readText(httpResponse, charset, continuation);
    }

    /* JADX INFO: renamed from: io.ktor.client.statement.HttpStatementKt$readText$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0000\n\u0000\u0010\b\u001a\u0004\u0018\u00010\u0007*\u00020\u00002\u0010\b\u0002\u0010\u0003\u001a\n\u0018\u00010\u0001j\u0004\u0018\u0001`\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0086@"}, d2 = {"Lio/ktor/client/statement/HttpResponse;", "Ljava/nio/charset/Charset;", "Lio/ktor/utils/io/charsets/Charset;", "fallbackCharset", "Lkotlin/coroutines/Continuation;", "", "continuation", "", "readText"}, k = 3, mv = {1, 4, 1})
    @DebugMetadata(ColorUtils = "readText", ColorUtilsCompanion = "HttpStatement.kt", FlutterError = "io.ktor.client.statement.HttpStatementKt", IsEnabledMessage = {0}, IsEnabledMessageCompanion = {181}, ToggleMessage = {"L$0"}, ToggleMessageCompanion = {"decoder"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return HttpStatementKt.readText(null, null, this);
        }

        AnonymousClass1(Continuation continuation) {
            super(continuation);
        }
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "[HttpStatement] isn't closeable.", replaceWith = @ReplaceWith(expression = "this.execute<T>(block)", imports = {}))
    public static final <T> void use(HttpStatement httpStatement, Function2<? super HttpResponse, ? super Continuation<? super T>, ? extends Object> function2) {
        Intrinsics.checkNotNullParameter(httpStatement, "");
        Intrinsics.checkNotNullParameter(function2, "");
    }
}

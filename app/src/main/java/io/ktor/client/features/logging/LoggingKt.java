package io.ktor.client.features.logging;

import io.ktor.client.HttpClientConfig;
import io.ktor.client.features.logging.Logging;
import io.ktor.http.auth.HttpAuthHeader;
import io.ktor.utils.io.ByteReadChannel;
import io.ktor.utils.io.ByteReadChannelKt;
import io.ktor.utils.io.core.Input;
import io.ktor.utils.io.core.StringsKt;
import java.nio.charset.Charset;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.InlineMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u001a0\u0010\u0006\u001a\u00020\u0003*\u0006\u0012\u0002\b\u00030\u00002\u0019\b\u0002\u0010\u0005\u001a\u0013\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001¢\u0006\u0002\b\u0004¢\u0006\u0004\b\u0006\u0010\u0007\u001a%\u0010\r\u001a\u0004\u0018\u00010\f*\u00020\b2\n\u0010\u000b\u001a\u00060\tj\u0002`\nH\u0080Hø\u0001\u0000¢\u0006\u0004\b\r\u0010\u000e\u0082\u0002\u0004\n\u0002\b\u0019"}, d2 = {"Lio/ktor/client/HttpClientConfig;", "Lkotlin/Function1;", "Lio/ktor/client/features/logging/Logging$Config;", "", "Lkotlin/ExtensionFunctionType;", "block", "Logging", "(Lio/ktor/client/HttpClientConfig;Lkotlin/jvm/functions/Function1;)V", "Lio/ktor/utils/io/ByteReadChannel;", "Ljava/nio/charset/Charset;", "Lio/ktor/utils/io/charsets/FlutterError;", HttpAuthHeader.Parameters.Charset, "", "tryReadText", "(Lio/ktor/utils/io/ByteReadChannel;Ljava/nio/charset/Charset;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;"}, k = 2, mv = {1, 4, 1})
public final class LoggingKt {
    public static /* synthetic */ void Logging$default(HttpClientConfig httpClientConfig, Function1 function1, int i, Object obj) {
        if ((i & 1) != 0) {
            function1 = new Function1<Logging.Config, Unit>() { // from class: io.ktor.client.features.logging.LoggingKt.Logging.1
                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(Logging.Config config) {
                    Intrinsics.checkNotNullParameter(config, "");
                }

                @Override // kotlin.jvm.functions.Function1
                public final /* bridge */ /* synthetic */ Unit invoke(Logging.Config config) {
                    invoke2(config);
                    return Unit.INSTANCE;
                }
            };
        }
        Logging(httpClientConfig, function1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void Logging(HttpClientConfig<?> httpClientConfig, Function1<? super Logging.Config, Unit> function1) {
        Intrinsics.checkNotNullParameter(httpClientConfig, "");
        Intrinsics.checkNotNullParameter(function1, "");
        httpClientConfig.install(Logging.INSTANCE, function1);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object tryReadText(io.ktor.utils.io.ByteReadChannel r5, java.nio.charset.Charset r6, kotlin.coroutines.Continuation<? super java.lang.String> r7) {
        /*
            boolean r0 = r7 instanceof io.ktor.client.features.logging.LoggingKt.C04061
            if (r0 == 0) goto L14
            r0 = r7
            io.ktor.client.features.logging.LoggingKt$tryReadText$1 r0 = (io.ktor.client.features.logging.LoggingKt.C04061) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r7 = r0.label
            int r7 = r7 + r2
            r0.label = r7
            goto L19
        L14:
            io.ktor.client.features.logging.LoggingKt$tryReadText$1 r0 = new io.ktor.client.features.logging.LoggingKt$tryReadText$1
            r0.<init>(r7)
        L19:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L38
            if (r2 != r4) goto L30
            java.lang.Object r5 = r0.L$0
            r6 = r5
            java.nio.charset.Charset r6 = (java.nio.charset.Charset) r6
            kotlin.ResultKt.throwOnFailure(r7)     // Catch: java.lang.Throwable -> L4e
            goto L46
        L30:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L38:
            kotlin.ResultKt.throwOnFailure(r7)
            r0.L$0 = r6     // Catch: java.lang.Throwable -> L4e
            r0.label = r4     // Catch: java.lang.Throwable -> L4e
            java.lang.Object r7 = io.ktor.utils.io.ByteReadChannelKt.readRemaining(r5, r0)     // Catch: java.lang.Throwable -> L4e
            if (r7 != r1) goto L46
            return r1
        L46:
            io.ktor.utils.io.core.Input r7 = (io.ktor.utils.io.core.Input) r7     // Catch: java.lang.Throwable -> L4e
            r5 = 0
            r0 = 2
            java.lang.String r3 = io.ktor.utils.io.core.StringsKt.readText$default(r7, r6, r5, r0, r3)     // Catch: java.lang.Throwable -> L4e
        L4e:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.client.features.logging.LoggingKt.tryReadText(io.ktor.utils.io.ByteReadChannel, java.nio.charset.Charset, kotlin.coroutines.Continuation):java.lang.Object");
    }

    private static final Object tryReadText$$forInline(ByteReadChannel byteReadChannel, Charset charset, Continuation continuation) {
        try {
            InlineMarker.mark(0);
            Object remaining = ByteReadChannelKt.readRemaining(byteReadChannel, continuation);
            InlineMarker.mark(1);
            return StringsKt.readText$default((Input) remaining, charset, 0, 2, (Object) null);
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: io.ktor.client.features.logging.LoggingKt$tryReadText$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007*\u00020\u00002\n\u0010\u0003\u001a\u00060\u0001j\u0002`\u00022\u000e\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004H\u0080H¢\u0006\u0004\b\b\u0010\t"}, d2 = {"Lio/ktor/utils/io/ByteReadChannel;", "Ljava/nio/charset/Charset;", "Lio/ktor/utils/io/charsets/FlutterError;", HttpAuthHeader.Parameters.Charset, "Lkotlin/coroutines/Continuation;", "", "continuation", "", "tryReadText", "(Lio/ktor/utils/io/ByteReadChannel;Ljava/nio/charset/Charset;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;"}, k = 3, mv = {1, 4, 1})
    @DebugMetadata(ColorUtils = "tryReadText", ColorUtilsCompanion = "Logging.kt", FlutterError = "io.ktor.client.features.logging.LoggingKt", IsEnabledMessage = {0}, IsEnabledMessageCompanion = {234}, ToggleMessage = {"L$0"}, ToggleMessageCompanion = {HttpAuthHeader.Parameters.Charset})
    public static final class C04061 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LoggingKt.tryReadText(null, null, this);
        }

        public C04061(Continuation continuation) {
            super(continuation);
        }
    }
}

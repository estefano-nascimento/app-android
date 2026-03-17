package io.ktor.util;

import io.ktor.http.auth.AuthScheme;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.text.Charsets;
import kotlinx.coroutines.BuildersKt__BuildersKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a\u0015\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\r\u0010\u0005\u001a\u00020\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u000f\u0010\u0007\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u0007\u0010\u0006\u001a3\u0010\r\u001a\u00020\f2\u0006\u0010\b\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\u00002\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00000\nH\u0002¢\u0006\u0004\b\r\u0010\u000e\u001a:\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\f0\n2\u0006\u0010\t\u001a\u00020\u00002\u0017\u0010\u000b\u001a\u0013\u0012\t\u0012\u00070\u0000¢\u0006\u0002\b\u000f\u0012\u0004\u0012\u00020\u00000\n¢\u0006\u0004\b\u0010\u0010\u0011\u001a+\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\f0\n2\u0006\u0010\t\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0010\u0010\u0012\u001a\u0015\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\f¢\u0006\u0004\b\u0014\u0010\u0015"}, d2 = {"", "name", "Lio/ktor/util/Digest;", AuthScheme.Digest, "(Ljava/lang/String;)Lio/ktor/util/Digest;", "generateNonce", "()Ljava/lang/String;", "generateNonceBlocking$CryptoKt__CryptoJvmKt", "text", "algorithm", "Lkotlin/Function1;", "salt", "", "getDigest$CryptoKt__CryptoJvmKt", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)[B", "Lkotlin/ParameterName;", "getDigestFunction", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)Lkotlin/jvm/functions/Function1;", "(Ljava/lang/String;Ljava/lang/String;)Lkotlin/jvm/functions/Function1;", "bytes", "sha1", "([B)[B"}, k = 5, mv = {1, 4, 1}, xs = "io/ktor/util/CryptoKt")
final /* synthetic */ class CryptoKt__CryptoJvmKt {
    @Deprecated(level = DeprecationLevel.ERROR, message = "Use getDigestFunction with non-constant salt.")
    public static final Function1<String, byte[]> getDigestFunction(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        return CryptoKt.getDigestFunction(str, new Function1<String, String>() { // from class: io.ktor.util.CryptoKt__CryptoJvmKt.getDigestFunction.1
            final /* synthetic */ String $salt;

            @Override // kotlin.jvm.functions.Function1
            public final String invoke(String str3) {
                Intrinsics.checkNotNullParameter(str3, "");
                return str;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(String str22) {
                super(1);
                str = str22;
            }
        });
    }

    /* JADX INFO: renamed from: io.ktor.util.CryptoKt__CryptoJvmKt$getDigestFunction$2 */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "e", "", "invoke", "(Ljava/lang/String;)[B"}, k = 3, mv = {1, 4, 1})
    static final class AnonymousClass2 extends Lambda implements Function1<String, byte[]> {
        final /* synthetic */ String $algorithm;
        final /* synthetic */ Function1 $salt;

        @Override // kotlin.jvm.functions.Function1
        public final byte[] invoke(String str) {
            Intrinsics.checkNotNullParameter(str, "");
            return CryptoKt__CryptoJvmKt.getDigest$CryptoKt__CryptoJvmKt(str, str, function1);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(String str, Function1 function1) {
            super(1);
            str = str;
            function1 = function1;
        }
    }

    public static final Function1<String, byte[]> getDigestFunction(String str, Function1<? super String, String> function1) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(function1, "");
        return new Function1<String, byte[]>() { // from class: io.ktor.util.CryptoKt__CryptoJvmKt.getDigestFunction.2
            final /* synthetic */ String $algorithm;
            final /* synthetic */ Function1 $salt;

            @Override // kotlin.jvm.functions.Function1
            public final byte[] invoke(String str2) {
                Intrinsics.checkNotNullParameter(str2, "");
                return CryptoKt__CryptoJvmKt.getDigest$CryptoKt__CryptoJvmKt(str2, str, function1);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass2(String str2, Function1 function12) {
                super(1);
                str = str2;
                function1 = function12;
            }
        };
    }

    public static final byte[] getDigest$CryptoKt__CryptoJvmKt(String str, String str2, Function1<? super String, String> function1) throws NoSuchAlgorithmException {
        MessageDigest messageDigest = MessageDigest.getInstance(str2);
        String strInvoke = function1.invoke(str);
        Charset charset = Charsets.UTF_8;
        if (strInvoke == null) {
            throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
        }
        byte[] bytes = strInvoke.getBytes(charset);
        Intrinsics.checkNotNullExpressionValue(bytes, "");
        messageDigest.update(bytes);
        Charset charset2 = Charsets.UTF_8;
        if (str != null) {
            byte[] bytes2 = str.getBytes(charset2);
            Intrinsics.checkNotNullExpressionValue(bytes2, "");
            byte[] bArrDigest = messageDigest.digest(bytes2);
            Intrinsics.checkNotNullExpressionValue(bArrDigest, "");
            return bArrDigest;
        }
        throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
    }

    /* JADX INFO: renamed from: io.ktor.util.CryptoKt__CryptoJvmKt$sha1$1 */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "invoke", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;"}, k = 3, mv = {1, 4, 1})
    @DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "CryptoJvm.kt", FlutterError = "io.ktor.util.CryptoKt__CryptoJvmKt$sha1$1", IsEnabledMessage = {}, IsEnabledMessageCompanion = {41}, ToggleMessage = {}, ToggleMessageCompanion = {})
    static final class C04931 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super byte[]>, Object> {
        final /* synthetic */ byte[] $bytes;
        int label;

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Digest Digest = CryptoKt.Digest("SHA1");
                Digest.plusAssign(this.$bytes);
                this.label = 1;
                obj = Digest.build(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return obj;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super byte[]> continuation) {
            return ((C04931) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            Intrinsics.checkNotNullParameter(continuation, "");
            return new C04931(this.$bytes, continuation);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C04931(byte[] bArr, Continuation continuation) {
            super(2, continuation);
            this.$bytes = bArr;
        }
    }

    public static final byte[] sha1(byte[] bArr) {
        Intrinsics.checkNotNullParameter(bArr, "");
        return (byte[]) BuildersKt__BuildersKt.ColorUtils$default(null, new C04931(bArr, null), 1, null);
    }

    public static final Digest Digest(String str) throws NoSuchAlgorithmException {
        Intrinsics.checkNotNullParameter(str, "");
        MessageDigest messageDigest = MessageDigest.getInstance(str);
        Intrinsics.checkNotNullExpressionValue(messageDigest, "");
        return DigestImpl.m1529boximpl(DigestImpl.m1531constructorimpl(messageDigest));
    }

    public static final String generateNonce() {
        String strICustomTabsCallbackDefault = NonceKt.getSeedChannel().ICustomTabsCallbackDefault();
        return strICustomTabsCallbackDefault != null ? strICustomTabsCallbackDefault : generateNonceBlocking$CryptoKt__CryptoJvmKt();
    }

    private static final String generateNonceBlocking$CryptoKt__CryptoJvmKt() {
        NonceKt.ensureNonceGeneratorRunning();
        return (String) BuildersKt__BuildersKt.ColorUtils$default(null, new CryptoKt__CryptoJvmKt$generateNonceBlocking$1(null), 1, null);
    }

    /* JADX INFO: renamed from: io.ktor.util.CryptoKt__CryptoJvmKt$getDigestFunction$1 */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"", "it", "invoke", "(Ljava/lang/String;)Ljava/lang/String;"}, k = 3, mv = {1, 4, 1})
    static final class AnonymousClass1 extends Lambda implements Function1<String, String> {
        final /* synthetic */ String $salt;

        @Override // kotlin.jvm.functions.Function1
        public final String invoke(String str3) {
            Intrinsics.checkNotNullParameter(str3, "");
            return str;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(String str22) {
            super(1);
            str = str22;
        }
    }
}

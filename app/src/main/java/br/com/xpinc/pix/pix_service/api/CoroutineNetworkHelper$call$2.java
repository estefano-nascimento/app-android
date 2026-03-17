package br.com.xpinc.pix.pix_service.api;

import br.com.xpinc.finance.service.core.request.RestfulError;
import br.com.xpinc.pix.pix_service.model.exceptions.NetworkException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: Add missing generic type declarations: [T] */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\n"}, d2 = {"T", "Lkotlinx/coroutines/CoroutineScope;", "<anonymous>"}, k = 3, mv = {2, 0, 0})
@DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "CoroutineNetworkHelper.kt", FlutterError = "br.com.xpinc.pix.pix_service.api.CoroutineNetworkHelper$call$2", IsEnabledMessage = {}, IsEnabledMessageCompanion = {28}, ToggleMessage = {}, ToggleMessageCompanion = {})
final class CoroutineNetworkHelper$call$2<T> extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super T>, Object> {
    private static int ColorUtils = 0;
    private static int IsEnabledMessageCompanion = 1;
    int ColorUtilsCompanion;
    final /* synthetic */ CoroutineNetworkHelper FlutterError;
    final /* synthetic */ Function1<Continuation<? super T>, Object> IsEnabledMessage;

    /* JADX WARN: Removed duplicated region for block: B:30:0x006f A[PHI: r6
      0x006f: PHI (r6v9 java.util.List<java.lang.String>) = (r6v8 java.util.List<java.lang.String>), (r6v11 java.util.List<java.lang.String>) binds: [B:29:0x006d, B:26:0x0066] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r6) throws br.com.xpinc.finance.service.core.request.RestfulError, br.com.xpinc.pix.pix_service.model.exceptions.NetworkException {
        /*
            r5 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.pix.pix_service.api.CoroutineNetworkHelper$call$2.ColorUtils
            int r1 = r1 + 27
            int r2 = r1 % 128
            br.com.xpinc.pix.pix_service.api.CoroutineNetworkHelper$call$2.IsEnabledMessageCompanion = r2
            int r1 = r1 % r0
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r5.ColorUtilsCompanion
            r3 = 1
            if (r2 == 0) goto L23
            if (r2 != r3) goto L1b
            kotlin.ResultKt.throwOnFailure(r6)     // Catch: java.lang.Throwable -> L32
            goto L31
        L1b:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L23:
            kotlin.ResultKt.throwOnFailure(r6)
            kotlin.jvm.functions.Function1<kotlin.coroutines.Continuation<? super T>, java.lang.Object> r6 = r5.IsEnabledMessage     // Catch: java.lang.Throwable -> L32
            r5.ColorUtilsCompanion = r3     // Catch: java.lang.Throwable -> L32
            java.lang.Object r6 = r6.invoke(r5)     // Catch: java.lang.Throwable -> L32
            if (r6 != r1) goto L31
            return r1
        L31:
            return r6
        L32:
            r6 = move-exception
            boolean r1 = r6 instanceof java.io.IOException
            if (r1 != 0) goto L81
            int r1 = br.com.xpinc.pix.pix_service.api.CoroutineNetworkHelper$call$2.IsEnabledMessageCompanion
            int r1 = r1 + 111
            int r2 = r1 % 128
            br.com.xpinc.pix.pix_service.api.CoroutineNetworkHelper$call$2.ColorUtils = r2
            int r1 = r1 % r0
            r2 = 0
            if (r1 != 0) goto L7e
            boolean r1 = r6 instanceof retrofit2.HttpException
            if (r1 == 0) goto L7b
            retrofit2.HttpException r6 = (retrofit2.HttpException) r6
            int r1 = r6.IsEnabledMessage
            br.com.xpinc.pix.pix_service.api.CoroutineNetworkHelper r3 = r5.FlutterError
            br.com.xpinc.pix.pix_service.model.base.PixServiceException r6 = br.com.xpinc.pix.pix_service.api.CoroutineNetworkHelper.IsEnabledMessage(r3, r6)
            if (r6 == 0) goto L76
            int r3 = br.com.xpinc.pix.pix_service.api.CoroutineNetworkHelper$call$2.ColorUtils
            int r3 = r3 + 11
            int r4 = r3 % 128
            br.com.xpinc.pix.pix_service.api.CoroutineNetworkHelper$call$2.IsEnabledMessageCompanion = r4
            int r3 = r3 % r0
            if (r3 != 0) goto L69
            java.util.List r6 = r6.getErrorMessages()
            r0 = 41
            int r0 = r0 / 0
            if (r6 == 0) goto L76
            goto L6f
        L69:
            java.util.List r6 = r6.getErrorMessages()
            if (r6 == 0) goto L76
        L6f:
            java.lang.Object r6 = kotlin.collections.CollectionsKt.first(r6)
            r2 = r6
            java.lang.String r2 = (java.lang.String) r2
        L76:
            br.com.xpinc.finance.service.core.request.RestfulError r6 = br.com.xpinc.pix.pix_service.util.PixExtKt.IsEnabledMessage(r1, r2)
            throw r6
        L7b:
            br.com.xpinc.pix.pix_service.model.exceptions.NetworkException r6 = br.com.xpinc.pix.pix_service.model.exceptions.NetworkException.INSTANCE
            throw r6
        L7e:
            boolean r6 = r6 instanceof retrofit2.HttpException
            throw r2
        L81:
            br.com.xpinc.pix.pix_service.model.exceptions.NetworkException r6 = br.com.xpinc.pix.pix_service.model.exceptions.NetworkException.INSTANCE
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.pix.pix_service.api.CoroutineNetworkHelper$call$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    private Object IsEnabledMessageCompanion(CoroutineScope coroutineScope, Continuation<? super T> continuation) throws RestfulError, NetworkException {
        int i = 2 % 2;
        int i2 = ColorUtils + 105;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Object objInvokeSuspend = ((CoroutineNetworkHelper$call$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        int i4 = ColorUtils + 59;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return objInvokeSuspend;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(CoroutineScope coroutineScope, Object obj) throws RestfulError, NetworkException {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 97;
        ColorUtils = i2 % 128;
        CoroutineScope coroutineScope2 = coroutineScope;
        Continuation<? super T> continuation = (Continuation) obj;
        if (i2 % 2 == 0) {
            return IsEnabledMessageCompanion(coroutineScope2, continuation);
        }
        Object objIsEnabledMessageCompanion = IsEnabledMessageCompanion(coroutineScope2, continuation);
        int i3 = 86 / 0;
        return objIsEnabledMessageCompanion;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        int i = 2 % 2;
        CoroutineNetworkHelper$call$2 coroutineNetworkHelper$call$2 = new CoroutineNetworkHelper$call$2(this.IsEnabledMessage, this.FlutterError, continuation);
        int i2 = ColorUtils + 39;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 38 / 0;
        }
        return coroutineNetworkHelper$call$2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    private CoroutineNetworkHelper$call$2(Function1<? super Continuation<? super T>, ? extends Object> function1, CoroutineNetworkHelper coroutineNetworkHelper, Continuation<? super CoroutineNetworkHelper$call$2> continuation) {
        super(2, continuation);
        this.IsEnabledMessage = function1;
        this.FlutterError = coroutineNetworkHelper;
    }
}

package x;

import com.google.gson.Gson;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class u2 implements t2 {
    public final d1 FlutterError;
    public final Gson IsEnabledMessage;

    @DebugMetadata(ColorUtils = "getCdnData", ColorUtilsCompanion = "LocalStorageRepository.kt", FlutterError = "br.com.xpinc.xmd.data.repository.LocalStorageRepositoryImpl", IsEnabledMessage = {0}, IsEnabledMessageCompanion = {24}, ToggleMessage = {"L$0"}, ToggleMessageCompanion = {"this"})
    public static final class a extends ContinuationImpl {
        public u2 ColorUtils;
        public /* synthetic */ Object ColorUtilsCompanion;
        public int IsEnabledMessageCompanion;

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.ColorUtilsCompanion = obj;
            this.IsEnabledMessageCompanion |= Integer.MIN_VALUE;
            return u2.this.ColorUtilsCompanion(this);
        }

        public a(Continuation<? super a> continuation) {
            super(continuation);
        }
    }

    @Override // x.t2
    public final Object IsEnabledMessage(x xVar, Continuation<? super Unit> continuation) {
        Object objColorUtils = this.FlutterError.ColorUtils(this.IsEnabledMessage.toJson(xVar), continuation);
        return objColorUtils == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objColorUtils : Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // x.t2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object ColorUtilsCompanion(kotlin.coroutines.Continuation<? super x.x> r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof x.u2.a
            if (r0 == 0) goto L13
            r0 = r5
            x.u2$a r0 = (x.u2.a) r0
            int r1 = r0.IsEnabledMessageCompanion
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 + r2
            r0.IsEnabledMessageCompanion = r1
            goto L18
        L13:
            x.u2$a r0 = new x.u2$a
            r0.<init>(r5)
        L18:
            java.lang.Object r5 = r0.ColorUtilsCompanion
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.IsEnabledMessageCompanion
            r3 = 1
            if (r2 == 0) goto L33
            if (r2 != r3) goto L2b
            x.u2 r0 = r0.ColorUtils
            kotlin.ResultKt.throwOnFailure(r5)
            goto L46
        L2b:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r0)
            throw r5
        L33:
            kotlin.ResultKt.throwOnFailure(r5)
            x.d1 r5 = r4.FlutterError
            r0.ColorUtils = r4
            r0.IsEnabledMessageCompanion = r3
            java.lang.String r2 = "rdp_cdn_data"
            java.lang.Object r5 = r5.IsEnabledMessage(r2, r0)
            if (r5 != r1) goto L45
            return r1
        L45:
            r0 = r4
        L46:
            java.lang.String r5 = (java.lang.String) r5
            r1 = 0
            if (r5 == 0) goto L5d
            boolean r2 = kotlin.text.StringsKt.isBlank(r5)
            if (r2 == 0) goto L52
            goto L5d
        L52:
            com.google.gson.Gson r0 = r0.IsEnabledMessage     // Catch: com.google.gson.JsonSyntaxException -> L5d
            java.lang.Class<x.x> r2 = x.x.class
            java.lang.Object r5 = r0.fromJson(r5, r2)     // Catch: com.google.gson.JsonSyntaxException -> L5d
            x.x r5 = (x.x) r5     // Catch: com.google.gson.JsonSyntaxException -> L5d
            r1 = r5
        L5d:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: x.u2.ColorUtilsCompanion(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public u2(d1 d1Var) {
        Intrinsics.checkNotNullParameter(d1Var, "");
        this.FlutterError = d1Var;
        this.IsEnabledMessage = new Gson();
    }
}

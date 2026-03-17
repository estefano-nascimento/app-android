package androidx.compose.runtime.collection;

import com.google.firebase.analytics.FirebaseAnalytics;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.sequences.SequenceScope;

/* JADX INFO: Add missing generic type declarations: [Key] */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0005\u001a\u00020\u0004\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\u0004\b\u0001\u0010\u0002*\b\u0012\u0004\u0012\u00028\u00000\u0003H\u008a@"}, d2 = {"", "Key", "Value", "Lkotlin/sequences/SequenceScope;", "", "<anonymous>"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "IdentityArrayMap.kt", FlutterError = "androidx.compose.runtime.collection.IdentityArrayMap$asMap$1$keys$1$iterator$1", IsEnabledMessage = {0, 0}, IsEnabledMessageCompanion = {251}, ToggleMessage = {"L$0", "I$0"}, ToggleMessageCompanion = {"$this$sequence", FirebaseAnalytics.Param.INDEX})
final class IdentityArrayMap$asMap$1$keys$1$iterator$1<Key> extends RestrictedSuspendLambda implements Function2<SequenceScope<? super Key>, Continuation<? super Unit>, Object> {
    final /* synthetic */ IdentityArrayMap<Key, Value> ColorUtils;
    private /* synthetic */ Object ColorUtilsCompanion;
    int FlutterError;
    int IsEnabledMessage;
    int IsEnabledMessageCompanion;

    /* JADX WARN: Removed duplicated region for block: B:10:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x004d  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:11:0x0048 -> B:13:0x004b). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
        /*
            r6 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r6.FlutterError
            r2 = 1
            if (r1 == 0) goto L1f
            if (r1 != r2) goto L17
            int r1 = r6.IsEnabledMessageCompanion
            int r3 = r6.IsEnabledMessage
            java.lang.Object r4 = r6.ColorUtilsCompanion
            kotlin.sequences.SequenceScope r4 = (kotlin.sequences.SequenceScope) r4
            kotlin.ResultKt.throwOnFailure(r7)
            goto L4b
        L17:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L1f:
            kotlin.ResultKt.throwOnFailure(r7)
            java.lang.Object r7 = r6.ColorUtilsCompanion
            kotlin.sequences.SequenceScope r7 = (kotlin.sequences.SequenceScope) r7
            androidx.compose.runtime.collection.IdentityArrayMap<Key, Value> r1 = r6.ColorUtils
            int r1 = r1.IsEnabledMessageCompanion
            r3 = 0
            r4 = r7
        L2c:
            if (r3 >= r1) goto L4d
            androidx.compose.runtime.collection.IdentityArrayMap<Key, Value> r7 = r6.ColorUtils
            java.lang.Object[] r7 = r7.ColorUtils
            r7 = r7[r3]
            java.lang.String r5 = ""
            kotlin.jvm.internal.Intrinsics.checkNotNull(r7, r5)
            r5 = r6
            kotlin.coroutines.Continuation r5 = (kotlin.coroutines.Continuation) r5
            r6.ColorUtilsCompanion = r4
            r6.IsEnabledMessage = r3
            r6.IsEnabledMessageCompanion = r1
            r6.FlutterError = r2
            java.lang.Object r7 = r4.yield(r7, r5)
            if (r7 != r0) goto L4b
            return r0
        L4b:
            int r3 = r3 + r2
            goto L2c
        L4d:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.runtime.collection.IdentityArrayMap$asMap$1$keys$1$iterator$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Continuation<? super Unit> continuation) {
        return ((IdentityArrayMap$asMap$1$keys$1$iterator$1) create((SequenceScope) obj, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        IdentityArrayMap$asMap$1$keys$1$iterator$1 identityArrayMap$asMap$1$keys$1$iterator$1 = new IdentityArrayMap$asMap$1$keys$1$iterator$1(this.ColorUtils, continuation);
        identityArrayMap$asMap$1$keys$1$iterator$1.ColorUtilsCompanion = obj;
        return identityArrayMap$asMap$1$keys$1$iterator$1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    IdentityArrayMap$asMap$1$keys$1$iterator$1(IdentityArrayMap<Key, Value> identityArrayMap, Continuation<? super IdentityArrayMap$asMap$1$keys$1$iterator$1> continuation) {
        super(2, continuation);
        this.ColorUtils = identityArrayMap;
    }
}

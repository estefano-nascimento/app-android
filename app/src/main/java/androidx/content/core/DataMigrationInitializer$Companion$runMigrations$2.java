package androidx.content.core;

import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: Add missing generic type declarations: [T] */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0004\n\u0002\b\u0003\u0010\u0002\u001a\u00028\u0001\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00002\u0006\u0010\u0001\u001a\u00028\u0001H\u008a@"}, d2 = {"T", "startingData", "<anonymous>"}, k = 3, mv = {1, 5, 1})
@DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "DataMigrationInitializer.kt", FlutterError = "androidx.datastore.core.DataMigrationInitializer$Companion$runMigrations$2", IsEnabledMessage = {0, 0}, IsEnabledMessageCompanion = {44, 46}, ToggleMessage = {"L$2", "L$3"}, ToggleMessageCompanion = {"migration", "data"})
final class DataMigrationInitializer$Companion$runMigrations$2<T> extends SuspendLambda implements Function2<T, Continuation<? super T>, Object> {
    /* synthetic */ Object ColorUtils;
    Object ColorUtilsCompanion;
    final /* synthetic */ List<DataMigration<T>> FlutterError;
    final /* synthetic */ List<Function1<Continuation<? super Unit>, Object>> IsEnabledMessage;
    Object IsEnabledMessageCompanion;
    int Messages_gKt;
    Object ToggleMessage;

    /* JADX WARN: Removed duplicated region for block: B:13:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x008d A[RETURN] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
        /*
            r9 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r9.Messages_gKt
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L37
            if (r1 == r3) goto L22
            if (r1 != r2) goto L1a
            java.lang.Object r1 = r9.IsEnabledMessageCompanion
            java.util.Iterator r1 = (java.util.Iterator) r1
            java.lang.Object r4 = r9.ColorUtils
            java.util.List r4 = (java.util.List) r4
            kotlin.ResultKt.throwOnFailure(r10)
            goto L46
        L1a:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r0)
            throw r10
        L22:
            java.lang.Object r1 = r9.ToggleMessage
            java.lang.Object r4 = r9.ColorUtilsCompanion
            androidx.datastore.core.DataMigration r4 = (androidx.content.core.DataMigration) r4
            java.lang.Object r5 = r9.IsEnabledMessageCompanion
            java.util.Iterator r5 = (java.util.Iterator) r5
            java.lang.Object r6 = r9.ColorUtils
            java.util.List r6 = (java.util.List) r6
            kotlin.ResultKt.throwOnFailure(r10)
            r8 = r6
            r6 = r4
            r4 = r8
            goto L68
        L37:
            kotlin.ResultKt.throwOnFailure(r10)
            java.lang.Object r10 = r9.ColorUtils
            java.util.List<androidx.datastore.core.DataMigration<T>> r1 = r9.FlutterError
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            java.util.List<kotlin.jvm.functions.Function1<kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object>> r4 = r9.IsEnabledMessage
            java.util.Iterator r1 = r1.iterator()
        L46:
            boolean r5 = r1.hasNext()
            if (r5 == 0) goto L8d
            java.lang.Object r5 = r1.next()
            androidx.datastore.core.DataMigration r5 = (androidx.content.core.DataMigration) r5
            r9.ColorUtils = r4
            r9.IsEnabledMessageCompanion = r1
            r9.ColorUtilsCompanion = r5
            r9.ToggleMessage = r10
            r9.Messages_gKt = r3
            java.lang.Object r6 = r5.ColorUtils(r10, r9)
            if (r6 != r0) goto L63
            return r0
        L63:
            r8 = r1
            r1 = r10
            r10 = r6
            r6 = r5
            r5 = r8
        L68:
            java.lang.Boolean r10 = (java.lang.Boolean) r10
            boolean r10 = r10.booleanValue()
            if (r10 == 0) goto L8a
            androidx.datastore.core.DataMigrationInitializer$Companion$runMigrations$2$1$1 r10 = new androidx.datastore.core.DataMigrationInitializer$Companion$runMigrations$2$1$1
            r7 = 0
            r10.<init>(r6, r7)
            r4.add(r10)
            r9.ColorUtils = r4
            r9.IsEnabledMessageCompanion = r5
            r9.ColorUtilsCompanion = r7
            r9.ToggleMessage = r7
            r9.Messages_gKt = r2
            java.lang.Object r10 = r6.IsEnabledMessageCompanion(r1, r9)
            if (r10 != r0) goto L8b
            return r0
        L8a:
            r10 = r1
        L8b:
            r1 = r5
            goto L46
        L8d:
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.content.core.DataMigrationInitializer$Companion$runMigrations$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((DataMigrationInitializer$Companion$runMigrations$2) create(obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        DataMigrationInitializer$Companion$runMigrations$2 dataMigrationInitializer$Companion$runMigrations$2 = new DataMigrationInitializer$Companion$runMigrations$2(this.FlutterError, this.IsEnabledMessage, continuation);
        dataMigrationInitializer$Companion$runMigrations$2.ColorUtils = obj;
        return dataMigrationInitializer$Companion$runMigrations$2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    DataMigrationInitializer$Companion$runMigrations$2(List<? extends DataMigration<T>> list, List<Function1<Continuation<? super Unit>, Object>> list2, Continuation<? super DataMigrationInitializer$Companion$runMigrations$2> continuation) {
        super(2, continuation);
        this.FlutterError = list;
        this.IsEnabledMessage = list2;
    }
}

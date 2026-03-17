package io.ktor.network.util;

import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineName;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0013\b\u0000\u0018\u00002\u00020\u0001BN\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u001c\u0010\r\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u00010\nø\u0001\u0000¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0010\u001a\u00020\f¢\u0006\u0004\b\u0010\u0010\u0011J\u0011\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0015\u001a\u00020\f¢\u0006\u0004\b\u0015\u0010\u0011J\r\u0010\u0016\u001a\u00020\f¢\u0006\u0004\b\u0016\u0010\u0011R\u001a\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u00068\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0017R+\u0010\u001c\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u00188C@CX\u0083\u008e\u0002¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR+\u0010%\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u00048C@CX\u0083\u008e\u0002¢\u0006\u0012\n\u0004\b \u0010\u001b\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010&R-\u0010\r\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u00010\n8\u0002X\u0083\u0004ø\u0001\u0000¢\u0006\u0006\n\u0004\b\r\u0010'R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\t\u0010(R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010)R\u0018\u0010*\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b*\u0010+\u0082\u0002\u0004\n\u0002\b\u0019"}, d2 = {"Lio/ktor/network/util/Timeout;", "", "", "name", "", "timeoutMs", "Lkotlin/Function0;", "clock", "Lkotlinx/coroutines/CoroutineScope;", "scope", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "", "onTimeout", "<init>", "(Ljava/lang/String;JLkotlin/jvm/functions/Function0;Lkotlinx/coroutines/CoroutineScope;Lkotlin/jvm/functions/Function1;)V", "finish", "()V", "Lkotlinx/coroutines/Job;", "initTimeoutJob", "()Lkotlinx/coroutines/Job;", "start", "stop", "Lkotlin/jvm/functions/Function0;", "", "<set-?>", "isStarted$delegate", "Lkotlin/properties/ReadWriteProperty;", "isStarted", "()Z", "setStarted", "(Z)V", "lastActivityTime$delegate", "getLastActivityTime", "()J", "setLastActivityTime", "(J)V", "lastActivityTime", "Ljava/lang/String;", "Lkotlin/jvm/functions/Function1;", "Lkotlinx/coroutines/CoroutineScope;", "J", "workerJob", "Lkotlinx/coroutines/Job;"}, k = 1, mv = {1, 4, 1})
public final class Timeout {
    static final /* synthetic */ KProperty[] $$delegatedProperties = {Reflection.mutableProperty1(new MutablePropertyReference1Impl(Timeout.class, "lastActivityTime", "getLastActivityTime()J", 0)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(Timeout.class, "isStarted", "isStarted()Z", 0))};
    private final Function0<Long> clock;

    /* JADX INFO: renamed from: isStarted$delegate, reason: from kotlin metadata */
    private final ReadWriteProperty isStarted;

    /* JADX INFO: renamed from: lastActivityTime$delegate, reason: from kotlin metadata */
    private final ReadWriteProperty lastActivityTime;
    private final String name;
    private final Function1<Continuation<? super Unit>, Object> onTimeout;
    private final CoroutineScope scope;
    private final long timeoutMs;
    private Job workerJob;

    /* JADX WARN: Multi-variable type inference failed */
    public Timeout(String str, long j, Function0<Long> function0, CoroutineScope coroutineScope, Function1<? super Continuation<? super Unit>, ? extends Object> function1) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(function0, "");
        Intrinsics.checkNotNullParameter(coroutineScope, "");
        Intrinsics.checkNotNullParameter(function1, "");
        this.name = str;
        this.timeoutMs = j;
        this.clock = function0;
        this.scope = coroutineScope;
        this.onTimeout = function1;
        final long j2 = 0L;
        this.lastActivityTime = new ReadWriteProperty<Object, Long>(j2) { // from class: io.ktor.network.util.Timeout$$special$$inlined$shared$1
            final /* synthetic */ Object $value;
            private Long value;

            /* JADX WARN: Multi-variable type inference failed */
            {
                this.$value = j2;
                this.value = j2;
            }

            @Override // kotlin.properties.ReadWriteProperty
            public final void setValue(Object thisRef, KProperty<?> property, Long value) {
                Intrinsics.checkNotNullParameter(thisRef, "");
                Intrinsics.checkNotNullParameter(property, "");
                this.value = value;
            }

            @Override // kotlin.properties.ReadWriteProperty, kotlin.properties.ReadOnlyProperty
            public final Long getValue(Object thisRef, KProperty<?> property) {
                Intrinsics.checkNotNullParameter(thisRef, "");
                Intrinsics.checkNotNullParameter(property, "");
                return this.value;
            }
        };
        final Boolean bool = Boolean.FALSE;
        this.isStarted = new ReadWriteProperty<Object, Boolean>(bool) { // from class: io.ktor.network.util.Timeout$$special$$inlined$shared$2
            final /* synthetic */ Object $value;
            private Boolean value;

            /* JADX WARN: Multi-variable type inference failed */
            {
                this.$value = bool;
                this.value = bool;
            }

            @Override // kotlin.properties.ReadWriteProperty
            public final void setValue(Object thisRef, KProperty<?> property, Boolean value) {
                Intrinsics.checkNotNullParameter(thisRef, "");
                Intrinsics.checkNotNullParameter(property, "");
                this.value = value;
            }

            @Override // kotlin.properties.ReadWriteProperty, kotlin.properties.ReadOnlyProperty
            public final Boolean getValue(Object thisRef, KProperty<?> property) {
                Intrinsics.checkNotNullParameter(thisRef, "");
                Intrinsics.checkNotNullParameter(property, "");
                return this.value;
            }
        };
        this.workerJob = initTimeoutJob();
    }

    public final void start() {
        setLastActivityTime(this.clock.invoke().longValue());
        setStarted(true);
    }

    public final void stop() {
        setStarted(false);
    }

    public final void finish() {
        Job job = this.workerJob;
        if (job != null) {
            job.cancel((CancellationException) null);
        }
    }

    /* JADX INFO: renamed from: io.ktor.network.util.Timeout$initTimeoutJob$1, reason: invalid class name */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "invoke", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;"}, k = 3, mv = {1, 4, 1})
    @DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "Utils.kt", FlutterError = "io.ktor.network.util.Timeout$initTimeoutJob$1", IsEnabledMessage = {}, IsEnabledMessageCompanion = {56, 58, 59}, ToggleMessage = {}, ToggleMessageCompanion = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        /* JADX WARN: Removed duplicated region for block: B:27:0x0087 A[RETURN] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r10) {
            /*
                r9 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r9.label
                r2 = 3
                r3 = 2
                r4 = 1
                if (r1 == 0) goto L26
                if (r1 == r4) goto L22
                if (r1 == r3) goto L1e
                if (r1 != r2) goto L16
                kotlin.ResultKt.throwOnFailure(r10)     // Catch: java.lang.Throwable -> L91
                goto L91
            L16:
                java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r10.<init>(r0)
                throw r10
            L1e:
                kotlin.ResultKt.throwOnFailure(r10)     // Catch: java.lang.Throwable -> L91
                goto L79
            L22:
                kotlin.ResultKt.throwOnFailure(r10)     // Catch: java.lang.Throwable -> L91
                goto L29
            L26:
                kotlin.ResultKt.throwOnFailure(r10)
            L29:
                io.ktor.network.util.Timeout r10 = io.ktor.network.util.Timeout.this     // Catch: java.lang.Throwable -> L91
                boolean r10 = io.ktor.network.util.Timeout.access$isStarted$p(r10)     // Catch: java.lang.Throwable -> L91
                if (r10 != 0) goto L44
                io.ktor.network.util.Timeout r10 = io.ktor.network.util.Timeout.this     // Catch: java.lang.Throwable -> L91
                kotlin.jvm.functions.Function0 r1 = io.ktor.network.util.Timeout.access$getClock$p(r10)     // Catch: java.lang.Throwable -> L91
                java.lang.Object r1 = r1.invoke()     // Catch: java.lang.Throwable -> L91
                java.lang.Number r1 = (java.lang.Number) r1     // Catch: java.lang.Throwable -> L91
                long r5 = r1.longValue()     // Catch: java.lang.Throwable -> L91
                io.ktor.network.util.Timeout.access$setLastActivityTime$p(r10, r5)     // Catch: java.lang.Throwable -> L91
            L44:
                io.ktor.network.util.Timeout r10 = io.ktor.network.util.Timeout.this     // Catch: java.lang.Throwable -> L91
                long r5 = io.ktor.network.util.Timeout.access$getLastActivityTime$p(r10)     // Catch: java.lang.Throwable -> L91
                io.ktor.network.util.Timeout r10 = io.ktor.network.util.Timeout.this     // Catch: java.lang.Throwable -> L91
                long r7 = io.ktor.network.util.Timeout.access$getTimeoutMs$p(r10)     // Catch: java.lang.Throwable -> L91
                long r5 = r5 + r7
                io.ktor.network.util.Timeout r10 = io.ktor.network.util.Timeout.this     // Catch: java.lang.Throwable -> L91
                kotlin.jvm.functions.Function0 r10 = io.ktor.network.util.Timeout.access$getClock$p(r10)     // Catch: java.lang.Throwable -> L91
                java.lang.Object r10 = r10.invoke()     // Catch: java.lang.Throwable -> L91
                java.lang.Number r10 = (java.lang.Number) r10     // Catch: java.lang.Throwable -> L91
                long r7 = r10.longValue()     // Catch: java.lang.Throwable -> L91
                long r5 = r5 - r7
                r7 = 0
                int r10 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
                if (r10 > 0) goto L88
                io.ktor.network.util.Timeout r10 = io.ktor.network.util.Timeout.this     // Catch: java.lang.Throwable -> L91
                boolean r10 = io.ktor.network.util.Timeout.access$isStarted$p(r10)     // Catch: java.lang.Throwable -> L91
                if (r10 == 0) goto L88
                r9.label = r3     // Catch: java.lang.Throwable -> L91
                java.lang.Object r10 = kotlinx.coroutines.YieldKt.IsEnabledMessageCompanion(r9)     // Catch: java.lang.Throwable -> L91
                if (r10 != r0) goto L79
                return r0
            L79:
                io.ktor.network.util.Timeout r10 = io.ktor.network.util.Timeout.this     // Catch: java.lang.Throwable -> L91
                kotlin.jvm.functions.Function1 r10 = io.ktor.network.util.Timeout.access$getOnTimeout$p(r10)     // Catch: java.lang.Throwable -> L91
                r9.label = r2     // Catch: java.lang.Throwable -> L91
                java.lang.Object r10 = r10.invoke(r9)     // Catch: java.lang.Throwable -> L91
                if (r10 != r0) goto L91
                return r0
            L88:
                r9.label = r4     // Catch: java.lang.Throwable -> L91
                java.lang.Object r10 = kotlinx.coroutines.DelayKt.ColorUtilsCompanion(r5, r9)     // Catch: java.lang.Throwable -> L91
                if (r10 != r0) goto L29
                return r0
            L91:
                kotlin.Unit r10 = kotlin.Unit.INSTANCE
                return r10
            */
            throw new UnsupportedOperationException("Method not decompiled: io.ktor.network.util.Timeout.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            Intrinsics.checkNotNullParameter(continuation, "");
            return Timeout.this.new AnonymousClass1(continuation);
        }

        AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }
    }

    private final Job initTimeoutJob() {
        if (this.timeoutMs == Long.MAX_VALUE) {
            return null;
        }
        CoroutineScope coroutineScope = this.scope;
        CoroutineContext coroutineContext = coroutineScope.getCoroutineContext();
        StringBuilder sb = new StringBuilder("Timeout ");
        sb.append(this.name);
        return BuildersKt__Builders_commonKt.ColorUtilsCompanion$default(coroutineScope, coroutineContext.plus(new CoroutineName(sb.toString())), null, new AnonymousClass1(null), 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setStarted(boolean z) {
        this.isStarted.setValue(this, $$delegatedProperties[1], Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setLastActivityTime(long j) {
        this.lastActivityTime.setValue(this, $$delegatedProperties[0], Long.valueOf(j));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isStarted() {
        return ((Boolean) this.isStarted.getValue(this, $$delegatedProperties[1])).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final long getLastActivityTime() {
        return ((Number) this.lastActivityTime.getValue(this, $$delegatedProperties[0])).longValue();
    }
}

package io.ktor.util.pipeline;

import com.google.firebase.analytics.FirebaseAnalytics;
import io.ktor.http.ContentDisposition;
import io.ktor.util.collections.CollectionUtilsKt;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0004\b\u0000\u0018\u0000 8*\b\b\u0000\u0010\u0002*\u00020\u0001*\b\b\u0001\u0010\u0003*\u00020\u00012\u00020\u0001:\u00018B\u0019\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tB[\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012?\u0010\u0010\u001a;\u00127\u00125\b\u0001\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\f\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u000b¢\u0006\u0002\b\u000f0\nø\u0001\u0000¢\u0006\u0004\b\b\u0010\u0011JK\u0010\u0013\u001a\u00020\u000e29\u0010\u0012\u001a5\b\u0001\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\f\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u000b¢\u0006\u0002\b\u000fø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0014J!\u0010\u0016\u001a\u00020\u000e2\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0000¢\u0006\u0004\b\u0016\u0010\u0017JQ\u0010\u0016\u001a\u00020\u000e2?\u0010\u0015\u001a;\u00127\u00125\b\u0001\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\f\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u000b¢\u0006\u0002\b\u000f0\nø\u0001\u0000¢\u0006\u0004\b\u0016\u0010\u0018JI\u0010\u0019\u001a;\u00127\u00125\b\u0001\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\f\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u000b¢\u0006\u0002\b\u000f0\nø\u0001\u0000¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJI\u0010\u001d\u001a;\u00127\u00125\b\u0001\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\f\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u000b¢\u0006\u0002\b\u000f0\nø\u0001\u0000¢\u0006\u0004\b\u001d\u0010\u001aJ\u000f\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\b\u001f\u0010 R\u009b\u0001\u0010\u0010\u001a;\u00127\u00125\b\u0001\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\f\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u000b¢\u0006\u0002\b\u000f0\n2:\u0010!\u001a6\u00122\u00120\b\u0001\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\f\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u000b0\n8C@CX\u0082\u008e\u0002ø\u0001\u0000¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010\u001a\"\u0004\b%\u0010\u0018R\u0011\u0010'\u001a\u00020&8G¢\u0006\u0006\u001a\u0004\b'\u0010(R\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010)\u001a\u0004\b*\u0010+R\u001a\u0010\u0007\u001a\u00020\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010,\u001a\u0004\b-\u0010.R+\u00103\u001a\u00020&2\u0006\u0010!\u001a\u00020&8G@GX\u0087\u008e\u0002¢\u0006\u0012\n\u0004\b/\u0010#\u001a\u0004\b0\u0010(\"\u0004\b1\u00102R\u0011\u00107\u001a\u0002048G¢\u0006\u0006\u001a\u0004\b5\u00106\u0082\u0002\u0004\n\u0002\b\u0019"}, d2 = {"Lio/ktor/util/pipeline/PhaseContent;", "", "TSubject", "Call", "Lio/ktor/util/pipeline/PipelinePhase;", "phase", "Lio/ktor/util/pipeline/PipelinePhaseRelation;", "relation", "<init>", "(Lio/ktor/util/pipeline/PipelinePhase;Lio/ktor/util/pipeline/PipelinePhaseRelation;)V", "", "Lkotlin/Function3;", "Lio/ktor/util/pipeline/PipelineContext;", "Lkotlin/coroutines/Continuation;", "", "Lkotlin/ExtensionFunctionType;", "interceptors", "(Lio/ktor/util/pipeline/PipelinePhase;Lio/ktor/util/pipeline/PipelinePhaseRelation;Ljava/util/List;)V", "interceptor", "addInterceptor", "(Lkotlin/jvm/functions/Function3;)V", FirebaseAnalytics.Param.DESTINATION, "addTo", "(Lio/ktor/util/pipeline/PhaseContent;)V", "(Ljava/util/List;)V", "copiedInterceptors", "()Ljava/util/List;", "copyInterceptors", "()V", "sharedInterceptors", "", "toString", "()Ljava/lang/String;", "<set-?>", "interceptors$delegate", "Lkotlin/properties/ReadWriteProperty;", "getInterceptors", "setInterceptors", "", "isEmpty", "()Z", "Lio/ktor/util/pipeline/PipelinePhase;", "getPhase", "()Lio/ktor/util/pipeline/PipelinePhase;", "Lio/ktor/util/pipeline/PipelinePhaseRelation;", "getRelation", "()Lio/ktor/util/pipeline/PipelinePhaseRelation;", "shared$delegate", "getShared", "setShared", "(Z)V", "shared", "", "getSize", "()I", ContentDisposition.Parameters.Size, "Companion"}, k = 1, mv = {1, 4, 1})
public final class PhaseContent<TSubject, Call> {
    static final /* synthetic */ KProperty[] $$delegatedProperties = {Reflection.mutableProperty1(new MutablePropertyReference1Impl(PhaseContent.class, "interceptors", "getInterceptors()Ljava/util/List;", 0)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(PhaseContent.class, "shared", "getShared()Z", 0))};

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final List<Object> SharedArrayList = CollectionUtilsKt.sharedListOf(new Object[0]);

    /* JADX INFO: renamed from: interceptors$delegate, reason: from kotlin metadata */
    private final ReadWriteProperty interceptors;
    private final PipelinePhase phase;
    private final PipelinePhaseRelation relation;

    /* JADX INFO: renamed from: shared$delegate, reason: from kotlin metadata */
    private final ReadWriteProperty shared;

    public PhaseContent(PipelinePhase pipelinePhase, PipelinePhaseRelation pipelinePhaseRelation, final List<Function3<PipelineContext<TSubject, Call>, TSubject, Continuation<? super Unit>, Object>> list) {
        Intrinsics.checkNotNullParameter(pipelinePhase, "");
        Intrinsics.checkNotNullParameter(pipelinePhaseRelation, "");
        Intrinsics.checkNotNullParameter(list, "");
        this.phase = pipelinePhase;
        this.relation = pipelinePhaseRelation;
        this.interceptors = new ReadWriteProperty<Object, List<Function3<? super PipelineContext<TSubject, Call>, ? super TSubject, ? super Continuation<? super Unit>, ? extends Object>>>(list) { // from class: io.ktor.util.pipeline.PhaseContent$$special$$inlined$shared$1
            final /* synthetic */ Object $value;
            private List<Function3<? super PipelineContext<TSubject, Call>, ? super TSubject, ? super Continuation<? super Unit>, ? extends Object>> value;

            /* JADX WARN: Multi-variable type inference failed */
            {
                this.$value = list;
                this.value = list;
            }

            @Override // kotlin.properties.ReadWriteProperty
            public final void setValue(Object thisRef, KProperty<?> property, List<Function3<? super PipelineContext<TSubject, Call>, ? super TSubject, ? super Continuation<? super Unit>, ? extends Object>> value) {
                Intrinsics.checkNotNullParameter(thisRef, "");
                Intrinsics.checkNotNullParameter(property, "");
                this.value = value;
            }

            @Override // kotlin.properties.ReadWriteProperty, kotlin.properties.ReadOnlyProperty
            public final List<Function3<? super PipelineContext<TSubject, Call>, ? super TSubject, ? super Continuation<? super Unit>, ? extends Object>> getValue(Object thisRef, KProperty<?> property) {
                Intrinsics.checkNotNullParameter(thisRef, "");
                Intrinsics.checkNotNullParameter(property, "");
                return this.value;
            }
        };
        final Boolean bool = Boolean.TRUE;
        this.shared = new ReadWriteProperty<Object, Boolean>(bool) { // from class: io.ktor.util.pipeline.PhaseContent$$special$$inlined$shared$2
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
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public PhaseContent(PipelinePhase pipelinePhase, PipelinePhaseRelation pipelinePhaseRelation) {
        Intrinsics.checkNotNullParameter(pipelinePhase, "");
        Intrinsics.checkNotNullParameter(pipelinePhaseRelation, "");
        List<Object> list = SharedArrayList;
        if (list != null) {
            this(pipelinePhase, pipelinePhaseRelation, TypeIntrinsics.asMutableList(list));
            if (!list.isEmpty()) {
                throw new IllegalStateException("The shared empty array list has been modified".toString());
            }
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.collections.MutableList<io.ktor.util.pipeline.PipelineInterceptor<TSubject, Call> /* = suspend io.ktor.util.pipeline.PipelineContext<TSubject, Call>.(TSubject) -> kotlin.Unit */>");
    }

    public final boolean isEmpty() {
        return getInterceptors().isEmpty();
    }

    public final int getSize() {
        return getInterceptors().size();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void addInterceptor(Function3<? super PipelineContext<TSubject, Call>, ? super TSubject, ? super Continuation<? super Unit>, ? extends Object> interceptor) {
        Intrinsics.checkNotNullParameter(interceptor, "");
        if (getShared()) {
            copyInterceptors();
        }
        getInterceptors().add(interceptor);
    }

    public final void addTo(List<Function3<PipelineContext<TSubject, Call>, TSubject, Continuation<? super Unit>, Object>> destination) {
        Intrinsics.checkNotNullParameter(destination, "");
        List<Function3<PipelineContext<TSubject, Call>, TSubject, Continuation<? super Unit>, Object>> interceptors = getInterceptors();
        if (destination instanceof ArrayList) {
            ((ArrayList) destination).ensureCapacity(destination.size() + interceptors.size());
        }
        int size = interceptors.size();
        for (int i = 0; i < size; i++) {
            destination.add(interceptors.get(i));
        }
    }

    public final void addTo(PhaseContent<TSubject, Call> destination) {
        Intrinsics.checkNotNullParameter(destination, "");
        if (isEmpty()) {
            return;
        }
        if (destination.isEmpty()) {
            destination.setInterceptors(sharedInterceptors());
            destination.setShared(true);
        } else {
            if (destination.getShared()) {
                destination.copyInterceptors();
            }
            addTo(destination.getInterceptors());
        }
    }

    public final List<Function3<PipelineContext<TSubject, Call>, TSubject, Continuation<? super Unit>, Object>> sharedInterceptors() {
        setShared(true);
        return getInterceptors();
    }

    public final List<Function3<PipelineContext<TSubject, Call>, TSubject, Continuation<? super Unit>, Object>> copiedInterceptors() {
        List<Function3<PipelineContext<TSubject, Call>, TSubject, Continuation<? super Unit>, Object>> listSharedListOf = CollectionUtilsKt.sharedListOf(new Function3[0]);
        listSharedListOf.addAll(getInterceptors());
        return listSharedListOf;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Phase `");
        sb.append(this.phase.getName());
        sb.append("`, ");
        sb.append(getSize());
        sb.append(" handlers");
        return sb.toString();
    }

    private final void copyInterceptors() {
        setInterceptors(copiedInterceptors());
        setShared(false);
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001f\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00048\u0007¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b"}, d2 = {"Lio/ktor/util/pipeline/PhaseContent$Companion;", "", "<init>", "()V", "", "SharedArrayList", "Ljava/util/List;", "getSharedArrayList", "()Ljava/util/List;"}, k = 1, mv = {1, 4, 1})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final List<Object> getSharedArrayList() {
            return PhaseContent.SharedArrayList;
        }
    }

    public final void setShared(boolean z) {
        this.shared.setValue(this, $$delegatedProperties[1], Boolean.valueOf(z));
    }

    public final boolean getShared() {
        return ((Boolean) this.shared.getValue(this, $$delegatedProperties[1])).booleanValue();
    }

    public final PipelinePhaseRelation getRelation() {
        return this.relation;
    }

    public final PipelinePhase getPhase() {
        return this.phase;
    }

    private final void setInterceptors(List<Function3<PipelineContext<TSubject, Call>, TSubject, Continuation<? super Unit>, Object>> list) {
        this.interceptors.setValue(this, $$delegatedProperties[0], list);
    }

    private final List<Function3<PipelineContext<TSubject, Call>, TSubject, Continuation<? super Unit>, Object>> getInterceptors() {
        return (List) this.interceptors.getValue(this, $$delegatedProperties[0]);
    }
}

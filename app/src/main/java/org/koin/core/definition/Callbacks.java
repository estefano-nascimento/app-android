package org.koin.core.definition;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\b\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B-\u0012$\b\u0002\u0010\u0006\u001a\u001e\u0012\u0006\u0012\u0004\u0018\u00018\u0000\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003j\n\u0012\u0004\u0012\u00028\u0000\u0018\u0001`\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\n\u001a\u00020\t2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011R-\u0010\u0014\u001a\u001e\u0012\u0006\u0012\u0004\u0018\u00018\u0000\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003j\n\u0012\u0004\u0012\u00028\u0000\u0018\u0001`\u00058\u0007¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013"}, d2 = {"Lorg/koin/core/definition/Callbacks;", "T", "", "Lkotlin/Function1;", "", "Lorg/koin/core/definition/OnCloseCallback;", "p0", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "FlutterError", "Lkotlin/jvm/functions/Function1;", "IsEnabledMessage"}, k = 1, mv = {2, 2, 0})
public final /* data */ class Callbacks<T> {

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    public final Function1<T, Unit> IsEnabledMessage;

    /* JADX WARN: Multi-variable type inference failed */
    private Callbacks(Function1<? super T, Unit> function1) {
        this.IsEnabledMessage = function1;
    }

    public /* synthetic */ Callbacks(Function1 function1, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : function1);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Callbacks(IsEnabledMessage=");
        sb.append(this.IsEnabledMessage);
        sb.append(")");
        return sb.toString();
    }

    public final int hashCode() {
        Function1<T, Unit> function1 = this.IsEnabledMessage;
        if (function1 != null) {
            return function1.hashCode();
        }
        return 0;
    }

    public final boolean equals(Object p0) {
        if (this != p0) {
            return (p0 instanceof Callbacks) && Intrinsics.areEqual(this.IsEnabledMessage, ((Callbacks) p0).IsEnabledMessage);
        }
        return true;
    }

    public Callbacks() {
        this(null, 1, 0 == true ? 1 : 0);
    }
}

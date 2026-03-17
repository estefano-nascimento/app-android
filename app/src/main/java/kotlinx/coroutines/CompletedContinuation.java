package kotlinx.coroutines;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0082\b\u0018\u00002\u00020\u0001BR\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u001b\b\u0002\u0010\t\u001a\u0015\u0012\t\u0012\u00070\u0006¢\u0006\u0002\b\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u0005\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0001\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016R\u0013\u0010\u0019\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0013\u0010\u001c\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0013\u0010\u0017\u001a\u0004\u0018\u00010\u00018\u0006¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR$\u0010\u001f\u001a\u0015\u0012\t\u0012\u00070\u0006¢\u0006\u0002\b\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u00058\u0006¢\u0006\u0006\n\u0004\b\u0019\u0010\u001eR\u0013\u0010\u001a\u001a\u0004\u0018\u00010\u00018\u0006¢\u0006\u0006\n\u0004\b\u001f\u0010\u001d"}, d2 = {"Lkotlinx/coroutines/CompletedContinuation;", "", "p0", "Lkotlinx/coroutines/CancelHandler;", "p1", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "", "p2", "p3", "p4", "<init>", "(Ljava/lang/Object;Lkotlinx/coroutines/CancelHandler;Lkotlin/jvm/functions/Function1;Ljava/lang/Object;Ljava/lang/Throwable;)V", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "IsEnabledMessageCompanion", "Ljava/lang/Throwable;", "ColorUtilsCompanion", "ColorUtils", "Lkotlinx/coroutines/CancelHandler;", "FlutterError", "Ljava/lang/Object;", "Lkotlin/jvm/functions/Function1;", "IsEnabledMessage"}, k = 1, mv = {1, 8, 0}, xi = 48)
final /* data */ class CompletedContinuation {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    public final CancelHandler FlutterError;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    public final Function1<Throwable, Unit> IsEnabledMessage;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    public final Object IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    public final Object ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    public final Throwable ColorUtilsCompanion;

    /* JADX WARN: Multi-variable type inference failed */
    private CompletedContinuation(Object obj, CancelHandler cancelHandler, Function1<? super Throwable, Unit> function1, Object obj2, Throwable th) {
        this.ColorUtils = obj;
        this.FlutterError = cancelHandler;
        this.IsEnabledMessage = function1;
        this.IsEnabledMessageCompanion = obj2;
        this.ColorUtilsCompanion = th;
    }

    public /* synthetic */ CompletedContinuation(Object obj, CancelHandler cancelHandler, Function1 function1, Object obj2, Throwable th, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(obj, (i & 2) != 0 ? null : cancelHandler, (i & 4) != 0 ? null : function1, (i & 8) != 0 ? null : obj2, (i & 16) != 0 ? null : th);
    }

    public static /* synthetic */ CompletedContinuation FlutterError(CompletedContinuation completedContinuation, Object obj, CancelHandler cancelHandler, Function1 function1, Object obj2, Throwable th, int i) {
        if ((i & 1) != 0) {
            obj = completedContinuation.ColorUtils;
        }
        Object obj3 = obj;
        if ((i & 2) != 0) {
            cancelHandler = completedContinuation.FlutterError;
        }
        CancelHandler cancelHandler2 = cancelHandler;
        if ((i & 4) != 0) {
            function1 = completedContinuation.IsEnabledMessage;
        }
        Function1 function12 = function1;
        if ((i & 8) != 0) {
            obj2 = completedContinuation.IsEnabledMessageCompanion;
        }
        Object obj4 = obj2;
        if ((i & 16) != 0) {
            th = completedContinuation.ColorUtilsCompanion;
        }
        return new CompletedContinuation(obj3, cancelHandler2, function12, obj4, th);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CompletedContinuation(ColorUtils=");
        sb.append(this.ColorUtils);
        sb.append(", FlutterError=");
        sb.append(this.FlutterError);
        sb.append(", IsEnabledMessage=");
        sb.append(this.IsEnabledMessage);
        sb.append(", IsEnabledMessageCompanion=");
        sb.append(this.IsEnabledMessageCompanion);
        sb.append(", ColorUtilsCompanion=");
        sb.append(this.ColorUtilsCompanion);
        sb.append(')');
        return sb.toString();
    }

    public final int hashCode() {
        Object obj = this.ColorUtils;
        int iHashCode = obj == null ? 0 : obj.hashCode();
        CancelHandler cancelHandler = this.FlutterError;
        int iHashCode2 = cancelHandler == null ? 0 : cancelHandler.hashCode();
        Function1<Throwable, Unit> function1 = this.IsEnabledMessage;
        int iHashCode3 = function1 == null ? 0 : function1.hashCode();
        Object obj2 = this.IsEnabledMessageCompanion;
        int iHashCode4 = obj2 == null ? 0 : obj2.hashCode();
        Throwable th = this.ColorUtilsCompanion;
        return (((((((iHashCode * 31) + iHashCode2) * 31) + iHashCode3) * 31) + iHashCode4) * 31) + (th != null ? th.hashCode() : 0);
    }

    public final boolean equals(Object p0) {
        if (this == p0) {
            return true;
        }
        if (!(p0 instanceof CompletedContinuation)) {
            return false;
        }
        CompletedContinuation completedContinuation = (CompletedContinuation) p0;
        return Intrinsics.areEqual(this.ColorUtils, completedContinuation.ColorUtils) && Intrinsics.areEqual(this.FlutterError, completedContinuation.FlutterError) && Intrinsics.areEqual(this.IsEnabledMessage, completedContinuation.IsEnabledMessage) && Intrinsics.areEqual(this.IsEnabledMessageCompanion, completedContinuation.IsEnabledMessageCompanion) && Intrinsics.areEqual(this.ColorUtilsCompanion, completedContinuation.ColorUtilsCompanion);
    }
}

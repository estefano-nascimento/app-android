package kotlinx.coroutines.selects;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\u0095\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00127\u0010\t\u001a3\u0012\t\u0012\u00070\u0002¢\u0006\u0002\b\u0005\u0012\r\u0012\u000b\u0012\u0002\b\u00030\u0006¢\u0006\u0002\b\u0005\u0012\u000b\u0012\t\u0018\u00010\u0002¢\u0006\u0002\b\u0005\u0012\u0004\u0012\u00020\u00070\u0004j\u0002`\b\u0012K\b\u0002\u0010\r\u001aE\u0012\r\u0012\u000b\u0012\u0002\b\u00030\u0006¢\u0006\u0002\b\u0005\u0012\u000b\u0012\t\u0018\u00010\u0002¢\u0006\u0002\b\u0005\u0012\u000b\u0012\t\u0018\u00010\u0002¢\u0006\u0002\b\u0005\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00070\n\u0018\u00010\u0004j\u0004\u0018\u0001`\f¢\u0006\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0010\u001a\u00020\u00028\u0017X\u0096\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R]\u0010\u0016\u001aE\u0012\r\u0012\u000b\u0012\u0002\b\u00030\u0006¢\u0006\u0002\b\u0005\u0012\u000b\u0012\t\u0018\u00010\u0002¢\u0006\u0002\b\u0005\u0012\u000b\u0012\t\u0018\u00010\u0002¢\u0006\u0002\b\u0005\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00070\n\u0018\u00010\u0004j\u0004\u0018\u0001`\f8\u0017X\u0097\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017RK\u0010\u0012\u001a3\u0012\t\u0012\u00070\u0002¢\u0006\u0002\b\u0005\u0012\u000b\u0012\t\u0018\u00010\u0002¢\u0006\u0002\b\u0005\u0012\u000b\u0012\t\u0018\u00010\u0002¢\u0006\u0002\b\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0004j\u0002`\u00188\u0017X\u0097\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u0015\u001a\u0004\b\u0010\u0010\u0017RK\u0010\u0019\u001a3\u0012\t\u0012\u00070\u0002¢\u0006\u0002\b\u0005\u0012\r\u0012\u000b\u0012\u0002\b\u00030\u0006¢\u0006\u0002\b\u0005\u0012\u000b\u0012\t\u0018\u00010\u0002¢\u0006\u0002\b\u0005\u0012\u0004\u0012\u00020\u00070\u0004j\u0002`\b8\u0017X\u0097\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0015\u001a\u0004\b\u0014\u0010\u0017"}, d2 = {"Lkotlinx/coroutines/selects/SelectClause0Impl;", "Lkotlinx/coroutines/selects/SelectClause0;", "", "p0", "Lkotlin/Function3;", "Lkotlin/ParameterName;", "Lkotlinx/coroutines/selects/SelectInstance;", "", "Lkotlinx/coroutines/selects/RegistrationFunction;", "p1", "Lkotlin/Function1;", "", "Lkotlinx/coroutines/selects/OnCancellationConstructor;", "p2", "<init>", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;)V", "IsEnabledMessage", "Ljava/lang/Object;", "FlutterError", "()Ljava/lang/Object;", "ColorUtilsCompanion", "Lkotlin/jvm/functions/Function3;", "ColorUtils", "()Lkotlin/jvm/functions/Function3;", "Lkotlinx/coroutines/selects/ProcessResultFunction;", "IsEnabledMessageCompanion"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class SelectClause0Impl implements SelectClause0 {

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final Function3<SelectInstance<?>, Object, Object, Function1<Throwable, Unit>> ColorUtils;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final Function3<Object, SelectInstance<?>, Object, Unit> IsEnabledMessageCompanion;
    private final Object IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final Function3<Object, Object, Object, Object> FlutterError;

    /* JADX WARN: Multi-variable type inference failed */
    private SelectClause0Impl(Object obj, Function3<Object, ? super SelectInstance<?>, Object, Unit> function3, Function3<? super SelectInstance<?>, Object, Object, ? extends Function1<? super Throwable, Unit>> function32) {
        this.IsEnabledMessage = obj;
        this.IsEnabledMessageCompanion = function3;
        this.ColorUtils = function32;
        this.FlutterError = SelectKt.IsEnabledMessageCompanion;
    }

    public /* synthetic */ SelectClause0Impl(Object obj, Function3 function3, Function3 function32, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(obj, function3, (i & 4) != 0 ? null : function32);
    }

    @Override // kotlinx.coroutines.selects.SelectClause
    public final Function3<Object, SelectInstance<?>, Object, Unit> ColorUtilsCompanion() {
        return this.IsEnabledMessageCompanion;
    }

    @Override // kotlinx.coroutines.selects.SelectClause
    public final Function3<Object, Object, Object, Object> IsEnabledMessage() {
        return this.FlutterError;
    }

    @Override // kotlinx.coroutines.selects.SelectClause
    public final Function3<SelectInstance<?>, Object, Object, Function1<Throwable, Unit>> ColorUtils() {
        return this.ColorUtils;
    }

    @Override // kotlinx.coroutines.selects.SelectClause
    /* JADX INFO: renamed from: FlutterError, reason: from getter */
    public final Object getIsEnabledMessage() {
        return this.IsEnabledMessage;
    }
}

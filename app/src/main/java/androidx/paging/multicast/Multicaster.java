package androidx.paging.multicast;

import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002Bb\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\"\u0010\u000e\u001a\u001e\b\u0001\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u000b\u0012\b\b\u0002\u0010\u000f\u001a\u00020\tø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\u0011R!\u0010\u0017\u001a\b\u0012\u0004\u0012\u00028\u00000\u00128CX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R \u0010\u0015\u001a\b\u0012\u0004\u0012\u00028\u00000\u00078\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001b\u001a\u00020\t8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR3\u0010\u0013\u001a\u001e\b\u0001\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u000b8\u0002X\u0083\u0004ø\u0001\u0000¢\u0006\u0006\n\u0004\b\u0019\u0010\u001dR\u0014\u0010\u0019\u001a\u00020\t8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u001cR\u0014\u0010 \u001a\u00020\u00038\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00028\u00000\u00078\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b!\u0010\u0018\u0082\u0002\u0004\n\u0002\b\u0019"}, d2 = {"Landroidx/paging/multicast/Multicaster;", "T", "", "Lkotlinx/coroutines/CoroutineScope;", "p0", "", "p1", "Lkotlinx/coroutines/flow/Flow;", "p2", "", "p3", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "", "p4", "p5", "<init>", "(Lkotlinx/coroutines/CoroutineScope;ILkotlinx/coroutines/flow/Flow;ZLkotlin/jvm/functions/Function2;Z)V", "Landroidx/paging/multicast/ChannelManager;", "IsEnabledMessage", "Lkotlin/Lazy;", "IsEnabledMessageCompanion", "()Landroidx/paging/multicast/ChannelManager;", "ColorUtils", "Lkotlinx/coroutines/flow/Flow;", "FlutterError", "()Lkotlinx/coroutines/flow/Flow;", "ColorUtilsCompanion", "Z", "Lkotlin/jvm/functions/Function2;", "ToggleMessage", "Lkotlinx/coroutines/CoroutineScope;", "WakelockPlusApi", "Messages_gKt"}, k = 1, mv = {1, 4, 2})
public final class Multicaster<T> {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final boolean FlutterError;
    private final boolean ColorUtilsCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final Function2<T, Continuation<? super Unit>, Object> IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final Lazy ColorUtils;
    private final Flow<T> IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private final Flow<T> ToggleMessage;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private final CoroutineScope WakelockPlusApi;

    /* JADX WARN: Multi-variable type inference failed */
    private Multicaster(CoroutineScope coroutineScope, final int i, Flow<? extends T> flow, boolean z, Function2<? super T, ? super Continuation<? super Unit>, ? extends Object> function2, boolean z2) {
        Intrinsics.checkNotNullParameter(coroutineScope, "");
        Intrinsics.checkNotNullParameter(flow, "");
        Intrinsics.checkNotNullParameter(function2, "");
        this.WakelockPlusApi = coroutineScope;
        this.ToggleMessage = flow;
        this.FlutterError = z;
        this.IsEnabledMessage = function2;
        this.ColorUtilsCompanion = z2;
        this.ColorUtils = LazyKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) new Function0<ChannelManager<T>>() { // from class: androidx.paging.multicast.Multicaster$channelManager$2
            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: IsEnabledMessage, reason: merged with bridge method [inline-methods] */
            public final ChannelManager<T> invoke() {
                return new ChannelManager<>(this.IsEnabledMessageCompanion.WakelockPlusApi, i, this.IsEnabledMessageCompanion.FlutterError, this.IsEnabledMessageCompanion.IsEnabledMessage, this.IsEnabledMessageCompanion.ColorUtilsCompanion, this.IsEnabledMessageCompanion.ToggleMessage);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }
        });
        this.IsEnabledMessageCompanion = FlowKt.FlutterError(new Multicaster$flow$1(this, null));
    }

    public /* synthetic */ Multicaster(CoroutineScope coroutineScope, int i, Flow flow, boolean z, Function2 function2, boolean z2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(coroutineScope, (i2 & 2) != 0 ? 0 : i, flow, (i2 & 8) != 0 ? false : z, function2, (i2 & 32) != 0 ? false : z2);
    }

    public final Flow<T> FlutterError() {
        return this.IsEnabledMessageCompanion;
    }

    public final ChannelManager<T> IsEnabledMessageCompanion() {
        return (ChannelManager) this.ColorUtils.getValue();
    }
}

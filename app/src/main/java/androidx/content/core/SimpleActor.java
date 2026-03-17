package androidx.content.core;

import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelKt;
import kotlinx.coroutines.channels.ChannelResult;
import kotlinx.coroutines.channels.ClosedSendChannelException;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002Bh\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0014\u0010\b\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0012\u0004\u0012\u00020\u00070\u0005\u0012\u001a\u0010\n\u001a\u0016\u0012\u0004\u0012\u00028\u0000\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0012\u0004\u0012\u00020\u00070\t\u0012\"\u0010\f\u001a\u001e\b\u0001\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u00020\tø\u0001\u0000¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00028\u0000¢\u0006\u0004\b\u000f\u0010\u0010R3\u0010\u0013\u001a\u001e\b\u0001\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u00020\t8\u0002X\u0082\u0004ø\u0001\u0000¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u001a\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0015\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0018\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u001a\u0082\u0002\u0004\n\u0002\b\u0019"}, d2 = {"Landroidx/datastore/core/SimpleActor;", "T", "", "Lkotlinx/coroutines/CoroutineScope;", "p0", "Lkotlin/Function1;", "", "", "p1", "Lkotlin/Function2;", "p2", "Lkotlin/coroutines/Continuation;", "p3", "<init>", "(Lkotlinx/coroutines/CoroutineScope;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;)V", "FlutterError", "(Ljava/lang/Object;)V", "IsEnabledMessageCompanion", "Lkotlin/jvm/functions/Function2;", "IsEnabledMessage", "Lkotlinx/coroutines/channels/Channel;", "ColorUtilsCompanion", "Lkotlinx/coroutines/channels/Channel;", "Ljava/util/concurrent/atomic/AtomicInteger;", "ColorUtils", "Ljava/util/concurrent/atomic/AtomicInteger;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class SimpleActor<T> {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final AtomicInteger ColorUtilsCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final Channel<T> FlutterError;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final CoroutineScope ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final Function2<T, Continuation<? super Unit>, Object> IsEnabledMessage;

    /* JADX WARN: Multi-variable type inference failed */
    public SimpleActor(CoroutineScope coroutineScope, final Function1<? super Throwable, Unit> function1, final Function2<? super T, ? super Throwable, Unit> function2, Function2<? super T, ? super Continuation<? super Unit>, ? extends Object> function22) {
        Intrinsics.checkNotNullParameter(coroutineScope, "");
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(function2, "");
        Intrinsics.checkNotNullParameter(function22, "");
        this.ColorUtils = coroutineScope;
        this.IsEnabledMessage = function22;
        this.FlutterError = ChannelKt.ColorUtilsCompanion(Integer.MAX_VALUE, null, 6);
        this.ColorUtilsCompanion = new AtomicInteger(0);
        Job job = (Job) coroutineScope.getCoroutineContext().get(Job.FlutterError);
        if (job != null) {
            job.invokeOnCompletion(new Function1<Throwable, Unit>() { // from class: androidx.datastore.core.SimpleActor.1
                @Override // kotlin.jvm.functions.Function1
                public final /* synthetic */ Unit invoke(Throwable th) {
                    IsEnabledMessageCompanion(th);
                    return Unit.INSTANCE;
                }

                public final void IsEnabledMessageCompanion(Throwable th) {
                    Unit unit;
                    function1.invoke(th);
                    ((SimpleActor) this).FlutterError.ColorUtilsCompanion(th);
                    do {
                        Object objIsEnabledMessageCompanion = ChannelResult.IsEnabledMessageCompanion(((SimpleActor) this).FlutterError.ICustomTabsCallback());
                        if (objIsEnabledMessageCompanion == null) {
                            unit = null;
                        } else {
                            function2.invoke((T) objIsEnabledMessageCompanion, th);
                            unit = Unit.INSTANCE;
                        }
                    } while (unit != null);
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(1);
                }
            });
        }
    }

    public final void FlutterError(T p0) {
        Object objColorUtilsCompanion = this.FlutterError.ColorUtilsCompanion(p0);
        if (objColorUtilsCompanion instanceof ChannelResult.Closed) {
            Throwable thFlutterError = ChannelResult.FlutterError(objColorUtilsCompanion);
            if (thFlutterError != null) {
                throw thFlutterError;
            }
            throw new ClosedSendChannelException("Channel was closed normally");
        }
        if (!ChannelResult.WakelockPlusApi(objColorUtilsCompanion)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        if (this.ColorUtilsCompanion.getAndIncrement() == 0) {
            BuildersKt__Builders_commonKt.ColorUtilsCompanion$default(this.ColorUtils, null, null, new SimpleActor$offer$2(this, null), 3, null);
        }
    }
}

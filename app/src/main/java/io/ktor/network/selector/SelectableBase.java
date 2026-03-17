package io.ktor.network.selector;

import com.appsflyer.AppsFlyerProperties;
import java.nio.channels.SelectableChannel;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CancellableContinuation;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0010\u0018\u0000 \u001f2\u00020\u0001:\u0001\u001fB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\bJ\u001f\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0003\u001a\u00020\u00028\u0017X\u0097\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\"\u0010\u0014\u001a\u00020\u00138\u0017@\u0017X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u001a\u0010\u001b\u001a\u00020\u001a8\u0017X\u0097\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e"}, d2 = {"Lio/ktor/network/selector/SelectableBase;", "Lio/ktor/network/selector/Selectable;", "Ljava/nio/channels/SelectableChannel;", AppsFlyerProperties.CHANNEL, "<init>", "(Ljava/nio/channels/SelectableChannel;)V", "", "close", "()V", "dispose", "Lio/ktor/network/selector/SelectInterest;", "interest", "", "state", "interestOp", "(Lio/ktor/network/selector/SelectInterest;Z)V", "Ljava/nio/channels/SelectableChannel;", "getChannel", "()Ljava/nio/channels/SelectableChannel;", "", "interestedOps", "I", "getInterestedOps", "()I", "setInterestedOps", "(I)V", "Lio/ktor/network/selector/InterestSuspensionsMap;", "suspensions", "Lio/ktor/network/selector/InterestSuspensionsMap;", "getSuspensions", "()Lio/ktor/network/selector/InterestSuspensionsMap;", "Companion"}, k = 1, mv = {1, 4, 1})
public class SelectableBase implements Selectable {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final AtomicIntegerFieldUpdater<SelectableBase> InterestedOps;
    private final SelectableChannel channel;
    private volatile int interestedOps;
    private final InterestSuspensionsMap suspensions;

    public SelectableBase(SelectableChannel selectableChannel) {
        Intrinsics.checkNotNullParameter(selectableChannel, "");
        this.channel = selectableChannel;
        this.suspensions = new InterestSuspensionsMap();
    }

    @Override // io.ktor.network.selector.Selectable
    public void interestOp(SelectInterest interest, boolean state) {
        int interestedOps;
        Intrinsics.checkNotNullParameter(interest, "");
        int flag = interest.getFlag();
        do {
            interestedOps = getInterestedOps();
        } while (!InterestedOps.compareAndSet(this, interestedOps, state ? interestedOps | flag : (~flag) & interestedOps));
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        setInterestedOps(0);
        InterestSuspensionsMap suspensions = getSuspensions();
        for (SelectInterest selectInterest : SelectInterest.INSTANCE.getAllInterests()) {
            CancellableContinuation<Unit> cancellableContinuationRemoveSuspension = suspensions.removeSuspension(selectInterest);
            if (cancellableContinuationRemoveSuspension != null) {
                ClosedChannelCancellationException closedChannelCancellationException = new ClosedChannelCancellationException();
                Result.Companion companion = Result.INSTANCE;
                cancellableContinuationRemoveSuspension.resumeWith(Result.m1872constructorimpl(ResultKt.createFailure(closedChannelCancellationException)));
            }
        }
    }

    @Override // kotlinx.coroutines.DisposableHandle
    public void dispose() {
        close();
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R!\u0010\u0006\u001a\f\u0012\b\u0012\u0006*\u00020\u00050\u00050\u00048\u0007¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t"}, d2 = {"Lio/ktor/network/selector/SelectableBase$Companion;", "", "<init>", "()V", "Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;", "Lio/ktor/network/selector/SelectableBase;", "InterestedOps", "Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;", "getInterestedOps", "()Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;"}, k = 1, mv = {1, 4, 1})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final AtomicIntegerFieldUpdater<SelectableBase> getInterestedOps() {
            return SelectableBase.InterestedOps;
        }
    }

    static {
        AtomicIntegerFieldUpdater<SelectableBase> atomicIntegerFieldUpdaterNewUpdater = AtomicIntegerFieldUpdater.newUpdater(SelectableBase.class, "interestedOps");
        Intrinsics.checkNotNull(atomicIntegerFieldUpdaterNewUpdater);
        InterestedOps = atomicIntegerFieldUpdaterNewUpdater;
    }

    public void setInterestedOps(int i) {
        this.interestedOps = i;
    }

    @Override // io.ktor.network.selector.Selectable
    public InterestSuspensionsMap getSuspensions() {
        return this.suspensions;
    }

    @Override // io.ktor.network.selector.Selectable
    public int getInterestedOps() {
        return this.interestedOps;
    }

    @Override // io.ktor.network.selector.Selectable
    public SelectableChannel getChannel() {
        return this.channel;
    }
}

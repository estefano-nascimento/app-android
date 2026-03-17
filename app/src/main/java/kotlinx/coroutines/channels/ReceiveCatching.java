package kotlinx.coroutines.channels;

import kotlin.Metadata;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.Waiter;
import kotlinx.coroutines.internal.Segment;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u001e\u0012\u0012\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00040\u0003ø\u0001\u0000¢\u0006\u0004\b\u0006\u0010\u0007J$\u0010\f\u001a\u00020\u000b2\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\b2\u0006\u0010\n\u001a\u00020\tH\u0096\u0001¢\u0006\u0004\b\f\u0010\rR \u0010\u0010\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00040\u00038\u0006ø\u0001\u0000¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f\u0082\u0002\u0004\n\u0002\b\u0019"}, d2 = {"Lkotlinx/coroutines/channels/ReceiveCatching;", "E", "Lkotlinx/coroutines/Waiter;", "Lkotlinx/coroutines/CancellableContinuationImpl;", "Lkotlinx/coroutines/channels/ChannelResult;", "p0", "<init>", "(Lkotlinx/coroutines/CancellableContinuationImpl;)V", "Lkotlinx/coroutines/internal/Segment;", "", "p1", "", "IsEnabledMessageCompanion", "(Lkotlinx/coroutines/internal/Segment;I)V", "ColorUtils", "Lkotlinx/coroutines/CancellableContinuationImpl;", "IsEnabledMessage"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class ReceiveCatching<E> implements Waiter {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    public final CancellableContinuationImpl<ChannelResult<? extends E>> IsEnabledMessage;

    /* JADX WARN: Multi-variable type inference failed */
    public ReceiveCatching(CancellableContinuationImpl<? super ChannelResult<? extends E>> cancellableContinuationImpl) {
        this.IsEnabledMessage = cancellableContinuationImpl;
    }

    @Override // kotlinx.coroutines.Waiter
    public final void IsEnabledMessageCompanion(Segment<?> p0, int p1) {
        this.IsEnabledMessage.IsEnabledMessageCompanion(p0, p1);
    }
}

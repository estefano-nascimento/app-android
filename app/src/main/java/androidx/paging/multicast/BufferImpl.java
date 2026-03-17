package androidx.paging.multicast;

import androidx.paging.multicast.Buffer;
import androidx.paging.multicast.ChannelManager;
import java.util.ArrayDeque;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u001d\u0010\t\u001a\u00020\b2\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007H\u0016¢\u0006\u0004\b\t\u0010\nR&\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00070\u000b8\u0017X\u0096\u0004¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\f\u001a\u00020\u00038\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0010"}, d2 = {"Landroidx/paging/multicast/BufferImpl;", "T", "Landroidx/paging/multicast/Buffer;", "", "p0", "<init>", "(I)V", "Landroidx/paging/multicast/ChannelManager$Message$Dispatch$Value;", "", "IsEnabledMessageCompanion", "(Landroidx/paging/multicast/ChannelManager$Message$Dispatch$Value;)V", "Ljava/util/ArrayDeque;", "FlutterError", "Ljava/util/ArrayDeque;", "ColorUtilsCompanion", "()Ljava/util/ArrayDeque;", "I"}, k = 1, mv = {1, 4, 2})
final class BufferImpl<T> implements Buffer<T> {

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final ArrayDeque<ChannelManager.Message.Dispatch.Value<T>> IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final int FlutterError;

    public BufferImpl(int i) {
        this.FlutterError = i;
        this.IsEnabledMessageCompanion = new ArrayDeque<>(RangesKt.coerceAtMost(i, 10));
    }

    @Override // androidx.paging.multicast.Buffer
    public final boolean IsEnabledMessageCompanion() {
        return Buffer.DefaultImpls.IsEnabledMessageCompanion(this);
    }

    @Override // androidx.paging.multicast.Buffer
    public final void IsEnabledMessageCompanion(ChannelManager.Message.Dispatch.Value<T> p0) {
        Intrinsics.checkNotNullParameter(p0, "");
        while (IsEnabledMessage().size() >= this.FlutterError) {
            IsEnabledMessage().pollFirst();
        }
        IsEnabledMessage().offerLast(p0);
    }

    @Override // androidx.paging.multicast.Buffer
    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: merged with bridge method [inline-methods] */
    public final ArrayDeque<ChannelManager.Message.Dispatch.Value<T>> IsEnabledMessage() {
        return this.IsEnabledMessageCompanion;
    }
}

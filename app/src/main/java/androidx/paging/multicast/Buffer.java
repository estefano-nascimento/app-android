package androidx.paging.multicast;

import androidx.paging.multicast.ChannelManager;
import java.util.Collection;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u001e\n\u0002\b\u0003\bb\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002J\u001d\u0010\u0006\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003H&¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\u0006\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0006\u0010\tR \u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00030\n8'X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\f"}, d2 = {"Landroidx/paging/multicast/Buffer;", "T", "", "Landroidx/paging/multicast/ChannelManager$Message$Dispatch$Value;", "p0", "", "IsEnabledMessageCompanion", "(Landroidx/paging/multicast/ChannelManager$Message$Dispatch$Value;)V", "", "()Z", "", "IsEnabledMessage", "()Ljava/util/Collection;", "FlutterError"}, k = 1, mv = {1, 4, 2})
interface Buffer<T> {
    Collection<ChannelManager.Message.Dispatch.Value<T>> IsEnabledMessage();

    void IsEnabledMessageCompanion(ChannelManager.Message.Dispatch.Value<T> p0);

    boolean IsEnabledMessageCompanion();

    @Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 4, 2})
    public static final class DefaultImpls {
        public static <T> boolean IsEnabledMessageCompanion(Buffer<T> buffer) {
            return buffer.IsEnabledMessage().isEmpty();
        }
    }
}

package kotlinx.coroutines.channels;

import kotlin.Metadata;
import kotlinx.coroutines.channels.Channel;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0000"}, d2 = {}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class ChannelKt {
    public static /* synthetic */ Channel ColorUtilsCompanion(int i, BufferOverflow bufferOverflow, int i2) {
        ConflatedBufferedChannel conflatedBufferedChannel;
        ConflatedBufferedChannel conflatedBufferedChannel2;
        if ((i2 & 1) != 0) {
            i = 0;
        }
        if ((i2 & 2) != 0) {
            bufferOverflow = BufferOverflow.SUSPEND;
        }
        if (i == -2) {
            if (bufferOverflow == BufferOverflow.SUSPEND) {
                Channel.Companion companion = Channel.INSTANCE;
                conflatedBufferedChannel = new BufferedChannel(Channel.Companion.FlutterError(), null);
            } else {
                conflatedBufferedChannel = new ConflatedBufferedChannel(1, bufferOverflow, null);
            }
            return conflatedBufferedChannel;
        }
        if (i == -1) {
            if (bufferOverflow != BufferOverflow.SUSPEND) {
                throw new IllegalArgumentException("CONFLATED capacity cannot be used with non-default onBufferOverflow".toString());
            }
            return new ConflatedBufferedChannel(1, BufferOverflow.DROP_OLDEST, null);
        }
        if (i != 0) {
            if (i == Integer.MAX_VALUE) {
                return new BufferedChannel(Integer.MAX_VALUE, null);
            }
            return bufferOverflow == BufferOverflow.SUSPEND ? new BufferedChannel(i, null) : new ConflatedBufferedChannel(i, bufferOverflow, null);
        }
        if (bufferOverflow == BufferOverflow.SUSPEND) {
            conflatedBufferedChannel2 = new BufferedChannel(0, null);
        } else {
            conflatedBufferedChannel2 = new ConflatedBufferedChannel(1, bufferOverflow, null);
        }
        return conflatedBufferedChannel2;
    }
}

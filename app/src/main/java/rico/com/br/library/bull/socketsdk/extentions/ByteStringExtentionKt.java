package rico.com.br.library.bull.socketsdk.extentions;

import kotlin.Metadata;
import okio.ByteString;
import rico.com.br.library.bull.socketsdk.protoenum.MessageType;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lokio/ByteString;", "Lrico/com/br/library/bull/socketsdk/protoenum/MessageType;", "IsEnabledMessage", "(Lokio/ByteString;)Lrico/com/br/library/bull/socketsdk/protoenum/MessageType;"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class ByteStringExtentionKt {
    public static final MessageType IsEnabledMessage(ByteString byteString) {
        if (byteString != null) {
            try {
                if (byteString.ColorUtilsCompanion() > 0) {
                    MessageType.Companion companion = MessageType.INSTANCE;
                    MessageType messageTypeColorUtils = MessageType.Companion.ColorUtils(byteString.ColorUtils(0));
                    if (messageTypeColorUtils != null) {
                        return messageTypeColorUtils;
                    }
                } else {
                    throw new Exception("EMPTY_DATA");
                }
            } catch (Exception unused) {
                return MessageType.MediaBrowserCompatMediaItem;
            }
        }
        return MessageType.MediaBrowserCompatMediaItem;
    }
}

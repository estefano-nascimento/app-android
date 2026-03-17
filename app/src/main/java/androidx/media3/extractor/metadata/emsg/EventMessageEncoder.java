package androidx.media3.extractor.metadata.emsg;

import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.IOException;

/* JADX INFO: loaded from: classes6.dex */
public final class EventMessageEncoder {
    private final DataOutputStream ColorUtils;
    private final ByteArrayOutputStream ColorUtilsCompanion;

    public EventMessageEncoder() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(512);
        this.ColorUtilsCompanion = byteArrayOutputStream;
        this.ColorUtils = new DataOutputStream(byteArrayOutputStream);
    }

    public final byte[] IsEnabledMessage(EventMessage eventMessage) {
        this.ColorUtilsCompanion.reset();
        try {
            DataOutputStream dataOutputStream = this.ColorUtils;
            dataOutputStream.writeBytes(eventMessage.schemeIdUri);
            dataOutputStream.writeByte(0);
            String str = eventMessage.value != null ? eventMessage.value : "";
            DataOutputStream dataOutputStream2 = this.ColorUtils;
            dataOutputStream2.writeBytes(str);
            dataOutputStream2.writeByte(0);
            this.ColorUtils.writeLong(eventMessage.durationMs);
            this.ColorUtils.writeLong(eventMessage.id);
            this.ColorUtils.write(eventMessage.messageData);
            this.ColorUtils.flush();
            return this.ColorUtilsCompanion.toByteArray();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}

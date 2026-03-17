package org.apache.commons.codec.language;

import org.apache.commons.codec.EncoderException;
import org.apache.commons.codec.StringEncoder;

/* JADX INFO: loaded from: classes11.dex */
@Deprecated
public class Caverphone implements StringEncoder {
    private final Caverphone2 IsEnabledMessage = new Caverphone2();

    @Override // org.apache.commons.codec.Encoder
    public final Object IsEnabledMessageCompanion(Object obj) throws EncoderException {
        if (!(obj instanceof String)) {
            throw new EncoderException("Parameter supplied to Caverphone encode is not of type java.lang.String");
        }
        return this.IsEnabledMessage.IsEnabledMessage((String) obj);
    }

    @Override // org.apache.commons.codec.StringEncoder
    public final String IsEnabledMessage(String str) {
        return this.IsEnabledMessage.IsEnabledMessage(str);
    }
}

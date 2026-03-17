package org.apache.commons.codec.language.bm;

import org.apache.commons.codec.EncoderException;
import org.apache.commons.codec.StringEncoder;

/* JADX INFO: loaded from: classes11.dex */
public class BeiderMorseEncoder implements StringEncoder {
    private PhoneticEngine IsEnabledMessage = new PhoneticEngine(NameType.GENERIC, RuleType.APPROX);

    @Override // org.apache.commons.codec.Encoder
    public final Object IsEnabledMessageCompanion(Object obj) throws EncoderException {
        if (!(obj instanceof String)) {
            throw new EncoderException("BeiderMorseEncoder encode parameter is not of type String");
        }
        return IsEnabledMessage((String) obj);
    }

    @Override // org.apache.commons.codec.StringEncoder
    public final String IsEnabledMessage(String str) throws EncoderException {
        if (str == null) {
            return null;
        }
        PhoneticEngine phoneticEngine = this.IsEnabledMessage;
        return phoneticEngine.IsEnabledMessageCompanion(str, phoneticEngine.IsEnabledMessage.ColorUtils(str));
    }
}

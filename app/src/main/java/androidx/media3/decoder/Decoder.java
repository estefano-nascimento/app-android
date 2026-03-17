package androidx.media3.decoder;

import androidx.media3.decoder.DecoderException;

/* JADX INFO: loaded from: classes6.dex */
public interface Decoder<I, O, E extends DecoderException> {
    O ColorUtils() throws DecoderException;

    void FlutterError();

    void FlutterError(long j);

    void IsEnabledMessage();

    I IsEnabledMessageCompanion() throws DecoderException;

    void IsEnabledMessageCompanion(I i) throws DecoderException;
}

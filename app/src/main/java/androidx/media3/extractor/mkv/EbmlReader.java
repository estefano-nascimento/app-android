package androidx.media3.extractor.mkv;

import androidx.media3.extractor.ExtractorInput;
import java.io.IOException;

/* JADX INFO: loaded from: classes6.dex */
interface EbmlReader {
    boolean IsEnabledMessage(ExtractorInput extractorInput) throws IOException;

    void IsEnabledMessageCompanion();

    void IsEnabledMessageCompanion(EbmlProcessor ebmlProcessor);
}

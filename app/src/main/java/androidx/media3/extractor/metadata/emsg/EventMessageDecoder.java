package androidx.media3.extractor.metadata.emsg;

import androidx.media3.common.Metadata;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.extractor.metadata.MetadataInputBuffer;
import androidx.media3.extractor.metadata.SimpleMetadataDecoder;
import java.nio.ByteBuffer;
import java.util.Arrays;

/* JADX INFO: loaded from: classes6.dex */
public final class EventMessageDecoder extends SimpleMetadataDecoder {
    @Override // androidx.media3.extractor.metadata.SimpleMetadataDecoder
    public final Metadata FlutterError(MetadataInputBuffer metadataInputBuffer, ByteBuffer byteBuffer) {
        return new Metadata(FlutterError(new ParsableByteArray(byteBuffer.array(), byteBuffer.limit())));
    }

    public static EventMessage FlutterError(ParsableByteArray parsableByteArray) {
        return new EventMessage((String) Assertions.FlutterError(parsableByteArray.WakelockPlusApiCompanioncodec2()), (String) Assertions.FlutterError(parsableByteArray.WakelockPlusApiCompanioncodec2()), parsableByteArray.WakelockPlusApi(), parsableByteArray.WakelockPlusApi(), Arrays.copyOfRange(parsableByteArray.IsEnabledMessage, parsableByteArray.ColorUtils, parsableByteArray.ColorUtilsCompanion));
    }
}

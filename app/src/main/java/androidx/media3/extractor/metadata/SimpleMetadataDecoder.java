package androidx.media3.extractor.metadata;

import androidx.media3.common.Metadata;
import androidx.media3.common.util.Assertions;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes6.dex */
public abstract class SimpleMetadataDecoder implements MetadataDecoder {
    protected abstract Metadata FlutterError(MetadataInputBuffer metadataInputBuffer, ByteBuffer byteBuffer);

    @Override // androidx.media3.extractor.metadata.MetadataDecoder
    public final Metadata ColorUtilsCompanion(MetadataInputBuffer metadataInputBuffer) {
        ByteBuffer byteBuffer = (ByteBuffer) Assertions.FlutterError(metadataInputBuffer.IsEnabledMessageCompanion);
        Assertions.ColorUtilsCompanion(byteBuffer.position() == 0 && byteBuffer.hasArray() && byteBuffer.arrayOffset() == 0);
        return FlutterError(metadataInputBuffer, byteBuffer);
    }
}

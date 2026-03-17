package androidx.media3.extractor.metadata.scte35;

import androidx.media3.common.Metadata;
import androidx.media3.common.util.ParsableBitArray;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.TimestampAdjuster;
import androidx.media3.extractor.metadata.MetadataInputBuffer;
import androidx.media3.extractor.metadata.SimpleMetadataDecoder;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes6.dex */
public final class SpliceInfoDecoder extends SimpleMetadataDecoder {
    private TimestampAdjuster FlutterError;
    private final ParsableByteArray IsEnabledMessageCompanion = new ParsableByteArray();
    private final ParsableBitArray ColorUtilsCompanion = new ParsableBitArray();

    @Override // androidx.media3.extractor.metadata.SimpleMetadataDecoder
    public final Metadata FlutterError(MetadataInputBuffer metadataInputBuffer, ByteBuffer byteBuffer) {
        Metadata.Entry spliceNullCommand;
        if (this.FlutterError == null || metadataInputBuffer.WakelockPlusApi != this.FlutterError.ColorUtils()) {
            TimestampAdjuster timestampAdjuster = new TimestampAdjuster(metadataInputBuffer.ToggleMessage);
            this.FlutterError = timestampAdjuster;
            timestampAdjuster.IsEnabledMessage(metadataInputBuffer.ToggleMessage - metadataInputBuffer.WakelockPlusApi);
        }
        byte[] bArrArray = byteBuffer.array();
        int iLimit = byteBuffer.limit();
        ParsableByteArray parsableByteArray = this.IsEnabledMessageCompanion;
        parsableByteArray.IsEnabledMessage = bArrArray;
        parsableByteArray.ColorUtilsCompanion = iLimit;
        parsableByteArray.ColorUtils = 0;
        ParsableBitArray parsableBitArray = this.ColorUtilsCompanion;
        parsableBitArray.ColorUtils = bArrArray;
        parsableBitArray.FlutterError = 0;
        parsableBitArray.IsEnabledMessage = 0;
        parsableBitArray.ColorUtilsCompanion = iLimit;
        this.ColorUtilsCompanion.ColorUtils(39);
        long jIsEnabledMessage = (((long) this.ColorUtilsCompanion.IsEnabledMessage(1)) << 32) | ((long) this.ColorUtilsCompanion.IsEnabledMessage(32));
        this.ColorUtilsCompanion.ColorUtils(20);
        int iIsEnabledMessage = this.ColorUtilsCompanion.IsEnabledMessage(12);
        int iIsEnabledMessage2 = this.ColorUtilsCompanion.IsEnabledMessage(8);
        this.IsEnabledMessageCompanion.IsEnabledMessageCompanion(14);
        if (iIsEnabledMessage2 == 0) {
            spliceNullCommand = new SpliceNullCommand();
        } else if (iIsEnabledMessage2 == 255) {
            spliceNullCommand = PrivateCommand.ColorUtilsCompanion(this.IsEnabledMessageCompanion, iIsEnabledMessage, jIsEnabledMessage);
        } else if (iIsEnabledMessage2 == 4) {
            spliceNullCommand = SpliceScheduleCommand.FlutterError(this.IsEnabledMessageCompanion);
        } else if (iIsEnabledMessage2 == 5) {
            spliceNullCommand = SpliceInsertCommand.IsEnabledMessageCompanion(this.IsEnabledMessageCompanion, jIsEnabledMessage, this.FlutterError);
        } else {
            spliceNullCommand = iIsEnabledMessage2 != 6 ? null : TimeSignalCommand.FlutterError(this.IsEnabledMessageCompanion, jIsEnabledMessage, this.FlutterError);
        }
        return spliceNullCommand == null ? new Metadata(new Metadata.Entry[0]) : new Metadata(spliceNullCommand);
    }
}

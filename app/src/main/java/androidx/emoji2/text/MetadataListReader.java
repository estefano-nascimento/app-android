package androidx.emoji2.text;

import androidx.emoji2.text.flatbuffer.MetadataList;
import io.flutter.embedding.android.KeyboardMap;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import kotlin.UShort;

/* JADX INFO: loaded from: classes6.dex */
class MetadataListReader {

    interface OpenTypeReader {
        long ColorUtils() throws IOException;

        long ColorUtilsCompanion();

        int FlutterError() throws IOException;

        int IsEnabledMessage() throws IOException;

        void IsEnabledMessageCompanion(int i) throws IOException;
    }

    static int IsEnabledMessage(short s) {
        return s & UShort.MAX_VALUE;
    }

    static long IsEnabledMessageCompanion(int i) {
        return ((long) i) & KeyboardMap.kValueMask;
    }

    static MetadataList ColorUtils(ByteBuffer byteBuffer) throws IOException {
        long jColorUtils;
        ByteBuffer byteBufferDuplicate = byteBuffer.duplicate();
        ByteBufferReader byteBufferReader = new ByteBufferReader(byteBufferDuplicate);
        byteBufferReader.IsEnabledMessageCompanion(4);
        int iFlutterError = byteBufferReader.FlutterError();
        if (iFlutterError > 100) {
            throw new IOException("Cannot read metadata.");
        }
        byteBufferReader.IsEnabledMessageCompanion(6);
        int i = 0;
        while (true) {
            if (i >= iFlutterError) {
                jColorUtils = -1;
                break;
            }
            int iIsEnabledMessage = byteBufferReader.IsEnabledMessage();
            byteBufferReader.IsEnabledMessageCompanion(4);
            jColorUtils = byteBufferReader.ColorUtils();
            byteBufferReader.IsEnabledMessageCompanion(4);
            if (1835365473 == iIsEnabledMessage) {
                break;
            }
            i++;
        }
        if (jColorUtils != -1) {
            byteBufferReader.IsEnabledMessageCompanion((int) (jColorUtils - byteBufferReader.ColorUtilsCompanion()));
            byteBufferReader.IsEnabledMessageCompanion(12);
            long jColorUtils2 = byteBufferReader.ColorUtils();
            for (int i2 = 0; i2 < jColorUtils2; i2++) {
                int iIsEnabledMessage2 = byteBufferReader.IsEnabledMessage();
                long jColorUtils3 = byteBufferReader.ColorUtils();
                long jColorUtils4 = byteBufferReader.ColorUtils();
                if (1164798569 == iIsEnabledMessage2 || 1701669481 == iIsEnabledMessage2) {
                    byteBufferDuplicate.position((int) new OffsetInfo(jColorUtils3 + jColorUtils, jColorUtils4).ColorUtilsCompanion);
                    return MetadataList.FlutterError(byteBufferDuplicate);
                }
            }
        }
        throw new IOException("Cannot read metadata.");
    }

    static class OffsetInfo {
        final long ColorUtilsCompanion;
        private final long IsEnabledMessageCompanion;

        OffsetInfo(long j, long j2) {
            this.ColorUtilsCompanion = j;
            this.IsEnabledMessageCompanion = j2;
        }
    }

    static class InputStreamOpenTypeReader implements OpenTypeReader {
        private final ByteBuffer ColorUtils;
        private long ColorUtilsCompanion;
        private final byte[] IsEnabledMessage;
        private final InputStream IsEnabledMessageCompanion;

        @Override // androidx.emoji2.text.MetadataListReader.OpenTypeReader
        public final int FlutterError() throws IOException {
            this.ColorUtils.position(0);
            ColorUtilsCompanion(2);
            return MetadataListReader.IsEnabledMessage(this.ColorUtils.getShort());
        }

        @Override // androidx.emoji2.text.MetadataListReader.OpenTypeReader
        public final long ColorUtils() throws IOException {
            this.ColorUtils.position(0);
            ColorUtilsCompanion(4);
            return MetadataListReader.IsEnabledMessageCompanion(this.ColorUtils.getInt());
        }

        @Override // androidx.emoji2.text.MetadataListReader.OpenTypeReader
        public final int IsEnabledMessage() throws IOException {
            this.ColorUtils.position(0);
            ColorUtilsCompanion(4);
            return this.ColorUtils.getInt();
        }

        @Override // androidx.emoji2.text.MetadataListReader.OpenTypeReader
        public final void IsEnabledMessageCompanion(int i) throws IOException {
            while (i > 0) {
                int iSkip = (int) this.IsEnabledMessageCompanion.skip(i);
                if (iSkip <= 0) {
                    throw new IOException("Skip didn't move at least 1 byte forward");
                }
                i -= iSkip;
                this.ColorUtilsCompanion += (long) iSkip;
            }
        }

        private void ColorUtilsCompanion(int i) throws IOException {
            if (this.IsEnabledMessageCompanion.read(this.IsEnabledMessage, 0, i) != i) {
                throw new IOException("read failed");
            }
            this.ColorUtilsCompanion += (long) i;
        }

        @Override // androidx.emoji2.text.MetadataListReader.OpenTypeReader
        public final long ColorUtilsCompanion() {
            return this.ColorUtilsCompanion;
        }
    }

    static class ByteBufferReader implements OpenTypeReader {
        private final ByteBuffer IsEnabledMessage;

        ByteBufferReader(ByteBuffer byteBuffer) {
            this.IsEnabledMessage = byteBuffer;
            byteBuffer.order(ByteOrder.BIG_ENDIAN);
        }

        @Override // androidx.emoji2.text.MetadataListReader.OpenTypeReader
        public final int FlutterError() throws IOException {
            return MetadataListReader.IsEnabledMessage(this.IsEnabledMessage.getShort());
        }

        @Override // androidx.emoji2.text.MetadataListReader.OpenTypeReader
        public final long ColorUtils() throws IOException {
            return MetadataListReader.IsEnabledMessageCompanion(this.IsEnabledMessage.getInt());
        }

        @Override // androidx.emoji2.text.MetadataListReader.OpenTypeReader
        public final int IsEnabledMessage() throws IOException {
            return this.IsEnabledMessage.getInt();
        }

        @Override // androidx.emoji2.text.MetadataListReader.OpenTypeReader
        public final void IsEnabledMessageCompanion(int i) throws IOException {
            ByteBuffer byteBuffer = this.IsEnabledMessage;
            byteBuffer.position(byteBuffer.position() + i);
        }

        @Override // androidx.emoji2.text.MetadataListReader.OpenTypeReader
        public final long ColorUtilsCompanion() {
            return this.IsEnabledMessage.position();
        }
    }

    private MetadataListReader() {
    }
}

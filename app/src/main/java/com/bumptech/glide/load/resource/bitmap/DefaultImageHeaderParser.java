package com.bumptech.glide.load.resource.bitmap;

import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.engine.bitmap_recycle.ArrayPool;
import com.bumptech.glide.util.Preconditions;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes4.dex */
public final class DefaultImageHeaderParser implements ImageHeaderParser {
    static final byte[] FlutterError = "Exif\u0000\u0000".getBytes(Charset.forName("UTF-8"));
    private static final int[] ColorUtils = {0, 1, 1, 2, 4, 8, 1, 1, 2, 4, 8, 4, 8};

    @Override // com.bumptech.glide.load.ImageHeaderParser
    public final ImageHeaderParser.ImageType ColorUtils(InputStream inputStream) throws IOException {
        return IsEnabledMessage(new StreamReader((InputStream) Preconditions.IsEnabledMessage(inputStream)));
    }

    @Override // com.bumptech.glide.load.ImageHeaderParser
    public final ImageHeaderParser.ImageType ColorUtils(ByteBuffer byteBuffer) throws IOException {
        return IsEnabledMessage(new ByteBufferReader((ByteBuffer) Preconditions.IsEnabledMessage(byteBuffer)));
    }

    @Override // com.bumptech.glide.load.ImageHeaderParser
    public final int ColorUtils(InputStream inputStream, ArrayPool arrayPool) throws IOException {
        return FlutterError(new StreamReader((InputStream) Preconditions.IsEnabledMessage(inputStream)), (ArrayPool) Preconditions.IsEnabledMessage(arrayPool));
    }

    private static ImageHeaderParser.ImageType IsEnabledMessage(Reader reader) throws IOException {
        try {
            int iIsEnabledMessage = reader.IsEnabledMessage();
            if (iIsEnabledMessage == 65496) {
                return ImageHeaderParser.ImageType.JPEG;
            }
            int iFlutterError = (iIsEnabledMessage << 8) | reader.FlutterError();
            if (iFlutterError == 4671814) {
                return ImageHeaderParser.ImageType.GIF;
            }
            int iFlutterError2 = (iFlutterError << 8) | reader.FlutterError();
            if (iFlutterError2 == -1991225785) {
                reader.ColorUtils(21L);
                try {
                    return reader.FlutterError() >= 3 ? ImageHeaderParser.ImageType.PNG_A : ImageHeaderParser.ImageType.PNG;
                } catch (Reader.EndOfFileException unused) {
                    return ImageHeaderParser.ImageType.PNG;
                }
            }
            if (iFlutterError2 != 1380533830) {
                return ImageHeaderParser.ImageType.UNKNOWN;
            }
            reader.ColorUtils(4L);
            if (((reader.IsEnabledMessage() << 16) | reader.IsEnabledMessage()) != 1464156752) {
                return ImageHeaderParser.ImageType.UNKNOWN;
            }
            int iIsEnabledMessage2 = (reader.IsEnabledMessage() << 16) | reader.IsEnabledMessage();
            if ((iIsEnabledMessage2 & (-256)) != 1448097792) {
                return ImageHeaderParser.ImageType.UNKNOWN;
            }
            int i = iIsEnabledMessage2 & 255;
            if (i == 88) {
                reader.ColorUtils(4L);
                return (reader.FlutterError() & 16) != 0 ? ImageHeaderParser.ImageType.WEBP_A : ImageHeaderParser.ImageType.WEBP;
            }
            if (i == 76) {
                reader.ColorUtils(4L);
                return (reader.FlutterError() & 8) != 0 ? ImageHeaderParser.ImageType.WEBP_A : ImageHeaderParser.ImageType.WEBP;
            }
            return ImageHeaderParser.ImageType.WEBP;
        } catch (Reader.EndOfFileException unused2) {
            return ImageHeaderParser.ImageType.UNKNOWN;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:90:0x0139, code lost:
    
        if ((r6.IsEnabledMessageCompanion.remaining() - r7) < 2) goto L94;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x013b, code lost:
    
        r14 = r6.IsEnabledMessageCompanion.getShort(r7);
     */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0146 A[EDGE_INSN: B:39:0x006b->B:94:0x0146 BREAK  A[LOOP:1: B:35:0x0060->B:40:0x006d], EDGE_INSN: B:114:0x0146->B:94:0x0146 BREAK  A[LOOP:2: B:59:0x00c1->B:93:0x0142]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private int FlutterError(com.bumptech.glide.load.resource.bitmap.DefaultImageHeaderParser.Reader r14, com.bumptech.glide.load.engine.bitmap_recycle.ArrayPool r15) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 337
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.resource.bitmap.DefaultImageHeaderParser.FlutterError(com.bumptech.glide.load.resource.bitmap.DefaultImageHeaderParser$Reader, com.bumptech.glide.load.engine.bitmap_recycle.ArrayPool):int");
    }

    static final class RandomAccessReader {
        final ByteBuffer IsEnabledMessageCompanion;

        RandomAccessReader(byte[] bArr, int i) {
            this.IsEnabledMessageCompanion = (ByteBuffer) ByteBuffer.wrap(bArr).order(ByteOrder.BIG_ENDIAN).limit(i);
        }
    }

    interface Reader {
        long ColorUtils(long j) throws IOException;

        short FlutterError() throws IOException;

        int IsEnabledMessage() throws IOException;

        int IsEnabledMessageCompanion(byte[] bArr, int i) throws IOException;

        public static final class EndOfFileException extends IOException {
            EndOfFileException() {
                super("Unexpectedly reached end of a file");
            }
        }
    }

    static final class ByteBufferReader implements Reader {
        private final ByteBuffer ColorUtilsCompanion;

        ByteBufferReader(ByteBuffer byteBuffer) {
            this.ColorUtilsCompanion = byteBuffer;
            byteBuffer.order(ByteOrder.BIG_ENDIAN);
        }

        @Override // com.bumptech.glide.load.resource.bitmap.DefaultImageHeaderParser.Reader
        public final short FlutterError() throws Reader.EndOfFileException {
            if (this.ColorUtilsCompanion.remaining() <= 0) {
                throw new Reader.EndOfFileException();
            }
            return (short) (this.ColorUtilsCompanion.get() & 255);
        }

        @Override // com.bumptech.glide.load.resource.bitmap.DefaultImageHeaderParser.Reader
        public final int IsEnabledMessage() throws Reader.EndOfFileException {
            if (this.ColorUtilsCompanion.remaining() <= 0) {
                throw new Reader.EndOfFileException();
            }
            int i = ((short) (this.ColorUtilsCompanion.get() & 255)) << 8;
            if (this.ColorUtilsCompanion.remaining() <= 0) {
                throw new Reader.EndOfFileException();
            }
            return i | ((short) (this.ColorUtilsCompanion.get() & 255));
        }

        @Override // com.bumptech.glide.load.resource.bitmap.DefaultImageHeaderParser.Reader
        public final int IsEnabledMessageCompanion(byte[] bArr, int i) {
            int iMin = Math.min(i, this.ColorUtilsCompanion.remaining());
            if (iMin == 0) {
                return -1;
            }
            this.ColorUtilsCompanion.get(bArr, 0, iMin);
            return iMin;
        }

        @Override // com.bumptech.glide.load.resource.bitmap.DefaultImageHeaderParser.Reader
        public final long ColorUtils(long j) {
            int iMin = (int) Math.min(this.ColorUtilsCompanion.remaining(), j);
            ByteBuffer byteBuffer = this.ColorUtilsCompanion;
            byteBuffer.position(byteBuffer.position() + iMin);
            return iMin;
        }
    }

    static final class StreamReader implements Reader {
        private final InputStream IsEnabledMessage;

        StreamReader(InputStream inputStream) {
            this.IsEnabledMessage = inputStream;
        }

        @Override // com.bumptech.glide.load.resource.bitmap.DefaultImageHeaderParser.Reader
        public final short FlutterError() throws IOException {
            int i = this.IsEnabledMessage.read();
            if (i != -1) {
                return (short) i;
            }
            throw new Reader.EndOfFileException();
        }

        @Override // com.bumptech.glide.load.resource.bitmap.DefaultImageHeaderParser.Reader
        public final int IsEnabledMessage() throws IOException {
            int i = this.IsEnabledMessage.read();
            if (i == -1) {
                throw new Reader.EndOfFileException();
            }
            int i2 = ((short) i) << 8;
            int i3 = this.IsEnabledMessage.read();
            if (i3 != -1) {
                return i2 | ((short) i3);
            }
            throw new Reader.EndOfFileException();
        }

        @Override // com.bumptech.glide.load.resource.bitmap.DefaultImageHeaderParser.Reader
        public final int IsEnabledMessageCompanion(byte[] bArr, int i) throws IOException {
            int i2 = 0;
            int i3 = 0;
            while (i3 < i && (i2 = this.IsEnabledMessage.read(bArr, i3, i - i3)) != -1) {
                i3 += i2;
            }
            if (i3 == 0 && i2 == -1) {
                throw new Reader.EndOfFileException();
            }
            return i3;
        }

        @Override // com.bumptech.glide.load.resource.bitmap.DefaultImageHeaderParser.Reader
        public final long ColorUtils(long j) throws IOException {
            if (j < 0) {
                return 0L;
            }
            long j2 = j;
            while (j2 > 0) {
                long jSkip = this.IsEnabledMessage.skip(j2);
                if (jSkip <= 0) {
                    if (this.IsEnabledMessage.read() == -1) {
                        break;
                    }
                    jSkip = 1;
                }
                j2 -= jSkip;
            }
            return j - j2;
        }
    }
}

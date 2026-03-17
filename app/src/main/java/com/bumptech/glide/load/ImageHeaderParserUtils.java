package com.bumptech.glide.load;

import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.data.ParcelFileDescriptorRewinder;
import com.bumptech.glide.load.engine.bitmap_recycle.ArrayPool;
import com.bumptech.glide.load.resource.bitmap.RecyclableBufferedInputStream;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class ImageHeaderParserUtils {

    interface OrientationReader {
        int ColorUtils(ImageHeaderParser imageHeaderParser) throws IOException;
    }

    interface TypeReader {
        ImageHeaderParser.ImageType ColorUtils(ImageHeaderParser imageHeaderParser) throws IOException;
    }

    private ImageHeaderParserUtils() {
    }

    public static ImageHeaderParser.ImageType ColorUtils(List<ImageHeaderParser> list, final InputStream inputStream, ArrayPool arrayPool) throws IOException {
        if (inputStream == null) {
            return ImageHeaderParser.ImageType.UNKNOWN;
        }
        if (!inputStream.markSupported()) {
            inputStream = new RecyclableBufferedInputStream(inputStream, arrayPool);
        }
        inputStream.mark(5242880);
        return ColorUtils(list, new TypeReader() { // from class: com.bumptech.glide.load.ImageHeaderParserUtils.1
            @Override // com.bumptech.glide.load.ImageHeaderParserUtils.TypeReader
            public final ImageHeaderParser.ImageType ColorUtils(ImageHeaderParser imageHeaderParser) throws IOException {
                try {
                    return imageHeaderParser.ColorUtils(inputStream);
                } finally {
                    inputStream.reset();
                }
            }
        });
    }

    public static ImageHeaderParser.ImageType ColorUtils(List<ImageHeaderParser> list, final ByteBuffer byteBuffer) throws IOException {
        if (byteBuffer == null) {
            return ImageHeaderParser.ImageType.UNKNOWN;
        }
        return ColorUtils(list, new TypeReader() { // from class: com.bumptech.glide.load.ImageHeaderParserUtils.2
            @Override // com.bumptech.glide.load.ImageHeaderParserUtils.TypeReader
            public final ImageHeaderParser.ImageType ColorUtils(ImageHeaderParser imageHeaderParser) throws IOException {
                return imageHeaderParser.ColorUtils(byteBuffer);
            }
        });
    }

    public static ImageHeaderParser.ImageType IsEnabledMessage(List<ImageHeaderParser> list, final ParcelFileDescriptorRewinder parcelFileDescriptorRewinder, final ArrayPool arrayPool) throws IOException {
        return ColorUtils(list, new TypeReader() { // from class: com.bumptech.glide.load.ImageHeaderParserUtils.3
            @Override // com.bumptech.glide.load.ImageHeaderParserUtils.TypeReader
            public final ImageHeaderParser.ImageType ColorUtils(ImageHeaderParser imageHeaderParser) throws Throwable {
                RecyclableBufferedInputStream recyclableBufferedInputStream;
                try {
                    recyclableBufferedInputStream = new RecyclableBufferedInputStream(new FileInputStream(parcelFileDescriptorRewinder.ColorUtils.IsEnabledMessage().getFileDescriptor()), arrayPool);
                } catch (Throwable th) {
                    th = th;
                    recyclableBufferedInputStream = null;
                }
                try {
                    ImageHeaderParser.ImageType imageTypeColorUtils = imageHeaderParser.ColorUtils(recyclableBufferedInputStream);
                    try {
                        recyclableBufferedInputStream.close();
                    } catch (IOException unused) {
                    }
                    parcelFileDescriptorRewinder.ColorUtils.IsEnabledMessage();
                    return imageTypeColorUtils;
                } catch (Throwable th2) {
                    th = th2;
                    if (recyclableBufferedInputStream != null) {
                        try {
                            recyclableBufferedInputStream.close();
                        } catch (IOException unused2) {
                        }
                    }
                    parcelFileDescriptorRewinder.ColorUtils.IsEnabledMessage();
                    throw th;
                }
            }
        });
    }

    private static ImageHeaderParser.ImageType ColorUtils(List<ImageHeaderParser> list, TypeReader typeReader) throws IOException {
        int size = list.size();
        for (int i = 0; i < size; i++) {
            ImageHeaderParser.ImageType imageTypeColorUtils = typeReader.ColorUtils(list.get(i));
            if (imageTypeColorUtils != ImageHeaderParser.ImageType.UNKNOWN) {
                return imageTypeColorUtils;
            }
        }
        return ImageHeaderParser.ImageType.UNKNOWN;
    }

    public static int ColorUtilsCompanion(List<ImageHeaderParser> list, final InputStream inputStream, final ArrayPool arrayPool) throws IOException {
        if (inputStream == null) {
            return -1;
        }
        if (!inputStream.markSupported()) {
            inputStream = new RecyclableBufferedInputStream(inputStream, arrayPool);
        }
        inputStream.mark(5242880);
        return ColorUtilsCompanion(list, new OrientationReader() { // from class: com.bumptech.glide.load.ImageHeaderParserUtils.4
            @Override // com.bumptech.glide.load.ImageHeaderParserUtils.OrientationReader
            public final int ColorUtils(ImageHeaderParser imageHeaderParser) throws IOException {
                try {
                    return imageHeaderParser.ColorUtils(inputStream, arrayPool);
                } finally {
                    inputStream.reset();
                }
            }
        });
    }

    public static int ColorUtilsCompanion(List<ImageHeaderParser> list, final ParcelFileDescriptorRewinder parcelFileDescriptorRewinder, final ArrayPool arrayPool) throws IOException {
        return ColorUtilsCompanion(list, new OrientationReader() { // from class: com.bumptech.glide.load.ImageHeaderParserUtils.5
            @Override // com.bumptech.glide.load.ImageHeaderParserUtils.OrientationReader
            public final int ColorUtils(ImageHeaderParser imageHeaderParser) throws Throwable {
                RecyclableBufferedInputStream recyclableBufferedInputStream;
                try {
                    recyclableBufferedInputStream = new RecyclableBufferedInputStream(new FileInputStream(parcelFileDescriptorRewinder.ColorUtils.IsEnabledMessage().getFileDescriptor()), arrayPool);
                } catch (Throwable th) {
                    th = th;
                    recyclableBufferedInputStream = null;
                }
                try {
                    int iColorUtils = imageHeaderParser.ColorUtils(recyclableBufferedInputStream, arrayPool);
                    try {
                        recyclableBufferedInputStream.close();
                    } catch (IOException unused) {
                    }
                    parcelFileDescriptorRewinder.ColorUtils.IsEnabledMessage();
                    return iColorUtils;
                } catch (Throwable th2) {
                    th = th2;
                    if (recyclableBufferedInputStream != null) {
                        try {
                            recyclableBufferedInputStream.close();
                        } catch (IOException unused2) {
                        }
                    }
                    parcelFileDescriptorRewinder.ColorUtils.IsEnabledMessage();
                    throw th;
                }
            }
        });
    }

    private static int ColorUtilsCompanion(List<ImageHeaderParser> list, OrientationReader orientationReader) throws IOException {
        int size = list.size();
        for (int i = 0; i < size; i++) {
            int iColorUtils = orientationReader.ColorUtils(list.get(i));
            if (iColorUtils != -1) {
                return iColorUtils;
            }
        }
        return -1;
    }
}

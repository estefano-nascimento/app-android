package io.flutter.plugins.camera.media;

import android.media.Image;
import android.media.ImageReader;
import android.os.Handler;
import android.os.Looper;
import android.view.Surface;
import io.flutter.plugin.common.EventChannel;
import io.flutter.plugins.camera.types.CameraCaptureProperties;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes10.dex */
public class ImageStreamReader {
    private final int dartImageFormat;
    private final ImageReader imageReader;
    private final ImageStreamReaderUtils imageStreamReaderUtils;

    public static int computeStreamImageFormat(int i) {
        if (i == 17) {
            return 35;
        }
        return i;
    }

    public ImageStreamReader(ImageReader imageReader, int i, ImageStreamReaderUtils imageStreamReaderUtils) {
        this.imageReader = imageReader;
        this.dartImageFormat = i;
        this.imageStreamReaderUtils = imageStreamReaderUtils;
    }

    public ImageStreamReader(int i, int i2, int i3, int i4) {
        this.dartImageFormat = i3;
        this.imageReader = ImageReader.newInstance(i, i2, computeStreamImageFormat(i3), i4);
        this.imageStreamReaderUtils = new ImageStreamReaderUtils();
    }

    public void onImageAvailable(Image image, CameraCaptureProperties cameraCaptureProperties, final EventChannel.EventSink eventSink) {
        try {
            final HashMap map = new HashMap();
            if (this.dartImageFormat == 17) {
                map.put("planes", parsePlanesForNv21(image));
            } else {
                map.put("planes", parsePlanesForYuvOrJpeg(image));
            }
            map.put("width", Integer.valueOf(image.getWidth()));
            map.put("height", Integer.valueOf(image.getHeight()));
            map.put("format", Integer.valueOf(this.dartImageFormat));
            map.put("lensAperture", cameraCaptureProperties.getLastLensAperture());
            map.put("sensorExposureTime", cameraCaptureProperties.getLastSensorExposureTime());
            map.put("sensorSensitivity", cameraCaptureProperties.getLastSensorSensitivity() == null ? null : Double.valueOf(r6.intValue()));
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: io.flutter.plugins.camera.media.ImageStreamReader$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    eventSink.success(map);
                }
            });
            image.close();
        } catch (IllegalStateException e) {
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: io.flutter.plugins.camera.media.ImageStreamReader$$ExternalSyntheticLambda2
                @Override // java.lang.Runnable
                public final void run() {
                    ImageStreamReader.lambda$onImageAvailable$1(eventSink, e);
                }
            });
            image.close();
        }
    }

    static /* synthetic */ void lambda$onImageAvailable$1(EventChannel.EventSink eventSink, IllegalStateException illegalStateException) {
        StringBuilder sb = new StringBuilder("Caught IllegalStateException: ");
        sb.append(illegalStateException.getMessage());
        eventSink.error("IllegalStateException", sb.toString(), null);
    }

    public List<Map<String, Object>> parsePlanesForYuvOrJpeg(Image image) {
        ArrayList arrayList = new ArrayList();
        for (Image.Plane plane : image.getPlanes()) {
            ByteBuffer buffer = plane.getBuffer();
            int iRemaining = buffer.remaining();
            byte[] bArr = new byte[iRemaining];
            buffer.get(bArr, 0, iRemaining);
            HashMap map = new HashMap();
            map.put("bytesPerRow", Integer.valueOf(plane.getRowStride()));
            map.put("bytesPerPixel", Integer.valueOf(plane.getPixelStride()));
            map.put("bytes", bArr);
            arrayList.add(map);
        }
        return arrayList;
    }

    public List<Map<String, Object>> parsePlanesForNv21(Image image) {
        ArrayList arrayList = new ArrayList();
        ByteBuffer byteBufferYuv420ThreePlanesToNV21 = this.imageStreamReaderUtils.yuv420ThreePlanesToNV21(image.getPlanes(), image.getWidth(), image.getHeight());
        HashMap map = new HashMap();
        map.put("bytesPerRow", Integer.valueOf(image.getWidth()));
        map.put("bytesPerPixel", 1);
        map.put("bytes", byteBufferYuv420ThreePlanesToNV21.array());
        arrayList.add(map);
        return arrayList;
    }

    public Surface getSurface() {
        return this.imageReader.getSurface();
    }

    public void subscribeListener(final CameraCaptureProperties cameraCaptureProperties, final EventChannel.EventSink eventSink, Handler handler) {
        this.imageReader.setOnImageAvailableListener(new ImageReader.OnImageAvailableListener() { // from class: io.flutter.plugins.camera.media.ImageStreamReader$$ExternalSyntheticLambda0
            @Override // android.media.ImageReader.OnImageAvailableListener
            public final void onImageAvailable(ImageReader imageReader) {
                this.f$0.m1357x40dfbe7d(cameraCaptureProperties, eventSink, imageReader);
            }
        }, handler);
    }

    /* JADX INFO: renamed from: lambda$subscribeListener$2$io-flutter-plugins-camera-media-ImageStreamReader, reason: not valid java name */
    /* synthetic */ void m1357x40dfbe7d(CameraCaptureProperties cameraCaptureProperties, EventChannel.EventSink eventSink, ImageReader imageReader) {
        Image imageAcquireNextImage = imageReader.acquireNextImage();
        if (imageAcquireNextImage == null) {
            return;
        }
        onImageAvailable(imageAcquireNextImage, cameraCaptureProperties, eventSink);
    }

    public void removeListener(Handler handler) {
        this.imageReader.setOnImageAvailableListener(null, handler);
    }

    public void close() {
        this.imageReader.close();
    }
}

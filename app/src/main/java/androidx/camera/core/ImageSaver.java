package androidx.camera.core;

import android.content.ContentValues;
import android.location.Location;
import android.net.Uri;
import android.os.Build;
import androidx.camera.core.ImageCapture;
import androidx.camera.core.ImageSaver;
import androidx.camera.core.impl.utils.Exif;
import androidx.camera.core.internal.compat.workaround.ExifRotationAvailability;
import androidx.camera.core.internal.utils.ImageUtil;
import androidx.core.util.Preconditions;
import androidx.exifinterface.media.ExifInterface;
import com.adobe.marketing.mobile.internal.CoreConstants;
import com.dynatrace.android.agent.AdkSettings;
import com.dynatrace.android.agent.conf.SessionSplitConfiguration;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.text.ParseException;
import java.util.Date;
import java.util.UUID;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes6.dex */
final class ImageSaver implements Runnable {
    private final int ColorUtils;
    final ImageCapture.OutputFileOptions ColorUtilsCompanion;
    final OnImageSavedCallback FlutterError;
    final Executor IsEnabledMessage;
    private final ImageProxy IsEnabledMessageCompanion;
    private final Executor Messages_gKt;

    public interface OnImageSavedCallback {
        void IsEnabledMessage(SaveError saveError, String str, Throwable th);
    }

    public enum SaveError {
        FILE_IO_FAILED,
        ENCODE_FAILED,
        CROP_FAILED,
        UNKNOWN
    }

    ImageSaver(ImageProxy imageProxy, ImageCapture.OutputFileOptions outputFileOptions, int i, Executor executor, Executor executor2, OnImageSavedCallback onImageSavedCallback) {
        this.IsEnabledMessageCompanion = imageProxy;
        this.ColorUtilsCompanion = outputFileOptions;
        this.ColorUtils = i;
        this.FlutterError = onImageSavedCallback;
        this.IsEnabledMessage = executor;
        this.Messages_gKt = executor2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        final File fileColorUtilsCompanion = ColorUtilsCompanion();
        if (fileColorUtilsCompanion != null) {
            this.Messages_gKt.execute(new Runnable() { // from class: androidx.camera.core.ImageSaver$$ExternalSyntheticLambda2
                /* JADX WARN: Type inference fix 'apply assigned field type' failed
                java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
                	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
                	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
                	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
                 */
                @Override // java.lang.Runnable
                public final void run() {
                    String str;
                    final Uri uriInsert;
                    Throwable th;
                    ImageSaver.SaveError saveError;
                    final ImageSaver imageSaver = this.ColorUtils;
                    File file = fileColorUtilsCompanion;
                    Preconditions.IsEnabledMessage(file);
                    Uri uri = null;
                    ImageSaver.SaveError saveError2 = null;
                    uri = null;
                    try {
                        try {
                            if (imageSaver.ColorUtilsCompanion.WakelockPlusApiCompanion == null || imageSaver.ColorUtilsCompanion.ColorUtils == null || imageSaver.ColorUtilsCompanion.FlutterError == null) {
                                if (imageSaver.ColorUtilsCompanion.ColorUtilsCompanion != null) {
                                    ImageSaver.ColorUtils(file, imageSaver.ColorUtilsCompanion.ColorUtilsCompanion);
                                } else if (imageSaver.ColorUtilsCompanion.IsEnabledMessage != null) {
                                    File file2 = imageSaver.ColorUtilsCompanion.IsEnabledMessage;
                                    if (file2.exists()) {
                                        file2.delete();
                                    }
                                    if (!file.renameTo(file2)) {
                                        str = "Failed to rename file.";
                                        th = null;
                                        saveError2 = ImageSaver.SaveError.FILE_IO_FAILED;
                                        uriInsert = null;
                                    }
                                }
                                uriInsert = null;
                                th = null;
                                str = null;
                            } else {
                                ContentValues contentValues = imageSaver.ColorUtilsCompanion.FlutterError != null ? new ContentValues(imageSaver.ColorUtilsCompanion.FlutterError) : new ContentValues();
                                ImageSaver.IsEnabledMessage(contentValues, 1);
                                uriInsert = imageSaver.ColorUtilsCompanion.ColorUtils.insert(imageSaver.ColorUtilsCompanion.WakelockPlusApiCompanion, contentValues);
                                try {
                                    if (uriInsert == null) {
                                        saveError = ImageSaver.SaveError.FILE_IO_FAILED;
                                        str = "Failed to insert URI.";
                                    } else {
                                        if (imageSaver.IsEnabledMessageCompanion(file, uriInsert)) {
                                            saveError = null;
                                            str = null;
                                        } else {
                                            saveError = ImageSaver.SaveError.FILE_IO_FAILED;
                                            str = "Failed to save to URI.";
                                        }
                                        if (Build.VERSION.SDK_INT >= 29) {
                                            ContentValues contentValues2 = new ContentValues();
                                            ImageSaver.IsEnabledMessage(contentValues2, 0);
                                            imageSaver.ColorUtilsCompanion.ColorUtils.update(uriInsert, contentValues2, null, null);
                                        }
                                    }
                                    ImageSaver.SaveError saveError3 = saveError;
                                    th = null;
                                    saveError2 = saveError3;
                                } catch (IOException | IllegalArgumentException e) {
                                    e = e;
                                    uri = uriInsert;
                                    str = "Failed to write destination file.";
                                    Throwable th2 = e;
                                    uriInsert = uri;
                                    saveError2 = ImageSaver.SaveError.FILE_IO_FAILED;
                                    th = th2;
                                }
                            }
                        } catch (IOException e2) {
                            e = e2;
                        } catch (IllegalArgumentException e3) {
                            e = e3;
                        }
                        if (saveError2 != null) {
                            imageSaver.ColorUtilsCompanion(saveError2, str, th);
                            return;
                        }
                        try {
                            imageSaver.IsEnabledMessage.execute(new Runnable() { // from class: androidx.camera.core.ImageSaver$$ExternalSyntheticLambda0
                                @Override // java.lang.Runnable
                                public final void run() {
                                    ImageSaver imageSaver2 = imageSaver;
                                    Uri uri2 = uriInsert;
                                    ImageSaver.OnImageSavedCallback onImageSavedCallback = imageSaver2.FlutterError;
                                    new ImageCapture.OutputFileResults(uri2);
                                }
                            });
                        } catch (RejectedExecutionException unused) {
                            Logger.FlutterError();
                        }
                    } finally {
                        file.delete();
                    }
                }
            });
        }
    }

    private File ColorUtilsCompanion() {
        File fileCreateTempFile;
        SaveError saveError;
        String str;
        Throwable th;
        ImageProxy imageProxy;
        int i;
        try {
            if (this.ColorUtilsCompanion.IsEnabledMessage != null) {
                String parent = this.ColorUtilsCompanion.IsEnabledMessage.getParent();
                StringBuilder sb = new StringBuilder("CameraX");
                sb.append(UUID.randomUUID().toString());
                sb.append(".tmp");
                fileCreateTempFile = new File(parent, sb.toString());
            } else {
                fileCreateTempFile = File.createTempFile("CameraX", ".tmp");
            }
            try {
                imageProxy = this.IsEnabledMessageCompanion;
            } catch (ImageUtil.CodecFailedException e) {
                int i2 = AnonymousClass1.IsEnabledMessageCompanion[e.IsEnabledMessage.ordinal()];
                if (i2 == 1) {
                    saveError = SaveError.ENCODE_FAILED;
                    str = "Failed to encode mImage";
                    th = e;
                } else if (i2 == 2) {
                    saveError = SaveError.CROP_FAILED;
                    str = "Failed to crop mImage";
                    th = e;
                } else {
                    saveError = SaveError.UNKNOWN;
                    str = "Failed to transcode mImage";
                    th = e;
                }
            } catch (IOException e2) {
                e = e2;
                saveError = SaveError.FILE_IO_FAILED;
                str = "Failed to write temp file";
                th = e;
            } catch (IllegalArgumentException e3) {
                e = e3;
                saveError = SaveError.FILE_IO_FAILED;
                str = "Failed to write temp file";
                th = e;
            }
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(fileCreateTempFile);
                try {
                    fileOutputStream.write(ImageUtil.ColorUtilsCompanion(this.IsEnabledMessageCompanion));
                    Exif exifColorUtils = Exif.ColorUtils(fileCreateTempFile);
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    String strColorUtils = Exif.ColorUtils(jCurrentTimeMillis);
                    exifColorUtils.FlutterError.ColorUtilsCompanion("DateTimeOriginal", strColorUtils);
                    exifColorUtils.FlutterError.ColorUtilsCompanion("DateTimeDigitized", strColorUtils);
                    try {
                        String string = Long.toString(jCurrentTimeMillis - Exif.ColorUtilsCompanion(strColorUtils).getTime());
                        exifColorUtils.FlutterError.ColorUtilsCompanion("SubSecTimeOriginal", string);
                        exifColorUtils.FlutterError.ColorUtilsCompanion("SubSecTimeDigitized", string);
                    } catch (ParseException unused) {
                    }
                    exifColorUtils.ColorUtils = false;
                    new ExifRotationAvailability();
                    boolean zColorUtilsCompanion = ExifRotationAvailability.ColorUtilsCompanion(this.IsEnabledMessageCompanion);
                    String str2 = AdkSettings.PLATFORM_TYPE_MOBILE;
                    int i3 = 6;
                    if (zColorUtilsCompanion) {
                        ByteBuffer byteBufferIsEnabledMessage = this.IsEnabledMessageCompanion.FlutterError()[0].IsEnabledMessage();
                        byteBufferIsEnabledMessage.rewind();
                        byte[] bArr = new byte[byteBufferIsEnabledMessage.capacity()];
                        byteBufferIsEnabledMessage.get(bArr);
                        exifColorUtils.FlutterError.ColorUtilsCompanion("Orientation", String.valueOf(Exif.IsEnabledMessage(new ByteArrayInputStream(bArr)).FlutterError.IsEnabledMessage("Orientation", 0)));
                    } else {
                        int i4 = this.ColorUtils;
                        if (i4 % 90 != 0) {
                            String str3 = Exif.IsEnabledMessageCompanion;
                            Integer.valueOf(i4);
                            Logger.IsEnabledMessageCompanion();
                            exifColorUtils.FlutterError.ColorUtilsCompanion("Orientation", AdkSettings.PLATFORM_TYPE_MOBILE);
                        } else {
                            int i5 = i4 % SessionSplitConfiguration.DEFAULT_MAX_SESSION_DURATION_MINS;
                            int iIsEnabledMessage = exifColorUtils.FlutterError.IsEnabledMessage("Orientation", 0);
                            while (i5 < 0) {
                                i5 += 90;
                                switch (iIsEnabledMessage) {
                                    case 2:
                                        iIsEnabledMessage = 5;
                                        break;
                                    case 3:
                                    case 8:
                                        iIsEnabledMessage = 6;
                                        break;
                                    case 4:
                                        iIsEnabledMessage = 7;
                                        break;
                                    case 5:
                                        iIsEnabledMessage = 4;
                                        break;
                                    case 6:
                                        iIsEnabledMessage = 1;
                                        break;
                                    case 7:
                                        iIsEnabledMessage = 2;
                                        break;
                                    default:
                                        iIsEnabledMessage = 8;
                                        break;
                                }
                            }
                            while (i5 > 0) {
                                i5 -= 90;
                                switch (iIsEnabledMessage) {
                                    case 2:
                                        iIsEnabledMessage = 7;
                                        break;
                                    case 3:
                                        iIsEnabledMessage = 8;
                                        break;
                                    case 4:
                                        iIsEnabledMessage = 5;
                                        break;
                                    case 5:
                                        iIsEnabledMessage = 2;
                                        break;
                                    case 6:
                                        iIsEnabledMessage = 3;
                                        break;
                                    case 7:
                                        iIsEnabledMessage = 4;
                                        break;
                                    case 8:
                                        iIsEnabledMessage = 1;
                                        break;
                                    default:
                                        iIsEnabledMessage = 6;
                                        break;
                                }
                            }
                            exifColorUtils.FlutterError.ColorUtilsCompanion("Orientation", String.valueOf(iIsEnabledMessage));
                        }
                    }
                    ImageCapture.Metadata metadata = this.ColorUtilsCompanion.IsEnabledMessageCompanion;
                    if (metadata.FlutterError) {
                        switch (exifColorUtils.FlutterError.IsEnabledMessage("Orientation", 0)) {
                            case 2:
                                i = 1;
                                break;
                            case 3:
                                i = 4;
                                break;
                            case 4:
                                i = 3;
                                break;
                            case 5:
                                i = 6;
                                break;
                            case 6:
                                i = 5;
                                break;
                            case 7:
                                i = 8;
                                break;
                            case 8:
                                i = 7;
                                break;
                            default:
                                i = 2;
                                break;
                        }
                        exifColorUtils.FlutterError.ColorUtilsCompanion("Orientation", String.valueOf(i));
                    }
                    if (metadata.IsEnabledMessageCompanion) {
                        switch (exifColorUtils.FlutterError.IsEnabledMessage("Orientation", 0)) {
                            case 2:
                                i3 = 3;
                                break;
                            case 3:
                                i3 = 2;
                                break;
                            case 4:
                                i3 = 1;
                                break;
                            case 5:
                                i3 = 8;
                                break;
                            case 6:
                                i3 = 7;
                                break;
                            case 7:
                                break;
                            case 8:
                                i3 = 5;
                                break;
                            default:
                                i3 = 4;
                                break;
                        }
                        exifColorUtils.FlutterError.ColorUtilsCompanion("Orientation", String.valueOf(i3));
                    }
                    if (metadata.ColorUtilsCompanion != null) {
                        Location location = this.ColorUtilsCompanion.IsEnabledMessageCompanion.ColorUtilsCompanion;
                        ExifInterface exifInterface = exifColorUtils.FlutterError;
                        if (location != null) {
                            exifInterface.ColorUtilsCompanion("GPSProcessingMethod", location.getProvider());
                            double latitude = location.getLatitude();
                            double longitude = location.getLongitude();
                            if (latitude < -90.0d || latitude > 90.0d || Double.isNaN(latitude)) {
                                StringBuilder sb2 = new StringBuilder("Latitude value ");
                                sb2.append(latitude);
                                sb2.append(" is not valid.");
                                throw new IllegalArgumentException(sb2.toString());
                            }
                            if (longitude < -180.0d || longitude > 180.0d || Double.isNaN(longitude)) {
                                StringBuilder sb3 = new StringBuilder("Longitude value ");
                                sb3.append(longitude);
                                sb3.append(" is not valid.");
                                throw new IllegalArgumentException(sb3.toString());
                            }
                            exifInterface.ColorUtilsCompanion("GPSLatitudeRef", latitude >= FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? CoreConstants.Wrapper.Type.NONE : "S");
                            exifInterface.ColorUtilsCompanion("GPSLatitude", ExifInterface.IsEnabledMessageCompanion(Math.abs(latitude)));
                            exifInterface.ColorUtilsCompanion("GPSLongitudeRef", longitude >= FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? "E" : "W");
                            exifInterface.ColorUtilsCompanion("GPSLongitude", ExifInterface.IsEnabledMessageCompanion(Math.abs(longitude)));
                            double altitude = location.getAltitude();
                            if (altitude < FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
                                str2 = "1";
                            }
                            exifInterface.ColorUtilsCompanion("GPSAltitude", new ExifInterface.Rational(Math.abs(altitude)).toString());
                            exifInterface.ColorUtilsCompanion("GPSAltitudeRef", str2);
                            exifInterface.ColorUtilsCompanion("GPSSpeedRef", "K");
                            exifInterface.ColorUtilsCompanion("GPSSpeed", new ExifInterface.Rational((location.getSpeed() * TimeUnit.HOURS.toSeconds(1L)) / 1000.0f).toString());
                            String[] strArrSplit = ExifInterface.ArtificialStackFrames.format(new Date(location.getTime())).split("\\s+", -1);
                            exifInterface.ColorUtilsCompanion("GPSDateStamp", strArrSplit[0]);
                            exifInterface.ColorUtilsCompanion("GPSTimeStamp", strArrSplit[1]);
                        }
                    }
                    if (!exifColorUtils.ColorUtils) {
                        long jCurrentTimeMillis2 = System.currentTimeMillis();
                        String str4 = Exif.ColorUtilsCompanion.get().format(new Date(jCurrentTimeMillis2));
                        exifColorUtils.FlutterError.ColorUtilsCompanion("DateTime", str4);
                        try {
                            exifColorUtils.FlutterError.ColorUtilsCompanion("SubSecTime", Long.toString(jCurrentTimeMillis2 - Exif.ColorUtilsCompanion.get().parse(str4).getTime()));
                        } catch (ParseException unused2) {
                        }
                    }
                    exifColorUtils.FlutterError.ColorUtilsCompanion();
                    fileOutputStream.close();
                    if (imageProxy != null) {
                        imageProxy.close();
                    }
                    th = null;
                    saveError = null;
                    str = null;
                    if (saveError == null) {
                        return fileCreateTempFile;
                    }
                    ColorUtilsCompanion(saveError, str, th);
                    fileCreateTempFile.delete();
                    return null;
                } finally {
                }
            } finally {
            }
        } catch (IOException e4) {
            ColorUtilsCompanion(SaveError.FILE_IO_FAILED, "Failed to create temp file", e4);
            return null;
        }
    }

    /* JADX INFO: renamed from: androidx.camera.core.ImageSaver$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] IsEnabledMessageCompanion;

        static {
            int[] iArr = new int[ImageUtil.CodecFailedException.FailureType.values().length];
            IsEnabledMessageCompanion = iArr;
            try {
                iArr[ImageUtil.CodecFailedException.FailureType.ENCODE_FAILED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                IsEnabledMessageCompanion[ImageUtil.CodecFailedException.FailureType.DECODE_FAILED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                IsEnabledMessageCompanion[ImageUtil.CodecFailedException.FailureType.UNKNOWN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    static void IsEnabledMessage(ContentValues contentValues, int i) {
        if (Build.VERSION.SDK_INT >= 29) {
            contentValues.put("is_pending", Integer.valueOf(i));
        }
    }

    static void ColorUtils(File file, OutputStream outputStream) throws IOException {
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            byte[] bArr = new byte[1024];
            while (true) {
                int i = fileInputStream.read(bArr);
                if (i > 0) {
                    outputStream.write(bArr, 0, i);
                } else {
                    fileInputStream.close();
                    return;
                }
            }
        } catch (Throwable th) {
            try {
                fileInputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    final void ColorUtilsCompanion(final SaveError saveError, final String str, final Throwable th) {
        try {
            this.IsEnabledMessage.execute(new Runnable() { // from class: androidx.camera.core.ImageSaver$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    ImageSaver imageSaver = this.IsEnabledMessageCompanion;
                    imageSaver.FlutterError.IsEnabledMessage(saveError, str, th);
                }
            });
        } catch (RejectedExecutionException unused) {
            Logger.FlutterError();
        }
    }

    final boolean IsEnabledMessageCompanion(File file, Uri uri) throws IOException {
        OutputStream outputStreamOpenOutputStream = this.ColorUtilsCompanion.ColorUtils.openOutputStream(uri);
        if (outputStreamOpenOutputStream == null) {
            if (outputStreamOpenOutputStream == null) {
                return false;
            }
            outputStreamOpenOutputStream.close();
            return false;
        }
        try {
            ColorUtils(file, outputStreamOpenOutputStream);
            if (outputStreamOpenOutputStream == null) {
                return true;
            }
            outputStreamOpenOutputStream.close();
            return true;
        } catch (Throwable th) {
            if (outputStreamOpenOutputStream != null) {
                try {
                    outputStreamOpenOutputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }
}

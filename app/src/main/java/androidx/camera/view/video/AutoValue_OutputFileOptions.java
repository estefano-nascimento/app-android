package androidx.camera.view.video;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import androidx.camera.view.video.OutputFileOptions;
import java.io.File;

/* JADX INFO: loaded from: classes6.dex */
final class AutoValue_OutputFileOptions extends OutputFileOptions {
    private final ParcelFileDescriptor ColorUtils;
    private final ContentValues ColorUtilsCompanion;
    private final File FlutterError;
    private final ContentResolver IsEnabledMessage;
    private final Metadata IsEnabledMessageCompanion;
    private final Uri ToggleMessage;

    public final String toString() {
        StringBuilder sb = new StringBuilder("OutputFileOptions{file=");
        sb.append(this.FlutterError);
        sb.append(", fileDescriptor=");
        sb.append(this.ColorUtils);
        sb.append(", contentResolver=");
        sb.append(this.IsEnabledMessage);
        sb.append(", saveCollection=");
        sb.append(this.ToggleMessage);
        sb.append(", contentValues=");
        sb.append(this.ColorUtilsCompanion);
        sb.append(", metadata=");
        sb.append(this.IsEnabledMessageCompanion);
        sb.append("}");
        return sb.toString();
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof OutputFileOptions)) {
            return false;
        }
        OutputFileOptions outputFileOptions = (OutputFileOptions) obj;
        File file = this.FlutterError;
        if (file != null ? file.equals(outputFileOptions.IsEnabledMessageCompanion()) : outputFileOptions.IsEnabledMessageCompanion() == null) {
            ParcelFileDescriptor parcelFileDescriptor = this.ColorUtils;
            if (parcelFileDescriptor != null ? parcelFileDescriptor.equals(outputFileOptions.IsEnabledMessage()) : outputFileOptions.IsEnabledMessage() == null) {
                ContentResolver contentResolver = this.IsEnabledMessage;
                if (contentResolver != null ? contentResolver.equals(outputFileOptions.ColorUtilsCompanion()) : outputFileOptions.ColorUtilsCompanion() == null) {
                    Uri uri = this.ToggleMessage;
                    if (uri != null ? uri.equals(outputFileOptions.Messages_gKt()) : outputFileOptions.Messages_gKt() == null) {
                        ContentValues contentValues = this.ColorUtilsCompanion;
                        if (contentValues != null ? contentValues.equals(outputFileOptions.FlutterError()) : outputFileOptions.FlutterError() == null) {
                            if (this.IsEnabledMessageCompanion.equals(outputFileOptions.ColorUtils())) {
                                return true;
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        File file = this.FlutterError;
        int iHashCode = file == null ? 0 : file.hashCode();
        ParcelFileDescriptor parcelFileDescriptor = this.ColorUtils;
        int iHashCode2 = parcelFileDescriptor == null ? 0 : parcelFileDescriptor.hashCode();
        ContentResolver contentResolver = this.IsEnabledMessage;
        int iHashCode3 = contentResolver == null ? 0 : contentResolver.hashCode();
        Uri uri = this.ToggleMessage;
        int iHashCode4 = uri == null ? 0 : uri.hashCode();
        ContentValues contentValues = this.ColorUtilsCompanion;
        return ((((((((((iHashCode ^ 1000003) * 1000003) ^ iHashCode2) * 1000003) ^ iHashCode3) * 1000003) ^ iHashCode4) * 1000003) ^ (contentValues != null ? contentValues.hashCode() : 0)) * 1000003) ^ this.IsEnabledMessageCompanion.hashCode();
    }

    static final class Builder extends OutputFileOptions.Builder {
        Builder() {
        }
    }

    @Override // androidx.camera.view.video.OutputFileOptions
    final Uri Messages_gKt() {
        return this.ToggleMessage;
    }

    @Override // androidx.camera.view.video.OutputFileOptions
    public final Metadata ColorUtils() {
        return this.IsEnabledMessageCompanion;
    }

    @Override // androidx.camera.view.video.OutputFileOptions
    final ParcelFileDescriptor IsEnabledMessage() {
        return this.ColorUtils;
    }

    @Override // androidx.camera.view.video.OutputFileOptions
    final File IsEnabledMessageCompanion() {
        return this.FlutterError;
    }

    @Override // androidx.camera.view.video.OutputFileOptions
    final ContentValues FlutterError() {
        return this.ColorUtilsCompanion;
    }

    @Override // androidx.camera.view.video.OutputFileOptions
    final ContentResolver ColorUtilsCompanion() {
        return this.IsEnabledMessage;
    }
}

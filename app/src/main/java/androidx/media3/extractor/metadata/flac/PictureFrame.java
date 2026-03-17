package androidx.media3.extractor.metadata.flac;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.media3.common.Format;
import androidx.media3.common.MediaMetadata;
import androidx.media3.common.Metadata;
import androidx.media3.common.MimeTypes;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.Util;
import com.google.common.base.Charsets;
import java.util.Arrays;

/* JADX INFO: loaded from: classes6.dex */
public final class PictureFrame implements Metadata.Entry {
    public static final Parcelable.Creator<PictureFrame> CREATOR = new Parcelable.Creator<PictureFrame>() { // from class: androidx.media3.extractor.metadata.flac.PictureFrame.1
        @Override // android.os.Parcelable.Creator
        public /* synthetic */ PictureFrame createFromParcel(Parcel parcel) {
            return new PictureFrame(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ PictureFrame[] newArray(int i) {
            return new PictureFrame[i];
        }
    };
    public final int colors;
    public final int depth;
    public final String description;
    public final int height;
    public final String mimeType;
    public final byte[] pictureData;
    public final int pictureType;
    public final int width;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public PictureFrame(int i, String str, String str2, int i2, int i3, int i4, int i5, byte[] bArr) {
        this.pictureType = i;
        this.mimeType = str;
        this.description = str2;
        this.width = i2;
        this.height = i3;
        this.depth = i4;
        this.colors = i5;
        this.pictureData = bArr;
    }

    PictureFrame(Parcel parcel) {
        this.pictureType = parcel.readInt();
        this.mimeType = (String) Util.ColorUtilsCompanion(parcel.readString());
        this.description = (String) Util.ColorUtilsCompanion(parcel.readString());
        this.width = parcel.readInt();
        this.height = parcel.readInt();
        this.depth = parcel.readInt();
        this.colors = parcel.readInt();
        this.pictureData = (byte[]) Util.ColorUtilsCompanion(parcel.createByteArray());
    }

    @Override // androidx.media3.common.Metadata.Entry
    public final void FlutterError(MediaMetadata.Builder builder) {
        builder.ColorUtilsCompanion(this.pictureData, this.pictureType);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Picture: mimeType=");
        sb.append(this.mimeType);
        sb.append(", description=");
        sb.append(this.description);
        return sb.toString();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        PictureFrame pictureFrame = (PictureFrame) obj;
        return this.pictureType == pictureFrame.pictureType && this.mimeType.equals(pictureFrame.mimeType) && this.description.equals(pictureFrame.description) && this.width == pictureFrame.width && this.height == pictureFrame.height && this.depth == pictureFrame.depth && this.colors == pictureFrame.colors && Arrays.equals(this.pictureData, pictureFrame.pictureData);
    }

    public final int hashCode() {
        int i = this.pictureType;
        int iHashCode = this.mimeType.hashCode();
        int iHashCode2 = this.description.hashCode();
        int i2 = this.width;
        int i3 = this.height;
        int i4 = this.depth;
        return ((((((((((((((i + 527) * 31) + iHashCode) * 31) + iHashCode2) * 31) + i2) * 31) + i3) * 31) + i4) * 31) + this.colors) * 31) + Arrays.hashCode(this.pictureData);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.pictureType);
        parcel.writeString(this.mimeType);
        parcel.writeString(this.description);
        parcel.writeInt(this.width);
        parcel.writeInt(this.height);
        parcel.writeInt(this.depth);
        parcel.writeInt(this.colors);
        parcel.writeByteArray(this.pictureData);
    }

    public static PictureFrame IsEnabledMessageCompanion(ParsableByteArray parsableByteArray) {
        int iFlutterError = parsableByteArray.FlutterError();
        int iFlutterError2 = parsableByteArray.FlutterError();
        String str = new String(parsableByteArray.IsEnabledMessage, parsableByteArray.ColorUtils, iFlutterError2, Charsets.US_ASCII);
        parsableByteArray.ColorUtils += iFlutterError2;
        String strArtificialStackFrames = MimeTypes.ArtificialStackFrames(str);
        String strFlutterError = parsableByteArray.FlutterError(parsableByteArray.FlutterError());
        int iFlutterError3 = parsableByteArray.FlutterError();
        int iFlutterError4 = parsableByteArray.FlutterError();
        int iFlutterError5 = parsableByteArray.FlutterError();
        int iFlutterError6 = parsableByteArray.FlutterError();
        int iFlutterError7 = parsableByteArray.FlutterError();
        byte[] bArr = new byte[iFlutterError7];
        parsableByteArray.IsEnabledMessageCompanion(bArr, 0, iFlutterError7);
        return new PictureFrame(iFlutterError, strArtificialStackFrames, strFlutterError, iFlutterError3, iFlutterError4, iFlutterError5, iFlutterError6, bArr);
    }

    @Override // androidx.media3.common.Metadata.Entry
    public final /* synthetic */ Format ColorUtils() {
        return Metadata.Entry.CC.ColorUtils();
    }

    @Override // androidx.media3.common.Metadata.Entry
    public final /* synthetic */ byte[] ColorUtilsCompanion() {
        return Metadata.Entry.CC.FlutterError();
    }
}

package androidx.media3.container;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.media3.common.Format;
import androidx.media3.common.MediaMetadata;
import androidx.media3.common.Metadata;
import androidx.media3.common.util.Assertions;

/* JADX INFO: loaded from: classes6.dex */
public final class Mp4OrientationData implements Metadata.Entry {
    public static final Parcelable.Creator<Mp4OrientationData> CREATOR = new Parcelable.Creator<Mp4OrientationData>() { // from class: androidx.media3.container.Mp4OrientationData.1
        @Override // android.os.Parcelable.Creator
        public /* synthetic */ Mp4OrientationData createFromParcel(Parcel parcel) {
            return new Mp4OrientationData(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ Mp4OrientationData[] newArray(int i) {
            return new Mp4OrientationData[i];
        }
    };
    public final int orientation;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public Mp4OrientationData(int i) {
        Assertions.FlutterError(i == 0 || i == 90 || i == 180 || i == 270, "Unsupported orientation");
        this.orientation = i;
    }

    private Mp4OrientationData(Parcel parcel) {
        this.orientation = parcel.readInt();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof Mp4OrientationData) && this.orientation == ((Mp4OrientationData) obj).orientation;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Orientation= ");
        sb.append(this.orientation);
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.orientation);
    }

    @Override // androidx.media3.common.Metadata.Entry
    public final /* synthetic */ void FlutterError(MediaMetadata.Builder builder) {
        Metadata.Entry.CC.IsEnabledMessageCompanion();
    }

    public final int hashCode() {
        return this.orientation + 527;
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

package androidx.media3.extractor.metadata.id3;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.media3.common.util.Util;
import java.util.Arrays;

/* JADX INFO: loaded from: classes6.dex */
public final class GeobFrame extends Id3Frame {
    public static final Parcelable.Creator<GeobFrame> CREATOR = new Parcelable.Creator<GeobFrame>() { // from class: androidx.media3.extractor.metadata.id3.GeobFrame.1
        AnonymousClass1() {
        }

        @Override // android.os.Parcelable.Creator
        public /* synthetic */ GeobFrame createFromParcel(Parcel parcel) {
            return new GeobFrame(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ GeobFrame[] newArray(int i) {
            return new GeobFrame[i];
        }
    };
    public static final String ID = "GEOB";
    public final byte[] data;
    public final String description;
    public final String filename;
    public final String mimeType;

    public GeobFrame(String str, String str2, String str3, byte[] bArr) {
        super("GEOB");
        this.mimeType = str;
        this.filename = str2;
        this.description = str3;
        this.data = bArr;
    }

    GeobFrame(Parcel parcel) {
        super("GEOB");
        this.mimeType = (String) Util.ColorUtilsCompanion(parcel.readString());
        this.filename = (String) Util.ColorUtilsCompanion(parcel.readString());
        this.description = (String) Util.ColorUtilsCompanion(parcel.readString());
        this.data = (byte[]) Util.ColorUtilsCompanion(parcel.createByteArray());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        GeobFrame geobFrame = (GeobFrame) obj;
        return Util.IsEnabledMessageCompanion(this.mimeType, geobFrame.mimeType) && Util.IsEnabledMessageCompanion(this.filename, geobFrame.filename) && Util.IsEnabledMessageCompanion(this.description, geobFrame.description) && Arrays.equals(this.data, geobFrame.data);
    }

    public final int hashCode() {
        String str = this.mimeType;
        int iHashCode = str != null ? str.hashCode() : 0;
        String str2 = this.filename;
        int iHashCode2 = str2 != null ? str2.hashCode() : 0;
        String str3 = this.description;
        return ((((((iHashCode + 527) * 31) + iHashCode2) * 31) + (str3 != null ? str3.hashCode() : 0)) * 31) + Arrays.hashCode(this.data);
    }

    @Override // androidx.media3.extractor.metadata.id3.Id3Frame
    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.id);
        sb.append(": mimeType=");
        sb.append(this.mimeType);
        sb.append(", filename=");
        sb.append(this.filename);
        sb.append(", description=");
        sb.append(this.description);
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.mimeType);
        parcel.writeString(this.filename);
        parcel.writeString(this.description);
        parcel.writeByteArray(this.data);
    }

    /* JADX INFO: renamed from: androidx.media3.extractor.metadata.id3.GeobFrame$1 */
    class AnonymousClass1 implements Parcelable.Creator<GeobFrame> {
        AnonymousClass1() {
        }

        @Override // android.os.Parcelable.Creator
        public /* synthetic */ GeobFrame createFromParcel(Parcel parcel) {
            return new GeobFrame(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ GeobFrame[] newArray(int i) {
            return new GeobFrame[i];
        }
    }
}

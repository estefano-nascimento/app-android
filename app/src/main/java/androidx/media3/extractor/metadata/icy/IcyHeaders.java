package androidx.media3.extractor.metadata.icy;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.media3.common.Format;
import androidx.media3.common.MediaMetadata;
import androidx.media3.common.Metadata;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.Util;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public final class IcyHeaders implements Metadata.Entry {
    public static final Parcelable.Creator<IcyHeaders> CREATOR = new Parcelable.Creator<IcyHeaders>() { // from class: androidx.media3.extractor.metadata.icy.IcyHeaders.1
        @Override // android.os.Parcelable.Creator
        public /* synthetic */ IcyHeaders createFromParcel(Parcel parcel) {
            return new IcyHeaders(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ IcyHeaders[] newArray(int i) {
            return new IcyHeaders[i];
        }
    };
    public static final String REQUEST_HEADER_ENABLE_METADATA_NAME = "Icy-MetaData";
    public static final String REQUEST_HEADER_ENABLE_METADATA_VALUE = "1";
    private static final String RESPONSE_HEADER_BITRATE = "icy-br";
    private static final String RESPONSE_HEADER_GENRE = "icy-genre";
    private static final String RESPONSE_HEADER_METADATA_INTERVAL = "icy-metaint";
    private static final String RESPONSE_HEADER_NAME = "icy-name";
    private static final String RESPONSE_HEADER_PUB = "icy-pub";
    private static final String RESPONSE_HEADER_URL = "icy-url";
    private static final String TAG = "IcyHeaders";
    public final int bitrate;
    public final String genre;
    public final boolean isPublic;
    public final int metadataInterval;
    public final String name;
    public final String url;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public static IcyHeaders IsEnabledMessage(Map<String, List<String>> map) {
        int i;
        boolean z;
        String str;
        String str2;
        String str3;
        boolean zEquals;
        int i2;
        List<String> list = map.get(RESPONSE_HEADER_BITRATE);
        boolean z2 = true;
        int i3 = -1;
        if (list != null) {
            String str4 = list.get(0);
            try {
                i2 = Integer.parseInt(str4) * 1000;
            } catch (NumberFormatException unused) {
                i2 = -1;
            }
            if (i2 > 0) {
                z = true;
                i = i2;
            } else {
                try {
                    StringBuilder sb = new StringBuilder("Invalid bitrate: ");
                    sb.append(str4);
                    Log.ColorUtils(TAG, sb.toString());
                    i2 = -1;
                } catch (NumberFormatException unused2) {
                    StringBuilder sb2 = new StringBuilder("Invalid bitrate header: ");
                    sb2.append(str4);
                    Log.ColorUtils(TAG, sb2.toString());
                }
                z = false;
                i = i2;
            }
        } else {
            i = -1;
            z = false;
        }
        List<String> list2 = map.get(RESPONSE_HEADER_GENRE);
        if (list2 != null) {
            str = list2.get(0);
            z = true;
        } else {
            str = null;
        }
        List<String> list3 = map.get(RESPONSE_HEADER_NAME);
        if (list3 != null) {
            str2 = list3.get(0);
            z = true;
        } else {
            str2 = null;
        }
        List<String> list4 = map.get(RESPONSE_HEADER_URL);
        if (list4 != null) {
            str3 = list4.get(0);
            z = true;
        } else {
            str3 = null;
        }
        List<String> list5 = map.get(RESPONSE_HEADER_PUB);
        if (list5 != null) {
            zEquals = list5.get(0).equals("1");
            z = true;
        } else {
            zEquals = false;
        }
        List<String> list6 = map.get(RESPONSE_HEADER_METADATA_INTERVAL);
        if (list6 != null) {
            String str5 = list6.get(0);
            try {
                int i4 = Integer.parseInt(str5);
                if (i4 > 0) {
                    i3 = i4;
                } else {
                    try {
                        StringBuilder sb3 = new StringBuilder("Invalid metadata interval: ");
                        sb3.append(str5);
                        Log.ColorUtils(TAG, sb3.toString());
                        z2 = z;
                    } catch (NumberFormatException unused3) {
                        i3 = i4;
                        StringBuilder sb4 = new StringBuilder("Invalid metadata interval: ");
                        sb4.append(str5);
                        Log.ColorUtils(TAG, sb4.toString());
                    }
                }
                z = z2;
            } catch (NumberFormatException unused4) {
            }
        }
        if (z) {
            return new IcyHeaders(i, str, str2, str3, zEquals, i3);
        }
        return null;
    }

    public IcyHeaders(int i, String str, String str2, String str3, boolean z, int i2) {
        Assertions.ColorUtilsCompanion(i2 == -1 || i2 > 0);
        this.bitrate = i;
        this.genre = str;
        this.name = str2;
        this.url = str3;
        this.isPublic = z;
        this.metadataInterval = i2;
    }

    IcyHeaders(Parcel parcel) {
        this.bitrate = parcel.readInt();
        this.genre = parcel.readString();
        this.name = parcel.readString();
        this.url = parcel.readString();
        this.isPublic = Util.IsEnabledMessageCompanion(parcel);
        this.metadataInterval = parcel.readInt();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        IcyHeaders icyHeaders = (IcyHeaders) obj;
        return this.bitrate == icyHeaders.bitrate && Util.IsEnabledMessageCompanion(this.genre, icyHeaders.genre) && Util.IsEnabledMessageCompanion(this.name, icyHeaders.name) && Util.IsEnabledMessageCompanion(this.url, icyHeaders.url) && this.isPublic == icyHeaders.isPublic && this.metadataInterval == icyHeaders.metadataInterval;
    }

    public final int hashCode() {
        int i = this.bitrate;
        String str = this.genre;
        int iHashCode = str != null ? str.hashCode() : 0;
        String str2 = this.name;
        int iHashCode2 = str2 != null ? str2.hashCode() : 0;
        String str3 = this.url;
        return ((((((((((i + 527) * 31) + iHashCode) * 31) + iHashCode2) * 31) + (str3 != null ? str3.hashCode() : 0)) * 31) + (this.isPublic ? 1 : 0)) * 31) + this.metadataInterval;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("IcyHeaders: name=\"");
        sb.append(this.name);
        sb.append("\", genre=\"");
        sb.append(this.genre);
        sb.append("\", bitrate=");
        sb.append(this.bitrate);
        sb.append(", metadataInterval=");
        sb.append(this.metadataInterval);
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.bitrate);
        parcel.writeString(this.genre);
        parcel.writeString(this.name);
        parcel.writeString(this.url);
        Util.ColorUtilsCompanion(parcel, this.isPublic);
        parcel.writeInt(this.metadataInterval);
    }

    @Override // androidx.media3.common.Metadata.Entry
    public final void FlutterError(MediaMetadata.Builder builder) {
        String str = this.name;
        if (str != null) {
            builder.ICustomTabsService = str;
        }
        String str2 = this.genre;
        if (str2 != null) {
            builder.ArtificialStackFrames = str2;
        }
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

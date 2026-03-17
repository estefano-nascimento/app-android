package androidx.media3.common;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.media3.common.MediaMetadata;
import androidx.media3.common.util.Util;
import com.google.common.primitives.Longs;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public final class Metadata implements Parcelable {
    public static final Parcelable.Creator<Metadata> CREATOR = new Parcelable.Creator<Metadata>() { // from class: androidx.media3.common.Metadata.1
        @Override // android.os.Parcelable.Creator
        public /* synthetic */ Metadata createFromParcel(Parcel parcel) {
            return new Metadata(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ Metadata[] newArray(int i) {
            return new Metadata[i];
        }
    };
    public final Entry[] entries;
    public final long presentationTimeUs;

    public interface Entry extends Parcelable {

        /* JADX INFO: renamed from: androidx.media3.common.Metadata$Entry$-CC, reason: invalid class name */
        public final /* synthetic */ class CC {
            public static Format ColorUtils() {
                return null;
            }

            public static byte[] FlutterError() {
                return null;
            }

            public static void IsEnabledMessageCompanion() {
            }
        }

        Format ColorUtils();

        byte[] ColorUtilsCompanion();

        void FlutterError(MediaMetadata.Builder builder);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public Metadata(Entry... entryArr) {
        this(com.appsamurai.storyly.exoplayer2.common.C.TIME_UNSET, entryArr);
    }

    public Metadata(long j, Entry... entryArr) {
        this.presentationTimeUs = j;
        this.entries = entryArr;
    }

    public Metadata(List<? extends Entry> list) {
        this((Entry[]) list.toArray(new Entry[0]));
    }

    public Metadata(long j, List<? extends Entry> list) {
        this(j, (Entry[]) list.toArray(new Entry[0]));
    }

    Metadata(Parcel parcel) {
        this.entries = new Entry[parcel.readInt()];
        int i = 0;
        while (true) {
            Entry[] entryArr = this.entries;
            if (i < entryArr.length) {
                entryArr[i] = (Entry) parcel.readParcelable(Entry.class.getClassLoader());
                i++;
            } else {
                this.presentationTimeUs = parcel.readLong();
                return;
            }
        }
    }

    public final Metadata IsEnabledMessageCompanion(Entry... entryArr) {
        return entryArr.length == 0 ? this : new Metadata(this.presentationTimeUs, (Entry[]) Util.IsEnabledMessageCompanion((Object[]) this.entries, (Object[]) entryArr));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Metadata metadata = (Metadata) obj;
        return Arrays.equals(this.entries, metadata.entries) && this.presentationTimeUs == metadata.presentationTimeUs;
    }

    public final int hashCode() {
        return (Arrays.hashCode(this.entries) * 31) + Longs.hashCode(this.presentationTimeUs);
    }

    public final String toString() {
        String string;
        StringBuilder sb = new StringBuilder("entries=");
        sb.append(Arrays.toString(this.entries));
        if (this.presentationTimeUs == com.appsamurai.storyly.exoplayer2.common.C.TIME_UNSET) {
            string = "";
        } else {
            StringBuilder sb2 = new StringBuilder(", presentationTimeUs=");
            sb2.append(this.presentationTimeUs);
            string = sb2.toString();
        }
        sb.append(string);
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.entries.length);
        for (Entry entry : this.entries) {
            parcel.writeParcelable(entry, 0);
        }
        parcel.writeLong(this.presentationTimeUs);
    }
}

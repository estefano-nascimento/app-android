package androidx.media3.extractor.metadata.scte35;

import androidx.media3.common.Format;
import androidx.media3.common.MediaMetadata;
import androidx.media3.common.Metadata;

/* JADX INFO: loaded from: classes6.dex */
public abstract class SpliceCommand implements Metadata.Entry {
    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("SCTE-35 splice command: type=");
        sb.append(getClass().getSimpleName());
        return sb.toString();
    }

    @Override // androidx.media3.common.Metadata.Entry
    public /* synthetic */ void FlutterError(MediaMetadata.Builder builder) {
        Metadata.Entry.CC.IsEnabledMessageCompanion();
    }

    @Override // androidx.media3.common.Metadata.Entry
    public /* synthetic */ Format ColorUtils() {
        return Metadata.Entry.CC.ColorUtils();
    }

    @Override // androidx.media3.common.Metadata.Entry
    public /* synthetic */ byte[] ColorUtilsCompanion() {
        return Metadata.Entry.CC.FlutterError();
    }
}

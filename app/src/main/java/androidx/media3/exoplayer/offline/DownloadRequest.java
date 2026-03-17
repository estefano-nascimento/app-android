package androidx.media3.exoplayer.offline;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.media3.common.StreamKey;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Util;
import com.dynatrace.android.agent.Global;
import com.google.common.collect.ImmutableList;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public final class DownloadRequest implements Parcelable {
    public static final Parcelable.Creator<DownloadRequest> CREATOR = new Parcelable.Creator<DownloadRequest>() { // from class: androidx.media3.exoplayer.offline.DownloadRequest.1
        @Override // android.os.Parcelable.Creator
        public /* synthetic */ DownloadRequest createFromParcel(Parcel parcel) {
            return new DownloadRequest(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ DownloadRequest[] newArray(int i) {
            return new DownloadRequest[i];
        }
    };
    public final String customCacheKey;
    public final byte[] data;
    public final String id;
    public final byte[] keySetId;
    public final String mimeType;
    public final List<StreamKey> streamKeys;
    public final Uri uri;

    public static class UnsupportedRequestException extends IOException {
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public static class Builder {
        String ColorUtils;
        byte[] ColorUtilsCompanion;
        String FlutterError;
        List<StreamKey> IsEnabledMessage;
        byte[] IsEnabledMessageCompanion;
        private final Uri ToggleMessage;
        private final String ToggleMessageCompanion;

        public Builder(String str, Uri uri) {
            this.ToggleMessageCompanion = str;
            this.ToggleMessage = uri;
        }

        public final DownloadRequest IsEnabledMessage() {
            String str = this.ToggleMessageCompanion;
            Uri uri = this.ToggleMessage;
            String str2 = this.ColorUtils;
            List listOf = this.IsEnabledMessage;
            if (listOf == null) {
                listOf = ImmutableList.of();
            }
            return new DownloadRequest(str, uri, str2, listOf, this.IsEnabledMessageCompanion, this.FlutterError, this.ColorUtilsCompanion);
        }
    }

    private DownloadRequest(String str, Uri uri, String str2, List<StreamKey> list, byte[] bArr, String str3, byte[] bArr2) {
        int iIsEnabledMessageCompanion = Util.IsEnabledMessageCompanion(uri, str2);
        if (iIsEnabledMessageCompanion == 0 || iIsEnabledMessageCompanion == 2 || iIsEnabledMessageCompanion == 1) {
            boolean z = str3 == null;
            StringBuilder sb = new StringBuilder("customCacheKey must be null for type: ");
            sb.append(iIsEnabledMessageCompanion);
            Assertions.FlutterError(z, sb.toString());
        }
        this.id = str;
        this.uri = uri;
        this.mimeType = str2;
        ArrayList arrayList = new ArrayList(list);
        Collections.sort(arrayList);
        this.streamKeys = Collections.unmodifiableList(arrayList);
        this.keySetId = bArr != null ? Arrays.copyOf(bArr, bArr.length) : null;
        this.customCacheKey = str3;
        this.data = bArr2 != null ? Arrays.copyOf(bArr2, bArr2.length) : Util.ColorUtilsCompanion;
    }

    DownloadRequest(Parcel parcel) {
        this.id = (String) Util.ColorUtilsCompanion(parcel.readString());
        this.uri = Uri.parse((String) Util.ColorUtilsCompanion(parcel.readString()));
        this.mimeType = parcel.readString();
        int i = parcel.readInt();
        ArrayList arrayList = new ArrayList(i);
        for (int i2 = 0; i2 < i; i2++) {
            arrayList.add((StreamKey) parcel.readParcelable(StreamKey.class.getClassLoader()));
        }
        this.streamKeys = Collections.unmodifiableList(arrayList);
        this.keySetId = parcel.createByteArray();
        this.customCacheKey = parcel.readString();
        this.data = (byte[]) Util.ColorUtilsCompanion(parcel.createByteArray());
    }

    public final DownloadRequest FlutterError(DownloadRequest downloadRequest) {
        List listEmptyList;
        Assertions.ColorUtilsCompanion(this.id.equals(downloadRequest.id));
        if (this.streamKeys.isEmpty() || downloadRequest.streamKeys.isEmpty()) {
            listEmptyList = Collections.emptyList();
        } else {
            listEmptyList = new ArrayList(this.streamKeys);
            for (int i = 0; i < downloadRequest.streamKeys.size(); i++) {
                StreamKey streamKey = downloadRequest.streamKeys.get(i);
                if (!listEmptyList.contains(streamKey)) {
                    listEmptyList.add(streamKey);
                }
            }
        }
        return new DownloadRequest(this.id, downloadRequest.uri, downloadRequest.mimeType, listEmptyList, downloadRequest.keySetId, downloadRequest.customCacheKey, downloadRequest.data);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.mimeType);
        sb.append(Global.COLON);
        sb.append(this.id);
        return sb.toString();
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof DownloadRequest)) {
            return false;
        }
        DownloadRequest downloadRequest = (DownloadRequest) obj;
        return this.id.equals(downloadRequest.id) && this.uri.equals(downloadRequest.uri) && Util.IsEnabledMessageCompanion(this.mimeType, downloadRequest.mimeType) && this.streamKeys.equals(downloadRequest.streamKeys) && Arrays.equals(this.keySetId, downloadRequest.keySetId) && Util.IsEnabledMessageCompanion(this.customCacheKey, downloadRequest.customCacheKey) && Arrays.equals(this.data, downloadRequest.data);
    }

    public final int hashCode() {
        int iHashCode = this.id.hashCode();
        int iHashCode2 = this.uri.hashCode();
        String str = this.mimeType;
        int iHashCode3 = str != null ? str.hashCode() : 0;
        int iHashCode4 = this.streamKeys.hashCode();
        int iHashCode5 = Arrays.hashCode(this.keySetId);
        String str2 = this.customCacheKey;
        return (((((((((((iHashCode * 961) + iHashCode2) * 31) + iHashCode3) * 31) + iHashCode4) * 31) + iHashCode5) * 31) + (str2 != null ? str2.hashCode() : 0)) * 31) + Arrays.hashCode(this.data);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.id);
        parcel.writeString(this.uri.toString());
        parcel.writeString(this.mimeType);
        parcel.writeInt(this.streamKeys.size());
        for (int i2 = 0; i2 < this.streamKeys.size(); i2++) {
            parcel.writeParcelable(this.streamKeys.get(i2), 0);
        }
        parcel.writeByteArray(this.keySetId);
        parcel.writeString(this.customCacheKey);
        parcel.writeByteArray(this.data);
    }
}

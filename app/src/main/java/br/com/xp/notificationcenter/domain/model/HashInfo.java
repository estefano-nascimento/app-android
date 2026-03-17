package br.com.xp.notificationcenter.domain.model;

import com.squareup.moshi.Json;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0001\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u001a\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u000fJ&\u0010\u0011\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\u000fR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0014\u001a\u0004\b\u0016\u0010\u000f"}, d2 = {"Lbr/com/xp/notificationcenter/domain/model/HashInfo;", "", "", "hash", "environmentId", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "component1", "()Ljava/lang/String;", "component2", "copy", "(Ljava/lang/String;Ljava/lang/String;)Lbr/com/xp/notificationcenter/domain/model/HashInfo;", "toString", "Ljava/lang/String;", "getHash", "getEnvironmentId"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class HashInfo {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion;
    private final String environmentId;
    private final String hash;

    public HashInfo(@Json(name = "Hash") String str, @Json(name = "EnvironmentId") String str2) {
        Intrinsics.checkNotNullParameter(str, "");
        this.hash = str;
        this.environmentId = str2;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 33;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        if (!(other instanceof HashInfo)) {
            return false;
        }
        HashInfo hashInfo = (HashInfo) other;
        if (!Intrinsics.areEqual(hashInfo.hash, this.hash)) {
            return false;
        }
        int i4 = ColorUtilsCompanion + 61;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        if (!Intrinsics.areEqual(hashInfo.environmentId, this.environmentId)) {
            return false;
        }
        int i6 = ColorUtilsCompanion + 17;
        ColorUtils = i6 % 128;
        int i7 = i6 % 2;
        return true;
    }

    public final int hashCode() {
        int iHashCode;
        int i = 2 % 2;
        int iHashCode2 = this.hash.hashCode();
        String str = this.environmentId;
        if (str != null) {
            int i2 = ColorUtils + 73;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            iHashCode = str.hashCode();
        } else {
            iHashCode = 0;
        }
        int i4 = (iHashCode2 * 31) + iHashCode;
        int i5 = ColorUtils + 109;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return i4;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.hash;
        String str2 = this.environmentId;
        StringBuilder sb = new StringBuilder("HashInfo(hash=");
        sb.append(str);
        sb.append(", environmentId=");
        sb.append(str2);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtilsCompanion + 99;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final String getHash() {
        int i = 2 % 2;
        int i2 = ColorUtils + 69;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.hash;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getEnvironmentId() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 5;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.environmentId;
        int i5 = i2 + 41;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final HashInfo copy(@Json(name = "Hash") String hash, @Json(name = "EnvironmentId") String environmentId) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(hash, "");
        HashInfo hashInfo = new HashInfo(hash, environmentId);
        int i2 = ColorUtils + 37;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return hashInfo;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 115;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return this.environmentId;
        }
        throw null;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 75;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.hash;
        int i5 = i3 + 99;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public static /* synthetic */ HashInfo copy$default(HashInfo hashInfo, String str, String str2, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion + 77;
        int i4 = i3 % 128;
        ColorUtils = i4;
        if (i3 % 2 != 0 ? (i & 1) != 0 : (i & 1) != 0) {
            str = hashInfo.hash;
        }
        if ((i & 2) != 0) {
            int i5 = i4 + 65;
            int i6 = i5 % 128;
            ColorUtilsCompanion = i6;
            int i7 = i5 % 2;
            String str3 = hashInfo.environmentId;
            int i8 = i6 + 85;
            ColorUtils = i8 % 128;
            int i9 = i8 % 2;
            str2 = str3;
        }
        return hashInfo.copy(str, str2);
    }
}

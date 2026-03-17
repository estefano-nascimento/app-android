package br.com.xpinc.riskgenius.geniusenable.data.model;

import com.squareup.moshi.JsonClass;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;

/* JADX INFO: loaded from: classes8.dex */
@JsonClass(generateAdapter = true)
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\u000b\u001a\u00020\u00022\b\u0010\n\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0003\u0010\u0007"}, d2 = {"Lbr/com/xpinc/riskgenius/geniusenable/data/model/GeniusValidationResponse;", "", "", "isActive", "<init>", "(Z)V", "component1", "()Z", "copy", "(Z)Lbr/com/xpinc/riskgenius/geniusenable/data/model/GeniusValidationResponse;", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Z"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class GeniusValidationResponse {
    private static int ColorUtils = 0;
    private static int FlutterError = 1;
    private final boolean isActive;

    public GeniusValidationResponse(boolean z) {
        this.isActive = z;
    }

    public final String toString() {
        int i = 2 % 2;
        boolean z = this.isActive;
        StringBuilder sb = new StringBuilder("GeniusValidationResponse(isActive=");
        sb.append(z);
        sb.append(")");
        String string = sb.toString();
        int i2 = FlutterError + 51;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return string;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean isActive() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 99;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        boolean z = this.isActive;
        int i5 = i2 + 105;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return z;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtils + 99;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        int iM = UByte$$ExternalSyntheticBackport0.m(this.isActive);
        int i4 = FlutterError + 49;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return iM;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 27;
        int i4 = i3 % 128;
        ColorUtils = i4;
        int i5 = i3 % 2;
        if (this == other) {
            int i6 = i2 + 5;
            ColorUtils = i6 % 128;
            int i7 = i6 % 2;
            return true;
        }
        if (!(other instanceof GeniusValidationResponse)) {
            int i8 = i2 + 67;
            ColorUtils = i8 % 128;
            int i9 = i8 % 2;
            return false;
        }
        if (this.isActive != ((GeniusValidationResponse) other).isActive) {
            int i10 = i4 + 11;
            FlutterError = i10 % 128;
            int i11 = i10 % 2;
            return false;
        }
        int i12 = i2 + 81;
        ColorUtils = i12 % 128;
        int i13 = i12 % 2;
        return true;
    }

    public final GeniusValidationResponse copy(boolean isActive) {
        int i = 2 % 2;
        GeniusValidationResponse geniusValidationResponse = new GeniusValidationResponse(isActive);
        int i2 = FlutterError + 29;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 28 / 0;
        }
        return geniusValidationResponse;
    }

    public final boolean component1() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 17;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        boolean z = this.isActive;
        int i5 = i2 + 89;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return z;
    }

    public static /* synthetic */ GeniusValidationResponse copy$default(GeniusValidationResponse geniusValidationResponse, boolean z, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = FlutterError + 109;
        ColorUtils = i3 % 128;
        int i4 = i & 1;
        if (i3 % 2 == 0 ? i4 != 0 : i4 != 0) {
            z = geniusValidationResponse.isActive;
        }
        GeniusValidationResponse geniusValidationResponseCopy = geniusValidationResponse.copy(z);
        int i5 = ColorUtils + 93;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return geniusValidationResponseCopy;
    }
}

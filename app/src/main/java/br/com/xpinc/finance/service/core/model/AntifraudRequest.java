package br.com.xpinc.finance.service.core.model;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\n\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u000fJ2\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0018\u001a\u00020\u00022\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u0015J\u0010\u0010\u001b\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u001b\u0010\u000bJ\u001d\u0010 \u001a\u00020\u001f2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u0013¢\u0006\u0004\b \u0010!R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\"\u001a\u0004\b#\u0010\rR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010$\u001a\u0004\b%\u0010\u000fR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010$\u001a\u0004\b&\u0010\u000f"}, d2 = {"Lbr/com/xpinc/finance/service/core/model/AntifraudRequest;", "Landroid/os/Parcelable;", "", "useOverdraft", "", "amountOverdraft", "amountOverdraftBefore", "<init>", "(ZLjava/lang/Double;Ljava/lang/Double;)V", "", "toJson", "()Ljava/lang/String;", "component1", "()Z", "component2", "()Ljava/lang/Double;", "component3", "copy", "(ZLjava/lang/Double;Ljava/lang/Double;)Lbr/com/xpinc/finance/service/core/model/AntifraudRequest;", "", "describeContents", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "Z", "getUseOverdraft", "Ljava/lang/Double;", "getAmountOverdraft", "getAmountOverdraftBefore"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class AntifraudRequest implements Parcelable {
    public static final Parcelable.Creator<AntifraudRequest> CREATOR = new Creator();
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;
    private final Double amountOverdraft;
    private final Double amountOverdraftBefore;
    private final boolean useOverdraft;

    public AntifraudRequest(boolean z, Double d, Double d2) {
        this.useOverdraft = z;
        this.amountOverdraft = d;
        this.amountOverdraftBefore = d2;
    }

    public final String toJson() throws JSONException {
        int i = 2 % 2;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("useOverdraft", this.useOverdraft);
        jSONObject.put("amountOverdraft", this.amountOverdraft);
        jSONObject.put("amountOverdraftBefore", this.amountOverdraftBefore);
        String string = jSONObject.toString();
        Intrinsics.checkNotNullExpressionValue(string, "");
        int i2 = ColorUtils + 73;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(dest, "");
        dest.writeInt(this.useOverdraft ? 1 : 0);
        Double d = this.amountOverdraft;
        if (d == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeDouble(d.doubleValue());
        }
        Double d2 = this.amountOverdraftBefore;
        if (d2 != null) {
            dest.writeInt(1);
            dest.writeDouble(d2.doubleValue());
            int i2 = ColorUtils + 45;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            return;
        }
        dest.writeInt(0);
        int i4 = ColorUtilsCompanion + 89;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 71 / 0;
        }
    }

    public final String toString() {
        int i = 2 % 2;
        boolean z = this.useOverdraft;
        Double d = this.amountOverdraft;
        Double d2 = this.amountOverdraftBefore;
        StringBuilder sb = new StringBuilder("AntifraudRequest(useOverdraft=");
        sb.append(z);
        sb.append(", amountOverdraft=");
        sb.append(d);
        sb.append(", amountOverdraftBefore=");
        sb.append(d2);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtils + 1;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int iHashCode;
        int i = 2 % 2;
        int iM = UByte$$ExternalSyntheticBackport0.m(this.useOverdraft);
        Double d = this.amountOverdraft;
        if (d == null) {
            int i2 = ColorUtilsCompanion + 81;
            int i3 = i2 % 128;
            ColorUtils = i3;
            iHashCode = i2 % 2 == 0 ? 1 : 0;
            int i4 = i3 + 33;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
        } else {
            iHashCode = d.hashCode();
        }
        Double d2 = this.amountOverdraftBefore;
        return (((iM * 31) + iHashCode) * 31) + (d2 != null ? d2.hashCode() : 0);
    }

    public final boolean getUseOverdraft() {
        int i = 2 % 2;
        int i2 = ColorUtils + 1;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        boolean z = this.useOverdraft;
        int i5 = i3 + 23;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return z;
    }

    public final Double getAmountOverdraftBefore() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 119;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        Double d = this.amountOverdraftBefore;
        int i5 = i2 + 105;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final Double getAmountOverdraft() {
        int i = 2 % 2;
        int i2 = ColorUtils + 9;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        Double d = this.amountOverdraft;
        int i4 = i3 + 89;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return d;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 121;
        int i4 = i3 % 128;
        ColorUtils = i4;
        int i5 = i3 % 2;
        if (this == other) {
            int i6 = i4 + 65;
            ColorUtilsCompanion = i6 % 128;
            if (i6 % 2 == 0) {
                return true;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        if (other instanceof AntifraudRequest) {
            AntifraudRequest antifraudRequest = (AntifraudRequest) other;
            return this.useOverdraft == antifraudRequest.useOverdraft && Intrinsics.areEqual((Object) this.amountOverdraft, (Object) antifraudRequest.amountOverdraft) && Intrinsics.areEqual((Object) this.amountOverdraftBefore, (Object) antifraudRequest.amountOverdraftBefore);
        }
        int i7 = i2 + 69;
        ColorUtils = i7 % 128;
        int i8 = i7 % 2;
        return false;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        int i = 2 % 2;
        int i2 = ColorUtils + 119;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        int i5 = i3 + 17;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return 0;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<AntifraudRequest> {
        private static int ColorUtils = 0;
        private static int ColorUtilsCompanion = 1;

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ AntifraudRequest[] newArray(int i) {
            int i2 = 2 % 2;
            int i3 = ColorUtils + 101;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            AntifraudRequest[] antifraudRequestArrIsEnabledMessageCompanion = IsEnabledMessageCompanion(i);
            if (i4 == 0) {
                int i5 = 8 / 0;
            }
            return antifraudRequestArrIsEnabledMessageCompanion;
        }

        private static AntifraudRequest[] IsEnabledMessageCompanion(int i) {
            int i2 = 2 % 2;
            int i3 = ColorUtils + 65;
            int i4 = i3 % 128;
            ColorUtilsCompanion = i4;
            int i5 = i3 % 2;
            AntifraudRequest[] antifraudRequestArr = new AntifraudRequest[i];
            int i6 = i4 + 107;
            ColorUtils = i6 % 128;
            if (i6 % 2 == 0) {
                return antifraudRequestArr;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ AntifraudRequest createFromParcel(Parcel parcel) {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 85;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            AntifraudRequest antifraudRequestIsEnabledMessage = IsEnabledMessage(parcel);
            int i4 = ColorUtilsCompanion + 77;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            return antifraudRequestIsEnabledMessage;
        }

        private static AntifraudRequest IsEnabledMessage(Parcel parcel) {
            boolean z;
            Double dValueOf;
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(parcel, "");
            if (parcel.readInt() != 0) {
                z = true;
            } else {
                int i2 = ColorUtilsCompanion + 103;
                ColorUtils = i2 % 128;
                int i3 = i2 % 2;
                z = false;
            }
            Double dValueOf2 = null;
            if (parcel.readInt() == 0) {
                int i4 = ColorUtils + 9;
                ColorUtilsCompanion = i4 % 128;
                int i5 = i4 % 2;
                dValueOf = null;
            } else {
                dValueOf = Double.valueOf(parcel.readDouble());
            }
            if (parcel.readInt() == 0) {
                int i6 = ColorUtils + 65;
                ColorUtilsCompanion = i6 % 128;
                if (i6 % 2 == 0) {
                    int i7 = 94 / 0;
                }
            } else {
                dValueOf2 = Double.valueOf(parcel.readDouble());
            }
            return new AntifraudRequest(z, dValueOf, dValueOf2);
        }
    }

    public final AntifraudRequest copy(boolean useOverdraft, Double amountOverdraft, Double amountOverdraftBefore) {
        int i = 2 % 2;
        AntifraudRequest antifraudRequest = new AntifraudRequest(useOverdraft, amountOverdraft, amountOverdraftBefore);
        int i2 = ColorUtilsCompanion + 81;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return antifraudRequest;
    }

    public final Double component3() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 101;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return this.amountOverdraftBefore;
        }
        throw null;
    }

    public final Double component2() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 53;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        Double d = this.amountOverdraft;
        int i5 = i3 + 11;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return d;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean component1() {
        int i = 2 % 2;
        int i2 = ColorUtils + 23;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.useOverdraft;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ AntifraudRequest copy$default(AntifraudRequest antifraudRequest, boolean z, Double d, Double d2, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            z = antifraudRequest.useOverdraft;
        }
        if ((i & 2) != 0) {
            int i3 = ColorUtils + 39;
            ColorUtilsCompanion = i3 % 128;
            if (i3 % 2 != 0) {
                Double d3 = antifraudRequest.amountOverdraft;
                throw null;
            }
            d = antifraudRequest.amountOverdraft;
        }
        if ((i & 4) != 0) {
            int i4 = ColorUtils + 79;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            d2 = antifraudRequest.amountOverdraftBefore;
        }
        return antifraudRequest.copy(z, d, d2);
    }

    static {
        int i = IsEnabledMessageCompanion + 27;
        FlutterError = i % 128;
        if (i % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}

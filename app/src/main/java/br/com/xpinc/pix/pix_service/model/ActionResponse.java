package br.com.xpinc.pix.pix_service.model;

import com.google.firebase.analytics.FirebaseAnalytics;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\u000b\u001a\u00020\u00022\b\u0010\n\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\u0007"}, d2 = {"Lbr/com/xpinc/pix/pix_service/model/ActionResponse;", "", "", FirebaseAnalytics.Param.SUCCESS, "<init>", "(Z)V", "component1", "()Z", "copy", "(Z)Lbr/com/xpinc/pix/pix_service/model/ActionResponse;", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Z", "getSuccess"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class ActionResponse {
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;
    private final boolean success;

    public ActionResponse(boolean z) {
        this.success = z;
    }

    public final String toString() {
        int i = 2 % 2;
        boolean z = this.success;
        StringBuilder sb = new StringBuilder("ActionResponse(success=");
        sb.append(z);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtilsCompanion + 21;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return string;
        }
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = FlutterError + 5;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iM = UByte$$ExternalSyntheticBackport0.m(this.success);
        int i4 = FlutterError + 3;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return iM;
    }

    public final boolean getSuccess() {
        int i = 2 % 2;
        int i2 = FlutterError + 113;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        boolean z = this.success;
        int i4 = i3 + 1;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 85 / 0;
        }
        return z;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 15;
        int i4 = i3 % 128;
        ColorUtilsCompanion = i4;
        int i5 = i3 % 2;
        if (this == other) {
            int i6 = i2 + 117;
            ColorUtilsCompanion = i6 % 128;
            int i7 = i6 % 2;
            return true;
        }
        if (other instanceof ActionResponse) {
            return this.success == ((ActionResponse) other).success;
        }
        int i8 = i4 + 49;
        FlutterError = i8 % 128;
        int i9 = i8 % 2;
        return false;
    }

    public final ActionResponse copy(boolean success) {
        int i = 2 % 2;
        ActionResponse actionResponse = new ActionResponse(success);
        int i2 = FlutterError + 55;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return actionResponse;
        }
        throw null;
    }

    public final boolean component1() {
        int i = 2 % 2;
        int i2 = FlutterError + 19;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        boolean z = this.success;
        if (i3 == 0) {
            int i4 = 10 / 0;
        }
        return z;
    }

    public static /* synthetic */ ActionResponse copy$default(ActionResponse actionResponse, boolean z, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion;
        int i4 = i3 + 11;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        if ((i & 1) != 0) {
            int i6 = i3 + 93;
            FlutterError = i6 % 128;
            if (i6 % 2 != 0) {
                boolean z2 = actionResponse.success;
                throw null;
            }
            z = actionResponse.success;
        }
        return actionResponse.copy(z);
    }
}

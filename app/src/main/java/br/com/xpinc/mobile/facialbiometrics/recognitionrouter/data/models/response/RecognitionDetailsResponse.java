package br.com.xpinc.mobile.facialbiometrics.recognitionrouter.data.models.response;

import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\tJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\tJ.\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u000f\u001a\u00020\u00022\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\tR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0017\u001a\u0004\b\u0019\u0010\tR\u001a\u0010\u0005\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0017\u001a\u0004\b\u001a\u0010\t"}, d2 = {"Lbr/com/xpinc/mobile/facialbiometrics/recognitionrouter/data/models/response/RecognitionDetailsResponse;", "", "", "hasRecognition", "canRegister", "requiredRecognition", "<init>", "(ZZZ)V", "component1", "()Z", "component2", "component3", "copy", "(ZZZ)Lbr/com/xpinc/mobile/facialbiometrics/recognitionrouter/data/models/response/RecognitionDetailsResponse;", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Z", "getHasRecognition", "getCanRegister", "getRequiredRecognition"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class RecognitionDetailsResponse {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessageCompanion;
    private final boolean canRegister;
    private final boolean hasRecognition;
    private final boolean requiredRecognition;

    public RecognitionDetailsResponse(boolean z, boolean z2, boolean z3) {
        this.hasRecognition = z;
        this.canRegister = z2;
        this.requiredRecognition = z3;
    }

    public final String toString() {
        int i = 2 % 2;
        boolean z = this.hasRecognition;
        boolean z2 = this.canRegister;
        boolean z3 = this.requiredRecognition;
        StringBuilder sb = new StringBuilder("RecognitionDetailsResponse(hasRecognition=");
        sb.append(z);
        sb.append(", canRegister=");
        sb.append(z2);
        sb.append(", requiredRecognition=");
        sb.append(z3);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessageCompanion + 9;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return string;
        }
        throw null;
    }

    public final int hashCode() {
        int iM;
        boolean z;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 61;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            iM = (UByte$$ExternalSyntheticBackport0.m(this.hasRecognition) - 55) * UByte$$ExternalSyntheticBackport0.m(this.canRegister) * 48;
            z = this.requiredRecognition;
        } else {
            iM = ((UByte$$ExternalSyntheticBackport0.m(this.hasRecognition) * 31) + UByte$$ExternalSyntheticBackport0.m(this.canRegister)) * 31;
            z = this.requiredRecognition;
        }
        int iM2 = iM + UByte$$ExternalSyntheticBackport0.m(z);
        int i3 = IsEnabledMessageCompanion + 49;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        return iM2;
    }

    public final boolean getRequiredRecognition() {
        boolean z;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 101;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            z = this.requiredRecognition;
            int i4 = 92 / 0;
        } else {
            z = this.requiredRecognition;
        }
        int i5 = i2 + 79;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return z;
    }

    public final boolean getHasRecognition() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 45;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        boolean z = this.hasRecognition;
        int i5 = i2 + 103;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return z;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean getCanRegister() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 37;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        boolean z = this.canRegister;
        int i5 = i3 + 19;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return z;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 123;
        int i4 = i3 % 128;
        IsEnabledMessageCompanion = i4;
        int i5 = i3 % 2;
        if (this == other) {
            int i6 = i2 + 39;
            IsEnabledMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
            return true;
        }
        if (!(other instanceof RecognitionDetailsResponse)) {
            int i8 = i4 + 105;
            ColorUtilsCompanion = i8 % 128;
            if (i8 % 2 == 0) {
                int i9 = 47 / 0;
            }
            return false;
        }
        RecognitionDetailsResponse recognitionDetailsResponse = (RecognitionDetailsResponse) other;
        if (this.hasRecognition != recognitionDetailsResponse.hasRecognition) {
            int i10 = i4 + 107;
            ColorUtilsCompanion = i10 % 128;
            int i11 = i10 % 2;
            return false;
        }
        if (this.canRegister != recognitionDetailsResponse.canRegister || this.requiredRecognition != recognitionDetailsResponse.requiredRecognition) {
            return false;
        }
        int i12 = i4 + 83;
        ColorUtilsCompanion = i12 % 128;
        int i13 = i12 % 2;
        return true;
    }

    public final RecognitionDetailsResponse copy(boolean hasRecognition, boolean canRegister, boolean requiredRecognition) {
        int i = 2 % 2;
        RecognitionDetailsResponse recognitionDetailsResponse = new RecognitionDetailsResponse(hasRecognition, canRegister, requiredRecognition);
        int i2 = IsEnabledMessageCompanion + 71;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return recognitionDetailsResponse;
        }
        throw null;
    }

    public final boolean component3() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 105;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        boolean z = this.requiredRecognition;
        int i5 = i2 + 107;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return z;
    }

    public final boolean component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 27;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        boolean z = this.canRegister;
        if (i3 == 0) {
            int i4 = 90 / 0;
        }
        return z;
    }

    public final boolean component1() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 111;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        boolean z = this.hasRecognition;
        int i5 = i2 + 125;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return z;
    }

    public static /* synthetic */ RecognitionDetailsResponse copy$default(RecognitionDetailsResponse recognitionDetailsResponse, boolean z, boolean z2, boolean z3, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion + 43;
        int i4 = i3 % 128;
        IsEnabledMessageCompanion = i4;
        if (i3 % 2 == 0 && (i & 1) != 0) {
            int i5 = i4 + 11;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            z = recognitionDetailsResponse.hasRecognition;
            if (i6 == 0) {
                int i7 = 5 / 0;
            }
        }
        if ((i & 2) != 0) {
            z2 = recognitionDetailsResponse.canRegister;
        }
        if ((i & 4) != 0) {
            z3 = recognitionDetailsResponse.requiredRecognition;
        }
        RecognitionDetailsResponse recognitionDetailsResponseCopy = recognitionDetailsResponse.copy(z, z2, z3);
        int i8 = ColorUtilsCompanion + 37;
        IsEnabledMessageCompanion = i8 % 128;
        if (i8 % 2 == 0) {
            return recognitionDetailsResponseCopy;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }
}

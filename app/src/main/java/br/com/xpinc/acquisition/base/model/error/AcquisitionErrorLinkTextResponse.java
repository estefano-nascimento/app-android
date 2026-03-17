package br.com.xpinc.acquisition.base.model.error;

import br.com.xpinc.acquisition.base.model.AcquisitionActionResponse;
import com.squareup.moshi.JsonClass;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@JsonClass(generateAdapter = true)
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ$\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0015\u0010\tR\u001a\u0010\u0003\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0016\u001a\u0004\b\u0017\u0010\tR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0018\u001a\u0004\b\u0019\u0010\u000b"}, d2 = {"Lbr/com/xpinc/acquisition/base/model/error/AcquisitionErrorLinkTextResponse;", "", "", "label", "Lbr/com/xpinc/acquisition/base/model/AcquisitionActionResponse;", "androidAction", "<init>", "(Ljava/lang/String;Lbr/com/xpinc/acquisition/base/model/AcquisitionActionResponse;)V", "component1", "()Ljava/lang/String;", "component2", "()Lbr/com/xpinc/acquisition/base/model/AcquisitionActionResponse;", "copy", "(Ljava/lang/String;Lbr/com/xpinc/acquisition/base/model/AcquisitionActionResponse;)Lbr/com/xpinc/acquisition/base/model/error/AcquisitionErrorLinkTextResponse;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getLabel", "Lbr/com/xpinc/acquisition/base/model/AcquisitionActionResponse;", "getAndroidAction"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class AcquisitionErrorLinkTextResponse {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessage;
    private final AcquisitionActionResponse androidAction;
    private final String label;

    public AcquisitionErrorLinkTextResponse(String str, AcquisitionActionResponse acquisitionActionResponse) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(acquisitionActionResponse, "");
        this.label = str;
        this.androidAction = acquisitionActionResponse;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.label;
        AcquisitionActionResponse acquisitionActionResponse = this.androidAction;
        StringBuilder sb = new StringBuilder("AcquisitionErrorLinkTextResponse(label=");
        sb.append(str);
        sb.append(", androidAction=");
        sb.append(acquisitionActionResponse);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessage + 71;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 5;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = this.label.hashCode();
        return i3 != 0 ? (iHashCode >>> 28) / this.androidAction.hashCode() : (iHashCode * 31) + this.androidAction.hashCode();
    }

    public final String getLabel() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 121;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        String str = this.label;
        int i4 = i3 + 99;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 3 / 0;
        }
        return str;
    }

    public final AcquisitionActionResponse getAndroidAction() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 123;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        AcquisitionActionResponse acquisitionActionResponse = this.androidAction;
        if (i3 == 0) {
            int i4 = 79 / 0;
        }
        return acquisitionActionResponse;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof AcquisitionErrorLinkTextResponse)) {
            int i2 = IsEnabledMessage + 17;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            return false;
        }
        AcquisitionErrorLinkTextResponse acquisitionErrorLinkTextResponse = (AcquisitionErrorLinkTextResponse) other;
        if (!Intrinsics.areEqual(this.label, acquisitionErrorLinkTextResponse.label)) {
            int i4 = IsEnabledMessage + 125;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.androidAction, acquisitionErrorLinkTextResponse.androidAction)) {
            int i6 = IsEnabledMessage + 117;
            ColorUtilsCompanion = i6 % 128;
            int i7 = i6 % 2;
            return false;
        }
        int i8 = IsEnabledMessage + 35;
        ColorUtilsCompanion = i8 % 128;
        if (i8 % 2 == 0) {
            int i9 = 84 / 0;
        }
        return true;
    }

    public final AcquisitionErrorLinkTextResponse copy(String label, AcquisitionActionResponse androidAction) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(label, "");
        Intrinsics.checkNotNullParameter(androidAction, "");
        AcquisitionErrorLinkTextResponse acquisitionErrorLinkTextResponse = new AcquisitionErrorLinkTextResponse(label, androidAction);
        int i2 = IsEnabledMessage + 121;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return acquisitionErrorLinkTextResponse;
    }

    public final AcquisitionActionResponse component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 21;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        AcquisitionActionResponse acquisitionActionResponse = this.androidAction;
        int i5 = i2 + 105;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return acquisitionActionResponse;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 117;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        String str = this.label;
        int i4 = i2 + 83;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public static /* synthetic */ AcquisitionErrorLinkTextResponse copy$default(AcquisitionErrorLinkTextResponse acquisitionErrorLinkTextResponse, String str, AcquisitionActionResponse acquisitionActionResponse, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            str = acquisitionErrorLinkTextResponse.label;
            int i3 = IsEnabledMessage + 49;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
        }
        if ((i & 2) != 0) {
            int i5 = IsEnabledMessage + 25;
            ColorUtilsCompanion = i5 % 128;
            if (i5 % 2 == 0) {
                acquisitionActionResponse = acquisitionErrorLinkTextResponse.androidAction;
                int i6 = 68 / 0;
            } else {
                acquisitionActionResponse = acquisitionErrorLinkTextResponse.androidAction;
            }
        }
        AcquisitionErrorLinkTextResponse acquisitionErrorLinkTextResponseCopy = acquisitionErrorLinkTextResponse.copy(str, acquisitionActionResponse);
        int i7 = ColorUtilsCompanion + 3;
        IsEnabledMessage = i7 % 128;
        if (i7 % 2 == 0) {
            return acquisitionErrorLinkTextResponseCopy;
        }
        throw null;
    }
}

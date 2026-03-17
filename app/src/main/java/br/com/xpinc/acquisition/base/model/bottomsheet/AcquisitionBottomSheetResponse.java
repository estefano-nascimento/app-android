package br.com.xpinc.acquisition.base.model.bottomsheet;

import br.com.xpinc.acquisition.base.model.button.AcquisitionLinkTextButtonDataResponse;
import com.squareup.moshi.JsonClass;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@JsonClass(generateAdapter = true)
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B=\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0012\u0010\f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\rJ\u0018\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0012\u0010\u0011\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012JF\u0010\u0013\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u001a\u001a\u00020\u0019HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001c\u0010\rR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u001d\u001a\u0004\b\u001e\u0010\rR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001d\u001a\u0004\b\u001f\u0010\rR\"\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010 \u001a\u0004\b!\u0010\u0010R\u001c\u0010\t\u001a\u0004\u0018\u00010\b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\"\u001a\u0004\b#\u0010\u0012"}, d2 = {"Lbr/com/xpinc/acquisition/base/model/bottomsheet/AcquisitionBottomSheetResponse;", "", "", "title", "buttonTitle", "", "Lbr/com/xpinc/acquisition/base/model/bottomsheet/AcquisitionTitleDescriptionResponse;", "body", "Lbr/com/xpinc/acquisition/base/model/button/AcquisitionLinkTextButtonDataResponse;", "linkButton", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lbr/com/xpinc/acquisition/base/model/button/AcquisitionLinkTextButtonDataResponse;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "()Ljava/util/List;", "component4", "()Lbr/com/xpinc/acquisition/base/model/button/AcquisitionLinkTextButtonDataResponse;", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lbr/com/xpinc/acquisition/base/model/button/AcquisitionLinkTextButtonDataResponse;)Lbr/com/xpinc/acquisition/base/model/bottomsheet/AcquisitionBottomSheetResponse;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getTitle", "getButtonTitle", "Ljava/util/List;", "getBody", "Lbr/com/xpinc/acquisition/base/model/button/AcquisitionLinkTextButtonDataResponse;", "getLinkButton"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class AcquisitionBottomSheetResponse {
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    private final List<AcquisitionTitleDescriptionResponse> body;
    private final String buttonTitle;
    private final AcquisitionLinkTextButtonDataResponse linkButton;
    private final String title;

    public AcquisitionBottomSheetResponse(String str, String str2, List<AcquisitionTitleDescriptionResponse> list, AcquisitionLinkTextButtonDataResponse acquisitionLinkTextButtonDataResponse) {
        this.title = str;
        this.buttonTitle = str2;
        this.body = list;
        this.linkButton = acquisitionLinkTextButtonDataResponse;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ AcquisitionBottomSheetResponse(String str, String str2, List list, AcquisitionLinkTextButtonDataResponse acquisitionLinkTextButtonDataResponse, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 1) != 0) {
            int i2 = FlutterError + 25;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                int i3 = 3 % 5;
            } else {
                int i4 = 2 % 2;
            }
            str = null;
        }
        if ((i & 2) != 0) {
            int i5 = FlutterError + 91;
            ColorUtilsCompanion = i5 % 128;
            if (i5 % 2 != 0) {
                int i6 = 60 / 0;
            }
            int i7 = 2 % 2;
            str2 = null;
        }
        if ((i & 4) != 0) {
            int i8 = ColorUtilsCompanion + 23;
            FlutterError = i8 % 128;
            if (i8 % 2 == 0) {
                throw null;
            }
            list = null;
        }
        if ((i & 8) != 0) {
            int i9 = 2 % 2;
            acquisitionLinkTextButtonDataResponse = null;
        }
        this(str, str2, list, acquisitionLinkTextButtonDataResponse);
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.title;
        String str2 = this.buttonTitle;
        List<AcquisitionTitleDescriptionResponse> list = this.body;
        AcquisitionLinkTextButtonDataResponse acquisitionLinkTextButtonDataResponse = this.linkButton;
        StringBuilder sb = new StringBuilder("AcquisitionBottomSheetResponse(title=");
        sb.append(str);
        sb.append(", buttonTitle=");
        sb.append(str2);
        sb.append(", body=");
        sb.append(list);
        sb.append(", linkButton=");
        sb.append(acquisitionLinkTextButtonDataResponse);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtilsCompanion + 101;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x001c A[PHI: r1 r3
      0x001c: PHI (r1v13 java.lang.String) = (r1v4 java.lang.String), (r1v15 java.lang.String) binds: [B:8:0x0018, B:5:0x0012] A[DONT_GENERATE, DONT_INLINE]
      0x001c: PHI (r3v8 int) = (r3v0 int), (r3v9 int) binds: [B:8:0x0018, B:5:0x0012] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x001a A[PHI: r3
      0x001a: PHI (r3v1 int) = (r3v0 int), (r3v9 int) binds: [B:8:0x0018, B:5:0x0012] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int hashCode() {
        /*
            r7 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.acquisition.base.model.bottomsheet.AcquisitionBottomSheetResponse.ColorUtilsCompanion
            int r1 = r1 + 85
            int r2 = r1 % 128
            br.com.xpinc.acquisition.base.model.bottomsheet.AcquisitionBottomSheetResponse.FlutterError = r2
            int r1 = r1 % r0
            r2 = 0
            if (r1 != 0) goto L15
            java.lang.String r1 = r7.title
            r3 = 1
            if (r1 != 0) goto L1c
            goto L1a
        L15:
            java.lang.String r1 = r7.title
            r3 = r2
            if (r1 != 0) goto L1c
        L1a:
            r1 = r2
            goto L20
        L1c:
            int r1 = r1.hashCode()
        L20:
            java.lang.String r4 = r7.buttonTitle
            if (r4 != 0) goto L2f
            int r4 = br.com.xpinc.acquisition.base.model.bottomsheet.AcquisitionBottomSheetResponse.ColorUtilsCompanion
            int r4 = r4 + 109
            int r5 = r4 % 128
            br.com.xpinc.acquisition.base.model.bottomsheet.AcquisitionBottomSheetResponse.FlutterError = r5
            int r4 = r4 % r0
            r4 = r2
            goto L33
        L2f:
            int r4 = r4.hashCode()
        L33:
            java.util.List<br.com.xpinc.acquisition.base.model.bottomsheet.AcquisitionTitleDescriptionResponse> r5 = r7.body
            if (r5 != 0) goto L38
            goto L3c
        L38:
            int r2 = r5.hashCode()
        L3c:
            br.com.xpinc.acquisition.base.model.button.AcquisitionLinkTextButtonDataResponse r5 = r7.linkButton
            if (r5 == 0) goto L61
            int r3 = br.com.xpinc.acquisition.base.model.bottomsheet.AcquisitionBottomSheetResponse.ColorUtilsCompanion
            int r3 = r3 + 63
            int r6 = r3 % 128
            br.com.xpinc.acquisition.base.model.bottomsheet.AcquisitionBottomSheetResponse.FlutterError = r6
            int r3 = r3 % r0
            if (r3 == 0) goto L59
            int r3 = r5.hashCode()
            int r5 = br.com.xpinc.acquisition.base.model.bottomsheet.AcquisitionBottomSheetResponse.FlutterError
            int r5 = r5 + 57
            int r6 = r5 % 128
            br.com.xpinc.acquisition.base.model.bottomsheet.AcquisitionBottomSheetResponse.ColorUtilsCompanion = r6
            int r5 = r5 % r0
            goto L61
        L59:
            r5.hashCode()
            r0 = 0
            r0.hashCode()
            throw r0
        L61:
            int r1 = r1 * 31
            int r1 = r1 + r4
            int r1 = r1 * 31
            int r1 = r1 + r2
            int r1 = r1 * 31
            int r1 = r1 + r3
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.acquisition.base.model.bottomsheet.AcquisitionBottomSheetResponse.hashCode():int");
    }

    public final String getTitle() {
        String str;
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 65;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            str = this.title;
            int i4 = 50 / 0;
        } else {
            str = this.title;
        }
        int i5 = i2 + 107;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 70 / 0;
        }
        return str;
    }

    public final AcquisitionLinkTextButtonDataResponse getLinkButton() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 77;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        AcquisitionLinkTextButtonDataResponse acquisitionLinkTextButtonDataResponse = this.linkButton;
        int i5 = i2 + 107;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 39 / 0;
        }
        return acquisitionLinkTextButtonDataResponse;
    }

    public final String getButtonTitle() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 55;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.buttonTitle;
        int i5 = i2 + 55;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final List<AcquisitionTitleDescriptionResponse> getBody() {
        int i = 2 % 2;
        int i2 = FlutterError + 29;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.body;
        }
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof AcquisitionBottomSheetResponse)) {
            return false;
        }
        AcquisitionBottomSheetResponse acquisitionBottomSheetResponse = (AcquisitionBottomSheetResponse) other;
        if (!Intrinsics.areEqual(this.title, acquisitionBottomSheetResponse.title) || !Intrinsics.areEqual(this.buttonTitle, acquisitionBottomSheetResponse.buttonTitle)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.body, acquisitionBottomSheetResponse.body)) {
            int i2 = FlutterError + 35;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            return false;
        }
        if (Intrinsics.areEqual(this.linkButton, acquisitionBottomSheetResponse.linkButton)) {
            int i4 = FlutterError + 91;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            return true;
        }
        int i6 = FlutterError + 19;
        ColorUtilsCompanion = i6 % 128;
        int i7 = i6 % 2;
        return false;
    }

    public final AcquisitionBottomSheetResponse copy(String title, String buttonTitle, List<AcquisitionTitleDescriptionResponse> body, AcquisitionLinkTextButtonDataResponse linkButton) {
        int i = 2 % 2;
        AcquisitionBottomSheetResponse acquisitionBottomSheetResponse = new AcquisitionBottomSheetResponse(title, buttonTitle, body, linkButton);
        int i2 = ColorUtilsCompanion + 123;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return acquisitionBottomSheetResponse;
    }

    public final AcquisitionLinkTextButtonDataResponse component4() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 45;
        FlutterError = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        AcquisitionLinkTextButtonDataResponse acquisitionLinkTextButtonDataResponse = this.linkButton;
        int i4 = i2 + 29;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return acquisitionLinkTextButtonDataResponse;
    }

    public final List<AcquisitionTitleDescriptionResponse> component3() {
        int i = 2 % 2;
        int i2 = FlutterError + 45;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        List<AcquisitionTitleDescriptionResponse> list = this.body;
        int i4 = i3 + 101;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return list;
        }
        throw null;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 3;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.buttonTitle;
        int i5 = i2 + 123;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 79;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        String str = this.title;
        if (i3 == 0) {
            int i4 = 86 / 0;
        }
        return str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AcquisitionBottomSheetResponse copy$default(AcquisitionBottomSheetResponse acquisitionBottomSheetResponse, String str, String str2, List list, AcquisitionLinkTextButtonDataResponse acquisitionLinkTextButtonDataResponse, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = FlutterError + 77;
        int i4 = i3 % 128;
        ColorUtilsCompanion = i4;
        if (i3 % 2 == 0 ? (i & 1) != 0 : (i & 1) != 0) {
            str = acquisitionBottomSheetResponse.title;
        }
        if ((i & 2) != 0) {
            str2 = acquisitionBottomSheetResponse.buttonTitle;
        }
        if ((i & 4) != 0) {
            int i5 = i4 + 69;
            FlutterError = i5 % 128;
            if (i5 % 2 == 0) {
                List<AcquisitionTitleDescriptionResponse> list2 = acquisitionBottomSheetResponse.body;
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
            list = acquisitionBottomSheetResponse.body;
        }
        if ((i & 8) != 0) {
            acquisitionLinkTextButtonDataResponse = acquisitionBottomSheetResponse.linkButton;
            int i6 = FlutterError + 79;
            ColorUtilsCompanion = i6 % 128;
            int i7 = i6 % 2;
        }
        return acquisitionBottomSheetResponse.copy(str, str2, list, acquisitionLinkTextButtonDataResponse);
    }

    public AcquisitionBottomSheetResponse() {
        this(null, null, null, null, 15, null);
    }
}

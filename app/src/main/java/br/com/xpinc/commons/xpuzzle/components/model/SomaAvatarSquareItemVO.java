package br.com.xpinc.commons.xpuzzle.components.model;

import br.com.xpinc.mobile.commons.dynamic.data.model.AnalyticsModel;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.squareup.moshi.Json;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
@JsonIgnoreProperties(ignoreUnknown = true)
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\n\b\u0003\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u0012\u0010\u000b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0012\u0010\r\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\fJ\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J@\u0010\u0012\u001a\u00020\u00002\n\b\u0003\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0019\u001a\u00020\u0018HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001b\u0010\fR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u001c\u001a\u0004\b\u001d\u0010\fR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001e\u001a\u0004\b\u001f\u0010\u000eR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001c\u001a\u0004\b \u0010\fR\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010!\u001a\u0004\b\"\u0010\u0011"}, d2 = {"Lbr/com/xpinc/commons/xpuzzle/components/model/SomaAvatarSquareItemVO;", "", "", "title", "Lbr/com/xpinc/commons/xpuzzle/components/model/SomaAvatarSquareItemImageTypeVO;", "imageType", "action", "Lbr/com/xpinc/mobile/commons/dynamic/data/model/AnalyticsModel;", "analyticsModel", "<init>", "(Ljava/lang/String;Lbr/com/xpinc/commons/xpuzzle/components/model/SomaAvatarSquareItemImageTypeVO;Ljava/lang/String;Lbr/com/xpinc/mobile/commons/dynamic/data/model/AnalyticsModel;)V", "component1", "()Ljava/lang/String;", "component2", "()Lbr/com/xpinc/commons/xpuzzle/components/model/SomaAvatarSquareItemImageTypeVO;", "component3", "component4", "()Lbr/com/xpinc/mobile/commons/dynamic/data/model/AnalyticsModel;", "copy", "(Ljava/lang/String;Lbr/com/xpinc/commons/xpuzzle/components/model/SomaAvatarSquareItemImageTypeVO;Ljava/lang/String;Lbr/com/xpinc/mobile/commons/dynamic/data/model/AnalyticsModel;)Lbr/com/xpinc/commons/xpuzzle/components/model/SomaAvatarSquareItemVO;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getTitle", "Lbr/com/xpinc/commons/xpuzzle/components/model/SomaAvatarSquareItemImageTypeVO;", "getImageType", "getAction", "Lbr/com/xpinc/mobile/commons/dynamic/data/model/AnalyticsModel;", "getAnalyticsModel"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class SomaAvatarSquareItemVO {
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    private final String action;
    private final AnalyticsModel analyticsModel;
    private final SomaAvatarSquareItemImageTypeVO imageType;
    private final String title;

    public SomaAvatarSquareItemVO(@JsonProperty("title") String str, @JsonProperty("imageType") SomaAvatarSquareItemImageTypeVO somaAvatarSquareItemImageTypeVO, @JsonProperty("action") String str2, @JsonProperty("analytics") @Json(name = "analytics") AnalyticsModel analyticsModel) {
        this.title = str;
        this.imageType = somaAvatarSquareItemImageTypeVO;
        this.action = str2;
        this.analyticsModel = analyticsModel;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ SomaAvatarSquareItemVO(String str, SomaAvatarSquareItemImageTypeVO somaAvatarSquareItemImageTypeVO, String str2, AnalyticsModel analyticsModel, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 1) != 0) {
            int i2 = ColorUtilsCompanion + 99;
            FlutterError = i2 % 128;
            if (i2 % 2 == 0) {
                int i3 = 65 / 0;
            }
            int i4 = 2 % 2;
            str = null;
        }
        if ((i & 2) != 0) {
            int i5 = 2 % 2;
            somaAvatarSquareItemImageTypeVO = null;
        }
        if ((i & 4) != 0) {
            int i6 = FlutterError + 51;
            ColorUtilsCompanion = i6 % 128;
            int i7 = i6 % 2;
            int i8 = 2 % 2;
            str2 = null;
        }
        if ((i & 8) != 0) {
            int i9 = ColorUtilsCompanion + 55;
            FlutterError = i9 % 128;
            if (i9 % 2 == 0) {
                throw null;
            }
            analyticsModel = null;
        }
        this(str, somaAvatarSquareItemImageTypeVO, str2, analyticsModel);
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.title;
        SomaAvatarSquareItemImageTypeVO somaAvatarSquareItemImageTypeVO = this.imageType;
        String str2 = this.action;
        AnalyticsModel analyticsModel = this.analyticsModel;
        StringBuilder sb = new StringBuilder("SomaAvatarSquareItemVO(title=");
        sb.append(str);
        sb.append(", imageType=");
        sb.append(somaAvatarSquareItemImageTypeVO);
        sb.append(", action=");
        sb.append(str2);
        sb.append(", analyticsModel=");
        sb.append(analyticsModel);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtilsCompanion + 21;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int iHashCode;
        int iHashCode2;
        int i = 2 % 2;
        String str = this.title;
        if (str == null) {
            int i2 = ColorUtilsCompanion + 31;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            iHashCode = 0;
        } else {
            iHashCode = str.hashCode();
        }
        SomaAvatarSquareItemImageTypeVO somaAvatarSquareItemImageTypeVO = this.imageType;
        if (somaAvatarSquareItemImageTypeVO == null) {
            iHashCode2 = 0;
        } else {
            iHashCode2 = somaAvatarSquareItemImageTypeVO.hashCode();
            int i4 = ColorUtilsCompanion + 61;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
        }
        String str2 = this.action;
        int iHashCode3 = str2 == null ? 0 : str2.hashCode();
        AnalyticsModel analyticsModel = this.analyticsModel;
        return (((((iHashCode * 31) + iHashCode2) * 31) + iHashCode3) * 31) + (analyticsModel != null ? analyticsModel.hashCode() : 0);
    }

    public final String getTitle() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 111;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.title;
        int i5 = i3 + 91;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final SomaAvatarSquareItemImageTypeVO getImageType() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 105;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        SomaAvatarSquareItemImageTypeVO somaAvatarSquareItemImageTypeVO = this.imageType;
        if (i3 == 0) {
            int i4 = 11 / 0;
        }
        return somaAvatarSquareItemImageTypeVO;
    }

    public final AnalyticsModel getAnalyticsModel() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 13;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return this.analyticsModel;
        }
        throw null;
    }

    public final String getAction() {
        String str;
        int i = 2 % 2;
        int i2 = FlutterError + 35;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        if (i2 % 2 != 0) {
            str = this.action;
            int i4 = 68 / 0;
        } else {
            str = this.action;
        }
        int i5 = i3 + 31;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x001b, code lost:
    
        if ((r6 instanceof br.com.xpinc.commons.xpuzzle.components.model.SomaAvatarSquareItemVO) != false) goto L13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x001d, code lost:
    
        r2 = r2 + 115;
        br.com.xpinc.commons.xpuzzle.components.model.SomaAvatarSquareItemVO.FlutterError = r2 % 128;
        r2 = r2 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0024, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0025, code lost:
    
        r6 = (br.com.xpinc.commons.xpuzzle.components.model.SomaAvatarSquareItemVO) r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x002f, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r5.title, r6.title) != false) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0031, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x003a, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r5.imageType, r6.imageType) == false) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0044, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r5.action, r6.action) != false) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0046, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x004f, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r5.analyticsModel, r6.analyticsModel) != false) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0051, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0052, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0053, code lost:
    
        r6 = br.com.xpinc.commons.xpuzzle.components.model.SomaAvatarSquareItemVO.FlutterError + 115;
        br.com.xpinc.commons.xpuzzle.components.model.SomaAvatarSquareItemVO.ColorUtilsCompanion = r6 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x005c, code lost:
    
        if ((r6 % 2) == 0) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x005e, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x005f, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0013, code lost:
    
        if (r5 == r6) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0016, code lost:
    
        if (r5 == r6) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0018, code lost:
    
        return true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean equals(java.lang.Object r6) {
        /*
            r5 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.commons.xpuzzle.components.model.SomaAvatarSquareItemVO.FlutterError
            int r1 = r1 + 89
            int r2 = r1 % 128
            br.com.xpinc.commons.xpuzzle.components.model.SomaAvatarSquareItemVO.ColorUtilsCompanion = r2
            int r1 = r1 % r0
            r3 = 1
            r4 = 0
            if (r1 == 0) goto L16
            r1 = 25
            int r1 = r1 / r4
            if (r5 != r6) goto L19
            goto L18
        L16:
            if (r5 != r6) goto L19
        L18:
            return r3
        L19:
            boolean r1 = r6 instanceof br.com.xpinc.commons.xpuzzle.components.model.SomaAvatarSquareItemVO
            if (r1 != 0) goto L25
            int r2 = r2 + 115
            int r6 = r2 % 128
            br.com.xpinc.commons.xpuzzle.components.model.SomaAvatarSquareItemVO.FlutterError = r6
            int r2 = r2 % r0
            return r4
        L25:
            br.com.xpinc.commons.xpuzzle.components.model.SomaAvatarSquareItemVO r6 = (br.com.xpinc.commons.xpuzzle.components.model.SomaAvatarSquareItemVO) r6
            java.lang.String r1 = r5.title
            java.lang.String r2 = r6.title
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r2)
            if (r1 != 0) goto L32
            return r4
        L32:
            br.com.xpinc.commons.xpuzzle.components.model.SomaAvatarSquareItemImageTypeVO r1 = r5.imageType
            br.com.xpinc.commons.xpuzzle.components.model.SomaAvatarSquareItemImageTypeVO r2 = r6.imageType
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r2)
            if (r1 == 0) goto L53
            java.lang.String r0 = r5.action
            java.lang.String r1 = r6.action
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            if (r0 != 0) goto L47
            return r4
        L47:
            br.com.xpinc.mobile.commons.dynamic.data.model.AnalyticsModel r0 = r5.analyticsModel
            br.com.xpinc.mobile.commons.dynamic.data.model.AnalyticsModel r6 = r6.analyticsModel
            boolean r6 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r6)
            if (r6 != 0) goto L52
            return r4
        L52:
            return r3
        L53:
            int r6 = br.com.xpinc.commons.xpuzzle.components.model.SomaAvatarSquareItemVO.FlutterError
            int r6 = r6 + 115
            int r1 = r6 % 128
            br.com.xpinc.commons.xpuzzle.components.model.SomaAvatarSquareItemVO.ColorUtilsCompanion = r1
            int r6 = r6 % r0
            if (r6 == 0) goto L5f
            return r3
        L5f:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.commons.xpuzzle.components.model.SomaAvatarSquareItemVO.equals(java.lang.Object):boolean");
    }

    public final SomaAvatarSquareItemVO copy(@JsonProperty("title") String title, @JsonProperty("imageType") SomaAvatarSquareItemImageTypeVO imageType, @JsonProperty("action") String action, @JsonProperty("analytics") @Json(name = "analytics") AnalyticsModel analyticsModel) {
        int i = 2 % 2;
        SomaAvatarSquareItemVO somaAvatarSquareItemVO = new SomaAvatarSquareItemVO(title, imageType, action, analyticsModel);
        int i2 = FlutterError + 113;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 45 / 0;
        }
        return somaAvatarSquareItemVO;
    }

    public final AnalyticsModel component4() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 89;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        AnalyticsModel analyticsModel = this.analyticsModel;
        int i5 = i2 + 105;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return analyticsModel;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 51;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.action;
        int i5 = i2 + 47;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 59 / 0;
        }
        return str;
    }

    public final SomaAvatarSquareItemImageTypeVO component2() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 67;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return this.imageType;
        }
        throw null;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = FlutterError + 31;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.title;
        int i4 = i3 + 77;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public static /* synthetic */ SomaAvatarSquareItemVO copy$default(SomaAvatarSquareItemVO somaAvatarSquareItemVO, String str, SomaAvatarSquareItemImageTypeVO somaAvatarSquareItemImageTypeVO, String str2, AnalyticsModel analyticsModel, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            str = somaAvatarSquareItemVO.title;
        }
        if ((i & 2) != 0) {
            somaAvatarSquareItemImageTypeVO = somaAvatarSquareItemVO.imageType;
            int i3 = FlutterError + 27;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
        }
        if ((i & 4) != 0) {
            str2 = somaAvatarSquareItemVO.action;
            int i5 = ColorUtilsCompanion + 29;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
        }
        if ((i & 8) != 0) {
            analyticsModel = somaAvatarSquareItemVO.analyticsModel;
        }
        return somaAvatarSquareItemVO.copy(str, somaAvatarSquareItemImageTypeVO, str2, analyticsModel);
    }

    public SomaAvatarSquareItemVO() {
        this(null, null, null, null, 15, null);
    }
}

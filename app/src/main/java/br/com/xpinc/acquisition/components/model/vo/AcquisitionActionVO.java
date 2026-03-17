package br.com.xpinc.acquisition.components.model.vo;

import br.com.xpinc.acquisition.components.model.types.AcquisitionComponentActionType;
import com.google.firebase.crashlytics.internal.metadata.UserMetadata;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0014\n\u0002\u0010\b\n\u0002\b\u000f\b\u0086\b\u0018\u0000 .2\u00020\u0001:\u0001.BI\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\b\b\u0002\u0010\f\u001a\u00020\u0004¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0012J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0012J\u0012\u0010\u0015\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\nHÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u0012JZ\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u001a\u0010\u001d\u001a\u00020\n2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010 \u001a\u00020\u001fHÖ\u0001¢\u0006\u0004\b \u0010!J\u0010\u0010\"\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\"\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010#\u001a\u0004\b$\u0010\u0010R\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010%\u001a\u0004\b&\u0010\u0012R\u001a\u0010\u0006\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010%\u001a\u0004\b'\u0010\u0012R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010%\u001a\u0004\b(\u0010\u0012R\u001c\u0010\t\u001a\u0004\u0018\u00010\b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010)\u001a\u0004\b*\u0010\u0016R\u001a\u0010\u000b\u001a\u00020\n8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010+\u001a\u0004\b,\u0010\u0018R\u001a\u0010\f\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010%\u001a\u0004\b-\u0010\u0012"}, d2 = {"Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionActionVO;", "", "Lbr/com/xpinc/acquisition/components/model/types/AcquisitionComponentActionType;", "type", "", "path", "nextScreenType", "nextScreenTitle", "Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionRequestBodyVO;", "requestBody", "", "clearStack", UserMetadata.KEYDATA_FILENAME, "<init>", "(Lbr/com/xpinc/acquisition/components/model/types/AcquisitionComponentActionType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionRequestBodyVO;ZLjava/lang/String;)V", "component1", "()Lbr/com/xpinc/acquisition/components/model/types/AcquisitionComponentActionType;", "component2", "()Ljava/lang/String;", "component3", "component4", "component5", "()Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionRequestBodyVO;", "component6", "()Z", "component7", "copy", "(Lbr/com/xpinc/acquisition/components/model/types/AcquisitionComponentActionType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionRequestBodyVO;ZLjava/lang/String;)Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionActionVO;", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Lbr/com/xpinc/acquisition/components/model/types/AcquisitionComponentActionType;", "getType", "Ljava/lang/String;", "getPath", "getNextScreenType", "getNextScreenTitle", "Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionRequestBodyVO;", "getRequestBody", "Z", "getClearStack", "getKeys", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class AcquisitionActionVO {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;
    private final boolean clearStack;
    private final String keys;
    private final String nextScreenTitle;
    private final String nextScreenType;
    private final String path;
    private final AcquisitionRequestBodyVO requestBody;
    private final AcquisitionComponentActionType type;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final AcquisitionActionVO DEFAULT = new AcquisitionActionVO(AcquisitionComponentActionType.UNKNOWN, "", "", null, null, false, "");
    private static final AcquisitionActionVO RETRY_ACTION = new AcquisitionActionVO(AcquisitionComponentActionType.TRY_AGAIN, "", "", null, null, false, "");

    public AcquisitionActionVO(AcquisitionComponentActionType acquisitionComponentActionType, String str, String str2, String str3, AcquisitionRequestBodyVO acquisitionRequestBodyVO, boolean z, String str4) {
        Intrinsics.checkNotNullParameter(acquisitionComponentActionType, "");
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str4, "");
        this.type = acquisitionComponentActionType;
        this.path = str;
        this.nextScreenType = str2;
        this.nextScreenTitle = str3;
        this.requestBody = acquisitionRequestBodyVO;
        this.clearStack = z;
        this.keys = str4;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ AcquisitionActionVO(AcquisitionComponentActionType acquisitionComponentActionType, String str, String str2, String str3, AcquisitionRequestBodyVO acquisitionRequestBodyVO, boolean z, String str4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        String str5;
        boolean z2;
        String str6;
        if ((i & 8) != 0) {
            int i2 = ColorUtilsCompanion + 107;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            str5 = null;
        } else {
            str5 = str3;
        }
        if ((i & 32) != 0) {
            int i4 = ColorUtilsCompanion + 59;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            int i6 = 2 % 2;
            z2 = false;
        } else {
            z2 = z;
        }
        if ((i & 64) != 0) {
            int i7 = ColorUtilsCompanion + 93;
            ColorUtils = i7 % 128;
            int i8 = i7 % 2;
            str6 = "";
        } else {
            str6 = str4;
        }
        this(acquisitionComponentActionType, str, str2, str5, acquisitionRequestBodyVO, z2, str6);
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0007¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0006\u001a\u0004\b\n\u0010\b"}, d2 = {"Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionActionVO$Companion;", "", "<init>", "()V", "Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionActionVO;", "DEFAULT", "Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionActionVO;", "getDEFAULT", "()Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionActionVO;", "RETRY_ACTION", "getRETRY_ACTION"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int FlutterError = 1;
        private static int IsEnabledMessage;

        private Companion() {
        }

        public final AcquisitionActionVO getDEFAULT() {
            int i = 2 % 2;
            int i2 = FlutterError + 119;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 == 0) {
                return AcquisitionActionVO.access$getDEFAULT$cp();
            }
            AcquisitionActionVO.access$getDEFAULT$cp();
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final AcquisitionActionVO getRETRY_ACTION() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 73;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            AcquisitionActionVO acquisitionActionVOAccess$getRETRY_ACTION$cp = AcquisitionActionVO.access$getRETRY_ACTION$cp();
            int i4 = FlutterError + 15;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            return acquisitionActionVOAccess$getRETRY_ACTION$cp;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        int i = FlutterError + 49;
        IsEnabledMessageCompanion = i % 128;
        if (i % 2 != 0) {
            int i2 = 93 / 0;
        }
    }

    public final String toString() {
        int i = 2 % 2;
        AcquisitionComponentActionType acquisitionComponentActionType = this.type;
        String str = this.path;
        String str2 = this.nextScreenType;
        String str3 = this.nextScreenTitle;
        AcquisitionRequestBodyVO acquisitionRequestBodyVO = this.requestBody;
        boolean z = this.clearStack;
        String str4 = this.keys;
        StringBuilder sb = new StringBuilder("AcquisitionActionVO(type=");
        sb.append(acquisitionComponentActionType);
        sb.append(", path=");
        sb.append(str);
        sb.append(", nextScreenType=");
        sb.append(str2);
        sb.append(", nextScreenTitle=");
        sb.append(str3);
        sb.append(", requestBody=");
        sb.append(acquisitionRequestBodyVO);
        sb.append(", clearStack=");
        sb.append(z);
        sb.append(", keys=");
        sb.append(str4);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtilsCompanion + 41;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int iHashCode;
        int i = 2 % 2;
        int i2 = ColorUtils + 99;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode2 = this.type.hashCode();
        int iHashCode3 = this.path.hashCode();
        int iHashCode4 = this.nextScreenType.hashCode();
        String str = this.nextScreenTitle;
        int iHashCode5 = 0;
        if (str == null) {
            int i4 = ColorUtilsCompanion + 27;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            iHashCode = 0;
        } else {
            iHashCode = str.hashCode();
        }
        AcquisitionRequestBodyVO acquisitionRequestBodyVO = this.requestBody;
        if (acquisitionRequestBodyVO != null) {
            int i6 = ColorUtils + 101;
            ColorUtilsCompanion = i6 % 128;
            if (i6 % 2 == 0) {
                acquisitionRequestBodyVO.hashCode();
                throw null;
            }
            iHashCode5 = acquisitionRequestBodyVO.hashCode();
        }
        return (((((((((((iHashCode2 * 31) + iHashCode3) * 31) + iHashCode4) * 31) + iHashCode) * 31) + iHashCode5) * 31) + UByte$$ExternalSyntheticBackport0.m(this.clearStack)) * 31) + this.keys.hashCode();
    }

    public final AcquisitionComponentActionType getType() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 85;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        AcquisitionComponentActionType acquisitionComponentActionType = this.type;
        int i4 = i2 + 17;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return acquisitionComponentActionType;
    }

    public final AcquisitionRequestBodyVO getRequestBody() {
        int i = 2 % 2;
        int i2 = ColorUtils + 91;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.requestBody;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getPath() {
        int i = 2 % 2;
        int i2 = ColorUtils + 97;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.path;
        int i5 = i3 + 87;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getNextScreenType() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 37;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.nextScreenType;
        int i5 = i3 + 53;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final String getNextScreenTitle() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 35;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.nextScreenTitle;
        int i5 = i2 + 51;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getKeys() {
        String str;
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 51;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            str = this.keys;
            int i4 = 88 / 0;
        } else {
            str = this.keys;
        }
        int i5 = i2 + 31;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final boolean getClearStack() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 103;
        ColorUtils = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        boolean z = this.clearStack;
        int i4 = i2 + 49;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return z;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = ColorUtilsCompanion + 9;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            return true;
        }
        if (!(other instanceof AcquisitionActionVO)) {
            int i4 = ColorUtilsCompanion + 9;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        AcquisitionActionVO acquisitionActionVO = (AcquisitionActionVO) other;
        if (this.type != acquisitionActionVO.type || !Intrinsics.areEqual(this.path, acquisitionActionVO.path)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.nextScreenType, acquisitionActionVO.nextScreenType)) {
            int i6 = ColorUtilsCompanion + 113;
            ColorUtils = i6 % 128;
            int i7 = i6 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.nextScreenTitle, acquisitionActionVO.nextScreenTitle)) {
            int i8 = ColorUtilsCompanion + 45;
            ColorUtils = i8 % 128;
            int i9 = i8 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.requestBody, acquisitionActionVO.requestBody)) {
            return false;
        }
        if (this.clearStack == acquisitionActionVO.clearStack) {
            return Intrinsics.areEqual(this.keys, acquisitionActionVO.keys);
        }
        int i10 = ColorUtils + 41;
        ColorUtilsCompanion = i10 % 128;
        int i11 = i10 % 2;
        return false;
    }

    public final AcquisitionActionVO copy(AcquisitionComponentActionType type, String path, String nextScreenType, String nextScreenTitle, AcquisitionRequestBodyVO requestBody, boolean clearStack, String keys) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(type, "");
        Intrinsics.checkNotNullParameter(path, "");
        Intrinsics.checkNotNullParameter(nextScreenType, "");
        Intrinsics.checkNotNullParameter(keys, "");
        AcquisitionActionVO acquisitionActionVO = new AcquisitionActionVO(type, path, nextScreenType, nextScreenTitle, requestBody, clearStack, keys);
        int i2 = ColorUtils + 97;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 66 / 0;
        }
        return acquisitionActionVO;
    }

    public final String component7() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 99;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        String str = this.keys;
        int i4 = i2 + 65;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final boolean component6() {
        int i = 2 % 2;
        int i2 = ColorUtils + 27;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        boolean z = this.clearStack;
        int i4 = i3 + 19;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 79 / 0;
        }
        return z;
    }

    public final AcquisitionRequestBodyVO component5() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 57;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        AcquisitionRequestBodyVO acquisitionRequestBodyVO = this.requestBody;
        int i5 = i2 + 89;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 16 / 0;
        }
        return acquisitionRequestBodyVO;
    }

    public final String component4() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 11;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        String str = this.nextScreenTitle;
        if (i3 != 0) {
            int i4 = 68 / 0;
        }
        return str;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = ColorUtils + 123;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        Object obj = null;
        if (i2 % 2 == 0) {
            obj.hashCode();
            throw null;
        }
        String str = this.nextScreenType;
        int i4 = i3 + 3;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 63;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.path;
        int i4 = i2 + 43;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final AcquisitionComponentActionType component1() {
        AcquisitionComponentActionType acquisitionComponentActionType;
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 29;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            acquisitionComponentActionType = this.type;
            int i4 = 21 / 0;
        } else {
            acquisitionComponentActionType = this.type;
        }
        int i5 = i2 + 123;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return acquisitionComponentActionType;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ AcquisitionActionVO copy$default(AcquisitionActionVO acquisitionActionVO, AcquisitionComponentActionType acquisitionComponentActionType, String str, String str2, String str3, AcquisitionRequestBodyVO acquisitionRequestBodyVO, boolean z, String str4, int i, Object obj) {
        String str5;
        boolean z2;
        int i2 = 2 % 2;
        AcquisitionComponentActionType acquisitionComponentActionType2 = (i & 1) != 0 ? acquisitionActionVO.type : acquisitionComponentActionType;
        String str6 = (i & 2) != 0 ? acquisitionActionVO.path : str;
        String str7 = (i & 4) != 0 ? acquisitionActionVO.nextScreenType : str2;
        if ((i & 8) != 0) {
            str5 = acquisitionActionVO.nextScreenTitle;
            int i3 = ColorUtils + 125;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
        } else {
            str5 = str3;
        }
        AcquisitionRequestBodyVO acquisitionRequestBodyVO2 = (i & 16) != 0 ? acquisitionActionVO.requestBody : acquisitionRequestBodyVO;
        if ((i & 32) != 0) {
            int i5 = ColorUtilsCompanion + 111;
            ColorUtils = i5 % 128;
            if (i5 % 2 != 0) {
                boolean z3 = acquisitionActionVO.clearStack;
                throw null;
            }
            z2 = acquisitionActionVO.clearStack;
        } else {
            z2 = z;
        }
        AcquisitionActionVO acquisitionActionVOCopy = acquisitionActionVO.copy(acquisitionComponentActionType2, str6, str7, str5, acquisitionRequestBodyVO2, z2, (i & 64) != 0 ? acquisitionActionVO.keys : str4);
        int i6 = ColorUtils + 37;
        ColorUtilsCompanion = i6 % 128;
        if (i6 % 2 == 0) {
            int i7 = 74 / 0;
        }
        return acquisitionActionVOCopy;
    }

    public static final /* synthetic */ AcquisitionActionVO access$getRETRY_ACTION$cp() {
        int i = 2 % 2;
        int i2 = ColorUtils + 67;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        AcquisitionActionVO acquisitionActionVO = RETRY_ACTION;
        if (i3 == 0) {
            int i4 = 42 / 0;
        }
        return acquisitionActionVO;
    }

    public static final /* synthetic */ AcquisitionActionVO access$getDEFAULT$cp() {
        AcquisitionActionVO acquisitionActionVO;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 119;
        ColorUtils = i3 % 128;
        if (i3 % 2 != 0) {
            acquisitionActionVO = DEFAULT;
            int i4 = 32 / 0;
        } else {
            acquisitionActionVO = DEFAULT;
        }
        int i5 = i2 + 39;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return acquisitionActionVO;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}

package br.com.xpinc.acquisition.components.welcomeinfo.model;

import br.com.xpinc.acquisition.components.model.vo.AcquisitionComponentVO;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\u000bJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\u000bJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000bJ\u0010\u0010\u000f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u000bJB\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u000bR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u001b\u001a\u0004\b\u001c\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001b\u001a\u0004\b\u001d\u0010\u000bR\u001a\u0010\u0005\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001b\u001a\u0004\b\u001e\u0010\u000bR\u001a\u0010\u0006\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001b\u001a\u0004\b\u001f\u0010\u000bR\u001a\u0010\u0007\u001a\u00020\u00028\u0017X\u0097\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001b\u001a\u0004\b \u0010\u000b"}, d2 = {"Lbr/com/xpinc/acquisition/components/welcomeinfo/model/AcquisitionWelcomeInfoVO;", "Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionComponentVO;", "", "image", "title", "message", "type", "uniqueId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/acquisition/components/welcomeinfo/model/AcquisitionWelcomeInfoVO;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getImage", "getTitle", "getMessage", "getType", "getUniqueId"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class AcquisitionWelcomeInfoVO implements AcquisitionComponentVO {
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final String image;
    private final String message;
    private final String title;
    private final String type;
    private final String uniqueId;

    public AcquisitionWelcomeInfoVO(String str, String str2, String str3, String str4, String str5) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        Intrinsics.checkNotNullParameter(str4, "");
        Intrinsics.checkNotNullParameter(str5, "");
        this.image = str;
        this.title = str2;
        this.message = str3;
        this.type = str4;
        this.uniqueId = str5;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.image;
        String str2 = this.title;
        String str3 = this.message;
        String str4 = this.type;
        String str5 = this.uniqueId;
        StringBuilder sb = new StringBuilder("AcquisitionWelcomeInfoVO(image=");
        sb.append(str);
        sb.append(", title=");
        sb.append(str2);
        sb.append(", message=");
        sb.append(str3);
        sb.append(", type=");
        sb.append(str4);
        sb.append(", uniqueId=");
        sb.append(str5);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessageCompanion + 29;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return string;
        }
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 37;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (((((((this.image.hashCode() * 31) + this.title.hashCode()) * 31) + this.message.hashCode()) * 31) + this.type.hashCode()) * 31) + this.uniqueId.hashCode();
        int i4 = IsEnabledMessageCompanion + 111;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 2 / 0;
        }
        return iHashCode;
    }

    @Override // br.com.xpinc.acquisition.components.model.vo.AcquisitionComponentVO
    public final String getUniqueId() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 45;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        String str = this.uniqueId;
        int i4 = i2 + 83;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final String getType() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 47;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        String str = this.type;
        int i4 = i2 + 123;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final String getTitle() {
        String str;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 123;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 == 0) {
            str = this.title;
            int i4 = 71 / 0;
        } else {
            str = this.title;
        }
        int i5 = i3 + 77;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 79 / 0;
        }
        return str;
    }

    public final String getMessage() {
        String str;
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 77;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            str = this.message;
            int i4 = 31 / 0;
        } else {
            str = this.message;
        }
        int i5 = i2 + 117;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getImage() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 21;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.image;
        int i5 = i2 + 31;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 37;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        if (this == other) {
            return true;
        }
        if (!(other instanceof AcquisitionWelcomeInfoVO)) {
            int i4 = i3 + 87;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        AcquisitionWelcomeInfoVO acquisitionWelcomeInfoVO = (AcquisitionWelcomeInfoVO) other;
        if (Intrinsics.areEqual(this.image, acquisitionWelcomeInfoVO.image)) {
            if (!Intrinsics.areEqual(this.title, acquisitionWelcomeInfoVO.title) || !Intrinsics.areEqual(this.message, acquisitionWelcomeInfoVO.message)) {
                return false;
            }
            if (Intrinsics.areEqual(this.type, acquisitionWelcomeInfoVO.type)) {
                return Intrinsics.areEqual(this.uniqueId, acquisitionWelcomeInfoVO.uniqueId);
            }
            int i6 = IsEnabledMessageCompanion + 49;
            IsEnabledMessage = i6 % 128;
            return i6 % 2 != 0;
        }
        int i7 = IsEnabledMessage;
        int i8 = i7 + 103;
        IsEnabledMessageCompanion = i8 % 128;
        boolean z = i8 % 2 == 0;
        int i9 = i7 + 103;
        IsEnabledMessageCompanion = i9 % 128;
        int i10 = i9 % 2;
        return z;
    }

    public final AcquisitionWelcomeInfoVO copy(String image, String title, String message, String type, String uniqueId) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(image, "");
        Intrinsics.checkNotNullParameter(title, "");
        Intrinsics.checkNotNullParameter(message, "");
        Intrinsics.checkNotNullParameter(type, "");
        Intrinsics.checkNotNullParameter(uniqueId, "");
        AcquisitionWelcomeInfoVO acquisitionWelcomeInfoVO = new AcquisitionWelcomeInfoVO(image, title, message, type, uniqueId);
        int i2 = IsEnabledMessage + 63;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return acquisitionWelcomeInfoVO;
    }

    public final String component5() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 7;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.uniqueId;
        int i5 = i2 + 97;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component4() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 35;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        String str = this.type;
        int i4 = i3 + 97;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 70 / 0;
        }
        return str;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 59;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        String str = this.message;
        if (i3 != 0) {
            int i4 = 18 / 0;
        }
        return str;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 119;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.title;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 53;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        String str = this.image;
        if (i3 != 0) {
            int i4 = 23 / 0;
        }
        return str;
    }

    public static /* synthetic */ AcquisitionWelcomeInfoVO copy$default(AcquisitionWelcomeInfoVO acquisitionWelcomeInfoVO, String str, String str2, String str3, String str4, String str5, int i, Object obj) {
        int i2 = 2 % 2;
        Object obj2 = null;
        if ((i & 1) != 0) {
            int i3 = IsEnabledMessageCompanion + 115;
            IsEnabledMessage = i3 % 128;
            if (i3 % 2 != 0) {
                String str6 = acquisitionWelcomeInfoVO.image;
                throw null;
            }
            str = acquisitionWelcomeInfoVO.image;
        }
        String str7 = str;
        if ((i & 2) != 0) {
            int i4 = IsEnabledMessageCompanion + 63;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 != 0) {
                String str8 = acquisitionWelcomeInfoVO.title;
                obj2.hashCode();
                throw null;
            }
            str2 = acquisitionWelcomeInfoVO.title;
        }
        String str9 = str2;
        if ((i & 4) != 0) {
            int i5 = IsEnabledMessageCompanion + 111;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            str3 = acquisitionWelcomeInfoVO.message;
        }
        String str10 = str3;
        if ((i & 8) != 0) {
            str4 = acquisitionWelcomeInfoVO.type;
        }
        String str11 = str4;
        if ((i & 16) != 0) {
            str5 = acquisitionWelcomeInfoVO.uniqueId;
        }
        return acquisitionWelcomeInfoVO.copy(str7, str9, str10, str11, str5);
    }
}

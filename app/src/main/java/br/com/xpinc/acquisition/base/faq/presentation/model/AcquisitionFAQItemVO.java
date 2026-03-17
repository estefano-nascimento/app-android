package br.com.xpinc.acquisition.base.faq.presentation.model;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0086\b\u0018\u0000 \"2\u00020\u0001:\u0001\"B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\tJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\tJ.\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0010J\u0010\u0010\u0017\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0017\u0010\tJ\u001d\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u000e¢\u0006\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u001e\u001a\u0004\b\u001f\u0010\tR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001e\u001a\u0004\b \u0010\tR\u001a\u0010\u0005\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001e\u001a\u0004\b!\u0010\t"}, d2 = {"Lbr/com/xpinc/acquisition/base/faq/presentation/model/AcquisitionFAQItemVO;", "Landroid/os/Parcelable;", "", "id", "title", "content", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/acquisition/base/faq/presentation/model/AcquisitionFAQItemVO;", "", "describeContents", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "Ljava/lang/String;", "getId", "getTitle", "getContent", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class AcquisitionFAQItemVO implements Parcelable {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private final String content;
    private final String id;
    private final String title;
    public static final Parcelable.Creator<AcquisitionFAQItemVO> CREATOR = new Creator();
    private static final AcquisitionFAQItemVO DEFAULT = new AcquisitionFAQItemVO("", "", "");

    public AcquisitionFAQItemVO(String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        this.id = str;
        this.title = str2;
        this.content = str3;
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0007¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/acquisition/base/faq/presentation/model/AcquisitionFAQItemVO$Companion;", "", "<init>", "()V", "Lbr/com/xpinc/acquisition/base/faq/presentation/model/AcquisitionFAQItemVO;", "DEFAULT", "Lbr/com/xpinc/acquisition/base/faq/presentation/model/AcquisitionFAQItemVO;", "getDEFAULT", "()Lbr/com/xpinc/acquisition/base/faq/presentation/model/AcquisitionFAQItemVO;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int ColorUtilsCompanion = 0;
        private static int IsEnabledMessageCompanion = 1;

        private Companion() {
        }

        public final AcquisitionFAQItemVO getDEFAULT() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 61;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                return AcquisitionFAQItemVO.access$getDEFAULT$cp();
            }
            AcquisitionFAQItemVO.access$getDEFAULT$cp();
            throw null;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        DefaultConstructorMarker defaultConstructorMarker = null;
        INSTANCE = new Companion(defaultConstructorMarker);
        int i = ColorUtils + 73;
        FlutterError = i % 128;
        if (i % 2 == 0) {
            return;
        }
        defaultConstructorMarker.hashCode();
        throw null;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 111;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(dest, "");
        dest.writeString(this.id);
        dest.writeString(this.title);
        dest.writeString(this.content);
        int i4 = IsEnabledMessage + 107;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.id;
        String str2 = this.title;
        String str3 = this.content;
        StringBuilder sb = new StringBuilder("AcquisitionFAQItemVO(id=");
        sb.append(str);
        sb.append(", title=");
        sb.append(str2);
        sb.append(", content=");
        sb.append(str3);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtilsCompanion + 49;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return string;
        }
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 21;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (((this.id.hashCode() * 31) + this.title.hashCode()) * 31) + this.content.hashCode();
        int i4 = ColorUtilsCompanion + 87;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 21 / 0;
        }
        return iHashCode;
    }

    public final String getTitle() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 53;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.title;
        int i5 = i2 + 83;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 29 / 0;
        }
        return str;
    }

    public final String getId() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 119;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.id;
        int i5 = i2 + 55;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getContent() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 51;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.content;
        int i5 = i3 + 73;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (other instanceof AcquisitionFAQItemVO) {
            AcquisitionFAQItemVO acquisitionFAQItemVO = (AcquisitionFAQItemVO) other;
            if (Intrinsics.areEqual(this.id, acquisitionFAQItemVO.id)) {
                return !(Intrinsics.areEqual(this.title, acquisitionFAQItemVO.title) ^ true) && Intrinsics.areEqual(this.content, acquisitionFAQItemVO.content);
            }
            int i2 = IsEnabledMessage + 49;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            return false;
        }
        int i4 = IsEnabledMessage;
        int i5 = i4 + 125;
        ColorUtilsCompanion = i5 % 128;
        boolean z = i5 % 2 != 0;
        int i6 = i4 + 43;
        ColorUtilsCompanion = i6 % 128;
        if (i6 % 2 == 0) {
            return z;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 57;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        int i5 = i2 + 77;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return 0;
        }
        throw null;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<AcquisitionFAQItemVO> {
        private static int ColorUtilsCompanion = 0;
        private static int IsEnabledMessage = 1;

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ AcquisitionFAQItemVO[] newArray(int i) {
            int i2 = 2 % 2;
            int i3 = IsEnabledMessage + 47;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            AcquisitionFAQItemVO[] acquisitionFAQItemVOArrColorUtilsCompanion = ColorUtilsCompanion(i);
            int i5 = ColorUtilsCompanion + 91;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            return acquisitionFAQItemVOArrColorUtilsCompanion;
        }

        private static AcquisitionFAQItemVO[] ColorUtilsCompanion(int i) {
            int i2 = 2 % 2;
            int i3 = ColorUtilsCompanion;
            int i4 = i3 + 75;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            AcquisitionFAQItemVO[] acquisitionFAQItemVOArr = new AcquisitionFAQItemVO[i];
            int i6 = i3 + 37;
            IsEnabledMessage = i6 % 128;
            int i7 = i6 % 2;
            return acquisitionFAQItemVOArr;
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ AcquisitionFAQItemVO createFromParcel(Parcel parcel) {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 11;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            AcquisitionFAQItemVO acquisitionFAQItemVOIsEnabledMessage = IsEnabledMessage(parcel);
            int i4 = ColorUtilsCompanion + 29;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            return acquisitionFAQItemVOIsEnabledMessage;
        }

        private static AcquisitionFAQItemVO IsEnabledMessage(Parcel parcel) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(parcel, "");
            AcquisitionFAQItemVO acquisitionFAQItemVO = new AcquisitionFAQItemVO(parcel.readString(), parcel.readString(), parcel.readString());
            int i2 = ColorUtilsCompanion + 47;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            return acquisitionFAQItemVO;
        }
    }

    public final AcquisitionFAQItemVO copy(String id, String title, String content) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(id, "");
        Intrinsics.checkNotNullParameter(title, "");
        Intrinsics.checkNotNullParameter(content, "");
        AcquisitionFAQItemVO acquisitionFAQItemVO = new AcquisitionFAQItemVO(id, title, content);
        int i2 = ColorUtilsCompanion + 91;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return acquisitionFAQItemVO;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 121;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.content;
        int i4 = i3 + 97;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 23;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.title;
        int i5 = i2 + 43;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 111;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.id;
        }
        throw null;
    }

    public static /* synthetic */ AcquisitionFAQItemVO copy$default(AcquisitionFAQItemVO acquisitionFAQItemVO, String str, String str2, String str3, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            int i3 = ColorUtilsCompanion;
            int i4 = i3 + 111;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            String str4 = acquisitionFAQItemVO.id;
            int i6 = i3 + 3;
            IsEnabledMessage = i6 % 128;
            int i7 = i6 % 2;
            str = str4;
        }
        if ((i & 2) != 0) {
            int i8 = ColorUtilsCompanion + 73;
            IsEnabledMessage = i8 % 128;
            int i9 = i8 % 2;
            str2 = acquisitionFAQItemVO.title;
        }
        if ((i & 4) != 0) {
            str3 = acquisitionFAQItemVO.content;
        }
        AcquisitionFAQItemVO acquisitionFAQItemVOCopy = acquisitionFAQItemVO.copy(str, str2, str3);
        int i10 = ColorUtilsCompanion + 73;
        IsEnabledMessage = i10 % 128;
        if (i10 % 2 != 0) {
            return acquisitionFAQItemVOCopy;
        }
        throw null;
    }

    public static final /* synthetic */ AcquisitionFAQItemVO access$getDEFAULT$cp() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 1;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        AcquisitionFAQItemVO acquisitionFAQItemVO = DEFAULT;
        int i4 = i2 + 117;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return acquisitionFAQItemVO;
    }
}

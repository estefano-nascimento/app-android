package br.com.xpinc.acquisition.base.model.terms;

import com.squareup.moshi.JsonClass;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes7.dex */
@JsonClass(generateAdapter = true)
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u001bB\u001f\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0012\u0010\u0007\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0012\u0010\t\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\bJ(\u0010\n\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0013\u0010\bR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\bR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0014\u001a\u0004\b\u0016\u0010\bR\u0011\u0010\u001a\u001a\u00020\u00178G¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019"}, d2 = {"Lbr/com/xpinc/acquisition/base/model/terms/TermsDataResponse;", "", "", "type", "content", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "copy", "(Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/acquisition/base/model/terms/TermsDataResponse;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getType", "getContent", "Lbr/com/xpinc/acquisition/base/model/terms/TermsDataResponse$TermsType;", "getTermType", "()Lbr/com/xpinc/acquisition/base/model/terms/TermsDataResponse$TermsType;", "termType", "TermsType"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class TermsDataResponse {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessage;
    private final String content;
    private final String type;

    public TermsDataResponse(String str, String str2) {
        this.type = str;
        this.content = str2;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ TermsDataResponse(String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        Object obj = null;
        if ((i & 1) != 0) {
            int i2 = IsEnabledMessage + 117;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            str = null;
        }
        if ((i & 2) != 0) {
            int i4 = IsEnabledMessage + 49;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                obj.hashCode();
                throw null;
            }
            int i5 = 2 % 2;
            str2 = null;
        }
        this(str, str2);
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007"}, d2 = {"Lbr/com/xpinc/acquisition/base/model/terms/TermsDataResponse$TermsType;", "", "<init>", "(Ljava/lang/String;I)V", "HTML", "TEXT", "PDF", "UNKNOWN"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class TermsType extends Enum<TermsType> {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ TermsType[] $VALUES;
        private static int ColorUtils = 1;
        private static int ColorUtilsCompanion = 0;
        private static int FlutterError = 0;
        private static int IsEnabledMessage = 1;
        public static final TermsType HTML = new TermsType("HTML", 0);
        public static final TermsType TEXT = new TermsType("TEXT", 1);
        public static final TermsType PDF = new TermsType("PDF", 2);
        public static final TermsType UNKNOWN = new TermsType("UNKNOWN", 3);

        private TermsType(String str, int i) {
            super(str, i);
        }

        static {
            TermsType[] termsTypeArr$values = $values();
            $VALUES = termsTypeArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(termsTypeArr$values);
            int i = IsEnabledMessage + 65;
            FlutterError = i % 128;
            if (i % 2 == 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public static TermsType valueOf(String str) {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 107;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            TermsType termsType = (TermsType) Enum.valueOf(TermsType.class, str);
            int i4 = ColorUtils + 43;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            return termsType;
        }

        public static TermsType[] values() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 105;
            ColorUtils = i2 % 128;
            if (i2 % 2 != 0) {
                return (TermsType[]) $VALUES.clone();
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public static EnumEntries<TermsType> getEntries() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 65;
            ColorUtils = i2 % 128;
            if (i2 % 2 != 0) {
                return $ENTRIES;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        private static final /* synthetic */ TermsType[] $values() {
            int i = 2 % 2;
            int i2 = ColorUtils + 73;
            int i3 = i2 % 128;
            ColorUtilsCompanion = i3;
            int i4 = i2 % 2;
            TermsType[] termsTypeArr = {HTML, TEXT, PDF, UNKNOWN};
            int i5 = i3 + 119;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            return termsTypeArr;
        }
    }

    public final TermsType getTermType() {
        TermsType termsType;
        int i = 2 % 2;
        String str = this.type;
        TermsType termsType2 = TermsType.UNKNOWN;
        TermsType[] termsTypeArrValues = TermsType.values();
        int length = termsTypeArrValues.length;
        int i2 = 0;
        while (true) {
            if (i2 >= length) {
                int i3 = IsEnabledMessage + 49;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                termsType = null;
                break;
            }
            int i5 = ColorUtilsCompanion + 21;
            IsEnabledMessage = i5 % 128;
            if (i5 % 2 == 0) {
                termsType = termsTypeArrValues[i2];
                if (StringsKt.equals(termsType.name(), str, true)) {
                    break;
                }
                i2++;
            } else {
                termsType = termsTypeArrValues[i2];
                if (StringsKt.equals(termsType.name(), str, true)) {
                    break;
                }
                i2++;
            }
        }
        TermsType termsType3 = termsType;
        if (termsType3 == null) {
            int i6 = ColorUtilsCompanion + 67;
            IsEnabledMessage = i6 % 128;
            if (i6 % 2 != 0) {
                int i7 = 38 / 0;
            }
        } else {
            termsType2 = termsType3;
        }
        return termsType2;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.type;
        String str2 = this.content;
        StringBuilder sb = new StringBuilder("TermsDataResponse(type=");
        sb.append(str);
        sb.append(", content=");
        sb.append(str2);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessage + 13;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return string;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int hashCode() {
        int iHashCode;
        int i = 2 % 2;
        String str = this.type;
        int iHashCode2 = 0;
        if (str == null) {
            int i2 = ColorUtilsCompanion + 9;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            iHashCode = 0;
        } else {
            iHashCode = str.hashCode();
        }
        String str2 = this.content;
        if (str2 != null) {
            int i4 = IsEnabledMessage + 67;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                int iHashCode3 = str2.hashCode();
                int i5 = 64 / 0;
                iHashCode2 = iHashCode3;
            } else {
                iHashCode2 = str2.hashCode();
            }
        }
        return (iHashCode * 31) + iHashCode2;
    }

    public final String getType() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 119;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        String str = this.type;
        if (i3 != 0) {
            int i4 = 81 / 0;
        }
        return str;
    }

    public final String getContent() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 23;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.content;
        int i5 = i2 + 69;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 10 / 0;
        }
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = ColorUtilsCompanion + 107;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            return true;
        }
        if (other instanceof TermsDataResponse) {
            TermsDataResponse termsDataResponse = (TermsDataResponse) other;
            return Intrinsics.areEqual(this.type, termsDataResponse.type) && !(Intrinsics.areEqual(this.content, termsDataResponse.content) ^ true);
        }
        int i4 = IsEnabledMessage + 29;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return false;
        }
        throw null;
    }

    public final TermsDataResponse copy(String type, String content) {
        int i = 2 % 2;
        TermsDataResponse termsDataResponse = new TermsDataResponse(type, content);
        int i2 = IsEnabledMessage + 11;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return termsDataResponse;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 31;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.content;
        int i5 = i3 + 27;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 87 / 0;
        }
        return str;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 51;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        String str = this.type;
        int i4 = i2 + 73;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public static /* synthetic */ TermsDataResponse copy$default(TermsDataResponse termsDataResponse, String str, String str2, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            int i3 = ColorUtilsCompanion + 51;
            IsEnabledMessage = i3 % 128;
            if (i3 % 2 != 0) {
                str = termsDataResponse.type;
                int i4 = 4 / 0;
            } else {
                str = termsDataResponse.type;
            }
        }
        if ((i & 2) != 0) {
            int i5 = IsEnabledMessage + 105;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            str2 = termsDataResponse.content;
        }
        TermsDataResponse termsDataResponseCopy = termsDataResponse.copy(str, str2);
        int i7 = ColorUtilsCompanion + 25;
        IsEnabledMessage = i7 % 128;
        int i8 = i7 % 2;
        return termsDataResponseCopy;
    }

    public TermsDataResponse() {
        this(null, null, 3, null);
    }
}

package br.com.xpinc.acquisition.base.model.radiobutton;

import com.squareup.moshi.JsonClass;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@JsonClass(generateAdapter = true)
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\b\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001Ba\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0010J\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0010J\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0014J\u0018\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\tHÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019Jj\u0010\u001a\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00062\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000bHÆ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u001a\u0010\u001d\u001a\u00020\u00062\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010 \u001a\u00020\u001fHÖ\u0001¢\u0006\u0004\b \u0010!J\u0010\u0010\"\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\"\u0010\u0010R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010#\u001a\u0004\b$\u0010\u0010R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010#\u001a\u0004\b%\u0010\u0010R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010#\u001a\u0004\b&\u0010\u0010R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010'\u001a\u0004\b\u0007\u0010\u0014R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010'\u001a\u0004\b(\u0010\u0014R\"\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\t8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010)\u001a\u0004\b*\u0010\u0017R\u001c\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010+\u001a\u0004\b,\u0010\u0019"}, d2 = {"Lbr/com/xpinc/acquisition/base/model/radiobutton/AcquisitionRadioButtonButtonsResponse;", "", "", "title", "uniqueId", "optionId", "", "isSelected", "showDivider", "", "dependencies", "Lbr/com/xpinc/acquisition/base/model/radiobutton/AcquisitionRadioButtonSubtitleValueResponse;", "subtitleValue", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/util/List;Lbr/com/xpinc/acquisition/base/model/radiobutton/AcquisitionRadioButtonSubtitleValueResponse;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "()Ljava/lang/Boolean;", "component5", "component6", "()Ljava/util/List;", "component7", "()Lbr/com/xpinc/acquisition/base/model/radiobutton/AcquisitionRadioButtonSubtitleValueResponse;", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/util/List;Lbr/com/xpinc/acquisition/base/model/radiobutton/AcquisitionRadioButtonSubtitleValueResponse;)Lbr/com/xpinc/acquisition/base/model/radiobutton/AcquisitionRadioButtonButtonsResponse;", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getTitle", "getUniqueId", "getOptionId", "Ljava/lang/Boolean;", "getShowDivider", "Ljava/util/List;", "getDependencies", "Lbr/com/xpinc/acquisition/base/model/radiobutton/AcquisitionRadioButtonSubtitleValueResponse;", "getSubtitleValue"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class AcquisitionRadioButtonButtonsResponse {
    private static int ColorUtils = 1;
    private static int FlutterError;
    private final List<String> dependencies;
    private final Boolean isSelected;
    private final String optionId;
    private final Boolean showDivider;
    private final AcquisitionRadioButtonSubtitleValueResponse subtitleValue;
    private final String title;
    private final String uniqueId;

    public AcquisitionRadioButtonButtonsResponse(String str, String str2, String str3, Boolean bool, Boolean bool2, List<String> list, AcquisitionRadioButtonSubtitleValueResponse acquisitionRadioButtonSubtitleValueResponse) {
        this.title = str;
        this.uniqueId = str2;
        this.optionId = str3;
        this.isSelected = bool;
        this.showDivider = bool2;
        this.dependencies = list;
        this.subtitleValue = acquisitionRadioButtonSubtitleValueResponse;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ AcquisitionRadioButtonButtonsResponse(String str, String str2, String str3, Boolean bool, Boolean bool2, List list, AcquisitionRadioButtonSubtitleValueResponse acquisitionRadioButtonSubtitleValueResponse, int i, DefaultConstructorMarker defaultConstructorMarker) {
        String str4;
        String str5;
        Boolean bool3;
        List list2;
        AcquisitionRadioButtonSubtitleValueResponse acquisitionRadioButtonSubtitleValueResponse2 = null;
        String str6 = (i & 1) != 0 ? null : str;
        if ((i & 2) != 0) {
            int i2 = ColorUtils + 11;
            FlutterError = i2 % 128;
            if (i2 % 2 != 0) {
                int i3 = 80 / 0;
            }
            int i4 = 2 % 2;
            str4 = null;
        } else {
            str4 = str2;
        }
        if ((i & 4) != 0) {
            int i5 = 2 % 2;
            str5 = null;
        } else {
            str5 = str3;
        }
        Boolean bool4 = (i & 8) != 0 ? null : bool;
        if ((i & 16) != 0) {
            int i6 = FlutterError + 97;
            ColorUtils = i6 % 128;
            int i7 = i6 % 2;
            int i8 = 2 % 2;
            bool3 = null;
        } else {
            bool3 = bool2;
        }
        if ((i & 32) != 0) {
            int i9 = ColorUtils + 21;
            FlutterError = i9 % 128;
            if (i9 % 2 != 0) {
                int i10 = 5 % 2;
            } else {
                int i11 = 2 % 2;
            }
            list2 = null;
        } else {
            list2 = list;
        }
        if ((i & 64) != 0) {
            int i12 = FlutterError + 95;
            ColorUtils = i12 % 128;
            if (i12 % 2 == 0) {
                acquisitionRadioButtonSubtitleValueResponse2.hashCode();
                throw null;
            }
        } else {
            acquisitionRadioButtonSubtitleValueResponse2 = acquisitionRadioButtonSubtitleValueResponse;
        }
        this(str6, str4, str5, bool4, bool3, list2, acquisitionRadioButtonSubtitleValueResponse2);
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.title;
        String str2 = this.uniqueId;
        String str3 = this.optionId;
        Boolean bool = this.isSelected;
        Boolean bool2 = this.showDivider;
        List<String> list = this.dependencies;
        AcquisitionRadioButtonSubtitleValueResponse acquisitionRadioButtonSubtitleValueResponse = this.subtitleValue;
        StringBuilder sb = new StringBuilder("AcquisitionRadioButtonButtonsResponse(title=");
        sb.append(str);
        sb.append(", uniqueId=");
        sb.append(str2);
        sb.append(", optionId=");
        sb.append(str3);
        sb.append(", isSelected=");
        sb.append(bool);
        sb.append(", showDivider=");
        sb.append(bool2);
        sb.append(", dependencies=");
        sb.append(list);
        sb.append(", subtitleValue=");
        sb.append(acquisitionRadioButtonSubtitleValueResponse);
        sb.append(")");
        String string = sb.toString();
        int i2 = FlutterError + 125;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final Boolean isSelected() {
        int i = 2 % 2;
        int i2 = ColorUtils + 95;
        int i3 = i2 % 128;
        FlutterError = i3;
        Object obj = null;
        if (i2 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        Boolean bool = this.isSelected;
        int i4 = i3 + 67;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return bool;
        }
        throw null;
    }

    public final int hashCode() {
        int iHashCode;
        int iHashCode2;
        int iHashCode3;
        int i = 2 % 2;
        String str = this.title;
        int iHashCode4 = str == null ? 0 : str.hashCode();
        String str2 = this.uniqueId;
        int iHashCode5 = str2 == null ? 0 : str2.hashCode();
        String str3 = this.optionId;
        if (str3 == null) {
            int i2 = ColorUtils + 3;
            int i3 = i2 % 128;
            FlutterError = i3;
            int i4 = i2 % 2;
            int i5 = i3 + 101;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            iHashCode = 0;
        } else {
            iHashCode = str3.hashCode();
        }
        Boolean bool = this.isSelected;
        if (bool == null) {
            int i7 = FlutterError + 33;
            ColorUtils = i7 % 128;
            int i8 = i7 % 2;
            iHashCode2 = 0;
        } else {
            iHashCode2 = bool.hashCode();
        }
        Boolean bool2 = this.showDivider;
        if (bool2 == null) {
            int i9 = ColorUtils + 93;
            FlutterError = i9 % 128;
            iHashCode3 = i9 % 2 != 0 ? 1 : 0;
        } else {
            iHashCode3 = bool2.hashCode();
        }
        List<String> list = this.dependencies;
        int iHashCode6 = list == null ? 0 : list.hashCode();
        AcquisitionRadioButtonSubtitleValueResponse acquisitionRadioButtonSubtitleValueResponse = this.subtitleValue;
        return (((((((((((iHashCode4 * 31) + iHashCode5) * 31) + iHashCode) * 31) + iHashCode2) * 31) + iHashCode3) * 31) + iHashCode6) * 31) + (acquisitionRadioButtonSubtitleValueResponse != null ? acquisitionRadioButtonSubtitleValueResponse.hashCode() : 0);
    }

    public final String getUniqueId() {
        int i = 2 % 2;
        int i2 = FlutterError + 53;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        String str = this.uniqueId;
        if (i3 == 0) {
            int i4 = 99 / 0;
        }
        return str;
    }

    public final String getTitle() {
        int i = 2 % 2;
        int i2 = ColorUtils + 73;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        String str = this.title;
        if (i3 != 0) {
            int i4 = 88 / 0;
        }
        return str;
    }

    public final AcquisitionRadioButtonSubtitleValueResponse getSubtitleValue() {
        int i = 2 % 2;
        int i2 = FlutterError + 121;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        AcquisitionRadioButtonSubtitleValueResponse acquisitionRadioButtonSubtitleValueResponse = this.subtitleValue;
        int i5 = i3 + 19;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 89 / 0;
        }
        return acquisitionRadioButtonSubtitleValueResponse;
    }

    public final Boolean getShowDivider() {
        int i = 2 % 2;
        int i2 = FlutterError + 49;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        Boolean bool = this.showDivider;
        int i5 = i3 + 47;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 73 / 0;
        }
        return bool;
    }

    public final String getOptionId() {
        int i = 2 % 2;
        int i2 = ColorUtils + 111;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return this.optionId;
        }
        throw null;
    }

    public final List<String> getDependencies() {
        int i = 2 % 2;
        int i2 = ColorUtils + 89;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return this.dependencies;
        }
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof AcquisitionRadioButtonButtonsResponse)) {
            return false;
        }
        AcquisitionRadioButtonButtonsResponse acquisitionRadioButtonButtonsResponse = (AcquisitionRadioButtonButtonsResponse) other;
        if (!Intrinsics.areEqual(this.title, acquisitionRadioButtonButtonsResponse.title)) {
            int i2 = FlutterError + 117;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            return false;
        }
        if ((!Intrinsics.areEqual(this.uniqueId, acquisitionRadioButtonButtonsResponse.uniqueId)) || !Intrinsics.areEqual(this.optionId, acquisitionRadioButtonButtonsResponse.optionId) || !Intrinsics.areEqual(this.isSelected, acquisitionRadioButtonButtonsResponse.isSelected)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.showDivider, acquisitionRadioButtonButtonsResponse.showDivider)) {
            int i4 = FlutterError + 33;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        if (Intrinsics.areEqual(this.dependencies, acquisitionRadioButtonButtonsResponse.dependencies)) {
            return Intrinsics.areEqual(this.subtitleValue, acquisitionRadioButtonButtonsResponse.subtitleValue);
        }
        int i6 = ColorUtils + 35;
        FlutterError = i6 % 128;
        if (i6 % 2 == 0) {
            return false;
        }
        throw null;
    }

    public final AcquisitionRadioButtonButtonsResponse copy(String title, String uniqueId, String optionId, Boolean isSelected, Boolean showDivider, List<String> dependencies, AcquisitionRadioButtonSubtitleValueResponse subtitleValue) {
        int i = 2 % 2;
        AcquisitionRadioButtonButtonsResponse acquisitionRadioButtonButtonsResponse = new AcquisitionRadioButtonButtonsResponse(title, uniqueId, optionId, isSelected, showDivider, dependencies, subtitleValue);
        int i2 = FlutterError + 29;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 39 / 0;
        }
        return acquisitionRadioButtonButtonsResponse;
    }

    public final AcquisitionRadioButtonSubtitleValueResponse component7() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 17;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        AcquisitionRadioButtonSubtitleValueResponse acquisitionRadioButtonSubtitleValueResponse = this.subtitleValue;
        int i5 = i2 + 9;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return acquisitionRadioButtonSubtitleValueResponse;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final List<String> component6() {
        int i = 2 % 2;
        int i2 = FlutterError + 65;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        List<String> list = this.dependencies;
        int i4 = i3 + 69;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return list;
    }

    public final Boolean component5() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 71;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        Boolean bool = this.showDivider;
        int i5 = i2 + 113;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return bool;
    }

    public final Boolean component4() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 89;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        Boolean bool = this.isSelected;
        int i5 = i2 + 47;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return bool;
        }
        throw null;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = ColorUtils + 93;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.optionId;
        int i5 = i3 + 31;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 2 / 0;
        }
        return str;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 95;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.uniqueId;
        int i5 = i2 + 13;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 81 / 0;
        }
        return str;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = FlutterError + 115;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.title;
        int i5 = i3 + 67;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AcquisitionRadioButtonButtonsResponse copy$default(AcquisitionRadioButtonButtonsResponse acquisitionRadioButtonButtonsResponse, String str, String str2, String str3, Boolean bool, Boolean bool2, List list, AcquisitionRadioButtonSubtitleValueResponse acquisitionRadioButtonSubtitleValueResponse, int i, Object obj) {
        String str4;
        Boolean bool3;
        int i2 = 2 % 2;
        String str5 = (i & 1) != 0 ? acquisitionRadioButtonButtonsResponse.title : str;
        String str6 = (i & 2) != 0 ? acquisitionRadioButtonButtonsResponse.uniqueId : str2;
        if ((i & 4) != 0) {
            int i3 = ColorUtils + 1;
            int i4 = i3 % 128;
            FlutterError = i4;
            int i5 = i3 % 2;
            str4 = acquisitionRadioButtonButtonsResponse.optionId;
            int i6 = i4 + 55;
            ColorUtils = i6 % 128;
            int i7 = i6 % 2;
        } else {
            str4 = str3;
        }
        if ((i & 8) != 0) {
            int i8 = FlutterError + 37;
            ColorUtils = i8 % 128;
            int i9 = i8 % 2;
            bool3 = acquisitionRadioButtonButtonsResponse.isSelected;
        } else {
            bool3 = bool;
        }
        return acquisitionRadioButtonButtonsResponse.copy(str5, str6, str4, bool3, (i & 16) != 0 ? acquisitionRadioButtonButtonsResponse.showDivider : bool2, (i & 32) != 0 ? acquisitionRadioButtonButtonsResponse.dependencies : list, (i & 64) != 0 ? acquisitionRadioButtonButtonsResponse.subtitleValue : acquisitionRadioButtonSubtitleValueResponse);
    }

    public AcquisitionRadioButtonButtonsResponse() {
        this(null, null, null, null, null, null, null, 127, null);
    }
}

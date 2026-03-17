package br.com.xpinc.mobile.soma.cells.model;

import br.com.xpinc.mobile.soma.cells.R;
import br.com.xpinc.mobile.soma.cells.model.StepActionVO;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0014\b\u0086\b\u0018\u00002\u00020\u0001:\u00018Bw\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\n\u001a\u00020\u0006\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0013J\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0013J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0017J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u0017J\u0010\u0010\u001a\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u000bHÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\u0012\u0010\u001e\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001fJ\u0012\u0010 \u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b \u0010\u0013J\u0084\u0001\u0010!\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\n\u001a\u00020\u00062\b\b\u0002\u0010\f\u001a\u00020\u000b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b!\u0010\"J\u001a\u0010%\u001a\u00020$2\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b%\u0010&J\u0010\u0010'\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b'\u0010\u001bJ\u0010\u0010(\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b(\u0010\u0013R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010)\u001a\u0004\b*\u0010\u0013R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010)\u001a\u0004\b+\u0010\u0013R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010)\u001a\u0004\b,\u0010\u0013R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010-\u001a\u0004\b.\u0010\u0017R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010-\u001a\u0004\b/\u0010\u0017R\u001c\u0010\t\u001a\u0004\u0018\u00010\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010-\u001a\u0004\b0\u0010\u0017R\u001a\u0010\n\u001a\u00020\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\n\u00101\u001a\u0004\b2\u0010\u001bR\u001a\u0010\f\u001a\u00020\u000b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\f\u00103\u001a\u0004\b4\u0010\u001dR\u001c\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u00105\u001a\u0004\b6\u0010\u001fR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010)\u001a\u0004\b7\u0010\u0013"}, d2 = {"Lbr/com/xpinc/mobile/soma/cells/model/StepVO;", "", "", "title", "description", "spannableDescription", "", "titleRes", "titleContentDescriptionRes", "descriptionRes", "icon", "Lbr/com/xpinc/mobile/soma/cells/model/StepVO$Status;", "status", "Lbr/com/xpinc/mobile/soma/cells/model/StepActionVO;", "action", "titleContentDescription", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;ILbr/com/xpinc/mobile/soma/cells/model/StepVO$Status;Lbr/com/xpinc/mobile/soma/cells/model/StepActionVO;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "()Ljava/lang/Integer;", "component5", "component6", "component7", "()I", "component8", "()Lbr/com/xpinc/mobile/soma/cells/model/StepVO$Status;", "component9", "()Lbr/com/xpinc/mobile/soma/cells/model/StepActionVO;", "component10", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;ILbr/com/xpinc/mobile/soma/cells/model/StepVO$Status;Lbr/com/xpinc/mobile/soma/cells/model/StepActionVO;Ljava/lang/String;)Lbr/com/xpinc/mobile/soma/cells/model/StepVO;", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "Ljava/lang/String;", "getTitle", "getDescription", "getSpannableDescription", "Ljava/lang/Integer;", "getTitleRes", "getTitleContentDescriptionRes", "getDescriptionRes", "I", "getIcon", "Lbr/com/xpinc/mobile/soma/cells/model/StepVO$Status;", "getStatus", "Lbr/com/xpinc/mobile/soma/cells/model/StepActionVO;", "getAction", "getTitleContentDescription", "Status"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class StepVO {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final StepActionVO action;
    private final String description;
    private final Integer descriptionRes;
    private final int icon;
    private final String spannableDescription;
    private final Status status;
    private final String title;
    private final String titleContentDescription;
    private final Integer titleContentDescriptionRes;
    private final Integer titleRes;

    public StepVO(String str, String str2, String str3, Integer num, Integer num2, Integer num3, int i, Status status, StepActionVO stepActionVO, String str4) {
        Intrinsics.checkNotNullParameter(status, "");
        this.title = str;
        this.description = str2;
        this.spannableDescription = str3;
        this.titleRes = num;
        this.titleContentDescriptionRes = num2;
        this.descriptionRes = num3;
        this.icon = i;
        this.status = status;
        this.action = stepActionVO;
        this.titleContentDescription = str4;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ StepVO(String str, String str2, String str3, Integer num, Integer num2, Integer num3, int i, Status status, StepActionVO stepActionVO, String str4, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        String str5;
        String str6;
        Integer num4;
        String str7;
        String str8 = (i2 & 1) != 0 ? null : str;
        if ((i2 & 2) != 0) {
            int i3 = ColorUtilsCompanion + 71;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            str5 = null;
        } else {
            str5 = str2;
        }
        if ((i2 & 4) != 0) {
            int i5 = ColorUtilsCompanion + 39;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            int i7 = 2 % 2;
            str6 = null;
        } else {
            str6 = str3;
        }
        Integer num5 = (i2 & 8) != 0 ? null : num;
        Integer num6 = (i2 & 16) != 0 ? null : num2;
        if ((i2 & 32) != 0) {
            int i8 = 2 % 2;
            num4 = null;
        } else {
            num4 = num3;
        }
        StepActionVO noneAction = (i2 & 256) != 0 ? new StepActionVO.NoneAction() : stepActionVO;
        if ((i2 & 512) != 0) {
            int i9 = IsEnabledMessageCompanion + 111;
            int i10 = i9 % 128;
            ColorUtilsCompanion = i10;
            int i11 = i9 % 2;
            int i12 = i10 + 93;
            IsEnabledMessageCompanion = i12 % 128;
            if (i12 % 2 != 0) {
                int i13 = 2 % 2;
            }
            str7 = null;
        } else {
            str7 = str4;
        }
        this(str8, str5, str6, num5, num6, num4, i, status, noneAction, str7);
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\u000b\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r"}, d2 = {"Lbr/com/xpinc/mobile/soma/cells/model/StepVO$Status;", "", "", "theme", "<init>", "(Ljava/lang/String;II)V", "I", "getTheme", "()I", "INACTIVE", "PROCESSING", "PROCESSED", "ERROR", "WARNING"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Status {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ Status[] $VALUES;
        private static int ColorUtils = 1;
        private static int ColorUtilsCompanion = 0;
        private static int IsEnabledMessage = 1;
        private static int IsEnabledMessageCompanion;
        private final int theme;
        public static final Status INACTIVE = new Status("INACTIVE", 0, R.style.IsEnabledMessageCompanion);
        public static final Status PROCESSING = new Status("PROCESSING", 1, R.style.Messages_gKt);
        public static final Status PROCESSED = new Status("PROCESSED", 2, R.style.ColorUtilsCompanion);
        public static final Status ERROR = new Status("ERROR", 3, R.style.ColorUtils);
        public static final Status WARNING = new Status("WARNING", 4, R.style.IsEnabledMessage);

        private Status(String str, int i, int i2) {
            this.theme = i2;
        }

        static {
            Status[] statusArr$values = $values();
            $VALUES = statusArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(statusArr$values);
            int i = ColorUtilsCompanion + 99;
            IsEnabledMessage = i % 128;
            if (i % 2 == 0) {
                throw null;
            }
        }

        public static Status valueOf(String str) {
            int i = 2 % 2;
            int i2 = ColorUtils + 53;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                return (Status) Enum.valueOf(Status.class, str);
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public static Status[] values() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 79;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            Status[] statusArr = (Status[]) $VALUES.clone();
            int i4 = IsEnabledMessageCompanion + 23;
            ColorUtils = i4 % 128;
            if (i4 % 2 != 0) {
                return statusArr;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final int getTheme() {
            int i = 2 % 2;
            int i2 = ColorUtils + 21;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                return this.theme;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public static EnumEntries<Status> getEntries() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 51;
            int i3 = i2 % 128;
            ColorUtils = i3;
            int i4 = i2 % 2;
            EnumEntries<Status> enumEntries = $ENTRIES;
            int i5 = i3 + 69;
            IsEnabledMessageCompanion = i5 % 128;
            if (i5 % 2 != 0) {
                int i6 = 78 / 0;
            }
            return enumEntries;
        }

        private static final /* synthetic */ Status[] $values() {
            int i = 2 % 2;
            int i2 = ColorUtils + 87;
            int i3 = i2 % 128;
            IsEnabledMessageCompanion = i3;
            int i4 = i2 % 2;
            Status[] statusArr = {INACTIVE, PROCESSING, PROCESSED, ERROR, WARNING};
            int i5 = i3 + 35;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            return statusArr;
        }
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.title;
        String str2 = this.description;
        String str3 = this.spannableDescription;
        Integer num = this.titleRes;
        Integer num2 = this.titleContentDescriptionRes;
        Integer num3 = this.descriptionRes;
        int i2 = this.icon;
        Status status = this.status;
        StepActionVO stepActionVO = this.action;
        String str4 = this.titleContentDescription;
        StringBuilder sb = new StringBuilder("StepVO(title=");
        sb.append(str);
        sb.append(", description=");
        sb.append(str2);
        sb.append(", spannableDescription=");
        sb.append(str3);
        sb.append(", titleRes=");
        sb.append(num);
        sb.append(", titleContentDescriptionRes=");
        sb.append(num2);
        sb.append(", descriptionRes=");
        sb.append(num3);
        sb.append(", icon=");
        sb.append(i2);
        sb.append(", status=");
        sb.append(status);
        sb.append(", action=");
        sb.append(stepActionVO);
        sb.append(", titleContentDescription=");
        sb.append(str4);
        sb.append(")");
        String string = sb.toString();
        int i3 = IsEnabledMessageCompanion + 101;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        return string;
    }

    public final int hashCode() {
        int iHashCode;
        int iHashCode2;
        int i = 2 % 2;
        String str = this.title;
        int iHashCode3 = 0;
        int iHashCode4 = str == null ? 0 : str.hashCode();
        String str2 = this.description;
        int iHashCode5 = str2 == null ? 0 : str2.hashCode();
        String str3 = this.spannableDescription;
        int iHashCode6 = str3 == null ? 0 : str3.hashCode();
        Integer num = this.titleRes;
        int iHashCode7 = num == null ? 0 : num.hashCode();
        Integer num2 = this.titleContentDescriptionRes;
        if (num2 == null) {
            int i2 = IsEnabledMessageCompanion + 101;
            ColorUtilsCompanion = i2 % 128;
            iHashCode = i2 % 2 != 0 ? 1 : 0;
        } else {
            iHashCode = num2.hashCode();
        }
        Integer num3 = this.descriptionRes;
        int iHashCode8 = num3 == null ? 0 : num3.hashCode();
        int i3 = this.icon;
        int iHashCode9 = this.status.hashCode();
        StepActionVO stepActionVO = this.action;
        if (stepActionVO == null) {
            int i4 = IsEnabledMessageCompanion + 77;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            iHashCode2 = 0;
        } else {
            iHashCode2 = stepActionVO.hashCode();
        }
        String str4 = this.titleContentDescription;
        if (str4 != null) {
            iHashCode3 = str4.hashCode();
            int i6 = IsEnabledMessageCompanion + 121;
            ColorUtilsCompanion = i6 % 128;
            int i7 = i6 % 2;
        }
        int i8 = (((((((((((((((((iHashCode4 * 31) + iHashCode5) * 31) + iHashCode6) * 31) + iHashCode7) * 31) + iHashCode) * 31) + iHashCode8) * 31) + i3) * 31) + iHashCode9) * 31) + iHashCode2) * 31) + iHashCode3;
        int i9 = IsEnabledMessageCompanion + 93;
        ColorUtilsCompanion = i9 % 128;
        int i10 = i9 % 2;
        return i8;
    }

    public final Integer getTitleRes() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 109;
        ColorUtilsCompanion = i3 % 128;
        Object obj = null;
        if (i3 % 2 != 0) {
            throw null;
        }
        Integer num = this.titleRes;
        int i4 = i2 + 49;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return num;
        }
        obj.hashCode();
        throw null;
    }

    public final Integer getTitleContentDescriptionRes() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 51;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.titleContentDescriptionRes;
        }
        throw null;
    }

    public final String getTitleContentDescription() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 85;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.titleContentDescription;
        int i5 = i3 + 79;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final String getTitle() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 7;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.title;
        int i5 = i2 + 33;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 41 / 0;
        }
        return str;
    }

    public final Status getStatus() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 77;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        Status status = this.status;
        int i5 = i3 + 95;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return status;
        }
        throw null;
    }

    public final String getSpannableDescription() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 109;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.spannableDescription;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int getIcon() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 39;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        int i5 = this.icon;
        int i6 = i3 + 71;
        IsEnabledMessageCompanion = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    public final Integer getDescriptionRes() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 119;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.descriptionRes;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getDescription() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 19;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.description;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final StepActionVO getAction() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 13;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        Object obj = null;
        if (i2 % 2 == 0) {
            throw null;
        }
        StepActionVO stepActionVO = this.action;
        int i4 = i3 + 101;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return stepActionVO;
        }
        obj.hashCode();
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof StepVO)) {
            return false;
        }
        StepVO stepVO = (StepVO) other;
        if (!Intrinsics.areEqual(this.title, stepVO.title) || !Intrinsics.areEqual(this.description, stepVO.description) || !Intrinsics.areEqual(this.spannableDescription, stepVO.spannableDescription)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.titleRes, stepVO.titleRes)) {
            int i2 = IsEnabledMessageCompanion + 63;
            ColorUtilsCompanion = i2 % 128;
            return i2 % 2 != 0;
        }
        if (!Intrinsics.areEqual(this.titleContentDescriptionRes, stepVO.titleContentDescriptionRes)) {
            int i3 = ColorUtilsCompanion + 71;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.descriptionRes, stepVO.descriptionRes)) {
            int i5 = IsEnabledMessageCompanion + 63;
            ColorUtilsCompanion = i5 % 128;
            if (i5 % 2 != 0) {
                int i6 = 22 / 0;
            }
            return false;
        }
        if (this.icon != stepVO.icon) {
            return false;
        }
        if (this.status != stepVO.status) {
            int i7 = ColorUtilsCompanion + 95;
            IsEnabledMessageCompanion = i7 % 128;
            int i8 = i7 % 2;
            return false;
        }
        if (Intrinsics.areEqual(this.action, stepVO.action)) {
            return Intrinsics.areEqual(this.titleContentDescription, stepVO.titleContentDescription);
        }
        int i9 = IsEnabledMessageCompanion + 113;
        ColorUtilsCompanion = i9 % 128;
        int i10 = i9 % 2;
        return false;
    }

    public final StepVO copy(String title, String description, String spannableDescription, Integer titleRes, Integer titleContentDescriptionRes, Integer descriptionRes, int icon, Status status, StepActionVO action, String titleContentDescription) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(status, "");
        StepVO stepVO = new StepVO(title, description, spannableDescription, titleRes, titleContentDescriptionRes, descriptionRes, icon, status, action, titleContentDescription);
        int i2 = IsEnabledMessageCompanion + 103;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 48 / 0;
        }
        return stepVO;
    }

    public final StepActionVO component9() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 115;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        StepActionVO stepActionVO = this.action;
        int i5 = i2 + 121;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return stepActionVO;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Status component8() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 5;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        Status status = this.status;
        int i4 = i2 + 115;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return status;
    }

    public final int component7() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 125;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        int i4 = this.icon;
        int i5 = i2 + 25;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return i4;
    }

    public final Integer component6() {
        Integer num;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 101;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        if (i2 % 2 != 0) {
            num = this.descriptionRes;
            int i4 = 14 / 0;
        } else {
            num = this.descriptionRes;
        }
        int i5 = i3 + 7;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return num;
    }

    public final Integer component5() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 81;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        Integer num = this.titleContentDescriptionRes;
        int i5 = i2 + 57;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 92 / 0;
        }
        return num;
    }

    public final Integer component4() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 13;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        Integer num = this.titleRes;
        int i5 = i3 + 45;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return num;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 17;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.spannableDescription;
        int i5 = i3 + 83;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 111;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.description;
        }
        throw null;
    }

    public final String component10() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 63;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        String str = this.titleContentDescription;
        if (i3 == 0) {
            int i4 = 26 / 0;
        }
        return str;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 35;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        Object obj = null;
        if (i2 % 2 == 0) {
            obj.hashCode();
            throw null;
        }
        String str = this.title;
        int i4 = i3 + 47;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public static /* synthetic */ StepVO copy$default(StepVO stepVO, String str, String str2, String str3, Integer num, Integer num2, Integer num3, int i, Status status, StepActionVO stepActionVO, String str4, int i2, Object obj) {
        String str5;
        StepActionVO stepActionVO2;
        String str6;
        int i3 = 2 % 2;
        if ((i2 & 1) != 0) {
            str5 = stepVO.title;
            int i4 = IsEnabledMessageCompanion + 91;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 4 / 5;
            }
        } else {
            str5 = str;
        }
        String str7 = (i2 & 2) != 0 ? stepVO.description : str2;
        String str8 = (i2 & 4) != 0 ? stepVO.spannableDescription : str3;
        Integer num4 = (i2 & 8) != 0 ? stepVO.titleRes : num;
        Integer num5 = (i2 & 16) != 0 ? stepVO.titleContentDescriptionRes : num2;
        Integer num6 = (i2 & 32) != 0 ? stepVO.descriptionRes : num3;
        int i6 = (i2 & 64) != 0 ? stepVO.icon : i;
        Status status2 = (i2 & 128) != 0 ? stepVO.status : status;
        if ((i2 & 256) != 0) {
            int i7 = IsEnabledMessageCompanion + 117;
            ColorUtilsCompanion = i7 % 128;
            if (i7 % 2 != 0) {
                stepActionVO2 = stepVO.action;
                int i8 = 43 / 0;
            } else {
                stepActionVO2 = stepVO.action;
            }
        } else {
            stepActionVO2 = stepActionVO;
        }
        if ((i2 & 512) != 0) {
            int i9 = ColorUtilsCompanion + 97;
            int i10 = i9 % 128;
            IsEnabledMessageCompanion = i10;
            if (i9 % 2 == 0) {
                String str9 = stepVO.titleContentDescription;
                throw null;
            }
            str6 = stepVO.titleContentDescription;
            int i11 = i10 + 25;
            ColorUtilsCompanion = i11 % 128;
            int i12 = i11 % 2;
        } else {
            str6 = str4;
        }
        return stepVO.copy(str5, str7, str8, num4, num5, num6, i6, status2, stepActionVO2, str6);
    }
}

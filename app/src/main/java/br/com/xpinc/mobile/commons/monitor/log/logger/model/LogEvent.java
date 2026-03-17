package br.com.xpinc.mobile.commons.monitor.log.logger.model;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\n\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000e\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000f\u0010\rJ:\u0010\u0010\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0018\u0010\rR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0019\u001a\u0004\b\u001a\u0010\u000bR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001b\u001a\u0004\b\u001c\u0010\rR\u001a\u0010\u0006\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001b\u001a\u0004\b\u001d\u0010\rR\u001a\u0010\u0007\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001b\u001a\u0004\b\u001e\u0010\r"}, d2 = {"Lbr/com/xpinc/mobile/commons/monitor/log/logger/model/LogEvent;", "", "", "errorCode", "", "message", "technicalService", "businessService", "<init>", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/Integer;", "component2", "()Ljava/lang/String;", "component3", "component4", "copy", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/mobile/commons/monitor/log/logger/model/LogEvent;", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "toString", "Ljava/lang/Integer;", "getErrorCode", "Ljava/lang/String;", "getMessage", "getTechnicalService", "getBusinessService"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class LogEvent {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private final String businessService;
    private final Integer errorCode;
    private final String message;
    private final String technicalService;

    public LogEvent(Integer num, String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        this.errorCode = num;
        this.message = str;
        this.technicalService = str2;
        this.businessService = str3;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ LogEvent(Integer num, String str, String str2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 1) != 0) {
            int i2 = ColorUtilsCompanion + 23;
            int i3 = i2 % 128;
            ColorUtils = i3;
            if (i2 % 2 != 0) {
                throw null;
            }
            int i4 = i3 + 23;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            int i6 = 2 % 2;
            num = null;
        }
        this(num, str, str2, str3);
    }

    public final String toString() {
        int i = 2 % 2;
        Integer num = this.errorCode;
        String str = this.message;
        String str2 = this.technicalService;
        String str3 = this.businessService;
        StringBuilder sb = new StringBuilder("LogEvent(errorCode=");
        sb.append(num);
        sb.append(", message=");
        sb.append(str);
        sb.append(", technicalService=");
        sb.append(str2);
        sb.append(", businessService=");
        sb.append(str3);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtils + 29;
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
        Integer num = this.errorCode;
        if (num == null) {
            int i2 = ColorUtils + 121;
            int i3 = i2 % 128;
            ColorUtilsCompanion = i3;
            int i4 = i2 % 2;
            int i5 = i3 + 123;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            iHashCode = 0;
        } else {
            iHashCode = num.hashCode();
        }
        return (((((iHashCode * 31) + this.message.hashCode()) * 31) + this.technicalService.hashCode()) * 31) + this.businessService.hashCode();
    }

    public final String getTechnicalService() {
        int i = 2 % 2;
        int i2 = ColorUtils + 49;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.technicalService;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getMessage() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 69;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        String str = this.message;
        int i4 = i3 + 105;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final Integer getErrorCode() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 119;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        Integer num = this.errorCode;
        int i5 = i2 + 31;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 15 / 0;
        }
        return num;
    }

    public final String getBusinessService() {
        int i = 2 % 2;
        int i2 = ColorUtils + 27;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.businessService;
        int i5 = i3 + 57;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof LogEvent)) {
            return false;
        }
        LogEvent logEvent = (LogEvent) other;
        if (!Intrinsics.areEqual(this.errorCode, logEvent.errorCode)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.message, logEvent.message)) {
            int i2 = ColorUtils + 89;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            return false;
        }
        if (Intrinsics.areEqual(this.technicalService, logEvent.technicalService)) {
            return Intrinsics.areEqual(this.businessService, logEvent.businessService);
        }
        int i4 = ColorUtilsCompanion + 27;
        int i5 = i4 % 128;
        ColorUtils = i5;
        int i6 = i4 % 2;
        int i7 = i5 + 61;
        ColorUtilsCompanion = i7 % 128;
        int i8 = i7 % 2;
        return false;
    }

    public final LogEvent copy(Integer errorCode, String message, String technicalService, String businessService) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(message, "");
        Intrinsics.checkNotNullParameter(technicalService, "");
        Intrinsics.checkNotNullParameter(businessService, "");
        LogEvent logEvent = new LogEvent(errorCode, message, technicalService, businessService);
        int i2 = ColorUtils + 15;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return logEvent;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component4() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 51;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.businessService;
        int i5 = i3 + 25;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 59;
        ColorUtils = i3 % 128;
        Object obj = null;
        if (i3 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        String str = this.technicalService;
        int i4 = i2 + 95;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return str;
        }
        obj.hashCode();
        throw null;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 29;
        ColorUtilsCompanion = i3 % 128;
        Object obj = null;
        if (i3 % 2 == 0) {
            obj.hashCode();
            throw null;
        }
        String str = this.message;
        int i4 = i2 + 23;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final Integer component1() {
        int i = 2 % 2;
        int i2 = ColorUtils + 31;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.errorCode;
        }
        throw null;
    }

    public static /* synthetic */ LogEvent copy$default(LogEvent logEvent, Integer num, String str, String str2, String str3, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            num = logEvent.errorCode;
        }
        if ((i & 2) != 0) {
            int i3 = ColorUtils + 55;
            ColorUtilsCompanion = i3 % 128;
            if (i3 % 2 == 0) {
                str = logEvent.message;
                int i4 = 45 / 0;
            } else {
                str = logEvent.message;
            }
        }
        if ((i & 4) != 0) {
            int i5 = ColorUtils + 21;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            str2 = logEvent.technicalService;
        }
        if ((i & 8) != 0) {
            str3 = logEvent.businessService;
            int i7 = ColorUtils + 11;
            ColorUtilsCompanion = i7 % 128;
            int i8 = i7 % 2;
        }
        return logEvent.copy(num, str, str2, str3);
    }
}

package br.com.xpinc.finance.navigations.deeplinks.schedule.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0011\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0012\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u001c\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u0013\u0010\bR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0007¢\u0006\f\n\u0004\b\u0004\u0010\u0014\u001a\u0004\b\u0015\u0010\b"}, d2 = {"Lbr/com/xpinc/finance/navigations/deeplinks/schedule/model/ScheduleOriginException;", "Ljava/lang/Exception;", "Lkotlin/WakelockPlusApi;", "", "code", "<init>", "(Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "copy", "(Ljava/lang/String;)Lbr/com/xpinc/finance/navigations/deeplinks/schedule/model/ScheduleOriginException;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getCode"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class ScheduleOriginException extends Exception {
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private final String code;

    public ScheduleOriginException(String str) {
        StringBuilder sb = new StringBuilder("You shall not pass! Unknown code ");
        sb.append(str);
        super(sb.toString());
        this.code = str;
    }

    @Override // java.lang.Throwable
    public final String toString() {
        int i = 2 % 2;
        String str = this.code;
        StringBuilder sb = new StringBuilder("ScheduleOriginException(code=");
        sb.append(str);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessage + 85;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return string;
        }
        throw null;
    }

    public final int hashCode() {
        int iHashCode;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 11;
        FlutterError = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            obj.hashCode();
            throw null;
        }
        String str = this.code;
        if (str == null) {
            iHashCode = 0;
        } else {
            iHashCode = str.hashCode();
            int i3 = IsEnabledMessage + 25;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
        }
        int i5 = FlutterError + 29;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return iHashCode;
        }
        throw null;
    }

    public final String getCode() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 39;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.code;
        int i5 = i2 + 113;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = FlutterError + 5;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            return true;
        }
        if (!(other instanceof ScheduleOriginException)) {
            return false;
        }
        if (Intrinsics.areEqual(this.code, ((ScheduleOriginException) other).code)) {
            return true;
        }
        int i4 = FlutterError + 119;
        IsEnabledMessage = i4 % 128;
        return i4 % 2 != 0;
    }

    public final ScheduleOriginException copy(String code) {
        int i = 2 % 2;
        ScheduleOriginException scheduleOriginException = new ScheduleOriginException(code);
        int i2 = FlutterError + 91;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return scheduleOriginException;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = FlutterError + 123;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.code;
        int i5 = i3 + 31;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public static /* synthetic */ ScheduleOriginException copy$default(ScheduleOriginException scheduleOriginException, String str, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            int i3 = IsEnabledMessage + 9;
            FlutterError = i3 % 128;
            if (i3 % 2 == 0) {
                String str2 = scheduleOriginException.code;
                throw null;
            }
            str = scheduleOriginException.code;
        }
        ScheduleOriginException scheduleOriginExceptionCopy = scheduleOriginException.copy(str);
        int i4 = IsEnabledMessage + 111;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return scheduleOriginExceptionCopy;
        }
        throw null;
    }
}

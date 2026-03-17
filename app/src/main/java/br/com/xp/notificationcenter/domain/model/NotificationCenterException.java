package br.com.xp.notificationcenter.domain.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0016\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0011\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0096\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0017X\u0096\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011"}, d2 = {"Lbr/com/xp/notificationcenter/domain/model/NotificationCenterException;", "Ljava/lang/Exception;", "Lkotlin/WakelockPlusApi;", "", "message", "<init>", "(Ljava/lang/String;)V", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "Ljava/lang/String;", "getMessage", "()Ljava/lang/String;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public class NotificationCenterException extends Exception {
    private static int ColorUtils = 0;
    private static int FlutterError = 1;
    private final String message;

    public NotificationCenterException(String str) {
        super(str);
        this.message = str;
    }

    public boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = ColorUtils + 69;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        if (!(other instanceof NotificationCenterException)) {
            return false;
        }
        int i5 = i3 + 57;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        boolean zAreEqual = Intrinsics.areEqual(getMessage(), ((NotificationCenterException) other).getMessage());
        int i7 = FlutterError + 119;
        ColorUtils = i7 % 128;
        if (i7 % 2 == 0) {
            return zAreEqual;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtils + 111;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            getMessage();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String message = getMessage();
        if (message != null) {
            int iHashCode = message.hashCode();
            int i3 = FlutterError + 73;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            return iHashCode;
        }
        int i5 = FlutterError + 13;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 2 % 4;
        }
        return 0;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        int i = 2 % 2;
        int i2 = FlutterError + 71;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return this.message;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}

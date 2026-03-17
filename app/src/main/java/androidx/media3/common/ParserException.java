package androidx.media3.common;

import java.io.IOException;

/* JADX INFO: loaded from: classes6.dex */
public class ParserException extends IOException {
    public final boolean IsEnabledMessage;
    public final int IsEnabledMessageCompanion;

    public static ParserException IsEnabledMessage(String str, Throwable th) {
        return new ParserException(str, th, true, 0);
    }

    public static ParserException ColorUtils(String str, Throwable th) {
        return new ParserException(str, th, true, 1);
    }

    public static ParserException FlutterError(String str, Throwable th) {
        return new ParserException(str, th, true, 4);
    }

    public static ParserException ColorUtils(Throwable th) {
        return new ParserException(null, th, false, 4);
    }

    public static ParserException IsEnabledMessageCompanion(String str) {
        return new ParserException(str, null, false, 1);
    }

    public ParserException(String str, Throwable th, boolean z, int i) {
        super(str, th);
        this.IsEnabledMessage = z;
        this.IsEnabledMessageCompanion = i;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.getMessage());
        sb.append("{contentIsMalformed=");
        sb.append(this.IsEnabledMessage);
        sb.append(", dataType=");
        sb.append(this.IsEnabledMessageCompanion);
        sb.append("}");
        return sb.toString();
    }
}

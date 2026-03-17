package br.com.xpinc.finance.logger.model;

import br.com.xpinc.mobile.commons.extensions.CalendarExtKt;
import java.util.Calendar;
import java.util.Date;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lbr/com/xpinc/finance/logger/model/TimestampProvider;", "Lbr/com/xpinc/finance/logger/model/ITimestampProvider;", "<init>", "()V", "", "IsEnabledMessage", "()Ljava/lang/String;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class TimestampProvider implements ITimestampProvider {
    private static int ColorUtils = 0;
    private static int FlutterError = 1;

    @Inject
    public TimestampProvider() {
    }

    @Override // br.com.xpinc.finance.logger.model.ITimestampProvider
    public final String IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = FlutterError + 7;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            Date time = Calendar.getInstance().getTime();
            Intrinsics.checkNotNullExpressionValue(time, "");
            CalendarExtKt.IsEnabledMessage(time, "yyyy-MM-dd'T'HH:mm:ss'Z'");
            throw null;
        }
        Date time2 = Calendar.getInstance().getTime();
        Intrinsics.checkNotNullExpressionValue(time2, "");
        String strIsEnabledMessage = CalendarExtKt.IsEnabledMessage(time2, "yyyy-MM-dd'T'HH:mm:ss'Z'");
        int i3 = ColorUtils + 113;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        return strIsEnabledMessage;
    }
}

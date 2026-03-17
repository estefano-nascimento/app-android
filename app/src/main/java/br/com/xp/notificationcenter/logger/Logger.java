package br.com.xp.notificationcenter.logger;

import br.com.xp.notificationcenter.domain.model.AppName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u000e\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\f\u001a\u00020\u00028\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\r"}, d2 = {"Lbr/com/xp/notificationcenter/logger/Logger;", "Lbr/com/xp/notificationcenter/logger/Logging;", "", "p0", "Lbr/com/xp/notificationcenter/domain/model/AppName;", "p1", "p2", "<init>", "(Ljava/lang/String;Lbr/com/xp/notificationcenter/domain/model/AppName;Ljava/lang/String;)V", "", "ColorUtils", "(Ljava/lang/String;)V", "IsEnabledMessage", "Ljava/lang/String;", "IsEnabledMessageCompanion", "FlutterError"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class Logger implements Logging {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessageCompanion = 1;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final String IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final String IsEnabledMessageCompanion;

    public Logger(String str, AppName appName, String str2) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(appName, "");
        Intrinsics.checkNotNullParameter(str2, "");
        this.IsEnabledMessageCompanion = str;
        StringBuilder sb = new StringBuilder("[Instance: ");
        sb.append(appName);
        sb.append("][buildType: ");
        sb.append(str2);
        sb.append("] message: ");
        this.IsEnabledMessage = sb.toString();
    }

    @Override // br.com.xp.notificationcenter.logger.Logging
    public final void ColorUtils(String p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 109;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            return;
        }
        Intrinsics.checkNotNullParameter(p0, "");
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}

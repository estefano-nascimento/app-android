package br.com.xpinc.antifraud;

import br.com.xpinc.antifraud.data.models.AntifraudObservabilityData;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\r\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&J\u0091\u0001\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\u0010\u001a\u00020\u00072\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\u0012\u001a\u00020\u00072\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\fH&¢\u0006\u0002\u0010\u0017J\b\u0010\u0018\u001a\u00020\nH&¨\u0006\u0019"}, d2 = {"Lbr/com/xpinc/antifraud/AntifraudObservabilityManager;", "", "sendObservabilityData", "", "data", "Lbr/com/xpinc/antifraud/data/models/AntifraudObservabilityData;", "isLoggedIn", "", "createObservabilityData", "productAggregateId", "", "observabilityProduct", "", "observabilityContext", "observabilitySubContext", "observabilityDescription", "isSuccess", "mfaTransactionId", "conclusion", "startTime", "endTime", "flow", "action", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;)Lbr/com/xpinc/antifraud/data/models/AntifraudObservabilityData;", "getObservabilityTime", "antifraud_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface AntifraudObservabilityManager {
    void ColorUtils(AntifraudObservabilityData antifraudObservabilityData, boolean z);

    AntifraudObservabilityData FlutterError(String str, int i, String str2, String str3, String str4, boolean z, String str5, boolean z2, String str6, String str7, Integer num, Integer num2);

    String FlutterError();

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class DefaultImpls {
        private static int ColorUtils = 1;
        private static int ColorUtilsCompanion;

        public static /* synthetic */ AntifraudObservabilityData IsEnabledMessage(AntifraudObservabilityManager antifraudObservabilityManager, String str, int i, String str2, String str3, boolean z, String str4, boolean z2, String str5, String str6, Integer num, Integer num2, int i2) {
            boolean z3;
            String str7;
            Integer num3;
            Integer num4;
            int i3 = 2 % 2;
            Object obj = null;
            String str8 = (i2 & 4) != 0 ? null : str2;
            String str9 = (i2 & 8) != 0 ? null : str3;
            boolean z4 = (i2 & 32) != 0 ? true : z;
            String str10 = (i2 & 64) != 0 ? null : str4;
            if ((i2 & 128) != 0) {
                int i4 = ColorUtils + 89;
                ColorUtilsCompanion = i4 % 128;
                z3 = i4 % 2 != 0;
            } else {
                z3 = z2;
            }
            if ((i2 & 256) != 0) {
                int i5 = ColorUtilsCompanion + 51;
                ColorUtils = i5 % 128;
                if (i5 % 2 == 0) {
                    obj.hashCode();
                    throw null;
                }
                str7 = null;
            } else {
                str7 = str5;
            }
            String str11 = (i2 & 512) != 0 ? null : str6;
            if ((i2 & 1024) != 0) {
                int i6 = ColorUtils + 23;
                ColorUtilsCompanion = i6 % 128;
                if (i6 % 2 != 0) {
                    obj.hashCode();
                    throw null;
                }
                num3 = null;
            } else {
                num3 = num;
            }
            if ((i2 & 2048) != 0) {
                int i7 = ColorUtilsCompanion + 119;
                ColorUtils = i7 % 128;
                int i8 = i7 % 2;
                num4 = null;
            } else {
                num4 = num2;
            }
            return antifraudObservabilityManager.FlutterError(str, i, str8, str9, null, z4, str10, z3, str7, str11, num3, num4);
        }
    }
}

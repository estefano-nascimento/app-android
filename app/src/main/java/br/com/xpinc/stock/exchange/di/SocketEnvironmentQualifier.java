package br.com.xpinc.stock.exchange.di;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import javax.inject.Qualifier;
import kotlin.Metadata;
import kotlin.annotation.AnnotationRetention;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: loaded from: classes2.dex */
@Qualifier
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\u0002\u0018\u00002\u00020\u0001:\u0001\u0004B\b\u0012\u0006\u0010\u0003\u001a\u00020\u0002"}, d2 = {"Lbr/com/xpinc/stock/exchange/di/SocketEnvironmentQualifier;", "", "Lbr/com/xpinc/stock/exchange/di/SocketEnvironmentQualifier$EnvironmentType;", "type", "EnvironmentType"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Retention(RetentionPolicy.CLASS)
@kotlin.annotation.Retention(AnnotationRetention.BINARY)
public @interface SocketEnvironmentQualifier {

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005"}, d2 = {"Lbr/com/xpinc/stock/exchange/di/SocketEnvironmentQualifier$EnvironmentType;", "", "<init>", "(Ljava/lang/String;I)V", "ColorUtilsCompanion", "IsEnabledMessage"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class EnvironmentType {
        private static final /* synthetic */ EnumEntries ColorUtils;
        private static int FlutterError = 0;
        private static final /* synthetic */ EnvironmentType[] IsEnabledMessageCompanion;
        private static int ToggleMessageCompanion = 1;
        private static int WakelockPlusApi = 0;
        private static int WakelockPlusApiCompanion = 1;
        public static final EnvironmentType ColorUtilsCompanion = new EnvironmentType("QuoteWebsocket", 0);
        public static final EnvironmentType IsEnabledMessage = new EnvironmentType("TradeWebsocket", 1);

        private EnvironmentType(String str, int i) {
        }

        static {
            EnvironmentType[] environmentTypeArrFlutterError = FlutterError();
            IsEnabledMessageCompanion = environmentTypeArrFlutterError;
            ColorUtils = EnumEntriesKt.enumEntries(environmentTypeArrFlutterError);
            int i = WakelockPlusApi + 83;
            WakelockPlusApiCompanion = i % 128;
            if (i % 2 != 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public static EnvironmentType valueOf(String str) {
            int i = 2 % 2;
            int i2 = ToggleMessageCompanion + 115;
            FlutterError = i2 % 128;
            if (i2 % 2 == 0) {
                return (EnvironmentType) Enum.valueOf(EnvironmentType.class, str);
            }
            throw null;
        }

        public static EnvironmentType[] values() {
            EnvironmentType[] environmentTypeArr;
            int i = 2 % 2;
            int i2 = FlutterError + 71;
            ToggleMessageCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                environmentTypeArr = (EnvironmentType[]) IsEnabledMessageCompanion.clone();
                int i3 = 59 / 0;
            } else {
                environmentTypeArr = (EnvironmentType[]) IsEnabledMessageCompanion.clone();
            }
            int i4 = FlutterError + 91;
            ToggleMessageCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                return environmentTypeArr;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        private static final /* synthetic */ EnvironmentType[] FlutterError() {
            EnvironmentType[] environmentTypeArr;
            int i = 2 % 2;
            int i2 = FlutterError;
            int i3 = i2 + 29;
            ToggleMessageCompanion = i3 % 128;
            if (i3 % 2 == 0) {
                environmentTypeArr = new EnvironmentType[5];
                environmentTypeArr[0] = ColorUtilsCompanion;
                environmentTypeArr[1] = IsEnabledMessage;
            } else {
                environmentTypeArr = new EnvironmentType[]{ColorUtilsCompanion, IsEnabledMessage};
            }
            int i4 = i2 + 11;
            ToggleMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            return environmentTypeArr;
        }
    }
}

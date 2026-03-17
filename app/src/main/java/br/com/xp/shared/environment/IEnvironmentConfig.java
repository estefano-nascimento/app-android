package br.com.xp.shared.environment;

import br.com.xp.notificationcenter.network.Environment;
import br.com.xpinc.mobile.commons.environment.Environments;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\nR\u0014\u0010\t\u001a\u00020\u00028'X¦\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\u0004R\u0014\u0010\u000e\u001a\u00020\u00058'X¦\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u0007R\u0014\u0010\u000b\u001a\u00020\b8'X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\nR\u0014\u0010\u000f\u001a\u00020\b8'X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\n"}, d2 = {"Lbr/com/xp/shared/environment/IEnvironmentConfig;", "", "Lbr/com/xpinc/mobile/commons/environment/Environments;", "Messages_gKt", "()Lbr/com/xpinc/mobile/commons/environment/Environments;", "Lbr/com/xp/notificationcenter/network/Environment;", "ToggleMessage", "()Lbr/com/xp/notificationcenter/network/Environment;", "", "IsEnabledMessage", "()Ljava/lang/String;", "FlutterError", "IsEnabledMessageCompanion", "ToggleMessageCompanion", "ColorUtilsCompanion", "ColorUtils"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface IEnvironmentConfig {
    String ColorUtils();

    String ColorUtilsCompanion();

    String FlutterError();

    String IsEnabledMessage();

    Environments IsEnabledMessageCompanion();

    Environments Messages_gKt();

    Environment ToggleMessage();

    Environment ToggleMessageCompanion();

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class DefaultImpls {
        private static int IsEnabledMessage = 1;
        private static int IsEnabledMessageCompanion;

        public static Environments Messages_gKt(IEnvironmentConfig iEnvironmentConfig) {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 83;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                return iEnvironmentConfig.IsEnabledMessageCompanion();
            }
            iEnvironmentConfig.IsEnabledMessageCompanion();
            throw null;
        }

        public static Environment ToggleMessage(IEnvironmentConfig iEnvironmentConfig) {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 7;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                iEnvironmentConfig.ToggleMessageCompanion();
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            Environment environmentToggleMessageCompanion = iEnvironmentConfig.ToggleMessageCompanion();
            int i3 = IsEnabledMessageCompanion + 37;
            IsEnabledMessage = i3 % 128;
            if (i3 % 2 == 0) {
                int i4 = 9 / 0;
            }
            return environmentToggleMessageCompanion;
        }

        public static String IsEnabledMessage(IEnvironmentConfig iEnvironmentConfig) {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 29;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            String strColorUtils = iEnvironmentConfig.ColorUtils();
            if (i3 == 0) {
                int i4 = 51 / 0;
            }
            return strColorUtils;
        }

        public static String FlutterError(IEnvironmentConfig iEnvironmentConfig) {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 11;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            String strColorUtilsCompanion = iEnvironmentConfig.ColorUtilsCompanion();
            int i4 = IsEnabledMessageCompanion + 81;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            return strColorUtilsCompanion;
        }
    }
}

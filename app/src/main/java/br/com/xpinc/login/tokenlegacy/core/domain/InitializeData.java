package br.com.xpinc.login.tokenlegacy.core.domain;

import br.com.xpinc.login.tokenlegacy.core.library.logger.TokenLogger;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\b6\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0001\u0005"}, d2 = {"Lbr/com/xpinc/login/tokenlegacy/core/domain/InitializeData;", "", "<init>", "()V", "Logger", "Lbr/com/xpinc/login/tokenlegacy/core/domain/InitializeData$Logger;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class InitializeData {
    private InitializeData() {
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001J\u001a\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002HÖ\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fR\u0011\u0010\r\u001a\u00020\u00048\u0006¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u000f8\u0006¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011"}, d2 = {"Lbr/com/xpinc/login/tokenlegacy/core/domain/InitializeData$Logger;", "Lbr/com/xpinc/login/tokenlegacy/core/domain/InitializeData;", "", "p0", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "ColorUtils", "Z", "Lbr/com/xpinc/login/tokenlegacy/core/library/logger/TokenLogger;", "IsEnabledMessageCompanion", "Lbr/com/xpinc/login/tokenlegacy/core/library/logger/TokenLogger;", "FlutterError"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Logger extends InitializeData {
        private static int ColorUtilsCompanion = 0;
        private static int IsEnabledMessage = 1;
        private final boolean ColorUtils;

        /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
        private final TokenLogger FlutterError;

        public final String toString() {
            int i = 2 % 2;
            boolean z = this.ColorUtils;
            TokenLogger tokenLogger = this.FlutterError;
            StringBuilder sb = new StringBuilder("Logger(ColorUtils=");
            sb.append(z);
            sb.append(", FlutterError=");
            sb.append(tokenLogger);
            sb.append(")");
            String string = sb.toString();
            int i2 = ColorUtilsCompanion + 79;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            return string;
        }

        public final int hashCode() {
            int iHashCode;
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 43;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            int iM = UByte$$ExternalSyntheticBackport0.m(this.ColorUtils);
            TokenLogger tokenLogger = this.FlutterError;
            if (tokenLogger == null) {
                int i4 = IsEnabledMessage + 83;
                int i5 = i4 % 128;
                ColorUtilsCompanion = i5;
                int i6 = i4 % 2;
                int i7 = i5 + 53;
                IsEnabledMessage = i7 % 128;
                int i8 = i7 % 2;
                iHashCode = 0;
            } else {
                iHashCode = tokenLogger.hashCode();
            }
            return (iM * 31) + iHashCode;
        }

        public final boolean equals(Object p0) {
            int i = 2 % 2;
            if (this == p0) {
                int i2 = ColorUtilsCompanion + 7;
                IsEnabledMessage = i2 % 128;
                return i2 % 2 != 0;
            }
            if (!(p0 instanceof Logger)) {
                int i3 = IsEnabledMessage + 87;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                return false;
            }
            Logger logger = (Logger) p0;
            if (this.ColorUtils != logger.ColorUtils) {
                return false;
            }
            if (Intrinsics.areEqual(this.FlutterError, logger.FlutterError)) {
                return true;
            }
            int i5 = ColorUtilsCompanion + 43;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            return false;
        }
    }
}

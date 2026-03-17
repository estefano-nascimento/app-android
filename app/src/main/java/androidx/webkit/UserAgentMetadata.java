package androidx.webkit;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes6.dex */
public final class UserAgentMetadata {
    private boolean ColorUtils;
    private final String ColorUtilsCompanion;
    private final String FlutterError;
    private final List<BrandVersion> IsEnabledMessage;
    private int IsEnabledMessageCompanion;
    private final String Messages_gKt;
    private final String ToggleMessage;
    private final String ToggleMessageCompanion;
    private boolean WakelockPlusApi;

    public static final class Builder {
        private List<BrandVersion> IsEnabledMessageCompanion = new ArrayList();
        private boolean FlutterError = true;
        private int IsEnabledMessage = 0;
        private boolean ColorUtils = false;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UserAgentMetadata)) {
            return false;
        }
        UserAgentMetadata userAgentMetadata = (UserAgentMetadata) obj;
        return this.ColorUtils == userAgentMetadata.ColorUtils && this.IsEnabledMessageCompanion == userAgentMetadata.IsEnabledMessageCompanion && this.WakelockPlusApi == userAgentMetadata.WakelockPlusApi && Objects.equals(this.IsEnabledMessage, userAgentMetadata.IsEnabledMessage) && Objects.equals(this.FlutterError, userAgentMetadata.FlutterError) && Objects.equals(this.Messages_gKt, userAgentMetadata.Messages_gKt) && Objects.equals(this.ToggleMessageCompanion, userAgentMetadata.ToggleMessageCompanion) && Objects.equals(this.ColorUtilsCompanion, userAgentMetadata.ColorUtilsCompanion) && Objects.equals(this.ToggleMessage, userAgentMetadata.ToggleMessage);
    }

    public final int hashCode() {
        return Objects.hash(this.IsEnabledMessage, this.FlutterError, this.Messages_gKt, this.ToggleMessageCompanion, this.ColorUtilsCompanion, this.ToggleMessage, Boolean.valueOf(this.ColorUtils), Integer.valueOf(this.IsEnabledMessageCompanion), Boolean.valueOf(this.WakelockPlusApi));
    }

    public static final class BrandVersion {
        private final String ColorUtilsCompanion;
        private final String FlutterError;
        private final String IsEnabledMessageCompanion;

        public static final class Builder {
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append(this.ColorUtilsCompanion);
            sb.append(",");
            sb.append(this.IsEnabledMessageCompanion);
            sb.append(",");
            sb.append(this.FlutterError);
            return sb.toString();
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof BrandVersion)) {
                return false;
            }
            BrandVersion brandVersion = (BrandVersion) obj;
            return Objects.equals(this.ColorUtilsCompanion, brandVersion.ColorUtilsCompanion) && Objects.equals(this.IsEnabledMessageCompanion, brandVersion.IsEnabledMessageCompanion) && Objects.equals(this.FlutterError, brandVersion.FlutterError);
        }

        public final int hashCode() {
            return Objects.hash(this.ColorUtilsCompanion, this.IsEnabledMessageCompanion, this.FlutterError);
        }
    }
}

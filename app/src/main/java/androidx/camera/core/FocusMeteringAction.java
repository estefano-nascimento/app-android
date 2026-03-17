package androidx.camera.core;

import androidx.core.util.Preconditions;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class FocusMeteringAction {
    public final List<MeteringPoint> ColorUtils;
    public final long ColorUtilsCompanion;
    public final List<MeteringPoint> FlutterError;
    public final List<MeteringPoint> IsEnabledMessage;

    @Retention(RetentionPolicy.SOURCE)
    public @interface MeteringMode {
    }

    public FocusMeteringAction(Builder builder) {
        this.IsEnabledMessage = Collections.unmodifiableList(builder.ColorUtils);
        this.ColorUtils = Collections.unmodifiableList(builder.IsEnabledMessage);
        this.FlutterError = Collections.unmodifiableList(builder.ColorUtilsCompanion);
        this.ColorUtilsCompanion = builder.FlutterError;
    }

    public static class Builder {
        final List<MeteringPoint> ColorUtils = new ArrayList();
        final List<MeteringPoint> IsEnabledMessage = new ArrayList();
        final List<MeteringPoint> ColorUtilsCompanion = new ArrayList();
        long FlutterError = 5000;

        public Builder(MeteringPoint meteringPoint) {
            ColorUtilsCompanion(meteringPoint, 1);
        }

        public final Builder ColorUtilsCompanion(MeteringPoint meteringPoint, int i) {
            Preconditions.FlutterError(meteringPoint != null, "Point cannot be null.");
            boolean z = i > 0 && i <= 7;
            StringBuilder sb = new StringBuilder("Invalid metering mode ");
            sb.append(i);
            Preconditions.FlutterError(z, sb.toString());
            if ((i & 1) != 0) {
                this.ColorUtils.add(meteringPoint);
            }
            if ((i & 2) != 0) {
                this.IsEnabledMessage.add(meteringPoint);
            }
            if ((i & 4) != 0) {
                this.ColorUtilsCompanion.add(meteringPoint);
            }
            return this;
        }
    }
}

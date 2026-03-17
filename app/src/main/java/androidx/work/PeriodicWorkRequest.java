package androidx.work;

import androidx.work.WorkRequest;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
public final class PeriodicWorkRequest extends WorkRequest {
    PeriodicWorkRequest(Builder builder) {
        super(builder.ColorUtils, builder.ColorUtilsCompanion, builder.IsEnabledMessage);
    }

    public static final class Builder extends WorkRequest.Builder<Builder, PeriodicWorkRequest> {
        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // androidx.work.WorkRequest.Builder
        public final /* bridge */ /* synthetic */ WorkRequest.Builder IsEnabledMessageCompanion() {
            return this;
        }

        public Builder(Class<? extends ListenableWorker> cls, long j, TimeUnit timeUnit) {
            super(cls);
            this.ColorUtilsCompanion.setPeriodic(timeUnit.toMillis(j));
        }

        @Override // androidx.work.WorkRequest.Builder
        final /* synthetic */ WorkRequest IsEnabledMessage() {
            if (this.IsEnabledMessageCompanion && this.ColorUtilsCompanion.constraints.WakelockPlusApi) {
                throw new IllegalArgumentException("Cannot set backoff criteria on an idle mode job");
            }
            if (this.ColorUtilsCompanion.expedited) {
                throw new IllegalArgumentException("PeriodicWorkRequests cannot be expedited");
            }
            return new PeriodicWorkRequest(this);
        }
    }
}

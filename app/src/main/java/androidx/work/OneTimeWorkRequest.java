package androidx.work;

import androidx.work.WorkRequest;

/* JADX INFO: loaded from: classes6.dex */
public final class OneTimeWorkRequest extends WorkRequest {
    public static OneTimeWorkRequest IsEnabledMessageCompanion(Class<? extends ListenableWorker> cls) {
        return new Builder(cls).FlutterError();
    }

    OneTimeWorkRequest(Builder builder) {
        super(builder.ColorUtils, builder.ColorUtilsCompanion, builder.IsEnabledMessage);
    }

    public static final class Builder extends WorkRequest.Builder<Builder, OneTimeWorkRequest> {
        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // androidx.work.WorkRequest.Builder
        public final /* bridge */ /* synthetic */ WorkRequest.Builder IsEnabledMessageCompanion() {
            return this;
        }

        public Builder(Class<? extends ListenableWorker> cls) {
            super(cls);
            this.ColorUtilsCompanion.inputMergerClassName = OverwritingInputMerger.class.getName();
        }

        @Override // androidx.work.WorkRequest.Builder
        final /* synthetic */ WorkRequest IsEnabledMessage() {
            if (this.IsEnabledMessageCompanion && this.ColorUtilsCompanion.constraints.WakelockPlusApi) {
                throw new IllegalArgumentException("Cannot set backoff criteria on an idle mode job");
            }
            return new OneTimeWorkRequest(this);
        }
    }
}

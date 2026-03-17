package androidx.work;

import android.os.Build;
import androidx.work.impl.model.WorkSpec;
import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

/* JADX INFO: loaded from: classes2.dex */
public abstract class WorkRequest {
    public Set<String> ColorUtils;
    public WorkSpec ColorUtilsCompanion;
    public UUID IsEnabledMessageCompanion;

    protected WorkRequest(UUID uuid, WorkSpec workSpec, Set<String> set) {
        this.IsEnabledMessageCompanion = uuid;
        this.ColorUtilsCompanion = workSpec;
        this.ColorUtils = set;
    }

    public static abstract class Builder<B extends Builder<?, ?>, W extends WorkRequest> {
        public WorkSpec ColorUtilsCompanion;
        Class<? extends ListenableWorker> FlutterError;
        public boolean IsEnabledMessageCompanion = false;
        Set<String> IsEnabledMessage = new HashSet();
        UUID ColorUtils = UUID.randomUUID();

        abstract W IsEnabledMessage();

        public abstract B IsEnabledMessageCompanion();

        Builder(Class<? extends ListenableWorker> cls) {
            this.FlutterError = cls;
            this.ColorUtilsCompanion = new WorkSpec(this.ColorUtils.toString(), cls.getName());
            this.IsEnabledMessage.add(cls.getName());
        }

        public final W FlutterError() {
            W w = (W) IsEnabledMessage();
            Constraints constraints = this.ColorUtilsCompanion.constraints;
            boolean z = (Build.VERSION.SDK_INT >= 24 && constraints.ColorUtilsCompanion.IsEnabledMessageCompanion.size() > 0) || constraints.FlutterError || constraints.IsEnabledMessageCompanion || constraints.WakelockPlusApi;
            if (this.ColorUtilsCompanion.expedited) {
                if (z) {
                    throw new IllegalArgumentException("Expedited jobs only support network and storage constraints");
                }
                if (this.ColorUtilsCompanion.initialDelay > 0) {
                    throw new IllegalArgumentException("Expedited jobs cannot be delayed");
                }
            }
            this.ColorUtils = UUID.randomUUID();
            WorkSpec workSpec = new WorkSpec(this.ColorUtilsCompanion);
            this.ColorUtilsCompanion = workSpec;
            workSpec.id = this.ColorUtils.toString();
            return w;
        }
    }
}

package androidx.work.impl.utils;

import androidx.work.WorkInfo;
import androidx.work.WorkQuery;
import androidx.work.impl.WorkManagerImpl;
import androidx.work.impl.model.WorkSpec;
import androidx.work.impl.utils.futures.SettableFuture;
import java.util.List;
import java.util.UUID;

/* JADX INFO: loaded from: classes2.dex */
public abstract class StatusRunnable<T> implements Runnable {
    public final SettableFuture<T> ColorUtils = SettableFuture.ColorUtilsCompanion();

    abstract T ColorUtilsCompanion();

    @Override // java.lang.Runnable
    public void run() {
        try {
            this.ColorUtils.ColorUtils(ColorUtilsCompanion());
        } catch (Throwable th) {
            this.ColorUtils.IsEnabledMessage(th);
        }
    }

    /* JADX INFO: renamed from: androidx.work.impl.utils.StatusRunnable$1, reason: invalid class name */
    class AnonymousClass1 extends StatusRunnable<List<WorkInfo>> {
        final /* synthetic */ List FlutterError;
        final /* synthetic */ WorkManagerImpl IsEnabledMessageCompanion;

        @Override // androidx.work.impl.utils.StatusRunnable
        public final /* synthetic */ List<WorkInfo> ColorUtilsCompanion() {
            return WorkSpec.WORK_INFO_MAPPER.FlutterError(this.IsEnabledMessageCompanion.WakelockPlusApi.WakelockPlusApiCompanionExternalSyntheticLambda1().getWorkStatusPojoForIds(this.FlutterError));
        }
    }

    /* JADX INFO: renamed from: androidx.work.impl.utils.StatusRunnable$2, reason: invalid class name */
    class AnonymousClass2 extends StatusRunnable<WorkInfo> {
        final /* synthetic */ UUID ColorUtilsCompanion;
        final /* synthetic */ WorkManagerImpl IsEnabledMessageCompanion;

        @Override // androidx.work.impl.utils.StatusRunnable
        final /* synthetic */ WorkInfo ColorUtilsCompanion() {
            WorkSpec.WorkInfoPojo workStatusPojoForId = this.IsEnabledMessageCompanion.WakelockPlusApi.WakelockPlusApiCompanionExternalSyntheticLambda1().getWorkStatusPojoForId(this.ColorUtilsCompanion.toString());
            if (workStatusPojoForId != null) {
                return workStatusPojoForId.toWorkInfo();
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: androidx.work.impl.utils.StatusRunnable$3, reason: invalid class name */
    class AnonymousClass3 extends StatusRunnable<List<WorkInfo>> {
        final /* synthetic */ WorkManagerImpl ColorUtilsCompanion;
        final /* synthetic */ String IsEnabledMessage;

        @Override // androidx.work.impl.utils.StatusRunnable
        final /* synthetic */ List<WorkInfo> ColorUtilsCompanion() {
            return WorkSpec.WORK_INFO_MAPPER.FlutterError(this.ColorUtilsCompanion.WakelockPlusApi.WakelockPlusApiCompanionExternalSyntheticLambda1().getWorkStatusPojoForTag(this.IsEnabledMessage));
        }
    }

    public static StatusRunnable<List<WorkInfo>> ColorUtils(final WorkManagerImpl workManagerImpl, final String str) {
        return new StatusRunnable<List<WorkInfo>>() { // from class: androidx.work.impl.utils.StatusRunnable.4
            @Override // androidx.work.impl.utils.StatusRunnable
            final /* synthetic */ List<WorkInfo> ColorUtilsCompanion() {
                return WorkSpec.WORK_INFO_MAPPER.FlutterError(workManagerImpl.WakelockPlusApi.WakelockPlusApiCompanionExternalSyntheticLambda1().getWorkStatusPojoForName(str));
            }
        };
    }

    /* JADX INFO: renamed from: androidx.work.impl.utils.StatusRunnable$5, reason: invalid class name */
    class AnonymousClass5 extends StatusRunnable<List<WorkInfo>> {
        final /* synthetic */ WorkQuery IsEnabledMessage;
        final /* synthetic */ WorkManagerImpl IsEnabledMessageCompanion;

        @Override // androidx.work.impl.utils.StatusRunnable
        final /* synthetic */ List<WorkInfo> ColorUtilsCompanion() {
            return WorkSpec.WORK_INFO_MAPPER.FlutterError(this.IsEnabledMessageCompanion.WakelockPlusApi.ToggleMessageCompanion().getWorkInfoPojos(RawQueries.IsEnabledMessageCompanion(this.IsEnabledMessage)));
        }
    }
}

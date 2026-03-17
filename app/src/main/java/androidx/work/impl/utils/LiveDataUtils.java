package androidx.work.impl.utils;

import androidx.arch.core.util.Function;
import androidx.view.MediatorLiveData;
import androidx.view.Observer;
import androidx.work.impl.utils.taskexecutor.TaskExecutor;

/* JADX INFO: loaded from: classes6.dex */
public class LiveDataUtils {

    /* JADX INFO: Add missing generic type declarations: [In] */
    /* JADX INFO: renamed from: androidx.work.impl.utils.LiveDataUtils$1, reason: invalid class name */
    class AnonymousClass1<In> implements Observer<In> {
        final /* synthetic */ Function ColorUtils;
        final /* synthetic */ MediatorLiveData ColorUtilsCompanion;
        final /* synthetic */ TaskExecutor FlutterError;
        final /* synthetic */ Object IsEnabledMessage;
        Out IsEnabledMessageCompanion;

        @Override // androidx.view.Observer
        public void onChanged(final In in) {
            this.FlutterError.IsEnabledMessageCompanion(new Runnable() { // from class: androidx.work.impl.utils.LiveDataUtils.1.1
                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r1v3, types: [Out, java.lang.Object] */
                @Override // java.lang.Runnable
                public void run() {
                    synchronized (AnonymousClass1.this.IsEnabledMessage) {
                        ?? FlutterError = AnonymousClass1.this.ColorUtils.FlutterError(in);
                        if (AnonymousClass1.this.IsEnabledMessageCompanion == 0 && FlutterError != 0) {
                            AnonymousClass1.this.IsEnabledMessageCompanion = FlutterError;
                            AnonymousClass1.this.ColorUtilsCompanion.postValue(FlutterError);
                        } else if (AnonymousClass1.this.IsEnabledMessageCompanion != 0 && !AnonymousClass1.this.IsEnabledMessageCompanion.equals(FlutterError)) {
                            AnonymousClass1.this.IsEnabledMessageCompanion = FlutterError;
                            AnonymousClass1.this.ColorUtilsCompanion.postValue(FlutterError);
                        }
                    }
                }
            });
        }
    }

    private LiveDataUtils() {
    }
}

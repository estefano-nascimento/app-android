package androidx.work;

import android.content.Context;
import androidx.startup.Initializer;
import androidx.work.Configuration;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public final class WorkManagerInitializer implements Initializer<WorkManager> {
    private static final String ColorUtils = Logger.ColorUtilsCompanion("WrkMgrInitializer");

    @Override // androidx.startup.Initializer
    public final List<Class<? extends Initializer<?>>> dependencies() {
        return Collections.emptyList();
    }

    @Override // androidx.startup.Initializer
    public final /* synthetic */ WorkManager create(Context context) {
        Logger.FlutterError();
        WorkManager.IsEnabledMessage(context, new Configuration(new Configuration.Builder()));
        return WorkManager.IsEnabledMessage(context);
    }
}

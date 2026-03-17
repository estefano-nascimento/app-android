package androidx.work;

import androidx.work.WorkInfo;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

/* JADX INFO: loaded from: classes6.dex */
public final class WorkQuery {
    public final List<String> ColorUtilsCompanion;
    public final List<UUID> FlutterError;
    public final List<String> IsEnabledMessage;
    public final List<WorkInfo.State> IsEnabledMessageCompanion;

    public static final class Builder {
        List<UUID> FlutterError = new ArrayList();
        List<String> IsEnabledMessage = new ArrayList();
        List<String> ColorUtilsCompanion = new ArrayList();
        List<WorkInfo.State> ColorUtils = new ArrayList();

        private Builder() {
        }
    }
}

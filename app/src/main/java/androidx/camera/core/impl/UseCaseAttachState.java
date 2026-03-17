package androidx.camera.core.impl;

import androidx.camera.core.Logger;
import androidx.camera.core.impl.SessionConfig;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public final class UseCaseAttachState {
    public final String ColorUtils;
    public final Map<String, UseCaseAttachInfo> IsEnabledMessage = new HashMap();

    /* JADX INFO: Access modifiers changed from: package-private */
    public interface AttachStateFilter {
        boolean ColorUtilsCompanion(UseCaseAttachInfo useCaseAttachInfo);
    }

    public UseCaseAttachState(String str) {
        this.ColorUtils = str;
    }

    public final void IsEnabledMessageCompanion(String str) {
        if (this.IsEnabledMessage.containsKey(str)) {
            UseCaseAttachInfo useCaseAttachInfo = this.IsEnabledMessage.get(str);
            useCaseAttachInfo.IsEnabledMessage = false;
            if (useCaseAttachInfo.ColorUtils) {
                return;
            }
            this.IsEnabledMessage.remove(str);
        }
    }

    public final void ColorUtilsCompanion(String str) {
        if (this.IsEnabledMessage.containsKey(str)) {
            UseCaseAttachInfo useCaseAttachInfo = this.IsEnabledMessage.get(str);
            useCaseAttachInfo.ColorUtils = false;
            if (useCaseAttachInfo.IsEnabledMessage) {
                return;
            }
            this.IsEnabledMessage.remove(str);
        }
    }

    public final void IsEnabledMessage(String str, SessionConfig sessionConfig) {
        if (this.IsEnabledMessage.containsKey(str)) {
            UseCaseAttachInfo useCaseAttachInfo = new UseCaseAttachInfo(sessionConfig);
            UseCaseAttachInfo useCaseAttachInfo2 = this.IsEnabledMessage.get(str);
            useCaseAttachInfo.ColorUtils = useCaseAttachInfo2.ColorUtils;
            useCaseAttachInfo.IsEnabledMessage = useCaseAttachInfo2.IsEnabledMessage;
            this.IsEnabledMessage.put(str, useCaseAttachInfo);
        }
    }

    public final SessionConfig.ValidatingBuilder IsEnabledMessage() {
        SessionConfig.ValidatingBuilder validatingBuilder = new SessionConfig.ValidatingBuilder();
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<String, UseCaseAttachInfo> entry : this.IsEnabledMessage.entrySet()) {
            UseCaseAttachInfo value = entry.getValue();
            if (value.ColorUtils) {
                validatingBuilder.ColorUtilsCompanion(value.FlutterError);
                arrayList.add(entry.getKey());
            }
        }
        Logger.ColorUtilsCompanion();
        return validatingBuilder;
    }

    public final UseCaseAttachInfo ColorUtils(String str, SessionConfig sessionConfig) {
        UseCaseAttachInfo useCaseAttachInfo = this.IsEnabledMessage.get(str);
        if (useCaseAttachInfo != null) {
            return useCaseAttachInfo;
        }
        UseCaseAttachInfo useCaseAttachInfo2 = new UseCaseAttachInfo(sessionConfig);
        this.IsEnabledMessage.put(str, useCaseAttachInfo2);
        return useCaseAttachInfo2;
    }

    public final Collection<SessionConfig> ColorUtils(AttachStateFilter attachStateFilter) {
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<String, UseCaseAttachInfo> entry : this.IsEnabledMessage.entrySet()) {
            if (attachStateFilter.ColorUtilsCompanion(entry.getValue())) {
                arrayList.add(entry.getValue().FlutterError);
            }
        }
        return arrayList;
    }

    public static final class UseCaseAttachInfo {
        public final SessionConfig FlutterError;
        public boolean ColorUtils = false;
        public boolean IsEnabledMessage = false;

        UseCaseAttachInfo(SessionConfig sessionConfig) {
            this.FlutterError = sessionConfig;
        }
    }

    static /* synthetic */ boolean IsEnabledMessage(UseCaseAttachInfo useCaseAttachInfo) {
        return useCaseAttachInfo.IsEnabledMessage && useCaseAttachInfo.ColorUtils;
    }
}

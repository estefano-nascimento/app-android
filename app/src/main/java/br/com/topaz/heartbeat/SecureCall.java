package br.com.topaz.heartbeat;

import android.content.Context;
import android.content.Intent;
import android.util.ArrayMap;
import android.util.Base64;
import androidx.view.ComponentActivity;
import androidx.view.result.ActivityResult;
import androidx.view.result.ActivityResultCallback;
import androidx.view.result.ActivityResultLauncher;
import androidx.view.result.contract.ActivityResultContracts;
import br.com.topaz.f1.i;
import br.com.topaz.heartbeat.crypto.MidCryptImpl;
import br.com.topaz.heartbeat.data.PreferenceStorage;
import br.com.topaz.heartbeat.securecall.SecureCallActivity;
import br.com.topaz.heartbeat.securecall.SecureCallStructure;
import br.com.topaz.heartbeat.utils.OFDException;
import br.com.topaz.i1.c;
import br.com.topaz.o.h0;
import br.com.topaz.o.p;
import br.com.topaz.o.q;
import br.com.topaz.q.e;
import com.google.firebase.dynamiclinks.DynamicLink;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes6.dex */
public class SecureCall {
    private static final int CONFIG_DISABLED = 2001;
    private static final String HTML_CONTENT = "HTML_CONTENT";
    private static final String HTML_LANGUAGE = "LANGUAGE";
    private static final String INTENT = "INTENT";
    private static final int INTERNAL_ERROR = 2005;
    private static final int INVALID_CONTEXT = 2004;
    private static final int LANGUAGE_NOT_SUPPORTED = 2003;
    private static final int NO_CONFIG = 2002;
    private static final String STATUS_CODE = "STATUS_CODE";
    private final ActivityResultCallback<ActivityResult> activityResultCallback;
    private final SecureCallCallback callback;
    private final Context context;
    private final String language;
    private ActivityResultLauncher<Intent> launcher;
    private final AtomicBoolean shouldCallback;

    public interface SecureCallCallback {
        void onFinish(int i);
    }

    /* JADX INFO: renamed from: lambda$new$0$br-com-topaz-heartbeat-SecureCall, reason: not valid java name */
    /* synthetic */ void m64lambda$new$0$brcomtopazheartbeatSecureCall(ActivityResult activityResult) {
        if (activityResult.getResultCode() == -1) {
            try {
                Intent data = activityResult.getData();
                if (data != null) {
                    callOnFinish(data.getIntExtra(STATUS_CODE, 2005));
                }
            } catch (Exception unused) {
                OFDException.a("260");
            }
        }
    }

    public void present() {
        try {
            this.shouldCallback.set(true);
            SecureCallStructure secureCallStructure = getSecureCallStructure(this.context);
            if (secureCallStructure == null) {
                callOnFinish(2002);
                return;
            }
            if (!secureCallStructure.g()) {
                callOnFinish(2001);
                return;
            }
            if (this.language != null && !secureCallStructure.c().contains(this.language)) {
                callOnFinish(2003);
                return;
            }
            String strA = q.a(this.context).a("as", this.language);
            if (strA.isEmpty()) {
                callOnFinish(2005);
                return;
            }
            String strEncodeToString = Base64.encodeToString(strA.getBytes(), 1);
            Intent intent = new Intent(this.context, (Class<?>) SecureCallActivity.class);
            intent.putExtra(HTML_CONTENT, strEncodeToString);
            ActivityResultLauncher<Intent> activityResultLauncher = this.launcher;
            if (activityResultLauncher != null) {
                activityResultLauncher.ColorUtils(intent, null);
            } else {
                callOnFinish(2004);
            }
        } catch (Exception unused) {
            callOnFinish(2005);
        }
    }

    public int getCallStatus() {
        try {
            p pVarA = q.a(this.context);
            Integer numC = new e(this.context, pVarA, new MidCryptImpl(), new OFDException(pVarA)).C();
            if (numC != null) {
                return numC.intValue() == 1 ? 1 : 0;
            }
            return 0;
        } catch (Exception unused) {
            return -1;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void saveUserInteractionOption(PreferenceStorage preferenceStorage, boolean z) {
        preferenceStorage.d(z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void saveNotificationActionEnabled(PreferenceStorage preferenceStorage, boolean z) {
        preferenceStorage.e(z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void saveLanguage(PreferenceStorage preferenceStorage, String str) {
        preferenceStorage.d(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void saveCallBlockerActionEnabled(PreferenceStorage preferenceStorage, boolean z) {
        preferenceStorage.g(z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void saveBroadcastActionEnabled(PreferenceStorage preferenceStorage, boolean z) {
        preferenceStorage.a(z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void saveAlertScreenActionEnabled(PreferenceStorage preferenceStorage, boolean z) {
        preferenceStorage.f(z);
    }

    private void initializeActivityLauncher() {
        try {
            this.launcher = ((ComponentActivity) this.context).registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), this.activityResultCallback);
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static SecureCallStructure getSecureCallStructure(Context context) {
        try {
            return q.a(context).l().Z();
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Map<String, Object> getResultData(int i, Intent intent) {
        ArrayMap arrayMap = new ArrayMap();
        arrayMap.put(STATUS_CODE, Integer.valueOf(i));
        arrayMap.put(INTENT, intent);
        return arrayMap;
    }

    public static class Builder {
        private SecureCallCallback callback;
        private final Context context;
        private String language = DynamicLink.ItunesConnectAnalyticsParameters.KEY_ITUNES_CONNECT_PT;
        private boolean userInteraction = true;
        private boolean actionCallBlocker = true;
        private boolean actionBroadcast = true;
        private boolean actionAlertScreen = true;
        private boolean actionNotification = true;

        public Builder setUserInteraction(boolean z) {
            this.userInteraction = z;
            return this;
        }

        public Builder setNotification(boolean z) {
            this.actionNotification = z;
            return this;
        }

        public Builder setLanguage(String str) {
            this.language = str;
            return this;
        }

        public Builder setCallback(SecureCallCallback secureCallCallback) {
            this.callback = secureCallCallback;
            return this;
        }

        public Builder setCallBlocker(boolean z) {
            this.actionCallBlocker = z;
            return this;
        }

        public Builder setBroadcast(boolean z) {
            this.actionBroadcast = z;
            return this;
        }

        public Builder setAlertScreen(boolean z) {
            this.actionAlertScreen = z;
            return this;
        }

        public SecureCall build() {
            PreferenceStorage preferenceStorageBuildPreferenceStorage = SecureCall.buildPreferenceStorage(this.context);
            SecureCall.saveLanguage(preferenceStorageBuildPreferenceStorage, this.language);
            SecureCall.saveUserInteractionOption(preferenceStorageBuildPreferenceStorage, this.userInteraction);
            SecureCall.saveCallBlockerActionEnabled(preferenceStorageBuildPreferenceStorage, this.actionCallBlocker);
            SecureCall.saveBroadcastActionEnabled(preferenceStorageBuildPreferenceStorage, this.actionBroadcast);
            SecureCall.saveAlertScreenActionEnabled(preferenceStorageBuildPreferenceStorage, this.actionAlertScreen);
            SecureCall.saveNotificationActionEnabled(preferenceStorageBuildPreferenceStorage, this.actionNotification);
            return new SecureCall(this);
        }

        public Builder(Context context) {
            this.context = context;
        }
    }

    private void callOnFinish(int i) {
        SecureCallCallback secureCallCallback;
        synchronized (this) {
            if (this.shouldCallback.getAndSet(false) && (secureCallCallback = this.callback) != null) {
                secureCallCallback.onFinish(i);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static PreferenceStorage buildPreferenceStorage(Context context) {
        return new h0(context, new MidCryptImpl(), c.a(context), new i(), new OFDException(q.a(context)));
    }

    public static class SCABuilder {
        private final Context context;
        private String language;
        private boolean userInteraction = true;
        private boolean actionCallBlocker = true;
        private boolean actionBroadcast = true;
        private boolean actionAlertScreen = true;
        private boolean actionNotification = true;

        public SCABuilder setUserInteraction(boolean z) {
            this.userInteraction = z;
            return this;
        }

        public SCABuilder setNotification(boolean z) {
            this.actionNotification = z;
            return this;
        }

        public SCABuilder setLanguage(String str) {
            this.language = str;
            return this;
        }

        public SCABuilder setCallBlocker(boolean z) {
            this.actionCallBlocker = z;
            return this;
        }

        public SCABuilder setBroadcast(boolean z) {
            this.actionBroadcast = z;
            return this;
        }

        public SCABuilder setAlertScreen(boolean z) {
            this.actionAlertScreen = z;
            return this;
        }

        public Map<String, Object> build() {
            try {
                SecureCallStructure secureCallStructure = SecureCall.getSecureCallStructure(this.context);
                if (secureCallStructure == null) {
                    return SecureCall.getResultData(2002, null);
                }
                if (!secureCallStructure.g()) {
                    return SecureCall.getResultData(2001, null);
                }
                if (this.language == null || secureCallStructure.c().contains(this.language)) {
                    PreferenceStorage preferenceStorageBuildPreferenceStorage = SecureCall.buildPreferenceStorage(this.context);
                    SecureCall.saveLanguage(preferenceStorageBuildPreferenceStorage, this.language);
                    SecureCall.saveUserInteractionOption(preferenceStorageBuildPreferenceStorage, this.userInteraction);
                    SecureCall.saveCallBlockerActionEnabled(preferenceStorageBuildPreferenceStorage, this.actionCallBlocker);
                    SecureCall.saveBroadcastActionEnabled(preferenceStorageBuildPreferenceStorage, this.actionBroadcast);
                    SecureCall.saveAlertScreenActionEnabled(preferenceStorageBuildPreferenceStorage, this.actionAlertScreen);
                    SecureCall.saveNotificationActionEnabled(preferenceStorageBuildPreferenceStorage, this.actionNotification);
                    String strA = q.a(this.context).a("as", this.language);
                    if (strA.isEmpty()) {
                        return SecureCall.getResultData(2005, null);
                    }
                    String strEncodeToString = Base64.encodeToString(strA.getBytes(), 1);
                    Intent intent = new Intent(this.context, (Class<?>) SecureCallActivity.class);
                    intent.putExtra(SecureCall.HTML_CONTENT, strEncodeToString);
                    intent.putExtra(SecureCall.HTML_LANGUAGE, this.language);
                    return SecureCall.getResultData(0, intent);
                }
                return SecureCall.getResultData(2003, null);
            } catch (Exception unused) {
                return SecureCall.getResultData(2005, null);
            }
        }

        public SCABuilder(Context context) {
            this.context = context;
        }
    }

    private SecureCall(Builder builder) {
        this.shouldCallback = new AtomicBoolean(false);
        this.activityResultCallback = new ActivityResultCallback() { // from class: br.com.topaz.heartbeat.SecureCall$$ExternalSyntheticLambda0
            @Override // androidx.view.result.ActivityResultCallback
            public final void onActivityResult(Object obj) {
                this.f$0.m64lambda$new$0$brcomtopazheartbeatSecureCall((ActivityResult) obj);
            }
        };
        this.context = builder.context;
        this.language = builder.language;
        this.callback = builder.callback;
        initializeActivityLauncher();
    }
}

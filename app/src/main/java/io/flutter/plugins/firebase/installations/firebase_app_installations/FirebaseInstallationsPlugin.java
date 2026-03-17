package io.flutter.plugins.firebase.installations.firebase_app_installations;

import com.dynatrace.android.agent.Global;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.FirebaseApp;
import com.google.firebase.installations.FirebaseInstallations;
import com.google.firebase.installations.InstallationTokenResult;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.plugin.common.BinaryMessenger;
import io.flutter.plugin.common.EventChannel;
import io.flutter.plugin.common.MethodChannel;
import io.flutter.plugins.firebase.core.FlutterFirebasePlugin;
import io.flutter.plugins.firebase.core.FlutterFirebasePluginRegistry;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes10.dex */
public class FirebaseInstallationsPlugin implements FlutterFirebasePlugin, FlutterPlugin, MethodChannel.MethodCallHandler {
    private static final String METHOD_CHANNEL_NAME = "plugins.flutter.io/firebase_app_installations";
    private MethodChannel channel;
    private BinaryMessenger messenger;
    private final Map<EventChannel, EventChannel.StreamHandler> streamHandlers = new HashMap();

    static /* synthetic */ Void lambda$didReinitializeFirebaseCore$6() throws Exception {
        return null;
    }

    static /* synthetic */ Map lambda$getPluginConstantsForFirebaseApp$5() throws Exception {
        return null;
    }

    private MethodChannel setup(BinaryMessenger binaryMessenger) {
        MethodChannel methodChannel = new MethodChannel(binaryMessenger, METHOD_CHANNEL_NAME);
        methodChannel.setMethodCallHandler(this);
        this.messenger = binaryMessenger;
        return methodChannel;
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onAttachedToEngine(FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        this.channel = setup(flutterPluginBinding.getBinaryMessenger());
        FlutterFirebasePluginRegistry.registerPlugin(METHOD_CHANNEL_NAME, this);
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onDetachedFromEngine(FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        this.channel.setMethodCallHandler(null);
        this.channel = null;
        this.messenger = null;
        removeEventListeners();
    }

    private FirebaseInstallations getInstallations(Map<String, Object> map) {
        return FirebaseInstallations.getInstance(FirebaseApp.getInstance((String) Objects.requireNonNull(map.get("appName"))));
    }

    private Task<String> getId(final Map<String, Object> map) {
        return Tasks.call(cachedThreadPool, new Callable() { // from class: io.flutter.plugins.firebase.installations.firebase_app_installations.FirebaseInstallationsPlugin$$ExternalSyntheticLambda0
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.f$0.m1379x6bc64bf4(map);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$getId$0$io-flutter-plugins-firebase-installations-firebase_app_installations-FirebaseInstallationsPlugin, reason: not valid java name */
    /* synthetic */ String m1379x6bc64bf4(Map map) throws Exception {
        return (String) Tasks.await(getInstallations(map).getId());
    }

    private Task<String> getToken(final Map<String, Object> map) {
        return Tasks.call(cachedThreadPool, new Callable() { // from class: io.flutter.plugins.firebase.installations.firebase_app_installations.FirebaseInstallationsPlugin$$ExternalSyntheticLambda6
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.f$0.m1380xbf720807(map);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$getToken$1$io-flutter-plugins-firebase-installations-firebase_app_installations-FirebaseInstallationsPlugin, reason: not valid java name */
    /* synthetic */ String m1380xbf720807(Map map) throws Exception {
        return ((InstallationTokenResult) Tasks.await(getInstallations(map).getToken(((Boolean) Objects.requireNonNull(map.get("forceRefresh"))).booleanValue()))).getToken();
    }

    private Task<String> registerIdChangeListener(final Map<String, Object> map) {
        return Tasks.call(cachedThreadPool, new Callable() { // from class: io.flutter.plugins.firebase.installations.firebase_app_installations.FirebaseInstallationsPlugin$$ExternalSyntheticLambda4
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.f$0.m1382x3db46c7(map);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$registerIdChangeListener$2$io-flutter-plugins-firebase-installations-firebase_app_installations-FirebaseInstallationsPlugin, reason: not valid java name */
    /* synthetic */ String m1382x3db46c7(Map map) throws Exception {
        String str = (String) Objects.requireNonNull(map.get("appName"));
        TokenChannelStreamHandler tokenChannelStreamHandler = new TokenChannelStreamHandler(getInstallations(map));
        StringBuilder sb = new StringBuilder("plugins.flutter.io/firebase_app_installations/token/");
        sb.append(str);
        String string = sb.toString();
        EventChannel eventChannel = new EventChannel(this.messenger, string);
        eventChannel.setStreamHandler(tokenChannelStreamHandler);
        this.streamHandlers.put(eventChannel, tokenChannelStreamHandler);
        return string;
    }

    private Task<Void> deleteId(final Map<String, Object> map) {
        return Tasks.call(cachedThreadPool, new Callable() { // from class: io.flutter.plugins.firebase.installations.firebase_app_installations.FirebaseInstallationsPlugin$$ExternalSyntheticLambda2
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.f$0.m1378xdd016582(map);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$deleteId$3$io-flutter-plugins-firebase-installations-firebase_app_installations-FirebaseInstallationsPlugin, reason: not valid java name */
    /* synthetic */ Void m1378xdd016582(Map map) throws Exception {
        return (Void) Tasks.await(getInstallations(map).delete());
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0038  */
    @Override // io.flutter.plugin.common.MethodChannel.MethodCallHandler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onMethodCall(io.flutter.plugin.common.MethodCall r6, final io.flutter.plugin.common.MethodChannel.Result r7) {
        /*
            r5 = this;
            java.lang.String r0 = r6.method
            r0.hashCode()
            int r1 = r0.hashCode()
            r2 = 3
            r3 = 2
            r4 = 1
            switch(r1) {
                case -1186391021: goto L2e;
                case -230254828: goto L24;
                case 751549920: goto L1a;
                case 1737112764: goto L10;
                default: goto Lf;
            }
        Lf:
            goto L38
        L10:
            java.lang.String r1 = "FirebaseInstallations#delete"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L38
            r0 = r2
            goto L39
        L1a:
            java.lang.String r1 = "FirebaseInstallations#getId"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L38
            r0 = r3
            goto L39
        L24:
            java.lang.String r1 = "FirebaseInstallations#getToken"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L38
            r0 = r4
            goto L39
        L2e:
            java.lang.String r1 = "FirebaseInstallations#registerIdChangeListener"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L38
            r0 = 0
            goto L39
        L38:
            r0 = -1
        L39:
            if (r0 == 0) goto L66
            if (r0 == r4) goto L5b
            if (r0 == r3) goto L50
            if (r0 == r2) goto L45
            r7.notImplemented()
            return
        L45:
            java.lang.Object r6 = r6.arguments()
            java.util.Map r6 = (java.util.Map) r6
            com.google.android.gms.tasks.Task r6 = r5.deleteId(r6)
            goto L70
        L50:
            java.lang.Object r6 = r6.arguments()
            java.util.Map r6 = (java.util.Map) r6
            com.google.android.gms.tasks.Task r6 = r5.getId(r6)
            goto L70
        L5b:
            java.lang.Object r6 = r6.arguments()
            java.util.Map r6 = (java.util.Map) r6
            com.google.android.gms.tasks.Task r6 = r5.getToken(r6)
            goto L70
        L66:
            java.lang.Object r6 = r6.arguments()
            java.util.Map r6 = (java.util.Map) r6
            com.google.android.gms.tasks.Task r6 = r5.registerIdChangeListener(r6)
        L70:
            io.flutter.plugins.firebase.installations.firebase_app_installations.FirebaseInstallationsPlugin$$ExternalSyntheticLambda1 r0 = new io.flutter.plugins.firebase.installations.firebase_app_installations.FirebaseInstallationsPlugin$$ExternalSyntheticLambda1
            r0.<init>()
            r6.addOnCompleteListener(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.flutter.plugins.firebase.installations.firebase_app_installations.FirebaseInstallationsPlugin.onMethodCall(io.flutter.plugin.common.MethodCall, io.flutter.plugin.common.MethodChannel$Result):void");
    }

    /* JADX INFO: renamed from: lambda$onMethodCall$4$io-flutter-plugins-firebase-installations-firebase_app_installations-FirebaseInstallationsPlugin, reason: not valid java name */
    /* synthetic */ void m1381x8a8eef29(MethodChannel.Result result, Task task) {
        if (task.isSuccessful()) {
            result.success(task.getResult());
        } else {
            Exception exception = task.getException();
            result.error("firebase_app_installations", exception != null ? exception.getMessage() : null, getExceptionDetails(exception));
        }
    }

    private Map<String, Object> getExceptionDetails(Exception exc) {
        HashMap map = new HashMap();
        map.put("code", Global.UNKNOWN);
        if (exc != null) {
            map.put("message", exc.getMessage());
        } else {
            map.put("message", "An unknown error has occurred.");
        }
        return map;
    }

    @Override // io.flutter.plugins.firebase.core.FlutterFirebasePlugin
    public Task<Map<String, Object>> getPluginConstantsForFirebaseApp(FirebaseApp firebaseApp) {
        return Tasks.call(cachedThreadPool, new Callable() { // from class: io.flutter.plugins.firebase.installations.firebase_app_installations.FirebaseInstallationsPlugin$$ExternalSyntheticLambda5
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return FirebaseInstallationsPlugin.lambda$getPluginConstantsForFirebaseApp$5();
            }
        });
    }

    @Override // io.flutter.plugins.firebase.core.FlutterFirebasePlugin
    public Task<Void> didReinitializeFirebaseCore() {
        return Tasks.call(cachedThreadPool, new Callable() { // from class: io.flutter.plugins.firebase.installations.firebase_app_installations.FirebaseInstallationsPlugin$$ExternalSyntheticLambda3
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return FirebaseInstallationsPlugin.lambda$didReinitializeFirebaseCore$6();
            }
        });
    }

    private void removeEventListeners() {
        for (EventChannel eventChannel : this.streamHandlers.keySet()) {
            this.streamHandlers.get(eventChannel).onCancel(null);
            eventChannel.setStreamHandler(null);
        }
        this.streamHandlers.clear();
    }
}

package io.flutter.plugins.webviewflutter;

import android.os.Handler;
import android.os.Looper;
import com.appsamurai.storyly.exoplayer2.common.C;
import com.google.android.gms.analytics.ecommerce.ProductAction;
import io.flutter.plugins.firebase.crashlytics.Constants;
import io.flutter.plugins.webviewflutter.WebViewProxyApi;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.WeakHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 92\u00020\u0001:\u00029:B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\f\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0001¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u000e\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00012\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000e\u0010\u000bJ\r\u0010\u000f\u001a\u00020\t¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\u00112\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001d\u0010\u0017\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u00162\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u0017\u0010\u0018J\r\u0010\u0019\u001a\u00020\u0011¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\tH\u0002¢\u0006\u0004\b\u001b\u0010\u0010J\u000f\u0010\u001c\u001a\u00020\tH\u0002¢\u0006\u0004\b\u001c\u0010\u0010J\u001d\u0010\u001d\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u00162\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u001d\u0010\u0018J\r\u0010\u001e\u001a\u00020\t¢\u0006\u0004\b\u001e\u0010\u0010R*\u0010 \u001a\u00020\u00072\u0006\u0010\u001f\u001a\u00020\u00078\u0007@GX\u0086\u000e¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010&R\u0014\u0010(\u001a\u00020'8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u0016\u0010\u0019\u001a\u00020\u00118\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010*R \u0010,\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00070+8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u0016\u0010.\u001a\u00020\u00078\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b.\u0010!R\u001a\u00100\u001a\b\u0012\u0004\u0012\u00020\u00010/8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b0\u00101R0\u00104\u001a\u001e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u000102j\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0001`38\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b4\u00105R<\u00107\u001a*\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010602j\u0014\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000106`38\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b7\u00105R<\u00108\u001a*\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000106\u0012\u0004\u0012\u00020\u000702j\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000106\u0012\u0004\u0012\u00020\u0007`38\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b8\u00105"}, d2 = {"Lio/flutter/plugins/webviewflutter/AndroidWebkitLibraryPigeonInstanceManager;", "", "Lio/flutter/plugins/webviewflutter/AndroidWebkitLibraryPigeonInstanceManager$PigeonFinalizationListener;", "finalizationListener", "<init>", "(Lio/flutter/plugins/webviewflutter/AndroidWebkitLibraryPigeonInstanceManager$PigeonFinalizationListener;)V", "instance", "", Constants.IDENTIFIER, "", "addDartCreatedInstance", "(Ljava/lang/Object;J)V", "addHostCreatedInstance", "(Ljava/lang/Object;)J", "addInstance", "clear", "()V", "", "containsInstance", "(Ljava/lang/Object;)Z", "getIdentifierForStrongReference", "(Ljava/lang/Object;)Ljava/lang/Long;", "T", "getInstance", "(J)Ljava/lang/Object;", "hasFinalizationListenerStopped", "()Z", "logWarningIfFinalizationListenerHasStopped", "releaseAllFinalizedInstances", ProductAction.ACTION_REMOVE, "stopFinalizationListener", "value", "clearFinalizedWeakReferencesInterval", "J", "getClearFinalizedWeakReferencesInterval", "()J", "setClearFinalizedWeakReferencesInterval", "(J)V", "Lio/flutter/plugins/webviewflutter/AndroidWebkitLibraryPigeonInstanceManager$PigeonFinalizationListener;", "Landroid/os/Handler;", "handler", "Landroid/os/Handler;", "Z", "Ljava/util/WeakHashMap;", "identifiers", "Ljava/util/WeakHashMap;", "nextIdentifier", "Ljava/lang/ref/ReferenceQueue;", "referenceQueue", "Ljava/lang/ref/ReferenceQueue;", "Ljava/util/HashMap;", "Lkotlin/collections/IsEnabledMessage;", "strongInstances", "Ljava/util/HashMap;", "Ljava/lang/ref/WeakReference;", "weakInstances", "weakReferencesToIdentifiers", "Companion", "PigeonFinalizationListener"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class AndroidWebkitLibraryPigeonInstanceManager {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final long minHostCreatedIdentifier = 65536;
    private static final String tag = "PigeonInstanceManager";
    private long clearFinalizedWeakReferencesInterval;
    private final PigeonFinalizationListener finalizationListener;
    private final Handler handler;
    private boolean hasFinalizationListenerStopped;
    private final WeakHashMap<Object, Long> identifiers;
    private long nextIdentifier;
    private final ReferenceQueue<Object> referenceQueue;
    private final HashMap<Long, Object> strongInstances;
    private final HashMap<Long, WeakReference<Object>> weakInstances;
    private final HashMap<WeakReference<Object>, Long> weakReferencesToIdentifiers;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lio/flutter/plugins/webviewflutter/AndroidWebkitLibraryPigeonInstanceManager$PigeonFinalizationListener;", "", "", Constants.IDENTIFIER, "", "onFinalize", "(J)V"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public interface PigeonFinalizationListener {
        void onFinalize(long identifier);
    }

    public AndroidWebkitLibraryPigeonInstanceManager(PigeonFinalizationListener pigeonFinalizationListener) {
        Intrinsics.checkNotNullParameter(pigeonFinalizationListener, "");
        this.finalizationListener = pigeonFinalizationListener;
        this.identifiers = new WeakHashMap<>();
        this.weakInstances = new HashMap<>();
        this.strongInstances = new HashMap<>();
        this.referenceQueue = new ReferenceQueue<>();
        this.weakReferencesToIdentifiers = new HashMap<>();
        Handler handler = new Handler(Looper.getMainLooper());
        this.handler = handler;
        this.nextIdentifier = 65536L;
        this.clearFinalizedWeakReferencesInterval = C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS;
        handler.postDelayed(new Runnable() { // from class: io.flutter.plugins.webviewflutter.AndroidWebkitLibraryPigeonInstanceManager$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                AndroidWebkitLibraryPigeonInstanceManager._init_$lambda$1(this.f$0);
            }
        }, this.clearFinalizedWeakReferencesInterval);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void _set_clearFinalizedWeakReferencesInterval_$lambda$0(AndroidWebkitLibraryPigeonInstanceManager androidWebkitLibraryPigeonInstanceManager) {
        Intrinsics.checkNotNullParameter(androidWebkitLibraryPigeonInstanceManager, "");
        androidWebkitLibraryPigeonInstanceManager.releaseAllFinalizedInstances();
    }

    public final void setClearFinalizedWeakReferencesInterval(long j) {
        this.handler.removeCallbacks(new Runnable() { // from class: io.flutter.plugins.webviewflutter.AndroidWebkitLibraryPigeonInstanceManager$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                AndroidWebkitLibraryPigeonInstanceManager._set_clearFinalizedWeakReferencesInterval_$lambda$0(this.f$0);
            }
        });
        this.clearFinalizedWeakReferencesInterval = j;
        releaseAllFinalizedInstances();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void _init_$lambda$1(AndroidWebkitLibraryPigeonInstanceManager androidWebkitLibraryPigeonInstanceManager) {
        Intrinsics.checkNotNullParameter(androidWebkitLibraryPigeonInstanceManager, "");
        androidWebkitLibraryPigeonInstanceManager.releaseAllFinalizedInstances();
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\r\u0010\u000e"}, d2 = {"Lio/flutter/plugins/webviewflutter/AndroidWebkitLibraryPigeonInstanceManager$Companion;", "", "<init>", "()V", "Lio/flutter/plugins/webviewflutter/AndroidWebkitLibraryPigeonInstanceManager$PigeonFinalizationListener;", "finalizationListener", "Lio/flutter/plugins/webviewflutter/AndroidWebkitLibraryPigeonInstanceManager;", "create", "(Lio/flutter/plugins/webviewflutter/AndroidWebkitLibraryPigeonInstanceManager$PigeonFinalizationListener;)Lio/flutter/plugins/webviewflutter/AndroidWebkitLibraryPigeonInstanceManager;", "", "minHostCreatedIdentifier", "J", "", "tag", "Ljava/lang/String;"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public final AndroidWebkitLibraryPigeonInstanceManager create(PigeonFinalizationListener finalizationListener) {
            Intrinsics.checkNotNullParameter(finalizationListener, "");
            return new AndroidWebkitLibraryPigeonInstanceManager(finalizationListener);
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public final <T> T remove(long identifier) {
        logWarningIfFinalizationListenerHasStopped();
        Object androidWebkitLibraryPigeonInstanceManager = getInstance(identifier);
        if (androidWebkitLibraryPigeonInstanceManager instanceof WebViewProxyApi.WebViewPlatformView) {
            ((WebViewProxyApi.WebViewPlatformView) androidWebkitLibraryPigeonInstanceManager).destroy();
        }
        return (T) this.strongInstances.remove(Long.valueOf(identifier));
    }

    public final Long getIdentifierForStrongReference(Object instance) {
        logWarningIfFinalizationListenerHasStopped();
        Long l = this.identifiers.get(instance);
        if (l != null) {
            HashMap<Long, Object> map = this.strongInstances;
            Intrinsics.checkNotNull(instance);
            map.put(l, instance);
        }
        return l;
    }

    public final void addDartCreatedInstance(Object instance, long identifier) {
        Intrinsics.checkNotNullParameter(instance, "");
        logWarningIfFinalizationListenerHasStopped();
        addInstance(instance, identifier);
    }

    public final long addHostCreatedInstance(Object instance) {
        Intrinsics.checkNotNullParameter(instance, "");
        logWarningIfFinalizationListenerHasStopped();
        if (!(!containsInstance(instance))) {
            Class<?> cls = instance.getClass();
            StringBuilder sb = new StringBuilder("Instance of ");
            sb.append(cls);
            sb.append(" has already been added.");
            throw new IllegalArgumentException(sb.toString().toString());
        }
        long j = this.nextIdentifier;
        this.nextIdentifier = 1 + j;
        addInstance(instance, j);
        return j;
    }

    public final <T> T getInstance(long identifier) {
        logWarningIfFinalizationListenerHasStopped();
        WeakReference<Object> weakReference = this.weakInstances.get(Long.valueOf(identifier));
        if (weakReference != null) {
            return (T) weakReference.get();
        }
        return null;
    }

    public final boolean containsInstance(Object instance) {
        logWarningIfFinalizationListenerHasStopped();
        return this.identifiers.containsKey(instance);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void stopFinalizationListener$lambda$3(AndroidWebkitLibraryPigeonInstanceManager androidWebkitLibraryPigeonInstanceManager) {
        Intrinsics.checkNotNullParameter(androidWebkitLibraryPigeonInstanceManager, "");
        androidWebkitLibraryPigeonInstanceManager.releaseAllFinalizedInstances();
    }

    public final void stopFinalizationListener() {
        this.handler.removeCallbacks(new Runnable() { // from class: io.flutter.plugins.webviewflutter.AndroidWebkitLibraryPigeonInstanceManager$$ExternalSyntheticLambda3
            @Override // java.lang.Runnable
            public final void run() {
                AndroidWebkitLibraryPigeonInstanceManager.stopFinalizationListener$lambda$3(this.f$0);
            }
        });
        this.hasFinalizationListenerStopped = true;
    }

    public final void clear() {
        this.identifiers.clear();
        this.weakInstances.clear();
        this.strongInstances.clear();
        this.weakReferencesToIdentifiers.clear();
    }

    private final void releaseAllFinalizedInstances() {
        if (getHasFinalizationListenerStopped()) {
            return;
        }
        while (true) {
            WeakReference weakReference = (WeakReference) this.referenceQueue.poll();
            if (weakReference != null) {
                Long l = (Long) TypeIntrinsics.asMutableMap(this.weakReferencesToIdentifiers).remove(weakReference);
                if (l != null) {
                    this.weakInstances.remove(l);
                    this.strongInstances.remove(l);
                    this.finalizationListener.onFinalize(l.longValue());
                }
            } else {
                this.handler.postDelayed(new Runnable() { // from class: io.flutter.plugins.webviewflutter.AndroidWebkitLibraryPigeonInstanceManager$$ExternalSyntheticLambda1
                    @Override // java.lang.Runnable
                    public final void run() {
                        AndroidWebkitLibraryPigeonInstanceManager.releaseAllFinalizedInstances$lambda$5(this.f$0);
                    }
                }, this.clearFinalizedWeakReferencesInterval);
                return;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void releaseAllFinalizedInstances$lambda$5(AndroidWebkitLibraryPigeonInstanceManager androidWebkitLibraryPigeonInstanceManager) {
        Intrinsics.checkNotNullParameter(androidWebkitLibraryPigeonInstanceManager, "");
        androidWebkitLibraryPigeonInstanceManager.releaseAllFinalizedInstances();
    }

    private final void addInstance(Object instance, long identifier) {
        if (identifier < 0) {
            StringBuilder sb = new StringBuilder("Identifier must be >= 0: ");
            sb.append(identifier);
            throw new IllegalArgumentException(sb.toString().toString());
        }
        if (!(!this.weakInstances.containsKey(Long.valueOf(identifier)))) {
            StringBuilder sb2 = new StringBuilder("Identifier has already been added: ");
            sb2.append(identifier);
            throw new IllegalArgumentException(sb2.toString().toString());
        }
        WeakReference<Object> weakReference = new WeakReference<>(instance, this.referenceQueue);
        this.identifiers.put(instance, Long.valueOf(identifier));
        this.weakInstances.put(Long.valueOf(identifier), weakReference);
        this.weakReferencesToIdentifiers.put(weakReference, Long.valueOf(identifier));
        this.strongInstances.put(Long.valueOf(identifier), instance);
    }

    private final void logWarningIfFinalizationListenerHasStopped() {
        getHasFinalizationListenerStopped();
    }

    /* JADX INFO: renamed from: hasFinalizationListenerStopped, reason: from getter */
    public final boolean getHasFinalizationListenerStopped() {
        return this.hasFinalizationListenerStopped;
    }

    public final long getClearFinalizedWeakReferencesInterval() {
        return this.clearFinalizedWeakReferencesInterval;
    }
}

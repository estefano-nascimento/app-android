package com.adobe.marketing.mobile.internal.eventhub;

import com.adobe.marketing.mobile.AdobeCallbackWithError;
import com.adobe.marketing.mobile.AdobeError;
import com.adobe.marketing.mobile.Event;
import com.adobe.marketing.mobile.EventHistoryRequest;
import com.adobe.marketing.mobile.EventHistoryResult;
import com.adobe.marketing.mobile.EventHistoryResultHandler;
import com.adobe.marketing.mobile.Extension;
import com.adobe.marketing.mobile.ExtensionApi;
import com.adobe.marketing.mobile.ExtensionEventListener;
import com.adobe.marketing.mobile.SharedStateResolution;
import com.adobe.marketing.mobile.SharedStateResolver;
import com.adobe.marketing.mobile.SharedStateResult;
import com.adobe.marketing.mobile.flutter.flutter_aepcore.FlutterAEPCoreDataBridge;
import com.adobe.marketing.mobile.internal.CoreConstants;
import com.adobe.marketing.mobile.internal.eventhub.EventHubConstants;
import com.adobe.marketing.mobile.internal.eventhub.history.EventHistory;
import com.adobe.marketing.mobile.launch.rulesengine.HistoricalEventsQueryingKt;
import com.adobe.marketing.mobile.services.Log;
import com.adobe.marketing.mobile.util.CloneFailedException;
import com.adobe.marketing.mobile.util.SerialWorkDispatcher;
import java.util.Map;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ExecutionException;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000¸\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010$\n\u0002\b\u000b\b\u0000\u0018\u0000 j2\u00020\u0001:\u0001jB+\u0012\u000e\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u0002\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\u0004\b\t\u0010\nJ\u001b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u001b\u0010\u0010\u001a\u0004\u0018\u00010\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u0010\u0010\u000fJ/\u0010\u0015\u001a\u00020\u00072\u0014\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u00130\u00112\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J/\u0010\u0017\u001a\u00020\u00072\u0014\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u00130\u00112\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u0017\u0010\u0016J\u0017\u0010\u0018\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0018\u0010\u0019J;\u0010!\u001a\u00020\u00072\u000e\u0010\u001c\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u001b0\u001a2\u0006\u0010\u001e\u001a\u00020\u001d2\u0012\u0010\b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020 0\u001a0\u001fH\u0016¢\u0006\u0004\b!\u0010\"J5\u0010!\u001a\u00020\u00072\u000e\u0010\u001c\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u001b0\u001a2\u0006\u0010\u001e\u001a\u00020\u001d2\f\u0010%\u001a\b\u0012\u0004\u0012\u00020$0#H\u0017¢\u0006\u0004\b!\u0010&J3\u0010,\u001a\u0004\u0018\u00010+2\u0006\u0010'\u001a\u00020\u00122\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010(\u001a\u00020\u001d2\u0006\u0010*\u001a\u00020)H\u0016¢\u0006\u0004\b,\u0010-J\u0017\u00101\u001a\u0004\u0018\u0001002\u0006\u0010/\u001a\u00020.¢\u0006\u0004\b1\u00102J\u000f\u00103\u001a\u00020\u0012H\u0002¢\u0006\u0004\b3\u00104J3\u00105\u001a\u0004\u0018\u00010+2\u0006\u0010'\u001a\u00020\u00122\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010(\u001a\u00020\u001d2\u0006\u0010*\u001a\u00020)H\u0016¢\u0006\u0004\b5\u0010-J%\u00106\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000b2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001fH\u0016¢\u0006\u0004\b6\u00107J'\u0010<\u001a\u00020\u00072\u0006\u00108\u001a\u00020\u00122\u0006\u00109\u001a\u00020\u00122\u0006\u0010;\u001a\u00020:H\u0016¢\u0006\u0004\b<\u0010=J\r\u0010>\u001a\u00020\u0007¢\u0006\u0004\b>\u0010?J\u000f\u0010@\u001a\u00020\u0007H\u0016¢\u0006\u0004\b@\u0010?J\u000f\u0010A\u001a\u00020\u0007H\u0016¢\u0006\u0004\bA\u0010?J\u000f\u0010B\u001a\u00020\u0007H\u0016¢\u0006\u0004\bB\u0010?R\u001a\u0010D\u001a\b\u0012\u0004\u0012\u00020\u000b0C8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bD\u0010ER\u001a\u0010H\u001a\b\u0012\u0004\u0012\u00020G0F8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bH\u0010IR\u001d\u0010K\u001a\b\u0012\u0004\u0012\u00020\u000b0J8\u0007¢\u0006\f\n\u0004\bK\u0010L\u001a\u0004\bM\u0010NR(\u0010P\u001a\u0004\u0018\u00010\u00032\b\u0010O\u001a\u0004\u0018\u00010\u00038\u0007@BX\u0087\u000e¢\u0006\f\n\u0004\bP\u0010Q\u001a\u0004\bR\u0010SR\u001c\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u00028\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010TR(\u0010U\u001a\u0004\u0018\u00010\u00122\b\u0010O\u001a\u0004\u0018\u00010\u00128\u0007@BX\u0087\u000e¢\u0006\f\n\u0004\bU\u0010V\u001a\u0004\bW\u00104R\u0014\u0010Y\u001a\u00020X8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\bY\u0010ZR(\u0010[\u001a\u0004\u0018\u00010\u000b2\b\u0010O\u001a\u0004\u0018\u00010\u000b8\u0007@BX\u0087\u000e¢\u0006\f\n\u0004\b[\u0010\\\u001a\u0004\b]\u0010^R@\u0010`\u001a\u0010\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u0012\u0018\u00010_2\u0014\u0010O\u001a\u0010\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u0012\u0018\u00010_8\u0007@BX\u0087\u000e¢\u0006\f\n\u0004\b`\u0010a\u001a\u0004\bb\u0010cR$\u0010d\u001a\u0010\u0012\u0004\u0012\u00020.\u0012\u0004\u0012\u000200\u0018\u00010_8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\bd\u0010aR(\u0010e\u001a\u0004\u0018\u00010\u00122\b\u0010O\u001a\u0004\u0018\u00010\u00128\u0007@BX\u0087\u000e¢\u0006\f\n\u0004\be\u0010V\u001a\u0004\bf\u00104R\u0014\u0010g\u001a\u00020X8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\bg\u0010ZR(\u0010h\u001a\u0004\u0018\u00010\u00122\b\u0010O\u001a\u0004\u0018\u00010\u00128\u0007@BX\u0087\u000e¢\u0006\f\n\u0004\bh\u0010V\u001a\u0004\bi\u00104"}, d2 = {"Lcom/adobe/marketing/mobile/internal/eventhub/ExtensionContainer;", "Lcom/adobe/marketing/mobile/ExtensionApi;", "Ljava/lang/Class;", "Lcom/adobe/marketing/mobile/Extension;", "extensionClass", "Lkotlin/Function1;", "Lcom/adobe/marketing/mobile/internal/eventhub/EventHubError;", "", "callback", "<init>", "(Ljava/lang/Class;Lkotlin/jvm/functions/Function1;)V", "Lcom/adobe/marketing/mobile/Event;", "event", "Lcom/adobe/marketing/mobile/SharedStateResolver;", "createPendingSharedState", "(Lcom/adobe/marketing/mobile/Event;)Lcom/adobe/marketing/mobile/SharedStateResolver;", "createPendingXDMSharedState", "", "", "", "state", "createSharedState", "(Ljava/util/Map;Lcom/adobe/marketing/mobile/Event;)V", "createXDMSharedState", "dispatch", "(Lcom/adobe/marketing/mobile/Event;)V", "", "Lcom/adobe/marketing/mobile/EventHistoryRequest;", "eventHistoryRequests", "", "enforceOrder", "Lcom/adobe/marketing/mobile/AdobeCallbackWithError;", "Lcom/adobe/marketing/mobile/EventHistoryResult;", "getHistoricalEvents", "([Lcom/adobe/marketing/mobile/EventHistoryRequest;ZLcom/adobe/marketing/mobile/AdobeCallbackWithError;)V", "Lcom/adobe/marketing/mobile/EventHistoryResultHandler;", "", "handler", "([Lcom/adobe/marketing/mobile/EventHistoryRequest;ZLcom/adobe/marketing/mobile/EventHistoryResultHandler;)V", "extensionName", "barrier", "Lcom/adobe/marketing/mobile/SharedStateResolution;", "resolution", "Lcom/adobe/marketing/mobile/SharedStateResult;", "getSharedState", "(Ljava/lang/String;Lcom/adobe/marketing/mobile/Event;ZLcom/adobe/marketing/mobile/SharedStateResolution;)Lcom/adobe/marketing/mobile/SharedStateResult;", "Lcom/adobe/marketing/mobile/internal/eventhub/SharedStateType;", "type", "Lcom/adobe/marketing/mobile/internal/eventhub/SharedStateManager;", "getSharedStateManager", "(Lcom/adobe/marketing/mobile/internal/eventhub/SharedStateType;)Lcom/adobe/marketing/mobile/internal/eventhub/SharedStateManager;", "getTag", "()Ljava/lang/String;", "getXDMSharedState", "recordHistoricalEvent", "(Lcom/adobe/marketing/mobile/Event;Lcom/adobe/marketing/mobile/AdobeCallbackWithError;)V", FlutterAEPCoreDataBridge.EVENT_TYPE_KEY, FlutterAEPCoreDataBridge.EVENT_SOURCE_KEY, "Lcom/adobe/marketing/mobile/ExtensionEventListener;", "eventListener", "registerEventListener", "(Ljava/lang/String;Ljava/lang/String;Lcom/adobe/marketing/mobile/ExtensionEventListener;)V", "shutdown", "()V", "startEvents", "stopEvents", "unregisterExtension", "Lcom/adobe/marketing/mobile/util/SerialWorkDispatcher$WorkHandler;", "dispatchJob", "Lcom/adobe/marketing/mobile/util/SerialWorkDispatcher$WorkHandler;", "Ljava/util/concurrent/ConcurrentLinkedQueue;", "Lcom/adobe/marketing/mobile/internal/eventhub/ExtensionListenerContainer;", "eventListeners", "Ljava/util/concurrent/ConcurrentLinkedQueue;", "Lcom/adobe/marketing/mobile/util/SerialWorkDispatcher;", "eventProcessor", "Lcom/adobe/marketing/mobile/util/SerialWorkDispatcher;", "getEventProcessor", "()Lcom/adobe/marketing/mobile/util/SerialWorkDispatcher;", "p0", "extension", "Lcom/adobe/marketing/mobile/Extension;", "getExtension", "()Lcom/adobe/marketing/mobile/Extension;", "Ljava/lang/Class;", EventHubConstants.EventDataKeys.FRIENDLY_NAME, "Ljava/lang/String;", "getFriendlyName", "Ljava/lang/Runnable;", "initJob", "Ljava/lang/Runnable;", "lastProcessedEvent", "Lcom/adobe/marketing/mobile/Event;", "getLastProcessedEvent", "()Lcom/adobe/marketing/mobile/Event;", "", "metadata", "Ljava/util/Map;", "getMetadata", "()Ljava/util/Map;", "sharedStateManagers", "sharedStateName", "getSharedStateName", "teardownJob", EventHubConstants.EventDataKeys.VERSION, "getVersion", "Companion"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class ExtensionContainer extends ExtensionApi {
    public static final String LOG_TAG = "ExtensionContainer";
    private final SerialWorkDispatcher.WorkHandler<Event> dispatchJob;
    private final ConcurrentLinkedQueue<ExtensionListenerContainer> eventListeners;
    private final SerialWorkDispatcher<Event> eventProcessor;
    private Extension extension;
    private final Class<? extends Extension> extensionClass;
    private String friendlyName;
    private final Runnable initJob;
    private Event lastProcessedEvent;
    private Map<String, String> metadata;
    private Map<SharedStateType, SharedStateManager> sharedStateManagers;
    private String sharedStateName;
    private final Runnable teardownJob;
    private String version;

    public ExtensionContainer(Class<? extends Extension> cls, final Function1<? super EventHubError, Unit> function1) {
        Intrinsics.checkNotNullParameter(cls, "");
        Intrinsics.checkNotNullParameter(function1, "");
        this.extensionClass = cls;
        this.eventListeners = new ConcurrentLinkedQueue<>();
        SerialWorkDispatcher.WorkHandler<Event> workHandler = new SerialWorkDispatcher.WorkHandler<Event>() { // from class: com.adobe.marketing.mobile.internal.eventhub.ExtensionContainer$dispatchJob$1
            @Override // com.adobe.marketing.mobile.util.SerialWorkDispatcher.WorkHandler
            public final boolean doWork(Event event) {
                Intrinsics.checkNotNullParameter(event, "");
                Extension extension = this.this$0.getExtension();
                if (extension == null || !extension.readyForEvent(event)) {
                    return false;
                }
                for (ExtensionListenerContainer extensionListenerContainer : this.this$0.eventListeners) {
                    if (extensionListenerContainer.shouldNotify(event)) {
                        extensionListenerContainer.notify(event);
                    }
                }
                this.this$0.lastProcessedEvent = event;
                return true;
            }
        };
        this.dispatchJob = workHandler;
        Runnable runnable = new Runnable() { // from class: com.adobe.marketing.mobile.internal.eventhub.ExtensionContainer$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                ExtensionContainer.initJob$lambda$0(this.f$0, function1);
            }
        };
        this.initJob = runnable;
        Runnable runnable2 = new Runnable() { // from class: com.adobe.marketing.mobile.internal.eventhub.ExtensionContainer$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                ExtensionContainer.teardownJob$lambda$1(this.f$0);
            }
        };
        this.teardownJob = runnable2;
        String extensionTypeName = ExtensionExtKt.getExtensionTypeName(cls);
        Intrinsics.checkNotNullExpressionValue(extensionTypeName, "");
        SerialWorkDispatcher<Event> serialWorkDispatcher = new SerialWorkDispatcher<>(extensionTypeName, workHandler);
        this.eventProcessor = serialWorkDispatcher;
        serialWorkDispatcher.setInitialJob(runnable);
        serialWorkDispatcher.setFinalJob(runnable2);
        serialWorkDispatcher.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initJob$lambda$0(ExtensionContainer extensionContainer, Function1 function1) {
        Intrinsics.checkNotNullParameter(extensionContainer, "");
        Intrinsics.checkNotNullParameter(function1, "");
        Extension extensionInitWith = ExtensionExtKt.initWith(extensionContainer.extensionClass, extensionContainer);
        if (extensionInitWith == null) {
            function1.invoke(EventHubError.ExtensionInitializationFailure);
            return;
        }
        String extensionName = ExtensionExtKt.getExtensionName(extensionInitWith);
        String str = extensionName;
        if (str == null || StringsKt.isBlank(str)) {
            function1.invoke(EventHubError.InvalidExtensionName);
            return;
        }
        extensionContainer.extension = extensionInitWith;
        extensionContainer.sharedStateName = extensionName;
        extensionContainer.friendlyName = ExtensionExtKt.getExtensionFriendlyName(extensionInitWith);
        extensionContainer.version = ExtensionExtKt.getExtensionVersion(extensionInitWith);
        extensionContainer.metadata = ExtensionExtKt.getExtensionMetadata(extensionInitWith);
        extensionContainer.sharedStateManagers = MapsKt.mapOf(TuplesKt.to(SharedStateType.XDM, new SharedStateManager(extensionName)), TuplesKt.to(SharedStateType.STANDARD, new SharedStateManager(extensionName)));
        Log.debug(CoreConstants.LOG_TAG, extensionContainer.getTag(), "Extension registered", new Object[0]);
        function1.invoke(EventHubError.None);
        ExtensionExtKt.onExtensionRegistered(extensionInitWith);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void teardownJob$lambda$1(ExtensionContainer extensionContainer) {
        Intrinsics.checkNotNullParameter(extensionContainer, "");
        Extension extension = extensionContainer.extension;
        if (extension != null) {
            ExtensionExtKt.onExtensionUnregistered(extension);
        }
        Log.debug(CoreConstants.LOG_TAG, extensionContainer.getTag(), "Extension unregistered", new Object[0]);
    }

    public final void shutdown() {
        this.eventProcessor.shutdown();
    }

    public final SharedStateManager getSharedStateManager(SharedStateType type) {
        Intrinsics.checkNotNullParameter(type, "");
        Map<SharedStateType, SharedStateManager> map = this.sharedStateManagers;
        if (map != null) {
            return map.get(type);
        }
        return null;
    }

    private final String getTag() {
        if (this.extension == null) {
            return LOG_TAG;
        }
        StringBuilder sb = new StringBuilder("ExtensionContainer[");
        sb.append(this.sharedStateName);
        sb.append('(');
        sb.append(this.version);
        sb.append(")]");
        return sb.toString();
    }

    @Override // com.adobe.marketing.mobile.ExtensionApi
    public final void registerEventListener(String eventType, String eventSource, ExtensionEventListener eventListener) {
        Intrinsics.checkNotNullParameter(eventType, "");
        Intrinsics.checkNotNullParameter(eventSource, "");
        Intrinsics.checkNotNullParameter(eventListener, "");
        this.eventListeners.add(new ExtensionListenerContainer(eventType, eventSource, eventListener));
    }

    @Override // com.adobe.marketing.mobile.ExtensionApi
    public final void dispatch(Event event) {
        Intrinsics.checkNotNullParameter(event, "");
        EventHub.INSTANCE.getShared().dispatch(event);
    }

    @Override // com.adobe.marketing.mobile.ExtensionApi
    public final void startEvents() {
        this.eventProcessor.resume();
    }

    @Override // com.adobe.marketing.mobile.ExtensionApi
    public final void stopEvents() {
        this.eventProcessor.pause();
    }

    @Override // com.adobe.marketing.mobile.ExtensionApi
    public final void createSharedState(Map<String, Object> state, Event event) throws ExecutionException, CloneFailedException, InterruptedException {
        Intrinsics.checkNotNullParameter(state, "");
        String str = this.sharedStateName;
        if (str == null) {
            Log.warning(CoreConstants.LOG_TAG, getTag(), "ExtensionContainer is not fully initialized. createSharedState should not be called from Extension constructor", new Object[0]);
        } else {
            EventHub.INSTANCE.getShared().createSharedState(SharedStateType.STANDARD, str, state, event);
        }
    }

    @Override // com.adobe.marketing.mobile.ExtensionApi
    public final SharedStateResolver createPendingSharedState(Event event) {
        String str = this.sharedStateName;
        if (str == null) {
            Log.warning(CoreConstants.LOG_TAG, getTag(), "ExtensionContainer is not fully initialized. createPendingSharedState should not be called from 'Extension' constructor", new Object[0]);
            return null;
        }
        return EventHub.INSTANCE.getShared().createPendingSharedState(SharedStateType.STANDARD, str, event);
    }

    @Override // com.adobe.marketing.mobile.ExtensionApi
    public final SharedStateResult getSharedState(String extensionName, Event event, boolean barrier, SharedStateResolution resolution) {
        Intrinsics.checkNotNullParameter(extensionName, "");
        Intrinsics.checkNotNullParameter(resolution, "");
        return EventHub.INSTANCE.getShared().getSharedState(SharedStateType.STANDARD, extensionName, event, barrier, resolution);
    }

    @Override // com.adobe.marketing.mobile.ExtensionApi
    public final void createXDMSharedState(Map<String, Object> state, Event event) throws ExecutionException, CloneFailedException, InterruptedException {
        Intrinsics.checkNotNullParameter(state, "");
        String str = this.sharedStateName;
        if (str == null) {
            Log.warning(CoreConstants.LOG_TAG, getTag(), "ExtensionContainer is not fully initialized. createXDMSharedState should not be called from Extension constructor", new Object[0]);
        } else {
            EventHub.INSTANCE.getShared().createSharedState(SharedStateType.XDM, str, state, event);
        }
    }

    @Override // com.adobe.marketing.mobile.ExtensionApi
    public final SharedStateResolver createPendingXDMSharedState(Event event) {
        String str = this.sharedStateName;
        if (str == null) {
            Log.warning(CoreConstants.LOG_TAG, getTag(), "ExtensionContainer is not fully initialized. createPendingXDMSharedState should not be called from 'Extension' constructor", new Object[0]);
            return null;
        }
        return EventHub.INSTANCE.getShared().createPendingSharedState(SharedStateType.XDM, str, event);
    }

    @Override // com.adobe.marketing.mobile.ExtensionApi
    public final SharedStateResult getXDMSharedState(String extensionName, Event event, boolean barrier, SharedStateResolution resolution) {
        Intrinsics.checkNotNullParameter(extensionName, "");
        Intrinsics.checkNotNullParameter(resolution, "");
        return EventHub.INSTANCE.getShared().getSharedState(SharedStateType.XDM, extensionName, event, barrier, resolution);
    }

    @Override // com.adobe.marketing.mobile.ExtensionApi
    public final void unregisterExtension() {
        EventHub.INSTANCE.getShared().unregisterExtension(this.extensionClass, new Function1<EventHubError, Unit>() { // from class: com.adobe.marketing.mobile.internal.eventhub.ExtensionContainer.unregisterExtension.1
            @Override // kotlin.jvm.functions.Function1
            public final /* bridge */ /* synthetic */ Unit invoke(EventHubError eventHubError) {
                invoke2(eventHubError);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(EventHubError eventHubError) {
                Intrinsics.checkNotNullParameter(eventHubError, "");
            }
        });
    }

    @Override // com.adobe.marketing.mobile.ExtensionApi
    @Deprecated(message = "Use getHistoricalEvents with AdobeCallback instead", replaceWith = @ReplaceWith(expression = "getHistoricalEvents(eventHistoryRequests, enforceOrder, adobeCallback)", imports = {}))
    public final void getHistoricalEvents(EventHistoryRequest[] eventHistoryRequests, final boolean enforceOrder, final EventHistoryResultHandler<Integer> handler) {
        Unit unit;
        Intrinsics.checkNotNullParameter(eventHistoryRequests, "");
        Intrinsics.checkNotNullParameter(handler, "");
        EventHistory eventHistory = EventHub.INSTANCE.getShared().getEventHistory();
        if (eventHistory != null) {
            eventHistory.getEvents(eventHistoryRequests, enforceOrder, new AdobeCallbackWithError<EventHistoryResult[]>() { // from class: com.adobe.marketing.mobile.internal.eventhub.ExtensionContainer.getHistoricalEvents.1
                @Override // com.adobe.marketing.mobile.AdobeCallback
                public final void call(EventHistoryResult[] results) {
                    Intrinsics.checkNotNullParameter(results, "");
                    handler.call(Integer.valueOf(HistoricalEventsQueryingKt.convertEventHistoryResultToInt(enforceOrder, results)));
                }

                @Override // com.adobe.marketing.mobile.AdobeCallbackWithError
                public final void fail(AdobeError error) {
                    Intrinsics.checkNotNullParameter(error, "");
                    handler.call(-1);
                }
            });
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        if (unit == null) {
            handler.call(-1);
        }
    }

    @Override // com.adobe.marketing.mobile.ExtensionApi
    public final void getHistoricalEvents(EventHistoryRequest[] eventHistoryRequests, boolean enforceOrder, AdobeCallbackWithError<EventHistoryResult[]> callback) {
        Unit unit;
        Intrinsics.checkNotNullParameter(eventHistoryRequests, "");
        Intrinsics.checkNotNullParameter(callback, "");
        EventHistory eventHistory = EventHub.INSTANCE.getShared().getEventHistory();
        if (eventHistory != null) {
            eventHistory.getEvents(eventHistoryRequests, enforceOrder, callback);
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        if (unit == null) {
            callback.fail(AdobeError.UNEXPECTED_ERROR);
        }
    }

    @Override // com.adobe.marketing.mobile.ExtensionApi
    public final void recordHistoricalEvent(Event event, AdobeCallbackWithError<Boolean> callback) {
        Unit unit;
        Intrinsics.checkNotNullParameter(event, "");
        Intrinsics.checkNotNullParameter(callback, "");
        EventHistory eventHistory = EventHub.INSTANCE.getShared().getEventHistory();
        if (eventHistory != null) {
            eventHistory.recordEvent(event, callback);
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        if (unit == null) {
            callback.fail(AdobeError.UNEXPECTED_ERROR);
        }
    }

    public final String getVersion() {
        return this.version;
    }

    public final String getSharedStateName() {
        return this.sharedStateName;
    }

    public final Map<String, String> getMetadata() {
        return this.metadata;
    }

    public final Event getLastProcessedEvent() {
        return this.lastProcessedEvent;
    }

    public final String getFriendlyName() {
        return this.friendlyName;
    }

    public final Extension getExtension() {
        return this.extension;
    }

    public final SerialWorkDispatcher<Event> getEventProcessor() {
        return this.eventProcessor;
    }
}

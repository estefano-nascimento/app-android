package com.adobe.marketing.mobile.internal.eventhub;

import com.adobe.marketing.mobile.AdobeCallback;
import com.adobe.marketing.mobile.AdobeCallbackWithError;
import com.adobe.marketing.mobile.AdobeError;
import com.adobe.marketing.mobile.Event;
import com.adobe.marketing.mobile.EventSource;
import com.adobe.marketing.mobile.EventType;
import com.adobe.marketing.mobile.Extension;
import com.adobe.marketing.mobile.ExtensionEventListener;
import com.adobe.marketing.mobile.LoggingMode;
import com.adobe.marketing.mobile.SharedStateResolution;
import com.adobe.marketing.mobile.SharedStateResolver;
import com.adobe.marketing.mobile.SharedStateResult;
import com.adobe.marketing.mobile.SharedStateStatus;
import com.adobe.marketing.mobile.WrapperType;
import com.adobe.marketing.mobile.flutter.flutter_aepcore.FlutterAEPCoreDataBridge;
import com.adobe.marketing.mobile.internal.CoreConstants;
import com.adobe.marketing.mobile.internal.eventhub.EventHubConstants;
import com.adobe.marketing.mobile.internal.eventhub.history.AndroidEventHistory;
import com.adobe.marketing.mobile.internal.eventhub.history.EventHistory;
import com.adobe.marketing.mobile.internal.util.MapExtensionsKt;
import com.adobe.marketing.mobile.services.Log;
import com.adobe.marketing.mobile.util.CloneFailedException;
import com.adobe.marketing.mobile.util.EventDataUtils;
import com.adobe.marketing.mobile.util.SerialWorkDispatcher;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.google.firebase.messaging.Constants;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0086\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\"\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0000\u0018\u0000 \u008f\u00012\u00020\u0001:\u0002\u008f\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ)\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ?\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0016\u0010\u0011\u001a\u0012\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u00102\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u0012\u0010\u0013JA\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0016\u0010\u0011\u001a\u0012\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u00102\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b\u0014\u0010\u0013J\u0015\u0010\u0016\u001a\u00020\u00152\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0018\u001a\u00020\u00152\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0018\u0010\u0017J\u001f\u0010\u0019\u001a\u00020\u00152\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001d\u001a\u00020\u00152\u0006\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ'\u0010$\u001a\u00020\u00152\u000e\u0010!\u001a\n\u0012\u0006\b\u0001\u0012\u00020 0\u001f2\u0006\u0010#\u001a\u00020\"H\u0002¢\u0006\u0004\b$\u0010%J\u001b\u0010'\u001a\u0004\u0018\u00010&2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b'\u0010(J!\u0010*\u001a\u0004\u0018\u00010)2\u000e\u0010!\u001a\n\u0012\u0006\b\u0001\u0012\u00020 0\u001fH\u0000¢\u0006\u0004\b*\u0010+J\u0019\u0010,\u001a\u0004\u0018\u00010)2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b,\u0010-J9\u00102\u001a\u0004\u0018\u0001012\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010.\u001a\u00020\b2\u0006\u00100\u001a\u00020/¢\u0006\u0004\b2\u00103J!\u00105\u001a\u0004\u0018\u0001042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b5\u00106J\r\u00107\u001a\u00020\u0015¢\u0006\u0004\b7\u0010\u0003J\u0017\u0010:\u001a\u00020\u00152\u0006\u00109\u001a\u000208H\u0000¢\u0006\u0004\b:\u0010;J:\u0010?\u001a\u00020\u00152\u000e\u0010!\u001a\n\u0012\u0006\b\u0001\u0012\u00020 0\u001f2\u001b\b\u0002\u0010>\u001a\u0015\u0012\t\u0012\u00070\"¢\u0006\u0002\b=\u0012\u0004\u0012\u00020\u0015\u0018\u00010<¢\u0006\u0004\b?\u0010@J5\u0010D\u001a\u00020\u00152\u0014\u0010B\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020 0\u001f0A2\u0010\b\u0002\u0010>\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010C¢\u0006\u0004\bD\u0010EJ+\u0010J\u001a\u00020\u00152\u0006\u0010F\u001a\u00020\u00062\u0006\u0010G\u001a\u00020\u00062\f\u0010I\u001a\b\u0012\u0004\u0012\u00020\u000b0H¢\u0006\u0004\bJ\u0010KJ+\u0010P\u001a\u00020\u00152\u0006\u0010L\u001a\u00020\u000b2\u0006\u0010N\u001a\u00020M2\f\u0010I\u001a\b\u0012\u0004\u0012\u00020\u000b0O¢\u0006\u0004\bP\u0010QJ?\u0010S\u001a\u00020\u00152\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0016\u0010\u0011\u001a\u0012\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u00102\u0006\u0010R\u001a\u00020&H\u0002¢\u0006\u0004\bS\u0010TJ!\u0010V\u001a\u00020&2\u0006\u0010U\u001a\u0002042\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\bV\u0010WJ\u000f\u0010X\u001a\u00020\u0015H\u0002¢\u0006\u0004\bX\u0010\u0003J\r\u0010Y\u001a\u00020\u0015¢\u0006\u0004\bY\u0010\u0003J\r\u0010Z\u001a\u00020\u0015¢\u0006\u0004\bZ\u0010\u0003J6\u0010[\u001a\u00020\u00152\u000e\u0010!\u001a\n\u0012\u0006\b\u0001\u0012\u00020 0\u001f2\u0017\u0010>\u001a\u0013\u0012\t\u0012\u00070\"¢\u0006\u0002\b=\u0012\u0004\u0012\u00020\u00150<¢\u0006\u0004\b[\u0010@J<\u0010\\\u001a\u00020\u00152\u000e\u0010!\u001a\n\u0012\u0006\b\u0001\u0012\u00020 0\u001f2\u001b\b\u0002\u0010>\u001a\u0015\u0012\t\u0012\u00070\"¢\u0006\u0002\b=\u0012\u0004\u0012\u00020\u0015\u0018\u00010<H\u0002¢\u0006\u0004\b\\\u0010@R\u0016\u0010^\u001a\u00020]8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b^\u0010_R\u001a\u0010a\u001a\b\u0012\u0004\u0012\u00020\u000b0`8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\ba\u0010bR\u001a\u0010d\u001a\b\u0012\u0004\u0012\u00020\u000b0c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bd\u0010eR$\u0010g\u001a\u0004\u0018\u00010f8\u0007@\u0007X\u0086\u000e¢\u0006\u0012\n\u0004\bg\u0010h\u001a\u0004\bi\u0010j\"\u0004\bk\u0010lR\u001b\u0010r\u001a\u00020m8CX\u0083\u0084\u0002¢\u0006\f\n\u0004\bn\u0010o\u001a\u0004\bp\u0010qR \u0010t\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020&0s8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\bt\u0010uR\u001a\u0010w\u001a\b\u0012\u0004\u0012\u0002080v8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\bw\u0010xR\u0016\u0010y\u001a\u00020\b8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\by\u0010zR\u0014\u0010|\u001a\u00020{8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b|\u0010}R \u0010~\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020)0s8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b~\u0010uR+\u0010\u0080\u0001\u001a\b\u0012\u0004\u0012\u00020\u007f0v8\u0001X\u0080\u0004¢\u0006\u0016\n\u0005\b\u0080\u0001\u0010x\u0012\u0005\b\u0083\u0001\u0010\u0003\u001a\u0006\b\u0081\u0001\u0010\u0082\u0001R \u0010\u0088\u0001\u001a\u00030\u0084\u00018CX\u0083\u0084\u0002¢\u0006\u000f\n\u0005\b\u0085\u0001\u0010o\u001a\u0006\b\u0086\u0001\u0010\u0087\u0001R*\u0010\u008e\u0001\u001a\u00020]2\u0007\u0010\u0089\u0001\u001a\u00020]8G@GX\u0086\u000e¢\u0006\u0010\u001a\u0006\b\u008a\u0001\u0010\u008b\u0001\"\u0006\b\u008c\u0001\u0010\u008d\u0001"}, d2 = {"Lcom/adobe/marketing/mobile/internal/eventhub/EventHub;", "", "<init>", "()V", "Lcom/adobe/marketing/mobile/internal/eventhub/SharedStateType;", "sharedStateType", "", "extensionName", "", "clearSharedState", "(Lcom/adobe/marketing/mobile/internal/eventhub/SharedStateType;Ljava/lang/String;)Z", "Lcom/adobe/marketing/mobile/Event;", "event", "Lcom/adobe/marketing/mobile/SharedStateResolver;", "createPendingSharedState", "(Lcom/adobe/marketing/mobile/internal/eventhub/SharedStateType;Ljava/lang/String;Lcom/adobe/marketing/mobile/Event;)Lcom/adobe/marketing/mobile/SharedStateResolver;", "", "state", "createSharedState", "(Lcom/adobe/marketing/mobile/internal/eventhub/SharedStateType;Ljava/lang/String;Ljava/util/Map;Lcom/adobe/marketing/mobile/Event;)Z", "createSharedStateInternal", "", "dispatch", "(Lcom/adobe/marketing/mobile/Event;)V", "dispatchInternal", "dispatchSharedStateEvent", "(Lcom/adobe/marketing/mobile/internal/eventhub/SharedStateType;Ljava/lang/String;)V", "Ljava/lang/Runnable;", "runnable", "executeCompletionHandler", "(Ljava/lang/Runnable;)V", "Ljava/lang/Class;", "Lcom/adobe/marketing/mobile/Extension;", "extensionClass", "Lcom/adobe/marketing/mobile/internal/eventhub/EventHubError;", Constants.IPC_BUNDLE_KEY_SEND_ERROR, "extensionPostRegistration", "(Ljava/lang/Class;Lcom/adobe/marketing/mobile/internal/eventhub/EventHubError;)V", "", "getEventNumber", "(Lcom/adobe/marketing/mobile/Event;)Ljava/lang/Integer;", "Lcom/adobe/marketing/mobile/internal/eventhub/ExtensionContainer;", "getExtensionContainer$core_phoneRelease", "(Ljava/lang/Class;)Lcom/adobe/marketing/mobile/internal/eventhub/ExtensionContainer;", "getExtensionContainer", "(Ljava/lang/String;)Lcom/adobe/marketing/mobile/internal/eventhub/ExtensionContainer;", "barrier", "Lcom/adobe/marketing/mobile/SharedStateResolution;", "resolution", "Lcom/adobe/marketing/mobile/SharedStateResult;", "getSharedState", "(Lcom/adobe/marketing/mobile/internal/eventhub/SharedStateType;Ljava/lang/String;Lcom/adobe/marketing/mobile/Event;ZLcom/adobe/marketing/mobile/SharedStateResolution;)Lcom/adobe/marketing/mobile/SharedStateResult;", "Lcom/adobe/marketing/mobile/internal/eventhub/SharedStateManager;", "getSharedStateManager", "(Lcom/adobe/marketing/mobile/internal/eventhub/SharedStateType;Ljava/lang/String;)Lcom/adobe/marketing/mobile/internal/eventhub/SharedStateManager;", "initializeEventHistory", "Lcom/adobe/marketing/mobile/internal/eventhub/EventPreprocessor;", "eventPreprocessor", "registerEventPreprocessor$core_phoneRelease", "(Lcom/adobe/marketing/mobile/internal/eventhub/EventPreprocessor;)V", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "completion", "registerExtension", "(Ljava/lang/Class;Lkotlin/jvm/functions/Function1;)V", "", EventHubConstants.EventDataKeys.EXTENSIONS, "Lkotlin/Function0;", "registerExtensions", "(Ljava/util/Set;Lkotlin/jvm/functions/Function0;)V", FlutterAEPCoreDataBridge.EVENT_TYPE_KEY, FlutterAEPCoreDataBridge.EVENT_SOURCE_KEY, "Lcom/adobe/marketing/mobile/AdobeCallback;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "registerListener", "(Ljava/lang/String;Ljava/lang/String;Lcom/adobe/marketing/mobile/AdobeCallback;)V", "triggerEvent", "", "timeoutMS", "Lcom/adobe/marketing/mobile/AdobeCallbackWithError;", "registerResponseListener", "(Lcom/adobe/marketing/mobile/Event;JLcom/adobe/marketing/mobile/AdobeCallbackWithError;)V", EventHubConstants.EventDataKeys.VERSION, "resolvePendingSharedState", "(Lcom/adobe/marketing/mobile/internal/eventhub/SharedStateType;Ljava/lang/String;Ljava/util/Map;I)V", "sharedStateManager", "resolveSharedStateVersion", "(Lcom/adobe/marketing/mobile/internal/eventhub/SharedStateManager;Lcom/adobe/marketing/mobile/Event;)I", "shareEventHubSharedState", "shutdown", "start", "unregisterExtension", "unregisterExtensionInternal", "Lcom/adobe/marketing/mobile/WrapperType;", "_wrapperType", "Lcom/adobe/marketing/mobile/WrapperType;", "Lcom/adobe/marketing/mobile/util/SerialWorkDispatcher$WorkHandler;", "dispatchJob", "Lcom/adobe/marketing/mobile/util/SerialWorkDispatcher$WorkHandler;", "Lcom/adobe/marketing/mobile/util/SerialWorkDispatcher;", "eventDispatcher", "Lcom/adobe/marketing/mobile/util/SerialWorkDispatcher;", "Lcom/adobe/marketing/mobile/internal/eventhub/history/EventHistory;", "eventHistory", "Lcom/adobe/marketing/mobile/internal/eventhub/history/EventHistory;", "getEventHistory", "()Lcom/adobe/marketing/mobile/internal/eventhub/history/EventHistory;", "setEventHistory", "(Lcom/adobe/marketing/mobile/internal/eventhub/history/EventHistory;)V", "Ljava/util/concurrent/ExecutorService;", "eventHubExecutor$delegate", "Lkotlin/Lazy;", "getEventHubExecutor", "()Ljava/util/concurrent/ExecutorService;", "eventHubExecutor", "Ljava/util/concurrent/ConcurrentHashMap;", "eventNumberMap", "Ljava/util/concurrent/ConcurrentHashMap;", "Ljava/util/concurrent/ConcurrentLinkedQueue;", "eventPreprocessors", "Ljava/util/concurrent/ConcurrentLinkedQueue;", "hubStarted", "Z", "Ljava/util/concurrent/atomic/AtomicInteger;", "lastEventNumber", "Ljava/util/concurrent/atomic/AtomicInteger;", "registeredExtensions", "Lcom/adobe/marketing/mobile/internal/eventhub/ResponseListenerContainer;", "responseEventListeners", "getResponseEventListeners$core_phoneRelease", "()Ljava/util/concurrent/ConcurrentLinkedQueue;", "getResponseEventListeners$core_phoneRelease$annotations", "Ljava/util/concurrent/ScheduledExecutorService;", "scheduledExecutor$delegate", "getScheduledExecutor", "()Ljava/util/concurrent/ScheduledExecutorService;", "scheduledExecutor", "value", "getWrapperType", "()Lcom/adobe/marketing/mobile/WrapperType;", "setWrapperType", "(Lcom/adobe/marketing/mobile/WrapperType;)V", "wrapperType", "Companion"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class EventHub {
    public static final String LOG_TAG = "EventHub";
    private WrapperType _wrapperType;
    private final SerialWorkDispatcher.WorkHandler<Event> dispatchJob;
    private final SerialWorkDispatcher<Event> eventDispatcher;
    private EventHistory eventHistory;
    private boolean hubStarted;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static EventHub shared = new EventHub();

    /* JADX INFO: renamed from: scheduledExecutor$delegate, reason: from kotlin metadata */
    private final Lazy scheduledExecutor = LazyKt.lazy(new Function0<ScheduledExecutorService>() { // from class: com.adobe.marketing.mobile.internal.eventhub.EventHub$scheduledExecutor$2
        @Override // kotlin.jvm.functions.Function0
        public final ScheduledExecutorService invoke() {
            return Executors.newSingleThreadScheduledExecutor();
        }
    });

    /* JADX INFO: renamed from: eventHubExecutor$delegate, reason: from kotlin metadata */
    private final Lazy eventHubExecutor = LazyKt.lazy(new Function0<ExecutorService>() { // from class: com.adobe.marketing.mobile.internal.eventhub.EventHub$eventHubExecutor$2
        @Override // kotlin.jvm.functions.Function0
        public final ExecutorService invoke() {
            return Executors.newSingleThreadExecutor();
        }
    });
    private final ConcurrentHashMap<String, ExtensionContainer> registeredExtensions = new ConcurrentHashMap<>();
    private final ConcurrentLinkedQueue<ResponseListenerContainer> responseEventListeners = new ConcurrentLinkedQueue<>();
    private final ConcurrentLinkedQueue<EventPreprocessor> eventPreprocessors = new ConcurrentLinkedQueue<>();
    private final AtomicInteger lastEventNumber = new AtomicInteger(0);
    private final ConcurrentHashMap<String, Integer> eventNumberMap = new ConcurrentHashMap<>();

    public static /* synthetic */ void getResponseEventListeners$core_phoneRelease$annotations() {
    }

    public EventHub() {
        EventHub$dispatchJob$1 eventHub$dispatchJob$1 = new EventHub$dispatchJob$1(this);
        this.dispatchJob = eventHub$dispatchJob$1;
        this.eventDispatcher = new SerialWorkDispatcher<>("EventHub", eventHub$dispatchJob$1);
        registerExtension$default(this, EventHubPlaceholderExtension.class, null, 2, null);
        this._wrapperType = WrapperType.NONE;
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\"\u0010\b\u001a\u00020\u00078\u0007@\u0007X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\r"}, d2 = {"Lcom/adobe/marketing/mobile/internal/eventhub/EventHub$Companion;", "", "<init>", "()V", "", "LOG_TAG", "Ljava/lang/String;", "Lcom/adobe/marketing/mobile/internal/eventhub/EventHub;", "shared", "Lcom/adobe/marketing/mobile/internal/eventhub/EventHub;", "getShared", "()Lcom/adobe/marketing/mobile/internal/eventhub/EventHub;", "setShared", "(Lcom/adobe/marketing/mobile/internal/eventhub/EventHub;)V"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public final EventHub getShared() {
            return EventHub.shared;
        }

        public final void setShared(EventHub eventHub) {
            Intrinsics.checkNotNullParameter(eventHub, "");
            EventHub.shared = eventHub;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private final ScheduledExecutorService getScheduledExecutor() {
        Object value = this.scheduledExecutor.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "");
        return (ScheduledExecutorService) value;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ExecutorService getEventHubExecutor() {
        Object value = this.eventHubExecutor.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "");
        return (ExecutorService) value;
    }

    public final WrapperType getWrapperType() {
        Object obj = getEventHubExecutor().submit(new Callable() { // from class: com.adobe.marketing.mobile.internal.eventhub.EventHub$$ExternalSyntheticLambda15
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return EventHub._get_wrapperType_$lambda$0(this.f$0);
            }
        }).get();
        Intrinsics.checkNotNullExpressionValue(obj, "");
        return (WrapperType) obj;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WrapperType _get_wrapperType_$lambda$0(EventHub eventHub) {
        Intrinsics.checkNotNullParameter(eventHub, "");
        return eventHub._wrapperType;
    }

    public final void setWrapperType(final WrapperType wrapperType) {
        Intrinsics.checkNotNullParameter(wrapperType, "");
        getEventHubExecutor().submit(new Callable() { // from class: com.adobe.marketing.mobile.internal.eventhub.EventHub$$ExternalSyntheticLambda16
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return EventHub._set_wrapperType_$lambda$1(this.f$0, wrapperType);
            }
        }).get();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _set_wrapperType_$lambda$1(EventHub eventHub, WrapperType wrapperType) {
        Intrinsics.checkNotNullParameter(eventHub, "");
        Intrinsics.checkNotNullParameter(wrapperType, "");
        if (eventHub.hubStarted) {
            Log.warning(CoreConstants.LOG_TAG, "EventHub", "Wrapper type can not be set after EventHub starts processing events", new Object[0]);
            return Unit.INSTANCE;
        }
        eventHub._wrapperType = wrapperType;
        StringBuilder sb = new StringBuilder("Wrapper type set to ");
        sb.append(wrapperType);
        Log.debug(CoreConstants.LOG_TAG, "EventHub", sb.toString(), new Object[0]);
        return Unit.INSTANCE;
    }

    public final void initializeEventHistory() {
        AndroidEventHistory androidEventHistory;
        if (this.eventHistory != null) {
            Log.warning(CoreConstants.LOG_TAG, "EventHub", "Event history is already initialized", new Object[0]);
            return;
        }
        try {
            androidEventHistory = new AndroidEventHistory();
        } catch (Exception e) {
            StringBuilder sb = new StringBuilder("Event history initialization failed with exception ");
            sb.append(e.getMessage());
            Log.warning(CoreConstants.LOG_TAG, "EventHub", sb.toString(), new Object[0]);
            androidEventHistory = null;
        }
        this.eventHistory = androidEventHistory;
    }

    public final void start() {
        getEventHubExecutor().submit(new Runnable() { // from class: com.adobe.marketing.mobile.internal.eventhub.EventHub$$ExternalSyntheticLambda9
            @Override // java.lang.Runnable
            public final void run() {
                EventHub.start$lambda$2(this.f$0);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void start$lambda$2(EventHub eventHub) {
        Intrinsics.checkNotNullParameter(eventHub, "");
        eventHub.hubStarted = true;
        eventHub.eventDispatcher.start();
        eventHub.shareEventHubSharedState();
        Log.trace(CoreConstants.LOG_TAG, "EventHub", "EventHub started. Will begin processing events", new Object[0]);
    }

    public final void dispatch(final Event event) {
        Intrinsics.checkNotNullParameter(event, "");
        getEventHubExecutor().submit(new Runnable() { // from class: com.adobe.marketing.mobile.internal.eventhub.EventHub$$ExternalSyntheticLambda6
            @Override // java.lang.Runnable
            public final void run() {
                EventHub.dispatch$lambda$3(this.f$0, event);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void dispatch$lambda$3(EventHub eventHub, Event event) {
        Intrinsics.checkNotNullParameter(eventHub, "");
        Intrinsics.checkNotNullParameter(event, "");
        eventHub.dispatchInternal(event);
    }

    private final void dispatchInternal(Event event) {
        int iIncrementAndGet = this.lastEventNumber.incrementAndGet();
        ConcurrentHashMap<String, Integer> concurrentHashMap = this.eventNumberMap;
        String uniqueIdentifier = event.getUniqueIdentifier();
        Intrinsics.checkNotNullExpressionValue(uniqueIdentifier, "");
        concurrentHashMap.put(uniqueIdentifier, Integer.valueOf(iIncrementAndGet));
        if (!this.eventDispatcher.offer(event)) {
            StringBuilder sb = new StringBuilder("Failed to dispatch event #");
            sb.append(iIncrementAndGet);
            sb.append(" - (");
            sb.append(event);
            sb.append(')');
            Log.warning(CoreConstants.LOG_TAG, "EventHub", sb.toString(), new Object[0]);
        }
        if (Log.getLogLevel().compareTo(LoggingMode.DEBUG) >= 0) {
            StringBuilder sb2 = new StringBuilder("Dispatching Event #");
            sb2.append(iIncrementAndGet);
            sb2.append(" - (");
            sb2.append(event);
            sb2.append(')');
            Log.debug(CoreConstants.LOG_TAG, "EventHub", sb2.toString(), new Object[0]);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void registerExtensions$default(EventHub eventHub, Set set, Function0 function0, int i, Object obj) {
        if ((i & 2) != 0) {
            function0 = null;
        }
        eventHub.registerExtensions(set, function0);
    }

    public final void registerExtensions(Set<? extends Class<? extends Extension>> extensions, Function0<Unit> completion) {
        Intrinsics.checkNotNullParameter(extensions, "");
        AtomicInteger atomicInteger = new AtomicInteger(0);
        Iterator<T> it = extensions.iterator();
        while (it.hasNext()) {
            registerExtension((Class) it.next(), new EventHub$registerExtensions$1$1(atomicInteger, extensions, this, completion));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void registerExtension$default(EventHub eventHub, Class cls, Function1 function1, int i, Object obj) {
        if ((i & 2) != 0) {
            function1 = null;
        }
        eventHub.registerExtension(cls, function1);
    }

    public final void registerExtension(final Class<? extends Extension> extensionClass, final Function1<? super EventHubError, Unit> completion) {
        Intrinsics.checkNotNullParameter(extensionClass, "");
        getEventHubExecutor().submit(new Runnable() { // from class: com.adobe.marketing.mobile.internal.eventhub.EventHub$$ExternalSyntheticLambda8
            @Override // java.lang.Runnable
            public final void run() {
                EventHub.registerExtension$lambda$7(extensionClass, this, completion);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void registerExtension$lambda$7(Class cls, EventHub eventHub, final Function1 function1) {
        Intrinsics.checkNotNullParameter(cls, "");
        Intrinsics.checkNotNullParameter(eventHub, "");
        String extensionTypeName = ExtensionExtKt.getExtensionTypeName(cls);
        if (eventHub.registeredExtensions.containsKey(extensionTypeName)) {
            if (function1 != null) {
                eventHub.executeCompletionHandler(new Runnable() { // from class: com.adobe.marketing.mobile.internal.eventhub.EventHub$$ExternalSyntheticLambda12
                    @Override // java.lang.Runnable
                    public final void run() {
                        EventHub.registerExtension$lambda$7$lambda$6$lambda$5(function1);
                    }
                });
            }
        } else {
            ExtensionContainer extensionContainer = new ExtensionContainer(cls, new EventHub$registerExtension$1$container$1(eventHub, function1, cls));
            ConcurrentHashMap<String, ExtensionContainer> concurrentHashMap = eventHub.registeredExtensions;
            Intrinsics.checkNotNullExpressionValue(extensionTypeName, "");
            concurrentHashMap.put(extensionTypeName, extensionContainer);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void registerExtension$lambda$7$lambda$6$lambda$5(Function1 function1) {
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(EventHubError.DuplicateExtensionName);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void extensionPostRegistration(Class<? extends Extension> extensionClass, EventHubError error) {
        if (error != EventHubError.None) {
            StringBuilder sb = new StringBuilder("Extension ");
            sb.append(extensionClass);
            sb.append(" registration failed with error ");
            sb.append(error);
            Log.warning(CoreConstants.LOG_TAG, "EventHub", sb.toString(), new Object[0]);
            unregisterExtensionInternal$default(this, extensionClass, null, 2, null);
            return;
        }
        StringBuilder sb2 = new StringBuilder("Extension ");
        sb2.append(extensionClass);
        sb2.append(" registered successfully");
        Log.trace(CoreConstants.LOG_TAG, "EventHub", sb2.toString(), new Object[0]);
        shareEventHubSharedState();
    }

    public final void unregisterExtension(final Class<? extends Extension> extensionClass, final Function1<? super EventHubError, Unit> completion) {
        Intrinsics.checkNotNullParameter(extensionClass, "");
        Intrinsics.checkNotNullParameter(completion, "");
        getEventHubExecutor().submit(new Runnable() { // from class: com.adobe.marketing.mobile.internal.eventhub.EventHub$$ExternalSyntheticLambda3
            @Override // java.lang.Runnable
            public final void run() {
                EventHub.unregisterExtension$lambda$8(this.f$0, extensionClass, completion);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void unregisterExtension$lambda$8(EventHub eventHub, Class cls, Function1 function1) {
        Intrinsics.checkNotNullParameter(eventHub, "");
        Intrinsics.checkNotNullParameter(cls, "");
        Intrinsics.checkNotNullParameter(function1, "");
        eventHub.unregisterExtensionInternal(cls, function1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ void unregisterExtensionInternal$default(EventHub eventHub, Class cls, Function1 function1, int i, Object obj) {
        if ((i & 2) != 0) {
            function1 = null;
        }
        eventHub.unregisterExtensionInternal(cls, function1);
    }

    private final void unregisterExtensionInternal(Class<? extends Extension> extensionClass, final Function1<? super EventHubError, Unit> completion) {
        final EventHubError eventHubError;
        ExtensionContainer extensionContainerRemove = this.registeredExtensions.remove(ExtensionExtKt.getExtensionTypeName(extensionClass));
        if (extensionContainerRemove != null) {
            extensionContainerRemove.shutdown();
            shareEventHubSharedState();
            StringBuilder sb = new StringBuilder("Extension ");
            sb.append(extensionClass);
            sb.append(" unregistered successfully");
            Log.trace(CoreConstants.LOG_TAG, "EventHub", sb.toString(), new Object[0]);
            eventHubError = EventHubError.None;
        } else {
            StringBuilder sb2 = new StringBuilder("Extension ");
            sb2.append(extensionClass);
            sb2.append(" unregistration failed as extension was not registered");
            Log.warning(CoreConstants.LOG_TAG, "EventHub", sb2.toString(), new Object[0]);
            eventHubError = EventHubError.ExtensionNotRegistered;
        }
        executeCompletionHandler(new Runnable() { // from class: com.adobe.marketing.mobile.internal.eventhub.EventHub$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                EventHub.unregisterExtensionInternal$lambda$10$lambda$9(completion, eventHubError);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void unregisterExtensionInternal$lambda$10$lambda$9(Function1 function1, EventHubError eventHubError) {
        Intrinsics.checkNotNullParameter(eventHubError, "");
        if (function1 != null) {
            function1.invoke(eventHubError);
        }
    }

    public final void registerResponseListener(final Event triggerEvent, final long timeoutMS, final AdobeCallbackWithError<Event> listener) {
        Intrinsics.checkNotNullParameter(triggerEvent, "");
        Intrinsics.checkNotNullParameter(listener, "");
        getEventHubExecutor().submit(new Runnable() { // from class: com.adobe.marketing.mobile.internal.eventhub.EventHub$$ExternalSyntheticLambda17
            @Override // java.lang.Runnable
            public final void run() {
                EventHub.registerResponseListener$lambda$12(triggerEvent, timeoutMS, this, listener);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void registerResponseListener$lambda$12(Event event, long j, final EventHub eventHub, final AdobeCallbackWithError adobeCallbackWithError) {
        Intrinsics.checkNotNullParameter(event, "");
        Intrinsics.checkNotNullParameter(eventHub, "");
        Intrinsics.checkNotNullParameter(adobeCallbackWithError, "");
        final String uniqueIdentifier = event.getUniqueIdentifier();
        if (j == Long.MAX_VALUE) {
            ConcurrentLinkedQueue<ResponseListenerContainer> concurrentLinkedQueue = eventHub.responseEventListeners;
            Intrinsics.checkNotNullExpressionValue(uniqueIdentifier, "");
            concurrentLinkedQueue.add(new ResponseListenerContainer(uniqueIdentifier, null, adobeCallbackWithError));
        } else {
            ScheduledFuture scheduledFutureSchedule = eventHub.getScheduledExecutor().schedule(new Callable() { // from class: com.adobe.marketing.mobile.internal.eventhub.EventHub$$ExternalSyntheticLambda5
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return EventHub.registerResponseListener$lambda$12$lambda$11(this.f$0, adobeCallbackWithError, uniqueIdentifier);
                }
            }, j, TimeUnit.MILLISECONDS);
            ConcurrentLinkedQueue<ResponseListenerContainer> concurrentLinkedQueue2 = eventHub.responseEventListeners;
            Intrinsics.checkNotNullExpressionValue(uniqueIdentifier, "");
            concurrentLinkedQueue2.add(new ResponseListenerContainer(uniqueIdentifier, scheduledFutureSchedule, adobeCallbackWithError));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit registerResponseListener$lambda$12$lambda$11(EventHub eventHub, AdobeCallbackWithError adobeCallbackWithError, final String str) {
        Intrinsics.checkNotNullParameter(eventHub, "");
        Intrinsics.checkNotNullParameter(adobeCallbackWithError, "");
        EventHubKt.filterRemove(eventHub.responseEventListeners, new Function1<ResponseListenerContainer, Boolean>() { // from class: com.adobe.marketing.mobile.internal.eventhub.EventHub$registerResponseListener$1$timeoutCallable$1$1
            @Override // kotlin.jvm.functions.Function1
            public final Boolean invoke(ResponseListenerContainer responseListenerContainer) {
                return Boolean.valueOf(Intrinsics.areEqual(responseListenerContainer.getTriggerEventId(), str));
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }
        });
        try {
            adobeCallbackWithError.fail(AdobeError.CALLBACK_TIMEOUT);
        } catch (Exception e) {
            StringBuilder sb = new StringBuilder("Exception thrown from ResponseListener - ");
            sb.append(e);
            Log.debug(CoreConstants.LOG_TAG, "EventHub", sb.toString(), new Object[0]);
        }
        return Unit.INSTANCE;
    }

    public final void registerListener(final String eventType, final String eventSource, final AdobeCallback<Event> listener) {
        Intrinsics.checkNotNullParameter(eventType, "");
        Intrinsics.checkNotNullParameter(eventSource, "");
        Intrinsics.checkNotNullParameter(listener, "");
        getEventHubExecutor().submit(new Runnable() { // from class: com.adobe.marketing.mobile.internal.eventhub.EventHub$$ExternalSyntheticLambda14
            @Override // java.lang.Runnable
            public final void run() {
                EventHub.registerListener$lambda$14(this.f$0, eventType, eventSource, listener);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void registerListener$lambda$14(EventHub eventHub, String str, String str2, final AdobeCallback adobeCallback) {
        Intrinsics.checkNotNullParameter(eventHub, "");
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(adobeCallback, "");
        ExtensionContainer extensionContainer$core_phoneRelease = eventHub.getExtensionContainer$core_phoneRelease(EventHubPlaceholderExtension.class);
        if (extensionContainer$core_phoneRelease != null) {
            extensionContainer$core_phoneRelease.registerEventListener(str, str2, new ExtensionEventListener() { // from class: com.adobe.marketing.mobile.internal.eventhub.EventHub$$ExternalSyntheticLambda7
                @Override // com.adobe.marketing.mobile.ExtensionEventListener
                public final void hear(Event event) {
                    EventHub.registerListener$lambda$14$lambda$13(adobeCallback, event);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void registerListener$lambda$14$lambda$13(AdobeCallback adobeCallback, Event event) {
        Intrinsics.checkNotNullParameter(adobeCallback, "");
        Intrinsics.checkNotNullParameter(event, "");
        adobeCallback.call(event);
    }

    public final void registerEventPreprocessor$core_phoneRelease(EventPreprocessor eventPreprocessor) {
        Intrinsics.checkNotNullParameter(eventPreprocessor, "");
        if (this.eventPreprocessors.contains(eventPreprocessor)) {
            return;
        }
        this.eventPreprocessors.add(eventPreprocessor);
    }

    public final boolean createSharedState(final SharedStateType sharedStateType, final String extensionName, Map<String, Object> state, final Event event) throws ExecutionException, CloneFailedException, InterruptedException {
        final Map<String, Object> mapImmutableClone;
        Intrinsics.checkNotNullParameter(sharedStateType, "");
        Intrinsics.checkNotNullParameter(extensionName, "");
        try {
            mapImmutableClone = EventDataUtils.immutableClone(state);
        } catch (Exception e) {
            StringBuilder sb = new StringBuilder("Creating ");
            sb.append(sharedStateType);
            sb.append(" shared state for extension ");
            sb.append(extensionName);
            sb.append(" at event ");
            sb.append(event != null ? event.getUniqueIdentifier() : null);
            sb.append(" with null - Cloning state failed with exception ");
            sb.append(e);
            Log.warning(CoreConstants.LOG_TAG, "EventHub", sb.toString(), new Object[0]);
            mapImmutableClone = null;
        }
        Object obj = getEventHubExecutor().submit(new Callable() { // from class: com.adobe.marketing.mobile.internal.eventhub.EventHub$$ExternalSyntheticLambda18
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return EventHub.createSharedState$lambda$15(this.f$0, sharedStateType, extensionName, mapImmutableClone, event);
            }
        }).get();
        Intrinsics.checkNotNullExpressionValue(obj, "");
        return ((Boolean) obj).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean createSharedState$lambda$15(EventHub eventHub, SharedStateType sharedStateType, String str, Map map, Event event) {
        Intrinsics.checkNotNullParameter(eventHub, "");
        Intrinsics.checkNotNullParameter(sharedStateType, "");
        Intrinsics.checkNotNullParameter(str, "");
        return Boolean.valueOf(eventHub.createSharedStateInternal(sharedStateType, str, map, event));
    }

    private final boolean createSharedStateInternal(SharedStateType sharedStateType, String extensionName, Map<String, Object> state, Event event) {
        SharedStateManager sharedStateManager = getSharedStateManager(sharedStateType, extensionName);
        if (sharedStateManager == null) {
            StringBuilder sb = new StringBuilder("Create ");
            sb.append(sharedStateType);
            sb.append(" shared state for extension \"");
            sb.append(extensionName);
            sb.append("\" for event ");
            sb.append(event != null ? event.getUniqueIdentifier() : null);
            sb.append(" failed - SharedStateManager is null");
            Log.warning(CoreConstants.LOG_TAG, "EventHub", sb.toString(), new Object[0]);
            return false;
        }
        int iResolveSharedStateVersion = resolveSharedStateVersion(sharedStateManager, event);
        boolean state2 = sharedStateManager.setState(iResolveSharedStateVersion, state);
        if (!state2) {
            StringBuilder sb2 = new StringBuilder("Create ");
            sb2.append(sharedStateType);
            sb2.append(" shared state for extension \"");
            sb2.append(extensionName);
            sb2.append("\" for event ");
            sb2.append(event != null ? event.getUniqueIdentifier() : null);
            sb2.append(" failed - SharedStateManager failed");
            Log.warning(CoreConstants.LOG_TAG, "EventHub", sb2.toString(), new Object[0]);
        } else {
            StringBuilder sb3 = new StringBuilder("Created ");
            sb3.append(sharedStateType);
            sb3.append(" shared state for extension \"");
            sb3.append(extensionName);
            sb3.append("\" with version ");
            sb3.append(iResolveSharedStateVersion);
            sb3.append(" and data ");
            sb3.append(state != null ? MapExtensionsKt.prettify(state) : null);
            Log.debug(CoreConstants.LOG_TAG, "EventHub", sb3.toString(), new Object[0]);
            dispatchSharedStateEvent(sharedStateType, extensionName);
        }
        return state2;
    }

    public final SharedStateResolver createPendingSharedState(final SharedStateType sharedStateType, final String extensionName, final Event event) {
        Intrinsics.checkNotNullParameter(sharedStateType, "");
        Intrinsics.checkNotNullParameter(extensionName, "");
        return (SharedStateResolver) getEventHubExecutor().submit(new Callable() { // from class: com.adobe.marketing.mobile.internal.eventhub.EventHub$$ExternalSyntheticLambda13
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return EventHub.createPendingSharedState$lambda$19(this.f$0, sharedStateType, extensionName, event);
            }
        }).get();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SharedStateResolver createPendingSharedState$lambda$19(final EventHub eventHub, final SharedStateType sharedStateType, final String str, Event event) {
        Intrinsics.checkNotNullParameter(eventHub, "");
        Intrinsics.checkNotNullParameter(sharedStateType, "");
        Intrinsics.checkNotNullParameter(str, "");
        SharedStateManager sharedStateManager = eventHub.getSharedStateManager(sharedStateType, str);
        if (sharedStateManager == null) {
            StringBuilder sb = new StringBuilder("Create pending ");
            sb.append(sharedStateType);
            sb.append(" shared state for extension \"");
            sb.append(str);
            sb.append("\" for event ");
            sb.append(event != null ? event.getUniqueIdentifier() : null);
            sb.append(" failed - SharedStateManager is null");
            Log.warning(CoreConstants.LOG_TAG, "EventHub", sb.toString(), new Object[0]);
            return null;
        }
        final int iResolveSharedStateVersion = eventHub.resolveSharedStateVersion(sharedStateManager, event);
        if (!sharedStateManager.setPendingState(iResolveSharedStateVersion)) {
            StringBuilder sb2 = new StringBuilder("Create pending ");
            sb2.append(sharedStateType);
            sb2.append(" shared state for extension \"");
            sb2.append(str);
            sb2.append("\" for event ");
            sb2.append(event != null ? event.getUniqueIdentifier() : null);
            sb2.append(" failed - SharedStateManager failed");
            Log.warning(CoreConstants.LOG_TAG, "EventHub", sb2.toString(), new Object[0]);
            return null;
        }
        StringBuilder sb3 = new StringBuilder("Created pending ");
        sb3.append(sharedStateType);
        sb3.append(" shared state for extension \"");
        sb3.append(str);
        sb3.append("\" with version ");
        sb3.append(iResolveSharedStateVersion);
        Log.debug(CoreConstants.LOG_TAG, "EventHub", sb3.toString(), new Object[0]);
        return new SharedStateResolver() { // from class: com.adobe.marketing.mobile.internal.eventhub.EventHub$$ExternalSyntheticLambda11
            @Override // com.adobe.marketing.mobile.SharedStateResolver
            public final void resolve(Map map) throws ExecutionException, InterruptedException {
                EventHub.createPendingSharedState$lambda$19$lambda$18(this.f$0, sharedStateType, str, iResolveSharedStateVersion, map);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void createPendingSharedState$lambda$19$lambda$18(EventHub eventHub, SharedStateType sharedStateType, String str, int i, Map map) throws ExecutionException, InterruptedException {
        Intrinsics.checkNotNullParameter(eventHub, "");
        Intrinsics.checkNotNullParameter(sharedStateType, "");
        Intrinsics.checkNotNullParameter(str, "");
        eventHub.resolvePendingSharedState(sharedStateType, str, map, i);
    }

    private final void resolvePendingSharedState(final SharedStateType sharedStateType, final String extensionName, Map<String, Object> state, final int version) throws ExecutionException, InterruptedException {
        Map<String, Object> mapImmutableClone;
        try {
            mapImmutableClone = EventDataUtils.immutableClone(state);
        } catch (Exception e) {
            StringBuilder sb = new StringBuilder("Resolving pending ");
            sb.append(sharedStateType);
            sb.append(" shared state for extension \"");
            sb.append(extensionName);
            sb.append("\" and version ");
            sb.append(version);
            sb.append(" with null - Clone failed with exception ");
            sb.append(e);
            Log.warning(CoreConstants.LOG_TAG, "EventHub", sb.toString(), new Object[0]);
            mapImmutableClone = null;
        }
        final Map<String, Object> map = mapImmutableClone;
        getEventHubExecutor().submit(new Callable() { // from class: com.adobe.marketing.mobile.internal.eventhub.EventHub$$ExternalSyntheticLambda10
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return EventHub.resolvePendingSharedState$lambda$21(this.f$0, sharedStateType, extensionName, version, map);
            }
        }).get();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit resolvePendingSharedState$lambda$21(EventHub eventHub, SharedStateType sharedStateType, String str, int i, Map map) {
        Intrinsics.checkNotNullParameter(eventHub, "");
        Intrinsics.checkNotNullParameter(sharedStateType, "");
        Intrinsics.checkNotNullParameter(str, "");
        SharedStateManager sharedStateManager = eventHub.getSharedStateManager(sharedStateType, str);
        if (sharedStateManager == null) {
            StringBuilder sb = new StringBuilder("Resolve pending ");
            sb.append(sharedStateType);
            sb.append(" shared state for extension \"");
            sb.append(str);
            sb.append("\" and version ");
            sb.append(i);
            sb.append(" failed - SharedStateManager is null");
            Log.warning(CoreConstants.LOG_TAG, "EventHub", sb.toString(), new Object[0]);
            return Unit.INSTANCE;
        }
        if (!sharedStateManager.updatePendingState(i, map)) {
            StringBuilder sb2 = new StringBuilder("Resolve pending ");
            sb2.append(sharedStateType);
            sb2.append(" shared state for extension \"");
            sb2.append(str);
            sb2.append("\" and version ");
            sb2.append(i);
            sb2.append(" failed - SharedStateManager failed");
            Log.warning(CoreConstants.LOG_TAG, "EventHub", sb2.toString(), new Object[0]);
            return Unit.INSTANCE;
        }
        StringBuilder sb3 = new StringBuilder("Resolved pending ");
        sb3.append(sharedStateType);
        sb3.append(" shared state for \"");
        sb3.append(str);
        sb3.append("\" and version ");
        sb3.append(i);
        sb3.append(" with data ");
        sb3.append(map != null ? MapExtensionsKt.prettify(map) : null);
        Log.debug(CoreConstants.LOG_TAG, "EventHub", sb3.toString(), new Object[0]);
        eventHub.dispatchSharedStateEvent(sharedStateType, str);
        return Unit.INSTANCE;
    }

    public final SharedStateResult getSharedState(final SharedStateType sharedStateType, final String extensionName, final Event event, final boolean barrier, final SharedStateResolution resolution) {
        Intrinsics.checkNotNullParameter(sharedStateType, "");
        Intrinsics.checkNotNullParameter(extensionName, "");
        Intrinsics.checkNotNullParameter(resolution, "");
        return (SharedStateResult) getEventHubExecutor().submit(new Callable() { // from class: com.adobe.marketing.mobile.internal.eventhub.EventHub$$ExternalSyntheticLambda1
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return EventHub.getSharedState$lambda$24(this.f$0, extensionName, sharedStateType, event, resolution, barrier);
            }
        }).get();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SharedStateResult getSharedState$lambda$24(EventHub eventHub, String str, SharedStateType sharedStateType, Event event, SharedStateResolution sharedStateResolution, boolean z) {
        SharedStateResult sharedStateResultResolve;
        Intrinsics.checkNotNullParameter(eventHub, "");
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(sharedStateType, "");
        Intrinsics.checkNotNullParameter(sharedStateResolution, "");
        ExtensionContainer extensionContainer = eventHub.getExtensionContainer(str);
        if (extensionContainer == null) {
            StringBuilder sb = new StringBuilder("Unable to retrieve ");
            sb.append(sharedStateType);
            sb.append(" shared state for \"");
            sb.append(str);
            sb.append("\". No such extension is registered.");
            Log.debug(CoreConstants.LOG_TAG, "EventHub", sb.toString(), new Object[0]);
            return null;
        }
        SharedStateManager sharedStateManager = eventHub.getSharedStateManager(sharedStateType, str);
        if (sharedStateManager == null) {
            StringBuilder sb2 = new StringBuilder("Unable to retrieve ");
            sb2.append(sharedStateType);
            sb2.append(" shared state for \"");
            sb2.append(str);
            sb2.append("\". SharedStateManager is null");
            Log.warning(CoreConstants.LOG_TAG, "EventHub", sb2.toString(), new Object[0]);
            return null;
        }
        Integer eventNumber = eventHub.getEventNumber(event);
        int iIntValue = eventNumber != null ? eventNumber.intValue() : Integer.MAX_VALUE;
        int i = WhenMappings.$EnumSwitchMapping$0[sharedStateResolution.ordinal()];
        if (i == 1) {
            sharedStateResultResolve = sharedStateManager.resolve(iIntValue);
        } else {
            if (i != 2) {
                throw new NoWhenBranchMatchedException();
            }
            sharedStateResultResolve = sharedStateManager.resolveLastSet(iIntValue);
        }
        Integer eventNumber2 = eventHub.getEventNumber(extensionContainer.getLastProcessedEvent());
        return (z && !(event == null || (eventNumber2 != null ? eventNumber2.intValue() : 0) > iIntValue - 1) && sharedStateResultResolve.getStatus() == SharedStateStatus.SET) ? new SharedStateResult(SharedStateStatus.PENDING, sharedStateResultResolve.getValue()) : sharedStateResultResolve;
    }

    public final boolean clearSharedState(final SharedStateType sharedStateType, final String extensionName) throws ExecutionException, InterruptedException {
        Intrinsics.checkNotNullParameter(sharedStateType, "");
        Intrinsics.checkNotNullParameter(extensionName, "");
        Object obj = getEventHubExecutor().submit(new Callable() { // from class: com.adobe.marketing.mobile.internal.eventhub.EventHub$$ExternalSyntheticLambda4
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return EventHub.clearSharedState$lambda$26(this.f$0, sharedStateType, extensionName);
            }
        }).get();
        Intrinsics.checkNotNullExpressionValue(obj, "");
        return ((Boolean) obj).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean clearSharedState$lambda$26(EventHub eventHub, SharedStateType sharedStateType, String str) {
        Intrinsics.checkNotNullParameter(eventHub, "");
        Intrinsics.checkNotNullParameter(sharedStateType, "");
        Intrinsics.checkNotNullParameter(str, "");
        SharedStateManager sharedStateManager = eventHub.getSharedStateManager(sharedStateType, str);
        if (sharedStateManager == null) {
            StringBuilder sb = new StringBuilder("Clear ");
            sb.append(sharedStateType);
            sb.append(" shared state for extension \"");
            sb.append(str);
            sb.append("\" failed - SharedStateManager is null");
            Log.warning(CoreConstants.LOG_TAG, "EventHub", sb.toString(), new Object[0]);
            return Boolean.FALSE;
        }
        sharedStateManager.clear();
        StringBuilder sb2 = new StringBuilder("Cleared ");
        sb2.append(sharedStateType);
        sb2.append(" shared state for extension \"");
        sb2.append(str);
        sb2.append('\"');
        Log.warning(CoreConstants.LOG_TAG, "EventHub", sb2.toString(), new Object[0]);
        return Boolean.TRUE;
    }

    public final void shutdown() {
        getEventHubExecutor().submit(new Runnable() { // from class: com.adobe.marketing.mobile.internal.eventhub.EventHub$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                EventHub.shutdown$lambda$28(this.f$0);
            }
        });
        getEventHubExecutor().shutdown();
        getScheduledExecutor().shutdown();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void shutdown$lambda$28(EventHub eventHub) {
        Intrinsics.checkNotNullParameter(eventHub, "");
        eventHub.eventDispatcher.shutdown();
        Iterator<Map.Entry<String, ExtensionContainer>> it = eventHub.registeredExtensions.entrySet().iterator();
        while (it.hasNext()) {
            it.next().getValue().shutdown();
        }
        eventHub.registeredExtensions.clear();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Integer getEventNumber(Event event) {
        if (event == null) {
            return null;
        }
        return this.eventNumberMap.get(event.getUniqueIdentifier());
    }

    public final ExtensionContainer getExtensionContainer$core_phoneRelease(Class<? extends Extension> extensionClass) {
        Intrinsics.checkNotNullParameter(extensionClass, "");
        return this.registeredExtensions.get(ExtensionExtKt.getExtensionTypeName(extensionClass));
    }

    private final ExtensionContainer getExtensionContainer(String extensionName) {
        Object next;
        Set<Map.Entry<String, ExtensionContainer>> setEntrySet = this.registeredExtensions.entrySet();
        Intrinsics.checkNotNullExpressionValue(setEntrySet, "");
        Iterator<T> it = setEntrySet.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            String sharedStateName = ((ExtensionContainer) ((Map.Entry) next).getValue()).getSharedStateName();
            if (sharedStateName != null && StringsKt.equals(sharedStateName, extensionName, true)) {
                break;
            }
        }
        Map.Entry entry = (Map.Entry) next;
        if (entry != null) {
            return (ExtensionContainer) entry.getValue();
        }
        return null;
    }

    private final SharedStateManager getSharedStateManager(SharedStateType sharedStateType, String extensionName) {
        SharedStateManager sharedStateManager;
        ExtensionContainer extensionContainer = getExtensionContainer(extensionName);
        if (extensionContainer == null || (sharedStateManager = extensionContainer.getSharedStateManager(sharedStateType)) == null) {
            return null;
        }
        return sharedStateManager;
    }

    private final int resolveSharedStateVersion(SharedStateManager sharedStateManager, Event event) {
        if (event != null) {
            Integer eventNumber = getEventNumber(event);
            if (eventNumber != null) {
                return eventNumber.intValue();
            }
        } else if (!sharedStateManager.isEmpty()) {
            return this.lastEventNumber.incrementAndGet();
        }
        return 0;
    }

    private final void dispatchSharedStateEvent(SharedStateType sharedStateType, String extensionName) {
        Event eventBuild = new Event.Builder(sharedStateType == SharedStateType.STANDARD ? EventHubConstants.STATE_CHANGE : EventHubConstants.XDM_STATE_CHANGE, EventType.HUB, EventSource.SHARED_STATE).setEventData(MapsKt.mapOf(TuplesKt.to("stateowner", extensionName))).build();
        Intrinsics.checkNotNullExpressionValue(eventBuild, "");
        dispatchInternal(eventBuild);
    }

    private final void shareEventHubSharedState() {
        if (this.hubStarted) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Collection<ExtensionContainer> collectionValues = this.registeredExtensions.values();
            Intrinsics.checkNotNullExpressionValue(collectionValues, "");
            for (ExtensionContainer extensionContainer : collectionValues) {
                String sharedStateName = extensionContainer.getSharedStateName();
                if (sharedStateName != null && !Intrinsics.areEqual(sharedStateName, EventHubConstants.NAME)) {
                    Map mapMutableMapOf = MapsKt.mutableMapOf(TuplesKt.to(EventHubConstants.EventDataKeys.FRIENDLY_NAME, extensionContainer.getFriendlyName()), TuplesKt.to(EventHubConstants.EventDataKeys.VERSION, extensionContainer.getVersion()));
                    Map<String, String> metadata = extensionContainer.getMetadata();
                    if (metadata != null) {
                        mapMutableMapOf.put("metadata", metadata);
                    }
                    linkedHashMap.put(sharedStateName, mapMutableMapOf);
                }
            }
            createSharedStateInternal(SharedStateType.STANDARD, EventHubConstants.NAME, EventDataUtils.immutableClone(MapsKt.mapOf(TuplesKt.to(EventHubConstants.EventDataKeys.VERSION, "3.6.0"), TuplesKt.to(EventHubConstants.EventDataKeys.WRAPPER, MapsKt.mapOf(TuplesKt.to("type", this._wrapperType.getWrapperTag()), TuplesKt.to(EventHubConstants.EventDataKeys.FRIENDLY_NAME, this._wrapperType.getFriendlyName()))), TuplesKt.to(EventHubConstants.EventDataKeys.EXTENSIONS, linkedHashMap))), null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void executeCompletionHandler(final Runnable runnable) {
        getScheduledExecutor().submit(new Runnable() { // from class: com.adobe.marketing.mobile.internal.eventhub.EventHub$$ExternalSyntheticLambda19
            @Override // java.lang.Runnable
            public final void run() {
                EventHub.executeCompletionHandler$lambda$34(runnable);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void executeCompletionHandler$lambda$34(Runnable runnable) {
        Intrinsics.checkNotNullParameter(runnable, "");
        try {
            runnable.run();
        } catch (Exception e) {
            StringBuilder sb = new StringBuilder("Exception thrown from callback - ");
            sb.append(e);
            Log.debug(CoreConstants.LOG_TAG, "EventHub", sb.toString(), new Object[0]);
        }
    }

    public final void setEventHistory(EventHistory eventHistory) {
        this.eventHistory = eventHistory;
    }

    public final void registerExtensions(Set<? extends Class<? extends Extension>> set) {
        Intrinsics.checkNotNullParameter(set, "");
        registerExtensions$default(this, set, null, 2, null);
    }

    public final void registerExtension(Class<? extends Extension> cls) {
        Intrinsics.checkNotNullParameter(cls, "");
        registerExtension$default(this, cls, null, 2, null);
    }

    public final ConcurrentLinkedQueue<ResponseListenerContainer> getResponseEventListeners$core_phoneRelease() {
        return this.responseEventListeners;
    }

    public final EventHistory getEventHistory() {
        return this.eventHistory;
    }

    /* JADX INFO: loaded from: classes4.dex */
    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[SharedStateResolution.values().length];
            try {
                iArr[SharedStateResolution.ANY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[SharedStateResolution.LAST_SET.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }
}

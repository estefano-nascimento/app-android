package com.adobe.marketing.mobile;

import android.app.Application;
import android.os.Build;
import android.os.UserManager;
import androidx.view.DefaultLifecycleObserver;
import androidx.view.LifecycleOwner;
import androidx.view.ProcessLifecycleOwner;
import com.adobe.marketing.mobile.ConfigType;
import com.adobe.marketing.mobile.internal.CoreConstants;
import com.adobe.marketing.mobile.internal.configuration.ConfigurationExtension;
import com.adobe.marketing.mobile.internal.eventhub.EventHub;
import com.adobe.marketing.mobile.internal.eventhub.EventHubConstants;
import com.adobe.marketing.mobile.internal.migration.V4Migrator;
import com.adobe.marketing.mobile.internal.migration.V5LegacyCleaner;
import com.adobe.marketing.mobile.services.Log;
import com.adobe.marketing.mobile.services.ServiceProvider;
import com.adobe.marketing.mobile.services.internal.context.App;
import com.appsamurai.storyly.exoplayer2.common.util.MimeTypes;
import java.util.Date;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineExceptionHandler;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000 32\u00020\u0001:\u00013B;\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J+\u0010\u0018\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u00142\f\u0010\u0017\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0016¢\u0006\u0004\b\u0018\u0010\u0019J5\u0010\u001e\u001a\u00020\u00102\u0018\u0010\u001d\u001a\u0014\u0012\u000e\u0012\f\u0012\u0006\b\u0001\u0012\u00020\u001c\u0018\u00010\u001b\u0018\u00010\u001a2\f\u0010\u0017\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\r\u0010 \u001a\u00020\u0010¢\u0006\u0004\b \u0010\u0012J\u0015\u0010!\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u000b¢\u0006\u0004\b!\u0010\"R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010#R\u0014\u0010%\u001a\u00020$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R \u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u0018\u0010*\u001a\u0004\u0018\u00010)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010+R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010,R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010-R\u0014\u0010/\u001a\u00020.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u00101R\u0014\u00102\u001a\u00020$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u0010&"}, d2 = {"Lcom/adobe/marketing/mobile/MobileCoreInitializer;", "", "Lkotlinx/coroutines/CoroutineScope;", "scope", "Lkotlinx/coroutines/CoroutineDispatcher;", "mainDispatcher", "Landroidx/lifecycle/LifecycleOwner;", "lifecycleOwner", "Lcom/adobe/marketing/mobile/ExtensionDiscovery;", "extensionDiscovery", "Lkotlin/Function1;", "Landroid/app/Application;", "", "isUserUnlocked", "<init>", "(Lkotlinx/coroutines/CoroutineScope;Lkotlinx/coroutines/CoroutineDispatcher;Landroidx/lifecycle/LifecycleOwner;Lcom/adobe/marketing/mobile/ExtensionDiscovery;Lkotlin/jvm/functions/Function1;)V", "", "handleAndroid8BugWorkaround", "()V", MimeTypes.BASE_TYPE_APPLICATION, "Lcom/adobe/marketing/mobile/InitOptions;", "initOptions", "Lcom/adobe/marketing/mobile/AdobeCallback;", "completionCallback", "initialize", "(Landroid/app/Application;Lcom/adobe/marketing/mobile/InitOptions;Lcom/adobe/marketing/mobile/AdobeCallback;)V", "", "Ljava/lang/Class;", "Lcom/adobe/marketing/mobile/Extension;", EventHubConstants.EventDataKeys.EXTENSIONS, "registerExtensions", "(Ljava/util/List;Lcom/adobe/marketing/mobile/AdobeCallback;)V", "reset", "setApplication", "(Landroid/app/Application;)V", "Lcom/adobe/marketing/mobile/ExtensionDiscovery;", "Ljava/util/concurrent/atomic/AtomicBoolean;", "initializeCalled", "Ljava/util/concurrent/atomic/AtomicBoolean;", "isUserUnlocked$1", "Lkotlin/jvm/functions/Function1;", "Landroidx/lifecycle/DefaultLifecycleObserver;", "lifecycleObserver", "Landroidx/lifecycle/DefaultLifecycleObserver;", "Landroidx/lifecycle/LifecycleOwner;", "Lkotlinx/coroutines/CoroutineDispatcher;", "Lkotlinx/coroutines/sync/Mutex;", "mutex", "Lkotlinx/coroutines/sync/Mutex;", "Lkotlinx/coroutines/CoroutineScope;", "setApplicationCalled", "Companion"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class MobileCoreInitializer {
    public static MobileCoreInitializer INSTANCE = null;
    public static final String LOG_TAG = "MobileCoreInitializer";
    private static final CoroutineExceptionHandler exceptionHandler;
    private static final Function1<Application, Boolean> isUserUnlocked;
    private final ExtensionDiscovery extensionDiscovery;
    private final AtomicBoolean initializeCalled;

    /* JADX INFO: renamed from: isUserUnlocked$1, reason: from kotlin metadata */
    private final Function1<Application, Boolean> isUserUnlocked;
    private DefaultLifecycleObserver lifecycleObserver;
    private final LifecycleOwner lifecycleOwner;
    private final CoroutineDispatcher mainDispatcher;
    private final Mutex mutex;
    private final CoroutineScope scope;
    private final AtomicBoolean setApplicationCalled;

    /* JADX WARN: Multi-variable type inference failed */
    public MobileCoreInitializer(CoroutineScope coroutineScope, CoroutineDispatcher coroutineDispatcher, LifecycleOwner lifecycleOwner, ExtensionDiscovery extensionDiscovery, Function1<? super Application, Boolean> function1) {
        Intrinsics.checkNotNullParameter(coroutineScope, "");
        Intrinsics.checkNotNullParameter(coroutineDispatcher, "");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "");
        Intrinsics.checkNotNullParameter(extensionDiscovery, "");
        Intrinsics.checkNotNullParameter(function1, "");
        this.scope = coroutineScope;
        this.mainDispatcher = coroutineDispatcher;
        this.lifecycleOwner = lifecycleOwner;
        this.extensionDiscovery = extensionDiscovery;
        this.isUserUnlocked = function1;
        this.setApplicationCalled = new AtomicBoolean(false);
        this.initializeCalled = new AtomicBoolean(false);
        this.mutex = MutexKt.IsEnabledMessageCompanion();
    }

    public final void initialize(Application application, InitOptions initOptions, AdobeCallback<?> completionCallback) {
        Intrinsics.checkNotNullParameter(application, "");
        Intrinsics.checkNotNullParameter(initOptions, "");
        if (this.initializeCalled.getAndSet(true)) {
            Log.debug(CoreConstants.LOG_TAG, LOG_TAG, "initialize failed - ignoring as it was already called.", new Object[0]);
            return;
        }
        setApplication(application);
        ConfigType config = initOptions.getConfig();
        if (config instanceof ConfigType.AppID) {
            MobileCore.configureWithAppID(((ConfigType.AppID) config).getAppID());
        } else if (config instanceof ConfigType.FileInPath) {
            MobileCore.configureWithFileInPath(((ConfigType.FileInPath) config).getFilePath());
        } else if (config instanceof ConfigType.FileInAssets) {
            MobileCore.configureWithFileInAssets(((ConfigType.FileInAssets) config).getFilePath());
        }
        if (initOptions.getLifecycleAutomaticTrackingEnabled()) {
            BuildersKt__Builders_commonKt.ColorUtilsCompanion$default(this.scope, this.mainDispatcher, null, new AnonymousClass1(initOptions, null), 2, null);
        }
        BuildersKt__Builders_commonKt.ColorUtilsCompanion$default(this.scope, null, null, new AnonymousClass2(application, completionCallback, null), 3, null);
    }

    /* JADX INFO: renamed from: com.adobe.marketing.mobile.MobileCoreInitializer$initialize$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 5, 1})
    @DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "MobileCoreInitializer.kt", FlutterError = "com.adobe.marketing.mobile.MobileCoreInitializer$initialize$1", IsEnabledMessage = {}, IsEnabledMessageCompanion = {}, ToggleMessage = {}, ToggleMessageCompanion = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ InitOptions $initOptions;
        int label;

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                MobileCoreInitializer mobileCoreInitializer = MobileCoreInitializer.this;
                LifecycleTracker lifecycleTracker = new LifecycleTracker(this.$initOptions.getLifecycleAdditionalContextData());
                MobileCoreInitializer.this.lifecycleOwner.getLifecycle().addObserver(lifecycleTracker);
                mobileCoreInitializer.lifecycleObserver = lifecycleTracker;
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MobileCoreInitializer.this.new AnonymousClass1(this.$initOptions, continuation);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(InitOptions initOptions, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$initOptions = initOptions;
        }
    }

    /* JADX INFO: renamed from: com.adobe.marketing.mobile.MobileCoreInitializer$initialize$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 5, 1})
    @DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "MobileCoreInitializer.kt", FlutterError = "com.adobe.marketing.mobile.MobileCoreInitializer$initialize$2", IsEnabledMessage = {}, IsEnabledMessageCompanion = {}, ToggleMessage = {}, ToggleMessageCompanion = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Application $application;
        final /* synthetic */ AdobeCallback<?> $completionCallback;
        int label;

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                MobileCoreInitializer.this.registerExtensions(MobileCoreInitializer.this.extensionDiscovery.getExtensions(this.$application), this.$completionCallback);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MobileCoreInitializer.this.new AnonymousClass2(this.$application, this.$completionCallback, continuation);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(Application application, AdobeCallback<?> adobeCallback, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$application = application;
            this.$completionCallback = adobeCallback;
        }
    }

    private final void handleAndroid8BugWorkaround() {
        if (Build.VERSION.SDK_INT == 26 || Build.VERSION.SDK_INT == 27) {
            try {
                new Date();
            } catch (AssertionError | Exception unused) {
            }
        }
    }

    public final void setApplication(Application application) {
        Intrinsics.checkNotNullParameter(application, "");
        if (!this.isUserUnlocked.invoke(application).booleanValue()) {
            Log.error(CoreConstants.LOG_TAG, LOG_TAG, "setApplication failed - device is in direct boot mode, SDK will not be initialized.", new Object[0]);
            return;
        }
        handleAndroid8BugWorkaround();
        if (this.setApplicationCalled.getAndSet(true)) {
            Log.debug(CoreConstants.LOG_TAG, LOG_TAG, "setApplication failed - ignoring as setApplication was already called.", new Object[0]);
            return;
        }
        ServiceProvider.getInstance().getAppContextService().setApplication(application);
        App.INSTANCE.registerActivityLifecycleCallbacks(new LaunchInfoCollector());
        BuildersKt__Builders_commonKt.ColorUtilsCompanion$default(this.scope, null, null, new C03471(null), 3, null);
    }

    /* JADX INFO: renamed from: com.adobe.marketing.mobile.MobileCoreInitializer$setApplication$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 5, 1})
    @DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "MobileCoreInitializer.kt", FlutterError = "com.adobe.marketing.mobile.MobileCoreInitializer$setApplication$1", IsEnabledMessage = {0}, IsEnabledMessageCompanion = {252}, ToggleMessage = {"L$0"}, ToggleMessageCompanion = {"$this$withLock_u24default$iv"})
    static final class C03471 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        Object L$0;
        int label;

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Mutex mutex;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Mutex mutex2 = MobileCoreInitializer.this.mutex;
                this.L$0 = mutex2;
                this.label = 1;
                if (mutex2.ColorUtils(null, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                mutex = mutex2;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                mutex = (Mutex) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            try {
                try {
                    new V4Migrator().migrate();
                } catch (Exception e) {
                    StringBuilder sb = new StringBuilder("Migration from V4 SDK failed with error - ");
                    sb.append(e.getLocalizedMessage());
                    Log.error(CoreConstants.LOG_TAG, MobileCoreInitializer.LOG_TAG, sb.toString(), new Object[0]);
                }
                try {
                    V5LegacyCleaner.INSTANCE.cleanup();
                } catch (Exception e2) {
                    StringBuilder sb2 = new StringBuilder("Unable to clean the V5 legacy data due to an error - ");
                    sb2.append(e2.getLocalizedMessage());
                    Log.error(CoreConstants.LOG_TAG, MobileCoreInitializer.LOG_TAG, sb2.toString(), new Object[0]);
                }
                EventHub.INSTANCE.getShared().initializeEventHistory();
                Unit unit = Unit.INSTANCE;
                mutex.ColorUtils(null);
                return Unit.INSTANCE;
            } catch (Throwable th) {
                mutex.ColorUtils(null);
                throw th;
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C03471) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MobileCoreInitializer.this.new C03471(continuation);
        }

        C03471(Continuation<? super C03471> continuation) {
            super(2, continuation);
        }
    }

    public final void registerExtensions(List<? extends Class<? extends Extension>> extensions, AdobeCallback<?> completionCallback) {
        List listFilterNotNull;
        if (!this.setApplicationCalled.get()) {
            Log.error(CoreConstants.LOG_TAG, LOG_TAG, "Failed to registerExtensions - setApplication not called", new Object[0]);
            return;
        }
        Set setMutableSetOf = SetsKt.mutableSetOf(ConfigurationExtension.class);
        if (extensions != null && (listFilterNotNull = CollectionsKt.filterNotNull(extensions)) != null) {
            setMutableSetOf.addAll(listFilterNotNull);
        }
        BuildersKt__Builders_commonKt.ColorUtilsCompanion$default(this.scope, null, null, new C03462(setMutableSetOf, completionCallback, null), 3, null);
    }

    /* JADX INFO: renamed from: com.adobe.marketing.mobile.MobileCoreInitializer$registerExtensions$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 5, 1})
    @DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "MobileCoreInitializer.kt", FlutterError = "com.adobe.marketing.mobile.MobileCoreInitializer$registerExtensions$2", IsEnabledMessage = {0}, IsEnabledMessageCompanion = {252}, ToggleMessage = {"L$0"}, ToggleMessageCompanion = {"$this$withLock_u24default$iv"})
    static final class C03462 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ AdobeCallback<?> $completionCallback;
        final /* synthetic */ Set<Class<? extends Extension>> $extensionsToRegister;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Set<Class<? extends Extension>> set;
            Mutex mutex;
            final AdobeCallback<?> adobeCallback;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Mutex mutex2 = MobileCoreInitializer.this.mutex;
                set = this.$extensionsToRegister;
                AdobeCallback<?> adobeCallback2 = this.$completionCallback;
                this.L$0 = mutex2;
                this.L$1 = set;
                this.L$2 = adobeCallback2;
                this.label = 1;
                if (mutex2.ColorUtils(null, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                mutex = mutex2;
                adobeCallback = adobeCallback2;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                adobeCallback = (AdobeCallback) this.L$2;
                set = (Set) this.L$1;
                mutex = (Mutex) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            try {
                EventHub.INSTANCE.getShared().registerExtensions(set, new Function0<Unit>() { // from class: com.adobe.marketing.mobile.MobileCoreInitializer$registerExtensions$2$1$1
                    @Override // kotlin.jvm.functions.Function0
                    public final /* bridge */ /* synthetic */ Unit invoke() {
                        invoke2();
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2() {
                        AdobeCallback<?> adobeCallback3 = adobeCallback;
                        if (adobeCallback3 != null) {
                            adobeCallback3.call(null);
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }
                });
                Unit unit = Unit.INSTANCE;
                mutex.ColorUtils(null);
                return Unit.INSTANCE;
            } catch (Throwable th) {
                mutex.ColorUtils(null);
                throw th;
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C03462) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MobileCoreInitializer.this.new C03462(this.$extensionsToRegister, this.$completionCallback, continuation);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C03462(Set<Class<? extends Extension>> set, AdobeCallback<?> adobeCallback, Continuation<? super C03462> continuation) {
            super(2, continuation);
            this.$extensionsToRegister = set;
            this.$completionCallback = adobeCallback;
        }
    }

    public final void reset() {
        DefaultLifecycleObserver defaultLifecycleObserver = this.lifecycleObserver;
        if (defaultLifecycleObserver != null) {
            BuildersKt__Builders_commonKt.ColorUtilsCompanion$default(this.scope, this.mainDispatcher, null, new MobileCoreInitializer$reset$1$1(this, defaultLifecycleObserver, null), 2, null);
        }
        this.setApplicationCalled.set(false);
        this.initializeCalled.set(false);
    }

    static {
        MobileCoreInitializer$special$$inlined$CoroutineExceptionHandler$1 mobileCoreInitializer$special$$inlined$CoroutineExceptionHandler$1 = new MobileCoreInitializer$special$$inlined$CoroutineExceptionHandler$1(CoroutineExceptionHandler.INSTANCE);
        exceptionHandler = mobileCoreInitializer$special$$inlined$CoroutineExceptionHandler$1;
        MobileCoreInitializer$Companion$isUserUnlocked$1 mobileCoreInitializer$Companion$isUserUnlocked$1 = new Function1<Application, Boolean>() { // from class: com.adobe.marketing.mobile.MobileCoreInitializer$Companion$isUserUnlocked$1
            @Override // kotlin.jvm.functions.Function1
            public final Boolean invoke(Application application) {
                Intrinsics.checkNotNullParameter(application, "");
                boolean zIsUserUnlocked = true;
                if (Build.VERSION.SDK_INT >= 24) {
                    Object systemService = application.getSystemService("user");
                    UserManager userManager = systemService instanceof UserManager ? (UserManager) systemService : null;
                    if (userManager != null) {
                        zIsUserUnlocked = userManager.isUserUnlocked();
                    }
                }
                return Boolean.valueOf(zIsUserUnlocked);
            }
        };
        isUserUnlocked = mobileCoreInitializer$Companion$isUserUnlocked$1;
        INSTANCE = new MobileCoreInitializer(CoroutineScopeKt.IsEnabledMessage(Dispatchers.IsEnabledMessageCompanion().plus(SupervisorKt.IsEnabledMessage()).plus(mobileCoreInitializer$special$$inlined$CoroutineExceptionHandler$1)), Dispatchers.FlutterError().IsEnabledMessageCompanion(), ProcessLifecycleOwner.INSTANCE.get(), new ExtensionDiscovery(), mobileCoreInitializer$Companion$isUserUnlocked$1);
    }
}

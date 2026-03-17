package com.adobe.marketing.mobile.services.ui.common;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.view.ContextThemeWrapper;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.ui.platform.ComposeView;
import com.adobe.marketing.mobile.core.R;
import com.adobe.marketing.mobile.internal.util.ActivityCompatOwnerUtils;
import com.adobe.marketing.mobile.services.Log;
import com.adobe.marketing.mobile.services.ServiceConstants;
import com.adobe.marketing.mobile.services.ui.AlreadyDismissed;
import com.adobe.marketing.mobile.services.ui.AlreadyHidden;
import com.adobe.marketing.mobile.services.ui.AlreadyShown;
import com.adobe.marketing.mobile.services.ui.ConflictingPresentation;
import com.adobe.marketing.mobile.services.ui.NoActivityToDetachFrom;
import com.adobe.marketing.mobile.services.ui.NoAttachableActivity;
import com.adobe.marketing.mobile.services.ui.Presentable;
import com.adobe.marketing.mobile.services.ui.Presentation;
import com.adobe.marketing.mobile.services.ui.PresentationDelegate;
import com.adobe.marketing.mobile.services.ui.PresentationUtilityProvider;
import com.adobe.marketing.mobile.services.ui.SuppressedByAppDeveloper;
import com.adobe.marketing.mobile.services.ui.common.AppLifecycleProvider;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.Random;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u008e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000e\b \u0018\u0000 N*\u000e\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u00028\u00000\u00012\b\u0012\u0004\u0012\u00028\u00000\u00032\u00020\u0004:\u0001NB9\b\u0016\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fBQ\b\u0010\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u000e\u0010\u0016J\u0017\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u001d\u0010\u001e\u001a\u00020\u00192\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00190\u001cH\u0014¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010!\u001a\u00020\u00192\u0006\u0010 \u001a\u00020\u0017H\u0002¢\u0006\u0004\b!\u0010\u001bJ\u000f\u0010\"\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\"\u0010#J\u0017\u0010\"\u001a\u00020\u00192\u0006\u0010$\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\"\u0010\u001bJ\u000f\u0010&\u001a\u00020%H&¢\u0006\u0004\b&\u0010'J\u0017\u0010+\u001a\u00020*2\u0006\u0010)\u001a\u00020(H&¢\u0006\u0004\b+\u0010,J\u000f\u0010.\u001a\u00020-H\u0016¢\u0006\u0004\b.\u0010/J\u0017\u00101\u001a\u00020(2\u0006\u00100\u001a\u00020(H\u0000¢\u0006\u0004\b1\u00102J!\u00105\u001a\u00020%2\u0010\u00104\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u000103H&¢\u0006\u0004\b5\u00106J\u000f\u00107\u001a\u00020\u0019H\u0016¢\u0006\u0004\b7\u0010#J\u0017\u00108\u001a\u00020\u00192\u0006\u0010$\u001a\u00020\u0017H\u0016¢\u0006\u0004\b8\u0010\u001bJ\u0017\u00109\u001a\u00020\u00192\u0006\u0010$\u001a\u00020\u0017H\u0016¢\u0006\u0004\b9\u0010\u001bJ\u000f\u0010:\u001a\u00020\u0019H\u0016¢\u0006\u0004\b:\u0010#J\u0017\u0010:\u001a\u00020\u00192\u0006\u0010$\u001a\u00020\u0017H\u0002¢\u0006\u0004\b:\u0010\u001bR\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010;R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010<R\u001e\u0010>\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00170=8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u0010?R \u0010A\u001a\u00020@8\u0001X\u0080\u0004¢\u0006\u0012\n\u0004\bA\u0010B\u0012\u0004\bE\u0010#\u001a\u0004\bC\u0010DR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\r\u0010FR\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00018\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010GR\u0016\u0010\t\u001a\u0004\u0018\u00010\b8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\t\u0010HR\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010IR\u001a\u0010\u0011\u001a\u00020\u00108\u0005X\u0085\u0004¢\u0006\f\n\u0004\b\u0011\u0010J\u001a\u0004\bK\u0010LR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010M"}, d2 = {"Lcom/adobe/marketing/mobile/services/ui/common/AEPPresentable;", "Lcom/adobe/marketing/mobile/services/ui/Presentation;", "T", "Lcom/adobe/marketing/mobile/services/ui/Presentable;", "Lcom/adobe/marketing/mobile/services/ui/common/AppLifecycleProvider$AppLifecycleListener;", "presentation", "Lcom/adobe/marketing/mobile/services/ui/PresentationUtilityProvider;", "presentationUtilityProvider", "Lcom/adobe/marketing/mobile/services/ui/PresentationDelegate;", "presentationDelegate", "Lcom/adobe/marketing/mobile/services/ui/common/AppLifecycleProvider;", "appLifecycleProvider", "Lkotlinx/coroutines/CoroutineScope;", "mainScope", "<init>", "(Lcom/adobe/marketing/mobile/services/ui/Presentation;Lcom/adobe/marketing/mobile/services/ui/PresentationUtilityProvider;Lcom/adobe/marketing/mobile/services/ui/PresentationDelegate;Lcom/adobe/marketing/mobile/services/ui/common/AppLifecycleProvider;Lkotlinx/coroutines/CoroutineScope;)V", "Lcom/adobe/marketing/mobile/services/ui/common/PresentationStateManager;", "presentationStateManager", "Lcom/adobe/marketing/mobile/internal/util/ActivityCompatOwnerUtils;", "activityCompatOwnerUtils", "Lcom/adobe/marketing/mobile/services/ui/common/PresentationObserver;", "presentationObserver", "(Lcom/adobe/marketing/mobile/services/ui/Presentation;Lcom/adobe/marketing/mobile/services/ui/PresentationUtilityProvider;Lcom/adobe/marketing/mobile/services/ui/PresentationDelegate;Lcom/adobe/marketing/mobile/services/ui/common/AppLifecycleProvider;Lcom/adobe/marketing/mobile/services/ui/common/PresentationStateManager;Lcom/adobe/marketing/mobile/internal/util/ActivityCompatOwnerUtils;Lkotlinx/coroutines/CoroutineScope;Lcom/adobe/marketing/mobile/services/ui/common/PresentationObserver;)V", "Landroid/app/Activity;", "activityToAttach", "", "attach", "(Landroid/app/Activity;)V", "Lkotlin/Function0;", "onAnimationComplete", "awaitExitAnimation", "(Lkotlin/jvm/functions/Function0;)V", "activityToDetach", "detach", "dismiss", "()V", "activity", "", "gateDisplay", "()Z", "Landroid/content/Context;", "activityContext", "Landroidx/compose/ui/platform/ComposeView;", "getContent", "(Landroid/content/Context;)Landroidx/compose/ui/platform/ComposeView;", "Lcom/adobe/marketing/mobile/services/ui/Presentable$State;", "getState", "()Lcom/adobe/marketing/mobile/services/ui/Presentable$State;", "context", "getThemedContext$core_phoneRelease", "(Landroid/content/Context;)Landroid/content/Context;", "", "visiblePresentations", "hasConflicts", "(Ljava/util/List;)Z", "hide", "onActivityDestroyed", "onActivityResumed", "show", "Lcom/adobe/marketing/mobile/internal/util/ActivityCompatOwnerUtils;", "Lcom/adobe/marketing/mobile/services/ui/common/AppLifecycleProvider;", "Ljava/lang/ref/WeakReference;", "attachmentHandle", "Ljava/lang/ref/WeakReference;", "", "contentIdentifier", "I", "getContentIdentifier$core_phoneRelease", "()I", "getContentIdentifier$core_phoneRelease$annotations", "Lkotlinx/coroutines/CoroutineScope;", "Lcom/adobe/marketing/mobile/services/ui/Presentation;", "Lcom/adobe/marketing/mobile/services/ui/PresentationDelegate;", "Lcom/adobe/marketing/mobile/services/ui/common/PresentationObserver;", "Lcom/adobe/marketing/mobile/services/ui/common/PresentationStateManager;", "getPresentationStateManager", "()Lcom/adobe/marketing/mobile/services/ui/common/PresentationStateManager;", "Lcom/adobe/marketing/mobile/services/ui/PresentationUtilityProvider;", "Companion"}, k = 1, mv = {1, 5, 1}, xi = 48)
public abstract class AEPPresentable<T extends Presentation<T>> implements Presentable<T>, AppLifecycleProvider.AppLifecycleListener {
    private static final String LOG_SOURCE = "AEPPresentable";
    private final ActivityCompatOwnerUtils activityCompatOwnerUtils;
    private final AppLifecycleProvider appLifecycleProvider;
    private WeakReference<Activity> attachmentHandle;
    private final int contentIdentifier;
    private final CoroutineScope mainScope;
    private final Presentation<T> presentation;
    private final PresentationDelegate presentationDelegate;
    private final PresentationObserver presentationObserver;
    private final PresentationStateManager presentationStateManager;
    private final PresentationUtilityProvider presentationUtilityProvider;

    public static /* synthetic */ void getContentIdentifier$core_phoneRelease$annotations() {
    }

    public abstract boolean gateDisplay();

    public abstract ComposeView getContent(Context activityContext);

    public abstract boolean hasConflicts(List<? extends Presentation<?>> visiblePresentations);

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AEPPresentable(Presentation<T> presentation, PresentationUtilityProvider presentationUtilityProvider, PresentationDelegate presentationDelegate, AppLifecycleProvider appLifecycleProvider, CoroutineScope coroutineScope) {
        this(presentation, presentationUtilityProvider, presentationDelegate, appLifecycleProvider, new PresentationStateManager(), new ActivityCompatOwnerUtils(), coroutineScope, PresentationObserver.INSTANCE.getINSTANCE$core_phoneRelease());
        Intrinsics.checkNotNullParameter(presentation, "");
        Intrinsics.checkNotNullParameter(presentationUtilityProvider, "");
        Intrinsics.checkNotNullParameter(appLifecycleProvider, "");
        Intrinsics.checkNotNullParameter(coroutineScope, "");
    }

    public AEPPresentable(Presentation<T> presentation, PresentationUtilityProvider presentationUtilityProvider, PresentationDelegate presentationDelegate, AppLifecycleProvider appLifecycleProvider, PresentationStateManager presentationStateManager, ActivityCompatOwnerUtils activityCompatOwnerUtils, CoroutineScope coroutineScope, PresentationObserver presentationObserver) {
        Intrinsics.checkNotNullParameter(presentation, "");
        Intrinsics.checkNotNullParameter(presentationUtilityProvider, "");
        Intrinsics.checkNotNullParameter(appLifecycleProvider, "");
        Intrinsics.checkNotNullParameter(presentationStateManager, "");
        Intrinsics.checkNotNullParameter(activityCompatOwnerUtils, "");
        Intrinsics.checkNotNullParameter(coroutineScope, "");
        Intrinsics.checkNotNullParameter(presentationObserver, "");
        this.contentIdentifier = new Random().nextInt();
        this.attachmentHandle = new WeakReference<>(null);
        this.presentation = presentation;
        this.presentationUtilityProvider = presentationUtilityProvider;
        this.presentationDelegate = presentationDelegate;
        this.appLifecycleProvider = appLifecycleProvider;
        this.presentationStateManager = presentationStateManager;
        this.activityCompatOwnerUtils = activityCompatOwnerUtils;
        this.mainScope = coroutineScope;
        this.presentationObserver = presentationObserver;
    }

    /* JADX INFO: renamed from: com.adobe.marketing.mobile.services.ui.common.AEPPresentable$show$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0004\u001a\u00020\u0003\"\u000e\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u0000*\u00020\u0002H\u008a@"}, d2 = {"Lcom/adobe/marketing/mobile/services/ui/Presentation;", "T", "Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 5, 1})
    @DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "AEPPresentable.kt", FlutterError = "com.adobe.marketing.mobile.services.ui.common.AEPPresentable$show$1", IsEnabledMessage = {}, IsEnabledMessageCompanion = {}, ToggleMessage = {}, ToggleMessageCompanion = {})
    static final class C03591 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ AEPPresentable<T> this$0;

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            PresentationDelegate presentationDelegate;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                if (this.this$0.getState() != Presentable.State.VISIBLE) {
                    Activity currentActivity = ((AEPPresentable) this.this$0).presentationUtilityProvider.getCurrentActivity();
                    if (currentActivity != null) {
                        AEPPresentable<T> aEPPresentable = this.this$0;
                        if (aEPPresentable.hasConflicts(((AEPPresentable) aEPPresentable).presentationObserver.getVisiblePresentations$core_phoneRelease())) {
                            Log.debug(ServiceConstants.LOG_TAG, AEPPresentable.LOG_SOURCE, "Presentable has conflicts with other visible presentations. Ignoring show request.", new Object[0]);
                            ((AEPPresentable) this.this$0).presentation.getListener().onError(this.this$0, ConflictingPresentation.INSTANCE);
                            return Unit.INSTANCE;
                        }
                        if (!this.this$0.gateDisplay() || (presentationDelegate = ((AEPPresentable) this.this$0).presentationDelegate) == null || presentationDelegate.canShow(this.this$0)) {
                            this.this$0.show(currentActivity);
                            ((AEPPresentable) this.this$0).appLifecycleProvider.registerListener$core_phoneRelease(this.this$0);
                            ((AEPPresentable) this.this$0).presentation.getListener().onShow(this.this$0);
                            PresentationDelegate presentationDelegate2 = ((AEPPresentable) this.this$0).presentationDelegate;
                            if (presentationDelegate2 != null) {
                                presentationDelegate2.onShow(this.this$0);
                            }
                            ((AEPPresentable) this.this$0).presentationObserver.onPresentationVisible$core_phoneRelease(this.this$0.getPresentation());
                            return Unit.INSTANCE;
                        }
                        Log.debug(ServiceConstants.LOG_TAG, AEPPresentable.LOG_SOURCE, "Presentable couldn't be displayed, PresentationDelegate#canShow states the presentable should not be displayed.", new Object[0]);
                        ((AEPPresentable) this.this$0).presentation.getListener().onError(this.this$0, SuppressedByAppDeveloper.INSTANCE);
                        return Unit.INSTANCE;
                    }
                    Log.debug(ServiceConstants.LOG_TAG, AEPPresentable.LOG_SOURCE, "Current activity is null. Cannot show presentable.", new Object[0]);
                    ((AEPPresentable) this.this$0).presentation.getListener().onError(this.this$0, NoAttachableActivity.INSTANCE);
                    return Unit.INSTANCE;
                }
                Log.debug(ServiceConstants.LOG_TAG, AEPPresentable.LOG_SOURCE, "Presentable is already shown. Ignoring show request.", new Object[0]);
                ((AEPPresentable) this.this$0).presentation.getListener().onError(this.this$0, AlreadyShown.INSTANCE);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C03591) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C03591(this.this$0, continuation);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C03591(AEPPresentable<T> aEPPresentable, Continuation<? super C03591> continuation) {
            super(2, continuation);
            this.this$0 = aEPPresentable;
        }
    }

    @Override // com.adobe.marketing.mobile.services.ui.Presentable
    public void show() {
        BuildersKt__Builders_commonKt.ColorUtilsCompanion$default(this.mainScope, null, null, new C03591(this, null), 3, null);
    }

    /* JADX INFO: renamed from: com.adobe.marketing.mobile.services.ui.common.AEPPresentable$dismiss$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0004\u001a\u00020\u0003\"\u000e\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u0000*\u00020\u0002H\u008a@"}, d2 = {"Lcom/adobe/marketing/mobile/services/ui/Presentation;", "T", "Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 5, 1})
    @DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "AEPPresentable.kt", FlutterError = "com.adobe.marketing.mobile.services.ui.common.AEPPresentable$dismiss$1", IsEnabledMessage = {}, IsEnabledMessageCompanion = {}, ToggleMessage = {}, ToggleMessageCompanion = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ AEPPresentable<T> this$0;

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                ((AEPPresentable) this.this$0).appLifecycleProvider.unregisterListener$core_phoneRelease(this.this$0);
                if (this.this$0.getState() != Presentable.State.DETACHED) {
                    Activity currentActivity = ((AEPPresentable) this.this$0).presentationUtilityProvider.getCurrentActivity();
                    if (currentActivity != null) {
                        this.this$0.dismiss(currentActivity);
                        ((AEPPresentable) this.this$0).presentation.getListener().onDismiss(this.this$0);
                        PresentationDelegate presentationDelegate = ((AEPPresentable) this.this$0).presentationDelegate;
                        if (presentationDelegate != null) {
                            presentationDelegate.onDismiss(this.this$0);
                        }
                        ((AEPPresentable) this.this$0).presentationObserver.onPresentationInvisible$core_phoneRelease(this.this$0.getPresentation());
                        return Unit.INSTANCE;
                    }
                    Log.debug(ServiceConstants.LOG_TAG, AEPPresentable.LOG_SOURCE, "Current activity is null. Cannot dismiss presentable.", new Object[0]);
                    ((AEPPresentable) this.this$0).presentation.getListener().onError(this.this$0, NoActivityToDetachFrom.INSTANCE);
                    return Unit.INSTANCE;
                }
                Log.debug(ServiceConstants.LOG_TAG, AEPPresentable.LOG_SOURCE, "Presentable is already detached. Ignoring dismiss request.", new Object[0]);
                ((AEPPresentable) this.this$0).presentation.getListener().onError(this.this$0, AlreadyDismissed.INSTANCE);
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
            return new AnonymousClass1(this.this$0, continuation);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(AEPPresentable<T> aEPPresentable, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = aEPPresentable;
        }
    }

    @Override // com.adobe.marketing.mobile.services.ui.Presentable
    public void dismiss() {
        BuildersKt__Builders_commonKt.ColorUtilsCompanion$default(this.mainScope, null, null, new AnonymousClass1(this, null), 3, null);
    }

    /* JADX INFO: renamed from: com.adobe.marketing.mobile.services.ui.common.AEPPresentable$hide$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0004\u001a\u00020\u0003\"\u000e\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u0000*\u00020\u0002H\u008a@"}, d2 = {"Lcom/adobe/marketing/mobile/services/ui/Presentation;", "T", "Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 5, 1})
    @DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "AEPPresentable.kt", FlutterError = "com.adobe.marketing.mobile.services.ui.common.AEPPresentable$hide$1", IsEnabledMessage = {}, IsEnabledMessageCompanion = {}, ToggleMessage = {}, ToggleMessageCompanion = {})
    static final class C03561 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ AEPPresentable<T> this$0;

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                if (this.this$0.getState() != Presentable.State.VISIBLE) {
                    Log.debug(ServiceConstants.LOG_TAG, AEPPresentable.LOG_SOURCE, "Presentable is already hidden. Ignoring hide request.", new Object[0]);
                    ((AEPPresentable) this.this$0).presentation.getListener().onError(this.this$0, AlreadyHidden.INSTANCE);
                    return Unit.INSTANCE;
                }
                this.this$0.getPresentationStateManager().onHidden();
                ((AEPPresentable) this.this$0).presentation.getListener().onHide(this.this$0);
                PresentationDelegate presentationDelegate = ((AEPPresentable) this.this$0).presentationDelegate;
                if (presentationDelegate != null) {
                    presentationDelegate.onHide(this.this$0);
                }
                ((AEPPresentable) this.this$0).presentationObserver.onPresentationInvisible$core_phoneRelease(this.this$0.getPresentation());
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C03561) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C03561(this.this$0, continuation);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C03561(AEPPresentable<T> aEPPresentable, Continuation<? super C03561> continuation) {
            super(2, continuation);
            this.this$0 = aEPPresentable;
        }
    }

    @Override // com.adobe.marketing.mobile.services.ui.Presentable
    public void hide() {
        BuildersKt__Builders_commonKt.ColorUtilsCompanion$default(this.mainScope, null, null, new C03561(this, null), 3, null);
    }

    /* JADX INFO: renamed from: com.adobe.marketing.mobile.services.ui.common.AEPPresentable$onActivityResumed$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0004\u001a\u00020\u0003\"\u000e\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u0000*\u00020\u0002H\u008a@"}, d2 = {"Lcom/adobe/marketing/mobile/services/ui/Presentation;", "T", "Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 5, 1})
    @DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "AEPPresentable.kt", FlutterError = "com.adobe.marketing.mobile.services.ui.common.AEPPresentable$onActivityResumed$1", IsEnabledMessage = {}, IsEnabledMessageCompanion = {}, ToggleMessage = {}, ToggleMessageCompanion = {})
    static final class C03581 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Activity $activity;
        int label;
        final /* synthetic */ AEPPresentable<T> this$0;

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                if (this.this$0.getState() == Presentable.State.VISIBLE) {
                    Activity activity = (Activity) ((AEPPresentable) this.this$0).attachmentHandle.get();
                    if (activity != null && !Intrinsics.areEqual(activity, this.$activity)) {
                        StringBuilder sb = new StringBuilder("Detaching from ");
                        sb.append(activity);
                        sb.append(" before attaching to ");
                        sb.append(this.$activity);
                        sb.append('.');
                        Log.trace(ServiceConstants.LOG_TAG, AEPPresentable.LOG_SOURCE, sb.toString(), new Object[0]);
                        this.this$0.detach(activity);
                    }
                    this.this$0.attach(this.$activity);
                    return Unit.INSTANCE;
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C03581) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C03581(this.this$0, this.$activity, continuation);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C03581(AEPPresentable<T> aEPPresentable, Activity activity, Continuation<? super C03581> continuation) {
            super(2, continuation);
            this.this$0 = aEPPresentable;
            this.$activity = activity;
        }
    }

    @Override // com.adobe.marketing.mobile.services.ui.common.AppLifecycleProvider.AppLifecycleListener
    public void onActivityResumed(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "");
        BuildersKt__Builders_commonKt.ColorUtilsCompanion$default(this.mainScope, null, null, new C03581(this, activity, null), 3, null);
    }

    /* JADX INFO: renamed from: com.adobe.marketing.mobile.services.ui.common.AEPPresentable$onActivityDestroyed$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0004\u001a\u00020\u0003\"\u000e\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u0000*\u00020\u0002H\u008a@"}, d2 = {"Lcom/adobe/marketing/mobile/services/ui/Presentation;", "T", "Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 5, 1})
    @DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "AEPPresentable.kt", FlutterError = "com.adobe.marketing.mobile.services.ui.common.AEPPresentable$onActivityDestroyed$1", IsEnabledMessage = {}, IsEnabledMessageCompanion = {}, ToggleMessage = {}, ToggleMessageCompanion = {})
    static final class C03571 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Activity $activity;
        int label;
        final /* synthetic */ AEPPresentable<T> this$0;

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            this.this$0.detach(this.$activity);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C03571) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C03571(this.this$0, this.$activity, continuation);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C03571(AEPPresentable<T> aEPPresentable, Activity activity, Continuation<? super C03571> continuation) {
            super(2, continuation);
            this.this$0 = aEPPresentable;
            this.$activity = activity;
        }
    }

    @Override // com.adobe.marketing.mobile.services.ui.common.AppLifecycleProvider.AppLifecycleListener
    public void onActivityDestroyed(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "");
        BuildersKt__Builders_commonKt.ColorUtilsCompanion$default(this.mainScope, null, null, new C03571(this, activity, null), 3, null);
    }

    @Override // com.adobe.marketing.mobile.services.ui.Presentable
    public Presentable.State getState() {
        return this.presentationStateManager.getPresentableState().getIsEnabledMessage();
    }

    protected void awaitExitAnimation(Function0<Unit> onAnimationComplete) {
        Intrinsics.checkNotNullParameter(onAnimationComplete, "");
        onAnimationComplete.invoke();
    }

    public final Context getThemedContext$core_phoneRelease(Context context) {
        Intrinsics.checkNotNullParameter(context, "");
        try {
            Resources.Theme themeNewTheme = context.getResources().newTheme();
            themeNewTheme.setTo(context.getTheme());
            ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(context, themeNewTheme);
            contextThemeWrapper.getTheme().applyStyle(R.style.AepSdkUiService_OverrideTheme, true);
            return contextThemeWrapper;
        } catch (Exception e) {
            Log.error(ServiceConstants.LOG_TAG, LOG_SOURCE, "Error while creating themed context", e);
            return context;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void show(Activity activity) {
        attach(activity);
        this.presentationStateManager.onShown();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void attach(Activity activityToAttach) {
        if (activityToAttach.findViewById(this.contentIdentifier) != null) {
            StringBuilder sb = new StringBuilder("Compose view already exists with id: ");
            sb.append(this.contentIdentifier);
            sb.append(". Showing it instead of creating a new one.");
            Log.debug(ServiceConstants.LOG_TAG, LOG_SOURCE, sb.toString(), new Object[0]);
            return;
        }
        this.activityCompatOwnerUtils.attachActivityCompatOwner$core_phoneRelease(activityToAttach);
        ComposeView content = getContent(activityToAttach);
        content.setId(this.contentIdentifier);
        ((ViewGroup) activityToAttach.findViewById(android.R.id.content)).addView(content);
        this.attachmentHandle = new WeakReference<>(activityToAttach);
        StringBuilder sb2 = new StringBuilder("Attached ");
        sb2.append(this.contentIdentifier);
        sb2.append(" to ");
        sb2.append(activityToAttach);
        sb2.append('.');
        Log.trace(ServiceConstants.LOG_TAG, LOG_SOURCE, sb2.toString(), new Object[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void dismiss(final Activity activity) {
        this.presentationStateManager.onDetached();
        awaitExitAnimation(new Function0<Unit>(this) { // from class: com.adobe.marketing.mobile.services.ui.common.AEPPresentable.dismiss.2
            final /* synthetic */ AEPPresentable<T> this$0;

            @Override // kotlin.jvm.functions.Function0
            public final /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                this.this$0.detach(activity);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
                this.this$0 = this;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void detach(Activity activityToDetach) {
        View viewFindViewById = activityToDetach.findViewById(android.R.id.content);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "");
        ViewGroup viewGroup = (ViewGroup) viewFindViewById;
        ComposeView composeView = (ComposeView) activityToDetach.findViewById(this.contentIdentifier);
        if (composeView == null) {
            Log.debug(ServiceConstants.LOG_TAG, LOG_SOURCE, "Compose view does not exist. Nothing to detach.", new Object[0]);
            return;
        }
        composeView.removeAllViews();
        viewGroup.removeView(composeView);
        if (Intrinsics.areEqual(this.attachmentHandle.get(), activityToDetach)) {
            StringBuilder sb = new StringBuilder("Clearing attachment handle (");
            sb.append(activityToDetach);
            sb.append(").");
            Log.trace(ServiceConstants.LOG_TAG, LOG_SOURCE, sb.toString(), new Object[0]);
            this.attachmentHandle.clear();
        }
        this.activityCompatOwnerUtils.detachActivityCompatOwner$core_phoneRelease(activityToDetach);
        StringBuilder sb2 = new StringBuilder("Detached ");
        sb2.append(this.contentIdentifier);
        sb2.append("from ");
        sb2.append(activityToDetach);
        sb2.append('.');
        Log.trace(ServiceConstants.LOG_TAG, LOG_SOURCE, sb2.toString(), new Object[0]);
    }

    public final PresentationStateManager getPresentationStateManager() {
        return this.presentationStateManager;
    }

    /* JADX INFO: renamed from: getContentIdentifier$core_phoneRelease, reason: from getter */
    public final int getContentIdentifier() {
        return this.contentIdentifier;
    }
}

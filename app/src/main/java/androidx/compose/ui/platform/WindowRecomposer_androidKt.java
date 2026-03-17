package androidx.compose.ui.platform;

import android.content.ContentResolver;
import android.content.Context;
import android.database.ContentObserver;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;
import android.view.View;
import android.view.ViewParent;
import androidx.compose.runtime.CompositionContext;
import androidx.compose.runtime.Latch;
import androidx.compose.runtime.MonotonicFrameClock;
import androidx.compose.runtime.PausableMonotonicFrameClock;
import androidx.compose.runtime.Recomposer;
import androidx.compose.ui.MotionDurationScale;
import androidx.compose.ui.R;
import androidx.compose.ui.platform.AndroidUiDispatcher;
import androidx.core.os.HandlerCompat;
import androidx.view.C0311ViewTreeLifecycleOwner;
import androidx.view.Lifecycle;
import androidx.view.LifecycleEventObserver;
import androidx.view.LifecycleOwner;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.ContinuationInterceptor;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00008\n\u0000\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0016\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0017\u001a\u00020\u0002H\u0002\u001a\"\u0010\u0018\u001a\u00020\u0011*\u00020\b2\b\b\u0002\u0010\u0019\u001a\u00020\u001a2\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001cH\u0007\u001a\f\u0010\u001d\u001a\u0004\u0018\u00010\u0006*\u00020\b\" \u0010\u0000\u001a\u0014\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\",\u0010\u0007\u001a\u0004\u0018\u00010\u0006*\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00068F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\f\"\u0018\u0010\r\u001a\u00020\b*\u00020\b8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000f\"\u001e\u0010\u0010\u001a\u00020\u0011*\u00020\b8@X\u0080\u0004¢\u0006\f\u0012\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u001e"}, d2 = {"animationScale", "", "Landroid/content/Context;", "Lkotlinx/coroutines/flow/StateFlow;", "", "value", "Landroidx/compose/runtime/CompositionContext;", "compositionContext", "Landroid/view/View;", "getCompositionContext", "(Landroid/view/View;)Landroidx/compose/runtime/CompositionContext;", "setCompositionContext", "(Landroid/view/View;Landroidx/compose/runtime/CompositionContext;)V", "contentChild", "getContentChild", "(Landroid/view/View;)Landroid/view/View;", "windowRecomposer", "Landroidx/compose/runtime/Recomposer;", "getWindowRecomposer$annotations", "(Landroid/view/View;)V", "getWindowRecomposer", "(Landroid/view/View;)Landroidx/compose/runtime/Recomposer;", "getAnimationScaleFlowFor", "applicationContext", "createLifecycleAwareWindowRecomposer", "coroutineContext", "Lkotlin/coroutines/CoroutineContext;", "lifecycle", "Landroidx/lifecycle/Lifecycle;", "findViewTreeCompositionContext", "ui_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class WindowRecomposer_androidKt {
    private static final Map<Context, StateFlow<Float>> IsEnabledMessageCompanion = new LinkedHashMap();

    public static final CompositionContext IsEnabledMessage(View view) {
        Object tag = view.getTag(R.id.IEngagementSignalsCallbackStub);
        if (tag instanceof CompositionContext) {
            return (CompositionContext) tag;
        }
        return null;
    }

    public static final void IsEnabledMessage(View view, CompositionContext compositionContext) {
        view.setTag(R.id.IEngagementSignalsCallbackStub, compositionContext);
    }

    public static final Recomposer ColorUtilsCompanion(View view) {
        if (!view.isAttachedToWindow()) {
            StringBuilder sb = new StringBuilder("Cannot locate windowRecomposer; View ");
            sb.append(view);
            sb.append(" is not attached to a window");
            throw new IllegalStateException(sb.toString().toString());
        }
        Object parent = view.getParent();
        while (parent instanceof View) {
            View view2 = (View) parent;
            if (view2.getId() == 16908290) {
                break;
            }
            parent = view2.getParent();
            view = view2;
        }
        Object tag = view.getTag(R.id.IEngagementSignalsCallbackStub);
        CompositionContext compositionContext = tag instanceof CompositionContext ? (CompositionContext) tag : null;
        if (compositionContext == null) {
            WindowRecomposerPolicy windowRecomposerPolicy = WindowRecomposerPolicy.INSTANCE;
            return WindowRecomposerPolicy.ColorUtils(view);
        }
        if (compositionContext instanceof Recomposer) {
            return (Recomposer) compositionContext;
        }
        throw new IllegalStateException("root viewTreeParentCompositionContext is not a Recomposer".toString());
    }

    /* JADX WARN: Type inference failed for: r11v23, types: [T, androidx.compose.ui.platform.MotionDurationScaleImpl] */
    public static Recomposer IsEnabledMessageCompanion(final View view, CoroutineContext coroutineContext, Lifecycle lifecycle) {
        CoroutineContext coroutineContextFlutterError;
        final PausableMonotonicFrameClock pausableMonotonicFrameClock;
        if (coroutineContext.get(ContinuationInterceptor.INSTANCE) == null || coroutineContext.get(MonotonicFrameClock.INSTANCE) == null) {
            AndroidUiDispatcher.Companion companion = AndroidUiDispatcher.INSTANCE;
            if (AndroidUiDispatcher_androidKt.IsEnabledMessageCompanion()) {
                coroutineContextFlutterError = AndroidUiDispatcher.Companion.FlutterError();
            } else {
                coroutineContextFlutterError = (CoroutineContext) AndroidUiDispatcher.WakelockPlusApiCompanion.get();
                if (coroutineContextFlutterError == null) {
                    throw new IllegalStateException("no AndroidUiDispatcher for this thread".toString());
                }
            }
            coroutineContext = coroutineContextFlutterError.plus(coroutineContext);
        }
        MonotonicFrameClock monotonicFrameClock = (MonotonicFrameClock) coroutineContext.get(MonotonicFrameClock.INSTANCE);
        if (monotonicFrameClock != null) {
            PausableMonotonicFrameClock pausableMonotonicFrameClock2 = new PausableMonotonicFrameClock(monotonicFrameClock);
            Latch latch = pausableMonotonicFrameClock2.IsEnabledMessage;
            synchronized (latch.IsEnabledMessageCompanion) {
                latch.FlutterError = false;
                Unit unit = Unit.INSTANCE;
            }
            pausableMonotonicFrameClock = pausableMonotonicFrameClock2;
        } else {
            pausableMonotonicFrameClock = null;
        }
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        MotionDurationScale motionDurationScale = (MotionDurationScale) coroutineContext.get(MotionDurationScale.INSTANCE);
        if (motionDurationScale == null) {
            ?? motionDurationScaleImpl = new MotionDurationScaleImpl();
            objectRef.element = motionDurationScaleImpl;
            motionDurationScale = (MotionDurationScale) motionDurationScaleImpl;
        }
        CoroutineContext coroutineContextPlus = coroutineContext.plus(pausableMonotonicFrameClock != null ? pausableMonotonicFrameClock : EmptyCoroutineContext.INSTANCE).plus(motionDurationScale);
        final Recomposer recomposer = new Recomposer(coroutineContextPlus);
        synchronized (recomposer.ToggleMessage) {
            recomposer.ToggleMessageCompanion = true;
            Unit unit2 = Unit.INSTANCE;
        }
        final CoroutineScope coroutineScopeIsEnabledMessage = CoroutineScopeKt.IsEnabledMessage(coroutineContextPlus);
        LifecycleOwner lifecycleOwner = C0311ViewTreeLifecycleOwner.get(view);
        Lifecycle lifecycle2 = lifecycleOwner != null ? lifecycleOwner.getLifecycle() : null;
        if (lifecycle2 == null) {
            StringBuilder sb = new StringBuilder("ViewTreeLifecycleOwner not found from ");
            sb.append(view);
            throw new IllegalStateException(sb.toString().toString());
        }
        view.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: androidx.compose.ui.platform.WindowRecomposer_androidKt$createLifecycleAwareWindowRecomposer$1
            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewAttachedToWindow(View p0) {
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewDetachedFromWindow(View p0) {
                view.removeOnAttachStateChangeListener(this);
                recomposer.WakelockPlusApiCodec();
            }
        });
        lifecycle2.addObserver(new LifecycleEventObserver() { // from class: androidx.compose.ui.platform.WindowRecomposer_androidKt$createLifecycleAwareWindowRecomposer$2
            @Override // androidx.view.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner p0, Lifecycle.Event p1) {
                CancellableContinuation<Unit> cancellableContinuationIsEnabledMessageCompanion;
                int i = WhenMappings.$EnumSwitchMapping$0[p1.ordinal()];
                if (i == 1) {
                    BuildersKt__Builders_commonKt.ColorUtilsCompanion$default(coroutineScopeIsEnabledMessage, null, CoroutineStart.UNDISPATCHED, new WindowRecomposer_androidKt$createLifecycleAwareWindowRecomposer$2$onStateChanged$1(objectRef, recomposer, p0, this, view, null), 1, null);
                    return;
                }
                if (i != 2) {
                    if (i != 3) {
                        if (i == 4) {
                            recomposer.WakelockPlusApiCodec();
                            return;
                        }
                        return;
                    } else {
                        Recomposer recomposer2 = recomposer;
                        synchronized (recomposer2.ToggleMessage) {
                            recomposer2.ToggleMessageCompanion = true;
                            Unit unit3 = Unit.INSTANCE;
                        }
                        return;
                    }
                }
                PausableMonotonicFrameClock pausableMonotonicFrameClock3 = pausableMonotonicFrameClock;
                if (pausableMonotonicFrameClock3 != null) {
                    Latch latch2 = pausableMonotonicFrameClock3.IsEnabledMessage;
                    synchronized (latch2.IsEnabledMessageCompanion) {
                        if (!latch2.ColorUtilsCompanion()) {
                            List<Continuation<Unit>> list = latch2.ColorUtilsCompanion;
                            latch2.ColorUtilsCompanion = latch2.IsEnabledMessage;
                            latch2.IsEnabledMessage = list;
                            latch2.FlutterError = true;
                            int size = list.size();
                            for (int i2 = 0; i2 < size; i2++) {
                                Continuation<Unit> continuation = list.get(i2);
                                Result.Companion companion2 = Result.INSTANCE;
                                continuation.resumeWith(Result.m1872constructorimpl(Unit.INSTANCE));
                            }
                            list.clear();
                            Unit unit4 = Unit.INSTANCE;
                        }
                    }
                }
                Recomposer recomposer3 = recomposer;
                synchronized (recomposer3.ToggleMessage) {
                    if (recomposer3.ToggleMessageCompanion) {
                        recomposer3.ToggleMessageCompanion = false;
                        cancellableContinuationIsEnabledMessageCompanion = recomposer3.IsEnabledMessageCompanion();
                    } else {
                        cancellableContinuationIsEnabledMessageCompanion = null;
                    }
                }
                if (cancellableContinuationIsEnabledMessageCompanion != null) {
                    Result.Companion companion3 = Result.INSTANCE;
                    cancellableContinuationIsEnabledMessageCompanion.resumeWith(Result.m1872constructorimpl(Unit.INSTANCE));
                }
            }

            @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
            public final /* synthetic */ class WhenMappings {
                public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                static {
                    int[] iArr = new int[Lifecycle.Event.values().length];
                    try {
                        iArr[Lifecycle.Event.ON_CREATE.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    try {
                        iArr[Lifecycle.Event.ON_START.ordinal()] = 2;
                    } catch (NoSuchFieldError unused2) {
                    }
                    try {
                        iArr[Lifecycle.Event.ON_STOP.ordinal()] = 3;
                    } catch (NoSuchFieldError unused3) {
                    }
                    try {
                        iArr[Lifecycle.Event.ON_DESTROY.ordinal()] = 4;
                    } catch (NoSuchFieldError unused4) {
                    }
                    try {
                        iArr[Lifecycle.Event.ON_PAUSE.ordinal()] = 5;
                    } catch (NoSuchFieldError unused5) {
                    }
                    try {
                        iArr[Lifecycle.Event.ON_RESUME.ordinal()] = 6;
                    } catch (NoSuchFieldError unused6) {
                    }
                    try {
                        iArr[Lifecycle.Event.ON_ANY.ordinal()] = 7;
                    } catch (NoSuchFieldError unused7) {
                    }
                    $EnumSwitchMapping$0 = iArr;
                }
            }
        });
        return recomposer;
    }

    /* JADX WARN: Type inference failed for: r5v1, types: [androidx.compose.ui.platform.WindowRecomposer_androidKt$getAnimationScaleFlowFor$1$1$contentObserver$1] */
    public static final StateFlow<Float> IsEnabledMessage(Context context) {
        StateFlow<Float> stateFlow;
        Map<Context, StateFlow<Float>> map = IsEnabledMessageCompanion;
        synchronized (map) {
            StateFlow<Float> stateFlowFlutterError = map.get(context);
            if (stateFlowFlutterError == null) {
                ContentResolver contentResolver = context.getContentResolver();
                Uri uriFor = Settings.Global.getUriFor("animator_duration_scale");
                final Channel channelColorUtilsCompanion = ChannelKt.ColorUtilsCompanion(-1, null, 6);
                final Handler handlerIsEnabledMessageCompanion = HandlerCompat.IsEnabledMessageCompanion(Looper.getMainLooper());
                Flow flowFlutterError = FlowKt.FlutterError(new WindowRecomposer_androidKt$getAnimationScaleFlowFor$1$1$1(contentResolver, uriFor, new ContentObserver(handlerIsEnabledMessageCompanion) { // from class: androidx.compose.ui.platform.WindowRecomposer_androidKt$getAnimationScaleFlowFor$1$1$contentObserver$1
                    @Override // android.database.ContentObserver
                    public final void onChange(boolean p0, Uri p1) {
                        channelColorUtilsCompanion.ColorUtilsCompanion(Unit.INSTANCE);
                    }
                }, channelColorUtilsCompanion, context, null));
                CoroutineScope coroutineScopeColorUtils = CoroutineScopeKt.ColorUtils();
                SharingStarted.Companion companion = SharingStarted.INSTANCE;
                stateFlowFlutterError = FlowKt.FlutterError(flowFlutterError, coroutineScopeColorUtils, SharingStarted.Companion.IsEnabledMessageCompanion(), Float.valueOf(Settings.Global.getFloat(context.getContentResolver(), "animator_duration_scale", 1.0f)));
                map.put(context, stateFlowFlutterError);
            }
            stateFlow = stateFlowFlutterError;
        }
        return stateFlow;
    }

    public static final CompositionContext ColorUtils(View view) {
        Object tag = view.getTag(R.id.IEngagementSignalsCallbackStub);
        CompositionContext compositionContext = tag instanceof CompositionContext ? (CompositionContext) tag : null;
        if (compositionContext != null) {
            return compositionContext;
        }
        for (ViewParent parent = view.getParent(); compositionContext == null && (parent instanceof View); parent = parent.getParent()) {
            Object tag2 = ((View) parent).getTag(R.id.IEngagementSignalsCallbackStub);
            compositionContext = tag2 instanceof CompositionContext ? (CompositionContext) tag2 : null;
        }
        return compositionContext;
    }
}

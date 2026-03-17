package androidx.view;

import android.os.Build;
import android.window.BackEvent;
import android.window.OnBackAnimationCallback;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import androidx.core.util.Consumer;
import androidx.view.Lifecycle;
import androidx.view.LifecycleEventObserver;
import androidx.view.LifecycleOwner;
import androidx.view.OnBackPressedDispatcher;
import java.util.Collection;
import java.util.Iterator;
import java.util.ListIterator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArrayDeque;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0004%&'(B\u0015\b\u0016\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005B!\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\u0004\b\u0004\u0010\tJ\u001d\u0010\r\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0011\u001a\u00020\f¢\u0006\u0004\b\u0011\u0010\u0010J\u0015\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u0012¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0011\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0016\u0010\u0010R\u0016\u0010\u0018\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u0017R\u0016\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0019R\u0016\u0010\u0016\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0017R\u0018\u0010\u0011\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0018\u0010\r\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u001cR\u0018\u0010 \u001a\u0004\u0018\u00010\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u001a\u0010#\u001a\b\u0012\u0004\u0012\u00020\u000b0!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\"R\u001c\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$"}, d2 = {"Landroidx/activity/OnBackPressedDispatcher;", "", "Ljava/lang/Runnable;", "p0", "<init>", "(Ljava/lang/Runnable;)V", "Landroidx/core/util/Consumer;", "", "p1", "(Ljava/lang/Runnable;B)V", "Landroidx/lifecycle/LifecycleOwner;", "Landroidx/activity/OnBackPressedCallback;", "", "IsEnabledMessageCompanion", "(Landroidx/lifecycle/LifecycleOwner;Landroidx/activity/OnBackPressedCallback;)V", "ColorUtilsCompanion", "()V", "FlutterError", "Landroid/window/OnBackInvokedDispatcher;", "bs_", "(Landroid/window/OnBackInvokedDispatcher;)V", "(Z)V", "IsEnabledMessage", "Z", "ColorUtils", "Ljava/lang/Runnable;", "WakelockPlusApiCompanion", "Landroidx/activity/OnBackPressedCallback;", "Landroid/window/OnBackInvokedDispatcher;", "Landroid/window/OnBackInvokedCallback;", "ToggleMessageCompanion", "Landroid/window/OnBackInvokedCallback;", "WakelockPlusApi", "Lkotlin/collections/ArrayDeque;", "Lkotlin/collections/ArrayDeque;", "Messages_gKt", "Landroidx/core/util/Consumer;", "Api33Impl", "Api34Impl", "LifecycleOnBackPressedCancellable", "OnBackPressedCancellable"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class OnBackPressedDispatcher {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    boolean IsEnabledMessage;
    private final Runnable ColorUtilsCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    OnBackInvokedDispatcher IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    final ArrayDeque<OnBackPressedCallback> Messages_gKt;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private boolean ColorUtils;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private final Consumer<Boolean> WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private OnBackInvokedCallback WakelockPlusApi;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private OnBackPressedCallback FlutterError;

    private OnBackPressedDispatcher(Runnable runnable, byte b) {
        OnBackInvokedCallback onBackInvokedCallbackBt_;
        this.ColorUtilsCompanion = runnable;
        this.WakelockPlusApiCompanion = null;
        this.Messages_gKt = new ArrayDeque<>();
        if (Build.VERSION.SDK_INT >= 33) {
            if (Build.VERSION.SDK_INT >= 34) {
                onBackInvokedCallbackBt_ = Api34Impl.INSTANCE.bu_(new Function1<BackEventCompat, Unit>() { // from class: androidx.activity.OnBackPressedDispatcher.1
                    @Override // kotlin.jvm.functions.Function1
                    public final /* synthetic */ Unit invoke(BackEventCompat backEventCompat) {
                        IsEnabledMessageCompanion(backEventCompat);
                        return Unit.INSTANCE;
                    }

                    public final void IsEnabledMessageCompanion(BackEventCompat backEventCompat) {
                        Intrinsics.checkNotNullParameter(backEventCompat, "");
                        OnBackPressedDispatcher.IsEnabledMessageCompanion(OnBackPressedDispatcher.this, backEventCompat);
                    }

                    AnonymousClass1() {
                        super(1);
                    }
                }, new Function1<BackEventCompat, Unit>() { // from class: androidx.activity.OnBackPressedDispatcher.2
                    @Override // kotlin.jvm.functions.Function1
                    public final /* synthetic */ Unit invoke(BackEventCompat backEventCompat) {
                        IsEnabledMessageCompanion(backEventCompat);
                        return Unit.INSTANCE;
                    }

                    public final void IsEnabledMessageCompanion(BackEventCompat backEventCompat) {
                        Intrinsics.checkNotNullParameter(backEventCompat, "");
                        OnBackPressedDispatcher.IsEnabledMessage(OnBackPressedDispatcher.this, backEventCompat);
                    }

                    AnonymousClass2() {
                        super(1);
                    }
                }, new Function0<Unit>() { // from class: androidx.activity.OnBackPressedDispatcher.3
                    @Override // kotlin.jvm.functions.Function0
                    public final /* synthetic */ Unit invoke() {
                        IsEnabledMessageCompanion();
                        return Unit.INSTANCE;
                    }

                    public final void IsEnabledMessageCompanion() {
                        OnBackPressedDispatcher.this.FlutterError();
                    }

                    AnonymousClass3() {
                        super(0);
                    }
                }, new Function0<Unit>() { // from class: androidx.activity.OnBackPressedDispatcher.4
                    @Override // kotlin.jvm.functions.Function0
                    public final /* synthetic */ Unit invoke() {
                        ColorUtilsCompanion();
                        return Unit.INSTANCE;
                    }

                    public final void ColorUtilsCompanion() {
                        OnBackPressedDispatcher.this.ColorUtilsCompanion();
                    }

                    AnonymousClass4() {
                        super(0);
                    }
                });
            } else {
                onBackInvokedCallbackBt_ = Api33Impl.INSTANCE.bt_(new Function0<Unit>() { // from class: androidx.activity.OnBackPressedDispatcher.5
                    public final void FlutterError() {
                        OnBackPressedDispatcher.this.FlutterError();
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final /* synthetic */ Unit invoke() {
                        FlutterError();
                        return Unit.INSTANCE;
                    }

                    AnonymousClass5() {
                        super(0);
                    }
                });
            }
            this.WakelockPlusApi = onBackInvokedCallbackBt_;
        }
    }

    public static final /* synthetic */ void IsEnabledMessage(OnBackPressedDispatcher onBackPressedDispatcher, BackEventCompat backEventCompat) {
        OnBackPressedCallback onBackPressedCallbackPrevious;
        OnBackPressedCallback onBackPressedCallback = onBackPressedDispatcher.FlutterError;
        if (onBackPressedCallback == null) {
            ArrayDeque<OnBackPressedCallback> arrayDeque = onBackPressedDispatcher.Messages_gKt;
            ListIterator<OnBackPressedCallback> listIterator = arrayDeque.listIterator(arrayDeque.size());
            while (true) {
                if (!listIterator.hasPrevious()) {
                    onBackPressedCallbackPrevious = null;
                    break;
                } else {
                    onBackPressedCallbackPrevious = listIterator.previous();
                    if (onBackPressedCallbackPrevious.getIsEnabled()) {
                        break;
                    }
                }
            }
            onBackPressedCallback = onBackPressedCallbackPrevious;
        }
        if (onBackPressedCallback != null) {
            onBackPressedCallback.handleOnBackProgressed(backEventCompat);
        }
    }

    public static final /* synthetic */ void IsEnabledMessageCompanion(OnBackPressedDispatcher onBackPressedDispatcher, BackEventCompat backEventCompat) {
        OnBackPressedCallback onBackPressedCallbackPrevious;
        ArrayDeque<OnBackPressedCallback> arrayDeque = onBackPressedDispatcher.Messages_gKt;
        ListIterator<OnBackPressedCallback> listIterator = arrayDeque.listIterator(arrayDeque.size());
        while (true) {
            if (!listIterator.hasPrevious()) {
                onBackPressedCallbackPrevious = null;
                break;
            } else {
                onBackPressedCallbackPrevious = listIterator.previous();
                if (onBackPressedCallbackPrevious.getIsEnabled()) {
                    break;
                }
            }
        }
        OnBackPressedCallback onBackPressedCallback = onBackPressedCallbackPrevious;
        if (onBackPressedDispatcher.FlutterError != null) {
            onBackPressedDispatcher.ColorUtilsCompanion();
        }
        onBackPressedDispatcher.FlutterError = onBackPressedCallback;
        if (onBackPressedCallback != null) {
            onBackPressedCallback.handleOnBackStarted(backEventCompat);
        }
    }

    public /* synthetic */ OnBackPressedDispatcher(Runnable runnable, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : runnable);
    }

    public OnBackPressedDispatcher(Runnable runnable) {
        this(runnable, (byte) 0);
    }

    public final void bs_(OnBackInvokedDispatcher p0) {
        Intrinsics.checkNotNullParameter(p0, "");
        this.IsEnabledMessageCompanion = p0;
        FlutterError(this.IsEnabledMessage);
    }

    final void FlutterError(boolean p0) {
        OnBackInvokedDispatcher onBackInvokedDispatcher = this.IsEnabledMessageCompanion;
        OnBackInvokedCallback onBackInvokedCallback = this.WakelockPlusApi;
        if (onBackInvokedDispatcher == null || onBackInvokedCallback == null) {
            return;
        }
        if (p0 && !this.ColorUtils) {
            Api33Impl.INSTANCE.ColorUtils(onBackInvokedDispatcher, 0, onBackInvokedCallback);
            this.ColorUtils = true;
        } else {
            if (p0 || !this.ColorUtils) {
                return;
            }
            Api33Impl.INSTANCE.IsEnabledMessageCompanion(onBackInvokedDispatcher, onBackInvokedCallback);
            this.ColorUtils = false;
        }
    }

    public final void IsEnabledMessage() {
        boolean z = this.IsEnabledMessage;
        ArrayDeque<OnBackPressedCallback> arrayDeque = this.Messages_gKt;
        boolean z2 = false;
        if (!(arrayDeque instanceof Collection) || !arrayDeque.isEmpty()) {
            Iterator<OnBackPressedCallback> it = arrayDeque.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                } else if (it.next().getIsEnabled()) {
                    z2 = true;
                    break;
                }
            }
        }
        this.IsEnabledMessage = z2;
        if (z2 != z) {
            Consumer<Boolean> consumer = this.WakelockPlusApiCompanion;
            if (consumer != null) {
                consumer.accept(Boolean.valueOf(z2));
            }
            if (Build.VERSION.SDK_INT >= 33) {
                FlutterError(z2);
            }
        }
    }

    /* JADX INFO: renamed from: androidx.activity.OnBackPressedDispatcher$1 */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/activity/BackEventCompat;", "p0", "", "IsEnabledMessageCompanion", "(Landroidx/activity/BackEventCompat;)V"}, k = 3, mv = {1, 8, 0}, xi = 48)
    static final class AnonymousClass1 extends Lambda implements Function1<BackEventCompat, Unit> {
        @Override // kotlin.jvm.functions.Function1
        public final /* synthetic */ Unit invoke(BackEventCompat backEventCompat) {
            IsEnabledMessageCompanion(backEventCompat);
            return Unit.INSTANCE;
        }

        public final void IsEnabledMessageCompanion(BackEventCompat backEventCompat) {
            Intrinsics.checkNotNullParameter(backEventCompat, "");
            OnBackPressedDispatcher.IsEnabledMessageCompanion(OnBackPressedDispatcher.this, backEventCompat);
        }

        AnonymousClass1() {
            super(1);
        }
    }

    /* JADX INFO: renamed from: androidx.activity.OnBackPressedDispatcher$2 */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/activity/BackEventCompat;", "p0", "", "IsEnabledMessageCompanion", "(Landroidx/activity/BackEventCompat;)V"}, k = 3, mv = {1, 8, 0}, xi = 48)
    static final class AnonymousClass2 extends Lambda implements Function1<BackEventCompat, Unit> {
        @Override // kotlin.jvm.functions.Function1
        public final /* synthetic */ Unit invoke(BackEventCompat backEventCompat) {
            IsEnabledMessageCompanion(backEventCompat);
            return Unit.INSTANCE;
        }

        public final void IsEnabledMessageCompanion(BackEventCompat backEventCompat) {
            Intrinsics.checkNotNullParameter(backEventCompat, "");
            OnBackPressedDispatcher.IsEnabledMessage(OnBackPressedDispatcher.this, backEventCompat);
        }

        AnonymousClass2() {
            super(1);
        }
    }

    /* JADX INFO: renamed from: androidx.activity.OnBackPressedDispatcher$3 */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "IsEnabledMessageCompanion", "()V"}, k = 3, mv = {1, 8, 0}, xi = 48)
    static final class AnonymousClass3 extends Lambda implements Function0<Unit> {
        @Override // kotlin.jvm.functions.Function0
        public final /* synthetic */ Unit invoke() {
            IsEnabledMessageCompanion();
            return Unit.INSTANCE;
        }

        public final void IsEnabledMessageCompanion() {
            OnBackPressedDispatcher.this.FlutterError();
        }

        AnonymousClass3() {
            super(0);
        }
    }

    /* JADX INFO: renamed from: androidx.activity.OnBackPressedDispatcher$4 */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "ColorUtilsCompanion", "()V"}, k = 3, mv = {1, 8, 0}, xi = 48)
    static final class AnonymousClass4 extends Lambda implements Function0<Unit> {
        @Override // kotlin.jvm.functions.Function0
        public final /* synthetic */ Unit invoke() {
            ColorUtilsCompanion();
            return Unit.INSTANCE;
        }

        public final void ColorUtilsCompanion() {
            OnBackPressedDispatcher.this.ColorUtilsCompanion();
        }

        AnonymousClass4() {
            super(0);
        }
    }

    /* JADX INFO: renamed from: androidx.activity.OnBackPressedDispatcher$5 */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "FlutterError", "()V"}, k = 3, mv = {1, 8, 0}, xi = 48)
    static final class AnonymousClass5 extends Lambda implements Function0<Unit> {
        public final void FlutterError() {
            OnBackPressedDispatcher.this.FlutterError();
        }

        @Override // kotlin.jvm.functions.Function0
        public final /* synthetic */ Unit invoke() {
            FlutterError();
            return Unit.INSTANCE;
        }

        AnonymousClass5() {
            super(0);
        }
    }

    public final void IsEnabledMessageCompanion(LifecycleOwner p0, OnBackPressedCallback p1) {
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        Lifecycle lifecycle = p0.getLifecycle();
        if (lifecycle.getState() == Lifecycle.State.DESTROYED) {
            return;
        }
        p1.addCancellable(new LifecycleOnBackPressedCancellable(this, lifecycle, p1));
        IsEnabledMessage();
        p1.setEnabledChangedCallback$activity_release(new OnBackPressedDispatcher$addCallback$1(this));
    }

    public final void FlutterError() {
        OnBackPressedCallback onBackPressedCallbackPrevious;
        OnBackPressedCallback onBackPressedCallback = this.FlutterError;
        if (onBackPressedCallback == null) {
            ArrayDeque<OnBackPressedCallback> arrayDeque = this.Messages_gKt;
            ListIterator<OnBackPressedCallback> listIterator = arrayDeque.listIterator(arrayDeque.size());
            while (true) {
                if (!listIterator.hasPrevious()) {
                    onBackPressedCallbackPrevious = null;
                    break;
                } else {
                    onBackPressedCallbackPrevious = listIterator.previous();
                    if (onBackPressedCallbackPrevious.getIsEnabled()) {
                        break;
                    }
                }
            }
            onBackPressedCallback = onBackPressedCallbackPrevious;
        }
        this.FlutterError = null;
        if (onBackPressedCallback != null) {
            onBackPressedCallback.handleOnBackPressed();
            return;
        }
        Runnable runnable = this.ColorUtilsCompanion;
        if (runnable != null) {
            runnable.run();
        }
    }

    public final void ColorUtilsCompanion() {
        OnBackPressedCallback onBackPressedCallbackPrevious;
        OnBackPressedCallback onBackPressedCallback = this.FlutterError;
        if (onBackPressedCallback == null) {
            ArrayDeque<OnBackPressedCallback> arrayDeque = this.Messages_gKt;
            ListIterator<OnBackPressedCallback> listIterator = arrayDeque.listIterator(arrayDeque.size());
            while (true) {
                if (!listIterator.hasPrevious()) {
                    onBackPressedCallbackPrevious = null;
                    break;
                } else {
                    onBackPressedCallbackPrevious = listIterator.previous();
                    if (onBackPressedCallbackPrevious.getIsEnabled()) {
                        break;
                    }
                }
            }
            onBackPressedCallback = onBackPressedCallbackPrevious;
        }
        this.FlutterError = null;
        if (onBackPressedCallback != null) {
            onBackPressedCallback.handleOnBackCancelled();
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0082\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\t"}, d2 = {"Landroidx/activity/OnBackPressedDispatcher$OnBackPressedCancellable;", "Landroidx/activity/Cancellable;", "Landroidx/activity/OnBackPressedCallback;", "p0", "<init>", "(Landroidx/activity/OnBackPressedDispatcher;Landroidx/activity/OnBackPressedCallback;)V", "", "FlutterError", "()V", "Landroidx/activity/OnBackPressedCallback;", "IsEnabledMessageCompanion"}, k = 1, mv = {1, 8, 0}, xi = 48)
    final class OnBackPressedCancellable implements Cancellable {

        /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
        private final OnBackPressedCallback IsEnabledMessageCompanion;
        final /* synthetic */ OnBackPressedDispatcher IsEnabledMessage;

        public OnBackPressedCancellable(OnBackPressedDispatcher onBackPressedDispatcher, OnBackPressedCallback onBackPressedCallback) {
            Intrinsics.checkNotNullParameter(onBackPressedCallback, "");
            this.IsEnabledMessage = onBackPressedDispatcher;
            this.IsEnabledMessageCompanion = onBackPressedCallback;
        }

        @Override // androidx.view.Cancellable
        public final void FlutterError() {
            this.IsEnabledMessage.Messages_gKt.remove(this.IsEnabledMessageCompanion);
            if (Intrinsics.areEqual(this.IsEnabledMessage.FlutterError, this.IsEnabledMessageCompanion)) {
                this.IsEnabledMessageCompanion.handleOnBackCancelled();
                this.IsEnabledMessage.FlutterError = null;
            }
            this.IsEnabledMessageCompanion.removeCancellable(this);
            Function0<Unit> enabledChangedCallback$activity_release = this.IsEnabledMessageCompanion.getEnabledChangedCallback$activity_release();
            if (enabledChangedCallback$activity_release != null) {
                enabledChangedCallback$activity_release.invoke();
            }
            this.IsEnabledMessageCompanion.setEnabledChangedCallback$activity_release(null);
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0082\u0004\u0018\u00002\u00020\u00012\u00020\u0002B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u000e\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\f2\u0006\u0010\u0006\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0018\u0010\n\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0010\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0016\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015"}, d2 = {"Landroidx/activity/OnBackPressedDispatcher$LifecycleOnBackPressedCancellable;", "Landroidx/lifecycle/LifecycleEventObserver;", "Landroidx/activity/Cancellable;", "Landroidx/lifecycle/Lifecycle;", "p0", "Landroidx/activity/OnBackPressedCallback;", "p1", "<init>", "(Landroidx/activity/OnBackPressedDispatcher;Landroidx/lifecycle/Lifecycle;Landroidx/activity/OnBackPressedCallback;)V", "", "FlutterError", "()V", "Landroidx/lifecycle/LifecycleOwner;", "Landroidx/lifecycle/Lifecycle$Event;", "onStateChanged", "(Landroidx/lifecycle/LifecycleOwner;Landroidx/lifecycle/Lifecycle$Event;)V", "IsEnabledMessageCompanion", "Landroidx/activity/Cancellable;", "IsEnabledMessage", "Landroidx/lifecycle/Lifecycle;", "ColorUtils", "Landroidx/activity/OnBackPressedCallback;", "ColorUtilsCompanion"}, k = 1, mv = {1, 8, 0}, xi = 48)
    final class LifecycleOnBackPressedCancellable implements LifecycleEventObserver, Cancellable {

        /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
        private final OnBackPressedCallback ColorUtilsCompanion;
        final /* synthetic */ OnBackPressedDispatcher ColorUtilsCompanion;

        /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
        private final Lifecycle IsEnabledMessageCompanion;

        /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
        private Cancellable FlutterError;

        public LifecycleOnBackPressedCancellable(OnBackPressedDispatcher onBackPressedDispatcher, Lifecycle lifecycle, OnBackPressedCallback onBackPressedCallback) {
            Intrinsics.checkNotNullParameter(lifecycle, "");
            Intrinsics.checkNotNullParameter(onBackPressedCallback, "");
            this.ColorUtilsCompanion = onBackPressedDispatcher;
            this.IsEnabledMessageCompanion = lifecycle;
            this.ColorUtilsCompanion = onBackPressedCallback;
            lifecycle.addObserver(this);
        }

        @Override // androidx.view.LifecycleEventObserver
        public final void onStateChanged(LifecycleOwner p0, Lifecycle.Event p1) {
            Intrinsics.checkNotNullParameter(p0, "");
            Intrinsics.checkNotNullParameter(p1, "");
            if (p1 == Lifecycle.Event.ON_START) {
                OnBackPressedDispatcher onBackPressedDispatcher = this.ColorUtilsCompanion;
                OnBackPressedCallback onBackPressedCallback = this.ColorUtilsCompanion;
                Intrinsics.checkNotNullParameter(onBackPressedCallback, "");
                onBackPressedDispatcher.Messages_gKt.add(onBackPressedCallback);
                OnBackPressedCancellable onBackPressedCancellable = new OnBackPressedCancellable(onBackPressedDispatcher, onBackPressedCallback);
                onBackPressedCallback.addCancellable(onBackPressedCancellable);
                onBackPressedDispatcher.IsEnabledMessage();
                onBackPressedCallback.setEnabledChangedCallback$activity_release(new OnBackPressedDispatcher$addCancellableCallback$1(onBackPressedDispatcher));
                this.FlutterError = onBackPressedCancellable;
                return;
            }
            if (p1 != Lifecycle.Event.ON_STOP) {
                if (p1 == Lifecycle.Event.ON_DESTROY) {
                    FlutterError();
                }
            } else {
                Cancellable cancellable = this.FlutterError;
                if (cancellable != null) {
                    cancellable.FlutterError();
                }
            }
        }

        @Override // androidx.view.Cancellable
        public final void FlutterError() {
            this.IsEnabledMessageCompanion.removeObserver(this);
            this.ColorUtilsCompanion.removeCancellable(this);
            Cancellable cancellable = this.FlutterError;
            if (cancellable != null) {
                cancellable.FlutterError();
            }
            this.FlutterError = null;
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\b\u001a\u00020\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\b\u0010\tJ%\u0010\r\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00012\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001d\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00012\u0006\u0010\u000b\u001a\u00020\u0001¢\u0006\u0004\b\u000f\u0010\u0010"}, d2 = {"Landroidx/activity/OnBackPressedDispatcher$Api33Impl;", "", "<init>", "()V", "Lkotlin/Function0;", "", "p0", "Landroid/window/OnBackInvokedCallback;", "bt_", "(Lkotlin/jvm/functions/Function0;)Landroid/window/OnBackInvokedCallback;", "", "p1", "p2", "ColorUtils", "(Ljava/lang/Object;ILjava/lang/Object;)V", "IsEnabledMessageCompanion", "(Ljava/lang/Object;Ljava/lang/Object;)V"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Api33Impl {
        public static final Api33Impl INSTANCE = new Api33Impl();

        private Api33Impl() {
        }

        public final void ColorUtils(Object p0, int p1, Object p2) {
            Intrinsics.checkNotNullParameter(p0, "");
            Intrinsics.checkNotNullParameter(p2, "");
            ((OnBackInvokedDispatcher) p0).registerOnBackInvokedCallback(p1, (OnBackInvokedCallback) p2);
        }

        public final void IsEnabledMessageCompanion(Object p0, Object p1) {
            Intrinsics.checkNotNullParameter(p0, "");
            Intrinsics.checkNotNullParameter(p1, "");
            ((OnBackInvokedDispatcher) p0).unregisterOnBackInvokedCallback((OnBackInvokedCallback) p1);
        }

        public static final void ColorUtilsCompanion(Function0 function0) {
            Intrinsics.checkNotNullParameter(function0, "");
            function0.invoke();
        }

        public final OnBackInvokedCallback bt_(final Function0<Unit> p0) {
            Intrinsics.checkNotNullParameter(p0, "");
            return new OnBackInvokedCallback() { // from class: androidx.activity.OnBackPressedDispatcher$Api33Impl$$ExternalSyntheticLambda0
                public final void onBackInvoked() {
                    OnBackPressedDispatcher.Api33Impl.ColorUtilsCompanion(p0);
                }
            };
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J[\u0010\u000e\u001a\u00020\r2\u0017\u0010\b\u001a\u0013\u0012\t\u0012\u00070\u0005¢\u0006\u0002\b\u0006\u0012\u0004\u0012\u00020\u00070\u00042\u0017\u0010\t\u001a\u0013\u0012\t\u0012\u00070\u0005¢\u0006\u0002\b\u0006\u0012\u0004\u0012\u00020\u00070\u00042\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00070\n2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00070\n¢\u0006\u0004\b\u000e\u0010\u000f"}, d2 = {"Landroidx/activity/OnBackPressedDispatcher$Api34Impl;", "", "<init>", "()V", "Lkotlin/Function1;", "Landroidx/activity/BackEventCompat;", "Lkotlin/ParameterName;", "", "p0", "p1", "Lkotlin/Function0;", "p2", "p3", "Landroid/window/OnBackInvokedCallback;", "bu_", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)Landroid/window/OnBackInvokedCallback;"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Api34Impl {
        public static final Api34Impl INSTANCE = new Api34Impl();

        private Api34Impl() {
        }

        public final OnBackInvokedCallback bu_(final Function1<? super BackEventCompat, Unit> p0, final Function1<? super BackEventCompat, Unit> p1, final Function0<Unit> p2, final Function0<Unit> p3) {
            Intrinsics.checkNotNullParameter(p0, "");
            Intrinsics.checkNotNullParameter(p1, "");
            Intrinsics.checkNotNullParameter(p2, "");
            Intrinsics.checkNotNullParameter(p3, "");
            return new OnBackAnimationCallback() { // from class: androidx.activity.OnBackPressedDispatcher$Api34Impl$createOnBackAnimationCallback$1
                public final void onBackStarted(BackEvent p02) {
                    Intrinsics.checkNotNullParameter(p02, "");
                    p0.invoke(new BackEventCompat(p02));
                }

                public final void onBackProgressed(BackEvent p02) {
                    Intrinsics.checkNotNullParameter(p02, "");
                    p1.invoke(new BackEventCompat(p02));
                }

                public final void onBackInvoked() {
                    p2.invoke();
                }

                public final void onBackCancelled() {
                    p3.invoke();
                }
            };
        }
    }

    public OnBackPressedDispatcher() {
        this(null, 1, null);
    }
}

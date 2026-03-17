package androidx.view.compose;

import androidx.view.BackEventCompat;
import androidx.view.OnBackPressedCallback;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.ChannelResult;
import kotlinx.coroutines.flow.Flow;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0002\u0018\u00002\u00020\u0001BF\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012-\u0010\r\u001a)\b\u0001\u0012\u000f\u0012\r\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0002\b\t\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u0006¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0012\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0015\u0010\u0014R=\u0010\u0016\u001a)\b\u0001\u0012\u000f\u0012\r\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0002\b\t\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u00068\u0006@\u0007X\u0086\f¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0018\u0010\u001b\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0016\u0010\u001c\u001a\u00020\u00048\u0006@\u0007X\u0086\f¢\u0006\u0006\n\u0004\b\u001c\u0010\u001d"}, d2 = {"Landroidx/activity/compose/PredictiveBackHandlerCallback;", "Landroidx/activity/OnBackPressedCallback;", "", "p0", "Lkotlinx/coroutines/CoroutineScope;", "p1", "Lkotlin/Function2;", "Lkotlinx/coroutines/flow/Flow;", "Landroidx/activity/BackEventCompat;", "Lkotlin/ParameterName;", "Lkotlin/coroutines/Continuation;", "", "", "p2", "<init>", "(ZLkotlinx/coroutines/CoroutineScope;Lkotlin/jvm/functions/Function2;)V", "handleOnBackCancelled", "()V", "handleOnBackPressed", "handleOnBackProgressed", "(Landroidx/activity/BackEventCompat;)V", "handleOnBackStarted", "ColorUtils", "Lkotlin/jvm/functions/Function2;", "Landroidx/activity/compose/OnBackInstance;", "IsEnabledMessageCompanion", "Landroidx/activity/compose/OnBackInstance;", "ColorUtilsCompanion", "IsEnabledMessage", "Lkotlinx/coroutines/CoroutineScope;"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class PredictiveBackHandlerCallback extends OnBackPressedCallback {
    Function2<? super Flow<BackEventCompat>, ? super Continuation<? super Unit>, ? extends Object> ColorUtils;
    CoroutineScope IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    OnBackInstance ColorUtilsCompanion;

    public PredictiveBackHandlerCallback(boolean z, CoroutineScope coroutineScope, Function2<? super Flow<BackEventCompat>, ? super Continuation<? super Unit>, ? extends Object> function2) {
        super(z);
        this.IsEnabledMessage = coroutineScope;
        this.ColorUtils = function2;
    }

    @Override // androidx.view.OnBackPressedCallback
    public final void handleOnBackStarted(BackEventCompat p0) {
        super.handleOnBackStarted(p0);
        OnBackInstance onBackInstance = this.ColorUtilsCompanion;
        if (onBackInstance != null) {
            onBackInstance.ColorUtilsCompanion.cancel(new CancellationException("onBack cancelled"));
            onBackInstance.IsEnabledMessage.cancel((CancellationException) null);
        }
        if (getIsEnabled()) {
            this.ColorUtilsCompanion = new OnBackInstance(this.IsEnabledMessage, true, this.ColorUtils, this);
        }
    }

    @Override // androidx.view.OnBackPressedCallback
    public final void handleOnBackProgressed(BackEventCompat p0) {
        super.handleOnBackProgressed(p0);
        OnBackInstance onBackInstance = this.ColorUtilsCompanion;
        if (onBackInstance != null) {
            ChannelResult.IsEnabledMessage(onBackInstance.ColorUtilsCompanion.ColorUtilsCompanion(p0));
        }
    }

    @Override // androidx.view.OnBackPressedCallback
    public final void handleOnBackCancelled() {
        super.handleOnBackCancelled();
        OnBackInstance onBackInstance = this.ColorUtilsCompanion;
        if (onBackInstance != null) {
            onBackInstance.ColorUtilsCompanion.cancel(new CancellationException("onBack cancelled"));
            onBackInstance.IsEnabledMessage.cancel((CancellationException) null);
        }
        OnBackInstance onBackInstance2 = this.ColorUtilsCompanion;
        if (onBackInstance2 != null) {
            onBackInstance2.ColorUtils = false;
        }
    }

    @Override // androidx.view.OnBackPressedCallback
    public final void handleOnBackPressed() {
        OnBackInstance onBackInstance = this.ColorUtilsCompanion;
        if (onBackInstance != null && !onBackInstance.ColorUtils) {
            onBackInstance.ColorUtilsCompanion.cancel(new CancellationException("onBack cancelled"));
            onBackInstance.IsEnabledMessage.cancel((CancellationException) null);
            this.ColorUtilsCompanion = null;
        }
        if (this.ColorUtilsCompanion == null) {
            this.ColorUtilsCompanion = new OnBackInstance(this.IsEnabledMessage, false, this.ColorUtils, this);
        }
        OnBackInstance onBackInstance2 = this.ColorUtilsCompanion;
        if (onBackInstance2 != null) {
            onBackInstance2.ColorUtilsCompanion.ColorUtilsCompanion((Throwable) null);
        }
        OnBackInstance onBackInstance3 = this.ColorUtilsCompanion;
        if (onBackInstance3 != null) {
            onBackInstance3.ColorUtils = false;
        }
    }
}

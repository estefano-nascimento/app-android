package kotlinx.coroutines.flow.internal;

import java.util.Arrays;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.internal.AbstractSharedFlowSlot;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\b \u0018\u0000*\f\b\u0000\u0010\u0002*\u0006\u0012\u0002\b\u00030\u00012\u00060\u0003j\u0002`\u0004B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00028\u0000H\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00028\u0000H$¢\u0006\u0004\b\t\u0010\bJ\u001f\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\f2\u0006\u0010\u000b\u001a\u00020\nH$¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\t\u001a\u00020\u000f2\u0006\u0010\u000b\u001a\u00028\u0000H\u0004¢\u0006\u0004\b\t\u0010\u0010R\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u0012R$\u0010\u0018\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n8\u0005@BX\u0084\u000e¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0016\u0010\r\u001a\u00020\n8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0015R8\u0010\t\u001a\f\u0012\u0006\u0012\u0004\u0018\u00018\u0000\u0018\u00010\f2\u0010\u0010\u000b\u001a\f\u0012\u0006\u0012\u0004\u0018\u00018\u0000\u0018\u00010\f8\u0005@BX\u0085\u000e¢\u0006\f\n\u0004\b\t\u0010\u0019\u001a\u0004\b\u001a\u0010\u000eR\u0017\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\n0\u001b8G¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u001c"}, d2 = {"Lkotlinx/coroutines/flow/internal/AbstractSharedFlow;", "Lkotlinx/coroutines/flow/internal/AbstractSharedFlowSlot;", "S", "", "Lkotlinx/coroutines/internal/SynchronizedObject;", "<init>", "()V", "ToggleMessageCompanion", "()Lkotlinx/coroutines/flow/internal/AbstractSharedFlowSlot;", "ColorUtils", "", "p0", "", "IsEnabledMessageCompanion", "()[Lkotlinx/coroutines/flow/internal/AbstractSharedFlowSlot;", "", "(Lkotlinx/coroutines/flow/internal/AbstractSharedFlowSlot;)V", "Lkotlinx/coroutines/flow/internal/SubscriptionCountStateFlow;", "Lkotlinx/coroutines/flow/internal/SubscriptionCountStateFlow;", "ColorUtilsCompanion", "FlutterError", "I", "ToggleMessage", "()I", "IsEnabledMessage", "[Lkotlinx/coroutines/flow/internal/AbstractSharedFlowSlot;", "WakelockPlusApi", "Lkotlinx/coroutines/flow/StateFlow;", "()Lkotlinx/coroutines/flow/StateFlow;"}, k = 1, mv = {1, 8, 0}, xi = 48)
public abstract class AbstractSharedFlow<S extends AbstractSharedFlowSlot<?>> {
    private S[] ColorUtils;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private int IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private int IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private SubscriptionCountStateFlow ColorUtilsCompanion;

    protected abstract S ColorUtils();

    protected abstract S[] IsEnabledMessageCompanion();

    public final StateFlow<Integer> IsEnabledMessage() {
        SubscriptionCountStateFlow subscriptionCountStateFlow;
        synchronized (this) {
            subscriptionCountStateFlow = this.ColorUtilsCompanion;
            if (subscriptionCountStateFlow == null) {
                subscriptionCountStateFlow = new SubscriptionCountStateFlow(this.IsEnabledMessage);
                this.ColorUtilsCompanion = subscriptionCountStateFlow;
            }
        }
        return subscriptionCountStateFlow;
    }

    public final S ToggleMessageCompanion() {
        S s;
        SubscriptionCountStateFlow subscriptionCountStateFlow;
        synchronized (this) {
            S[] sArr = this.ColorUtils;
            if (sArr == null) {
                sArr = (S[]) IsEnabledMessageCompanion();
                this.ColorUtils = sArr;
            } else if (this.IsEnabledMessage >= sArr.length) {
                Object[] objArrCopyOf = Arrays.copyOf(sArr, sArr.length * 2);
                Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "");
                this.ColorUtils = (S[]) ((AbstractSharedFlowSlot[]) objArrCopyOf);
                sArr = (S[]) ((AbstractSharedFlowSlot[]) objArrCopyOf);
            }
            int i = this.IsEnabledMessageCompanion;
            do {
                s = sArr[i];
                if (s == null) {
                    s = (S) ColorUtils();
                    sArr[i] = s;
                }
                i++;
                if (i >= sArr.length) {
                    i = 0;
                }
                Intrinsics.checkNotNull(s, "");
            } while (!s.IsEnabledMessage(this));
            this.IsEnabledMessageCompanion = i;
            this.IsEnabledMessage++;
            subscriptionCountStateFlow = this.ColorUtilsCompanion;
        }
        if (subscriptionCountStateFlow != null) {
            subscriptionCountStateFlow.ColorUtilsCompanion(1);
        }
        return s;
    }

    public final void ColorUtils(S p0) {
        SubscriptionCountStateFlow subscriptionCountStateFlow;
        int i;
        Continuation<Unit>[] continuationArrIsEnabledMessageCompanion;
        synchronized (this) {
            int i2 = this.IsEnabledMessage - 1;
            this.IsEnabledMessage = i2;
            subscriptionCountStateFlow = this.ColorUtilsCompanion;
            if (i2 == 0) {
                this.IsEnabledMessageCompanion = 0;
            }
            Intrinsics.checkNotNull(p0, "");
            continuationArrIsEnabledMessageCompanion = p0.IsEnabledMessageCompanion(this);
        }
        for (Continuation<Unit> continuation : continuationArrIsEnabledMessageCompanion) {
            if (continuation != null) {
                Result.Companion companion = Result.INSTANCE;
                continuation.resumeWith(Result.m1872constructorimpl(Unit.INSTANCE));
            }
        }
        if (subscriptionCountStateFlow != null) {
            subscriptionCountStateFlow.ColorUtilsCompanion(-1);
        }
    }

    protected final S[] WakelockPlusApi() {
        return this.ColorUtils;
    }

    /* JADX INFO: renamed from: ToggleMessage, reason: from getter */
    protected final int getIsEnabledMessage() {
        return this.IsEnabledMessage;
    }
}

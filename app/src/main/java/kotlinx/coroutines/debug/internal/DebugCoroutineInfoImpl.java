package kotlinx.coroutines.debug.internal;

import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.CoroutineStackFrame;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001J\u0013\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u001c\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u000bR\u001e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u000bR\u0016\u0010\u000f\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u00118\u0007¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0018\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0000@\u0000X\u0080\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\u001a\u001a\u00020\u00188\u0000X\u0080\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0019"}, d2 = {"Lkotlinx/coroutines/debug/internal/DebugCoroutineInfoImpl;", "", "", "Ljava/lang/StackTraceElement;", "ColorUtilsCompanion", "()Ljava/util/List;", "", "toString", "()Ljava/lang/String;", "Ljava/lang/ref/WeakReference;", "Lkotlin/coroutines/CoroutineContext;", "Ljava/lang/ref/WeakReference;", "IsEnabledMessageCompanion", "Lkotlin/coroutines/jvm/internal/CoroutineStackFrame;", "_lastObservedFrame", "_state", "Ljava/lang/String;", "Lkotlinx/coroutines/debug/internal/StackTraceFrame;", "IsEnabledMessage", "Lkotlinx/coroutines/debug/internal/StackTraceFrame;", "ColorUtils", "Ljava/lang/Thread;", "lastObservedThread", "Ljava/lang/Thread;", "", "J", "FlutterError"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class DebugCoroutineInfoImpl {

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    final WeakReference<CoroutineContext> IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    final StackTraceFrame ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    public final long FlutterError;
    volatile WeakReference<CoroutineStackFrame> _lastObservedFrame;
    volatile String _state;
    public volatile Thread lastObservedThread;

    /* JADX WARN: Removed duplicated region for block: B:15:0x0041 A[PHI: r5 r6 r7
      0x0041: PHI (r5v1 kotlinx.coroutines.debug.internal.DebugCoroutineInfoImpl) = 
      (r5v0 kotlinx.coroutines.debug.internal.DebugCoroutineInfoImpl)
      (r5v4 kotlinx.coroutines.debug.internal.DebugCoroutineInfoImpl)
     binds: [B:14:0x003e, B:24:0x0062] A[DONT_GENERATE, DONT_INLINE]
      0x0041: PHI (r6v1 kotlin.sequences.SequenceScope) = (r6v0 kotlin.sequences.SequenceScope), (r6v2 kotlin.sequences.SequenceScope) binds: [B:14:0x003e, B:24:0x0062] A[DONT_GENERATE, DONT_INLINE]
      0x0041: PHI (r7v1 kotlin.coroutines.jvm.internal.CoroutineStackFrame) = (r7v0 kotlin.coroutines.jvm.internal.CoroutineStackFrame), (r7v4 kotlin.coroutines.jvm.internal.CoroutineStackFrame) binds: [B:14:0x003e, B:24:0x0062] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x0047 -> B:23:0x005e). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x0058 -> B:22:0x005b). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final /* synthetic */ java.lang.Object IsEnabledMessage(kotlinx.coroutines.debug.internal.DebugCoroutineInfoImpl r5, kotlin.sequences.SequenceScope r6, kotlin.coroutines.jvm.internal.CoroutineStackFrame r7, kotlin.coroutines.Continuation r8) {
        /*
            boolean r0 = r8 instanceof kotlinx.coroutines.debug.internal.DebugCoroutineInfoImpl$yieldFrames$1
            if (r0 == 0) goto L14
            r0 = r8
            kotlinx.coroutines.debug.internal.DebugCoroutineInfoImpl$yieldFrames$1 r0 = (kotlinx.coroutines.debug.internal.DebugCoroutineInfoImpl$yieldFrames$1) r0
            int r1 = r0.ColorUtils
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r8 = r0.ColorUtils
            int r8 = r8 + r2
            r0.ColorUtils = r8
            goto L19
        L14:
            kotlinx.coroutines.debug.internal.DebugCoroutineInfoImpl$yieldFrames$1 r0 = new kotlinx.coroutines.debug.internal.DebugCoroutineInfoImpl$yieldFrames$1
            r0.<init>(r5, r8)
        L19:
            java.lang.Object r8 = r0.IsEnabledMessage
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.ColorUtils
            r3 = 1
            if (r2 == 0) goto L3e
            if (r2 != r3) goto L36
            java.lang.Object r5 = r0.IsEnabledMessageCompanion
            kotlin.coroutines.jvm.internal.CoroutineStackFrame r5 = (kotlin.coroutines.jvm.internal.CoroutineStackFrame) r5
            java.lang.Object r6 = r0.ColorUtilsCompanion
            kotlin.sequences.SequenceScope r6 = (kotlin.sequences.SequenceScope) r6
            java.lang.Object r7 = r0.FlutterError
            kotlinx.coroutines.debug.internal.DebugCoroutineInfoImpl r7 = (kotlinx.coroutines.debug.internal.DebugCoroutineInfoImpl) r7
            kotlin.ResultKt.throwOnFailure(r8)
            goto L5b
        L36:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L3e:
            kotlin.ResultKt.throwOnFailure(r8)
        L41:
            if (r7 == 0) goto L65
            java.lang.StackTraceElement r8 = r7.getColorUtils()
            if (r8 == 0) goto L5e
            r0.FlutterError = r5
            r0.ColorUtilsCompanion = r6
            r0.IsEnabledMessageCompanion = r7
            r0.ColorUtils = r3
            java.lang.Object r8 = r6.yield(r8, r0)
            if (r8 != r1) goto L58
            return r1
        L58:
            r4 = r7
            r7 = r5
            r5 = r4
        L5b:
            r4 = r7
            r7 = r5
            r5 = r4
        L5e:
            kotlin.coroutines.jvm.internal.CoroutineStackFrame r7 = r7.getIsEnabledMessage()
            if (r7 == 0) goto L65
            goto L41
        L65:
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.debug.internal.DebugCoroutineInfoImpl.IsEnabledMessage(kotlinx.coroutines.debug.internal.DebugCoroutineInfoImpl, kotlin.sequences.SequenceScope, kotlin.coroutines.jvm.internal.CoroutineStackFrame, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final List<StackTraceElement> ColorUtilsCompanion() {
        WeakReference<CoroutineStackFrame> weakReference = this._lastObservedFrame;
        CoroutineStackFrame isEnabledMessage = weakReference != null ? weakReference.get() : null;
        if (isEnabledMessage == null) {
            return CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        while (isEnabledMessage != null) {
            StackTraceElement colorUtils = isEnabledMessage.getColorUtils();
            if (colorUtils != null) {
                arrayList.add(colorUtils);
            }
            isEnabledMessage = isEnabledMessage.getIsEnabledMessage();
        }
        return arrayList;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DebugCoroutineInfo(state=");
        sb.append(this._state);
        sb.append(",context=");
        sb.append(this.IsEnabledMessageCompanion.get());
        sb.append(')');
        return sb.toString();
    }
}

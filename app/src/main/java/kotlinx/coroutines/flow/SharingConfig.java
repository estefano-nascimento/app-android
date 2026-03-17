package kotlinx.coroutines.flow;

import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.channels.BufferOverflow;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B-\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fR\u0011\u0010\r\u001a\u00020\t8\u0006¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0011\u0010\u0011\u001a\u00020\u00058\u0006¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0012\u001a\u00020\u00078\u0006¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0017\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u00038\u0006¢\u0006\u0006\n\u0004\b\u0011\u0010\u0014"}, d2 = {"Lkotlinx/coroutines/flow/SharingConfig;", "T", "", "Lkotlinx/coroutines/flow/Flow;", "p0", "", "p1", "Lkotlinx/coroutines/channels/BufferOverflow;", "p2", "Lkotlin/coroutines/CoroutineContext;", "p3", "<init>", "(Lkotlinx/coroutines/flow/Flow;ILkotlinx/coroutines/channels/BufferOverflow;Lkotlin/coroutines/CoroutineContext;)V", "FlutterError", "Lkotlin/coroutines/CoroutineContext;", "ColorUtils", "I", "IsEnabledMessageCompanion", "ColorUtilsCompanion", "Lkotlinx/coroutines/channels/BufferOverflow;", "Lkotlinx/coroutines/flow/Flow;"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class SharingConfig<T> {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    public final int IsEnabledMessageCompanion;
    public final BufferOverflow ColorUtilsCompanion;
    public final CoroutineContext FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    public final Flow<T> ColorUtils;

    /* JADX WARN: Multi-variable type inference failed */
    public SharingConfig(Flow<? extends T> flow, int i, BufferOverflow bufferOverflow, CoroutineContext coroutineContext) {
        this.ColorUtils = flow;
        this.IsEnabledMessageCompanion = i;
        this.ColorUtilsCompanion = bufferOverflow;
        this.FlutterError = coroutineContext;
    }
}

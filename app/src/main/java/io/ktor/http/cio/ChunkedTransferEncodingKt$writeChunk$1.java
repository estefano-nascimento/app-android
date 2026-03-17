package io.ktor.http.cio;

import io.flutter.plugin.editing.SpellCheckPlugin;
import io.ktor.http.ContentDisposition;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\u0010\t\u001a\u0004\u0018\u00010\b*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00032\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006H\u0082@"}, d2 = {"Lio/ktor/utils/io/ByteWriteChannel;", "Lio/ktor/utils/io/bits/Memory;", "memory", "", SpellCheckPlugin.START_INDEX_KEY, SpellCheckPlugin.END_INDEX_KEY, "Lkotlin/coroutines/Continuation;", "continuation", "", "writeChunk"}, k = 3, mv = {1, 4, 1})
@DebugMetadata(ColorUtils = "writeChunk-xQX3x9Y", ColorUtilsCompanion = "ChunkedTransferEncoding.kt", FlutterError = "io.ktor.http.cio.ChunkedTransferEncodingKt", IsEnabledMessage = {0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 2, 2, 3, 3}, IsEnabledMessageCompanion = {167, 168, 170, 171}, ToggleMessage = {"L$0", "L$1", "I$0", "I$1", "I$2", "L$0", "L$1", "I$0", "I$1", "I$2", "L$0", "I$0", "L$0", "I$0"}, ToggleMessageCompanion = {"$this$writeChunk", "memory", SpellCheckPlugin.START_INDEX_KEY, SpellCheckPlugin.END_INDEX_KEY, ContentDisposition.Parameters.Size, "$this$writeChunk", "memory", SpellCheckPlugin.START_INDEX_KEY, SpellCheckPlugin.END_INDEX_KEY, ContentDisposition.Parameters.Size, "$this$writeChunk", ContentDisposition.Parameters.Size, "$this$writeChunk", ContentDisposition.Parameters.Size})
final class ChunkedTransferEncodingKt$writeChunk$1 extends ContinuationImpl {
    int I$0;
    int I$1;
    int I$2;
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return ChunkedTransferEncodingKt.m1506writeChunkxQX3x9Y(null, null, 0, 0, this);
    }

    ChunkedTransferEncodingKt$writeChunk$1(Continuation continuation) {
        super(continuation);
    }
}

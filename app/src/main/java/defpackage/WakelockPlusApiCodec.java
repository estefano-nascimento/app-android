package defpackage;

import com.appsamurai.storyly.exoplayer2.extractor.extractor.ts.TsExtractor;
import defpackage.IsEnabledMessage;
import defpackage.ToggleMessage;
import io.flutter.plugin.common.StandardMessageCodec;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0005\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\t\u0010\nJ!\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u000b2\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0014¢\u0006\u0004\b\r\u0010\u000e"}, d2 = {"LWakelockPlusApiCodec;", "Lio/flutter/plugin/common/StandardMessageCodec;", "<init>", "()V", "", "p0", "Ljava/nio/ByteBuffer;", "p1", "", "readValueOfType", "(BLjava/nio/ByteBuffer;)Ljava/lang/Object;", "Ljava/io/ByteArrayOutputStream;", "", "writeValue", "(Ljava/io/ByteArrayOutputStream;Ljava/lang/Object;)V"}, k = 1, mv = {1, 7, 1}, xi = 48)
final class WakelockPlusApiCodec extends StandardMessageCodec {
    public static final WakelockPlusApiCodec INSTANCE = new WakelockPlusApiCodec();

    private WakelockPlusApiCodec() {
    }

    @Override // io.flutter.plugin.common.StandardMessageCodec
    public final Object readValueOfType(byte p0, ByteBuffer p1) {
        Intrinsics.checkNotNullParameter(p1, "");
        if (p0 == -128) {
            Object value = readValue(p1);
            List list = value instanceof List ? (List) value : null;
            if (list == null) {
                return null;
            }
            IsEnabledMessage.Companion companion = IsEnabledMessage.INSTANCE;
            return IsEnabledMessage.Companion.FlutterError(list);
        }
        if (p0 == -127) {
            Object value2 = readValue(p1);
            List list2 = value2 instanceof List ? (List) value2 : null;
            if (list2 == null) {
                return null;
            }
            ToggleMessage.Companion companion2 = ToggleMessage.INSTANCE;
            return ToggleMessage.Companion.IsEnabledMessage(list2);
        }
        return super.readValueOfType(p0, p1);
    }

    @Override // io.flutter.plugin.common.StandardMessageCodec
    public final void writeValue(ByteArrayOutputStream p0, Object p1) throws IOException {
        Intrinsics.checkNotNullParameter(p0, "");
        if (p1 instanceof IsEnabledMessage) {
            p0.write(128);
            writeValue(p0, CollectionsKt.listOf(((IsEnabledMessage) p1).FlutterError));
        } else if (p1 instanceof ToggleMessage) {
            p0.write(TsExtractor.TS_STREAM_TYPE_AC3);
            writeValue(p0, CollectionsKt.listOf(((ToggleMessage) p1).IsEnabledMessageCompanion));
        } else {
            super.writeValue(p0, p1);
        }
    }
}

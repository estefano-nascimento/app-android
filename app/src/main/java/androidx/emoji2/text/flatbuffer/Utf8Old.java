package androidx.emoji2.text.flatbuffer;

import java.nio.ByteBuffer;
import java.nio.charset.CharsetDecoder;
import java.nio.charset.CharsetEncoder;
import java.nio.charset.StandardCharsets;
import java.util.function.Supplier;

/* JADX INFO: loaded from: classes6.dex */
public class Utf8Old extends Utf8 {
    private static final ThreadLocal<Cache> ColorUtilsCompanion = ThreadLocal.withInitial(new Supplier() { // from class: androidx.emoji2.text.flatbuffer.Utf8Old$$ExternalSyntheticLambda1
        @Override // java.util.function.Supplier
        public final Object get() {
            return Utf8Old.ColorUtilsCompanion();
        }
    });

    static class Cache {
        CharSequence ColorUtilsCompanion = null;
        ByteBuffer IsEnabledMessageCompanion = null;
        final CharsetEncoder IsEnabledMessage = StandardCharsets.UTF_8.newEncoder();
        final CharsetDecoder FlutterError = StandardCharsets.UTF_8.newDecoder();

        Cache() {
        }
    }

    static /* synthetic */ Cache ColorUtilsCompanion() {
        return new Cache();
    }
}

package androidx.emoji2.text.flatbuffer;

import java.nio.ByteBuffer;
import java.util.Comparator;

/* JADX INFO: loaded from: classes2.dex */
public class Table {
    private int ColorUtils;
    private int ColorUtilsCompanion;
    protected ByteBuffer FlutterError;
    Utf8 IsEnabledMessage = Utf8.ColorUtils();
    protected int IsEnabledMessageCompanion;

    protected static int Messages_gKt() {
        return 0;
    }

    protected final int IsEnabledMessage(int i) {
        if (i < this.ColorUtilsCompanion) {
            return this.FlutterError.getShort(this.ColorUtils + i);
        }
        return 0;
    }

    protected final int IsEnabledMessageCompanion(int i) {
        return i + this.FlutterError.getInt(i);
    }

    protected final int FlutterError(int i) {
        int i2 = i + this.IsEnabledMessageCompanion;
        return this.FlutterError.getInt(i2 + this.FlutterError.getInt(i2));
    }

    protected final int ColorUtilsCompanion(int i) {
        int i2 = i + this.IsEnabledMessageCompanion;
        return i2 + this.FlutterError.getInt(i2) + 4;
    }

    /* JADX INFO: renamed from: androidx.emoji2.text.flatbuffer.Table$1, reason: invalid class name */
    class AnonymousClass1 implements Comparator<Integer> {
        final /* synthetic */ Table ColorUtilsCompanion;
        final /* synthetic */ ByteBuffer FlutterError;

        @Override // java.util.Comparator
        public /* synthetic */ int compare(Integer num, Integer num2) {
            return Table.Messages_gKt();
        }
    }

    protected final void ColorUtilsCompanion(int i, ByteBuffer byteBuffer) {
        short s;
        this.FlutterError = byteBuffer;
        if (byteBuffer != null) {
            this.IsEnabledMessageCompanion = i;
            int i2 = i - byteBuffer.getInt(i);
            this.ColorUtils = i2;
            s = this.FlutterError.getShort(i2);
        } else {
            s = 0;
            this.IsEnabledMessageCompanion = 0;
            this.ColorUtils = 0;
        }
        this.ColorUtilsCompanion = s;
    }
}

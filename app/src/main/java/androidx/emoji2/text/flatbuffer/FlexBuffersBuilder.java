package androidx.emoji2.text.flatbuffer;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;

/* JADX INFO: loaded from: classes6.dex */
public class FlexBuffersBuilder {
    private final HashMap<String, Integer> ColorUtils;
    private final int ColorUtilsCompanion;
    private final ReadWriteBuf FlutterError;
    private Comparator<Value> IsEnabledMessage;
    private boolean IsEnabledMessageCompanion;
    private final HashMap<String, Integer> Messages_gKt;
    private final ArrayList<Value> WakelockPlusApi;

    static class Value {
        int IsEnabledMessage;
    }

    private FlexBuffersBuilder(byte b) {
        this(new ArrayReadWriteBuf(256));
    }

    public FlexBuffersBuilder() {
        this((byte) 0);
    }

    private FlexBuffersBuilder(ReadWriteBuf readWriteBuf) {
        this.WakelockPlusApi = new ArrayList<>();
        this.ColorUtils = new HashMap<>();
        this.Messages_gKt = new HashMap<>();
        this.IsEnabledMessageCompanion = false;
        this.IsEnabledMessage = new Comparator<Value>() { // from class: androidx.emoji2.text.flatbuffer.FlexBuffersBuilder.1
            @Override // java.util.Comparator
            public /* synthetic */ int compare(Value value, Value value2) {
                byte bColorUtils;
                byte bColorUtils2;
                int i = value.IsEnabledMessage;
                int i2 = value2.IsEnabledMessage;
                do {
                    bColorUtils = FlexBuffersBuilder.this.FlutterError.ColorUtils(i);
                    bColorUtils2 = FlexBuffersBuilder.this.FlutterError.ColorUtils(i2);
                    if (bColorUtils == 0) {
                        return bColorUtils - bColorUtils2;
                    }
                    i++;
                    i2++;
                } while (bColorUtils == bColorUtils2);
                return bColorUtils - bColorUtils2;
            }
        };
        this.FlutterError = readWriteBuf;
        this.ColorUtilsCompanion = 1;
    }
}

package com.airbnb.lottie.parser.moshi;

import java.io.Closeable;
import java.io.IOException;
import java.util.Arrays;
import okio.Buffer;
import okio.BufferedSource;
import okio.ByteString;

/* JADX INFO: loaded from: classes4.dex */
public abstract class JsonReader implements Closeable {
    private static final String[] Messages_gKt = new String[128];
    boolean FlutterError;
    boolean IsEnabledMessageCompanion;
    int ToggleMessageCompanion;
    int[] ColorUtilsCompanion = new int[32];
    String[] IsEnabledMessage = new String[32];
    int[] ColorUtils = new int[32];

    public enum Token {
        BEGIN_ARRAY,
        END_ARRAY,
        BEGIN_OBJECT,
        END_OBJECT,
        NAME,
        STRING,
        NUMBER,
        BOOLEAN,
        NULL,
        END_DOCUMENT
    }

    public abstract void ColorUtils() throws IOException;

    public abstract void ColorUtilsCompanion() throws IOException;

    public abstract void FlutterError() throws IOException;

    public abstract int IsEnabledMessage(Options options) throws IOException;

    public abstract void IsEnabledMessage() throws IOException;

    public abstract boolean IsEnabledMessageCompanion() throws IOException;

    public abstract String Messages_gKt() throws IOException;

    public abstract boolean ToggleMessage() throws IOException;

    public abstract int ToggleMessageCompanion() throws IOException;

    public abstract double WakelockPlusApi() throws IOException;

    public abstract void WakelockPlusApiCodec() throws IOException;

    public abstract String WakelockPlusApiCompanion() throws IOException;

    public abstract Token WakelockPlusApiCompanionExternalSyntheticLambda1() throws IOException;

    public abstract void WakelockPlusApiCompanioncodec2() throws IOException;

    /* JADX WARN: Removed duplicated region for block: B:16:0x002b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    static /* synthetic */ void IsEnabledMessageCompanion(okio.BufferedSink r7, java.lang.String r8) throws java.io.IOException {
        /*
            java.lang.String[] r0 = com.airbnb.lottie.parser.moshi.JsonReader.Messages_gKt
            r1 = 34
            r7.FlutterError(r1)
            int r2 = r8.length()
            r3 = 0
            r4 = r3
        Ld:
            if (r3 >= r2) goto L36
            char r5 = r8.charAt(r3)
            r6 = 128(0x80, float:1.8E-43)
            if (r5 >= r6) goto L1c
            r5 = r0[r5]
            if (r5 != 0) goto L29
            goto L33
        L1c:
            r6 = 8232(0x2028, float:1.1535E-41)
            if (r5 != r6) goto L23
            java.lang.String r5 = "\\u2028"
            goto L29
        L23:
            r6 = 8233(0x2029, float:1.1537E-41)
            if (r5 != r6) goto L33
            java.lang.String r5 = "\\u2029"
        L29:
            if (r4 >= r3) goto L2e
            r7.FlutterError(r8, r4, r3)
        L2e:
            r7.ColorUtilsCompanion(r5)
            int r4 = r3 + 1
        L33:
            int r3 = r3 + 1
            goto Ld
        L36:
            if (r4 >= r2) goto L3b
            r7.FlutterError(r8, r4, r2)
        L3b:
            r7.FlutterError(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.airbnb.lottie.parser.moshi.JsonReader.IsEnabledMessageCompanion(okio.BufferedSink, java.lang.String):void");
    }

    static {
        for (int i = 0; i <= 31; i++) {
            Messages_gKt[i] = String.format("\\u%04x", Integer.valueOf(i));
        }
        String[] strArr = Messages_gKt;
        strArr[34] = "\\\"";
        strArr[92] = "\\\\";
        strArr[9] = "\\t";
        strArr[8] = "\\b";
        strArr[10] = "\\n";
        strArr[13] = "\\r";
        strArr[12] = "\\f";
    }

    public static JsonReader IsEnabledMessage(BufferedSource bufferedSource) {
        return new JsonUtf8Reader(bufferedSource);
    }

    JsonReader() {
    }

    final void FlutterError(int i) {
        int i2 = this.ToggleMessageCompanion;
        int[] iArr = this.ColorUtilsCompanion;
        if (i2 == iArr.length) {
            if (i2 == 256) {
                StringBuilder sb = new StringBuilder("Nesting too deep at ");
                sb.append(JsonScope.IsEnabledMessageCompanion(this.ToggleMessageCompanion, this.ColorUtilsCompanion, this.IsEnabledMessage, this.ColorUtils));
                throw new JsonDataException(sb.toString());
            }
            this.ColorUtilsCompanion = Arrays.copyOf(iArr, iArr.length * 2);
            String[] strArr = this.IsEnabledMessage;
            this.IsEnabledMessage = (String[]) Arrays.copyOf(strArr, strArr.length * 2);
            int[] iArr2 = this.ColorUtils;
            this.ColorUtils = Arrays.copyOf(iArr2, iArr2.length * 2);
        }
        int[] iArr3 = this.ColorUtilsCompanion;
        int i3 = this.ToggleMessageCompanion;
        this.ToggleMessageCompanion = i3 + 1;
        iArr3[i3] = i;
    }

    final JsonEncodingException ColorUtils(String str) throws JsonEncodingException {
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(" at path ");
        sb.append(JsonScope.IsEnabledMessageCompanion(this.ToggleMessageCompanion, this.ColorUtilsCompanion, this.IsEnabledMessage, this.ColorUtils));
        throw new JsonEncodingException(sb.toString());
    }

    public static final class Options {
        final String[] ColorUtils;
        final okio.Options FlutterError;

        private Options(String[] strArr, okio.Options options) {
            this.ColorUtils = strArr;
            this.FlutterError = options;
        }

        public static Options FlutterError(String... strArr) {
            try {
                ByteString[] byteStringArr = new ByteString[strArr.length];
                Buffer buffer = new Buffer();
                for (int i = 0; i < strArr.length; i++) {
                    JsonReader.IsEnabledMessageCompanion(buffer, strArr[i]);
                    buffer.Messages_gKt();
                    byteStringArr[i] = buffer.ColorUtils(buffer.size);
                }
                return new Options((String[]) strArr.clone(), okio.Options.FlutterError(byteStringArr));
            } catch (IOException e) {
                throw new AssertionError(e);
            }
        }
    }
}

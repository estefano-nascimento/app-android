package org.apache.commons.codec.language;

import io.ktor.util.date.GMTDateParser;
import org.apache.commons.codec.EncoderException;
import org.apache.commons.codec.StringEncoder;
import org.bouncycastle.pqc.math.linearalgebra.Matrix;

/* JADX INFO: loaded from: classes11.dex */
public class ColognePhonetic implements StringEncoder {
    private static final char[] FlutterError = {'A', 'E', 'I', 'J', 'O', Matrix.MATRIX_TYPE_RANDOM_UT, GMTDateParser.YEAR};
    private static final char[] ToggleMessageCompanion = {'S', 'C', Matrix.MATRIX_TYPE_ZERO};
    private static final char[] WakelockPlusApi = {'W', 'F', 'P', 'V'};
    private static final char[] ColorUtilsCompanion = {'G', 'K', 'Q'};
    private static final char[] ColorUtils = {'C', 'K', 'Q'};
    private static final char[] IsEnabledMessage = {'A', 'H', 'K', Matrix.MATRIX_TYPE_RANDOM_LT, 'O', 'Q', Matrix.MATRIX_TYPE_RANDOM_REGULAR, Matrix.MATRIX_TYPE_RANDOM_UT, 'X'};
    private static final char[] Messages_gKt = {'S', Matrix.MATRIX_TYPE_ZERO};
    private static final char[] IsEnabledMessageCompanion = {'A', 'H', 'O', Matrix.MATRIX_TYPE_RANDOM_UT, 'K', 'Q', 'X'};
    private static final char[] WakelockPlusApiCompanion = {'T', 'D', 'X'};
    private static final char[][] ToggleMessage = {new char[]{196, 'A'}, new char[]{220, Matrix.MATRIX_TYPE_RANDOM_UT}, new char[]{214, 'O'}, new char[]{223, 'S'}};

    abstract class CologneBuffer {
        protected int FlutterError;
        protected final char[] IsEnabledMessageCompanion;

        protected abstract char[] IsEnabledMessageCompanion(int i);

        public CologneBuffer(char[] cArr) {
            this.FlutterError = 0;
            this.IsEnabledMessageCompanion = cArr;
            this.FlutterError = cArr.length;
        }

        public CologneBuffer(int i) {
            this.FlutterError = 0;
            this.IsEnabledMessageCompanion = new char[i];
            this.FlutterError = 0;
        }

        public String toString() {
            return new String(IsEnabledMessageCompanion(this.FlutterError));
        }

        public final int IsEnabledMessage() {
            return this.FlutterError;
        }
    }

    class CologneOutputBuffer extends CologneBuffer {
        public CologneOutputBuffer(int i) {
            super(i);
        }

        public final void IsEnabledMessageCompanion(char c) {
            this.IsEnabledMessageCompanion[this.FlutterError] = c;
            this.FlutterError++;
        }

        @Override // org.apache.commons.codec.language.ColognePhonetic.CologneBuffer
        protected final char[] IsEnabledMessageCompanion(int i) {
            char[] cArr = new char[i];
            System.arraycopy(this.IsEnabledMessageCompanion, 0, cArr, 0, i);
            return cArr;
        }
    }

    class CologneInputBuffer extends CologneBuffer {
        public CologneInputBuffer(char[] cArr) {
            super(cArr);
        }

        public final void ColorUtils() {
            this.FlutterError++;
            this.IsEnabledMessageCompanion[this.IsEnabledMessageCompanion.length - this.FlutterError] = 'S';
        }

        @Override // org.apache.commons.codec.language.ColognePhonetic.CologneBuffer
        protected final char[] IsEnabledMessageCompanion(int i) {
            char[] cArr = new char[i];
            System.arraycopy(this.IsEnabledMessageCompanion, this.IsEnabledMessageCompanion.length - this.FlutterError, cArr, 0, i);
            return cArr;
        }

        public final char IsEnabledMessageCompanion() {
            return this.IsEnabledMessageCompanion[this.IsEnabledMessageCompanion.length - this.FlutterError];
        }

        public final char ColorUtilsCompanion() {
            this.FlutterError--;
            return this.IsEnabledMessageCompanion[this.IsEnabledMessageCompanion.length - this.FlutterError];
        }
    }

    @Override // org.apache.commons.codec.Encoder
    public final Object IsEnabledMessageCompanion(Object obj) throws EncoderException {
        if (!(obj instanceof String)) {
            StringBuilder sb = new StringBuilder("This method's parameter was expected to be of the type ");
            sb.append(String.class.getName());
            sb.append(". But actually it was of the type ");
            sb.append(obj.getClass().getName());
            sb.append(".");
            throw new EncoderException(sb.toString());
        }
        return IsEnabledMessage((String) obj);
    }

    /* JADX WARN: Removed duplicated region for block: B:112:0x013d A[EDGE_INSN: B:153:0x013d->B:112:0x013d BREAK  A[LOOP:8: B:83:0x00fa->B:87:0x0101], EDGE_INSN: B:112:0x013d->B:118:0x014d BREAK  A[LOOP:10: B:95:0x0118->B:99:0x011f]] */
    /* JADX WARN: Removed duplicated region for block: B:144:0x00b6 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00ab  */
    @Override // org.apache.commons.codec.StringEncoder
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.String IsEnabledMessage(java.lang.String r17) {
        /*
            Method dump skipped, instruction units count: 365
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.codec.language.ColognePhonetic.IsEnabledMessage(java.lang.String):java.lang.String");
    }
}

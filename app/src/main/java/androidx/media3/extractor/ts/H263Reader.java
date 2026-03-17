package androidx.media3.extractor.ts;

import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.container.NalUnitUtil;
import androidx.media3.extractor.ExtractorOutput;
import androidx.media3.extractor.TrackOutput;
import androidx.media3.extractor.ts.TsPayloadReader;
import com.appsamurai.storyly.exoplayer2.common.C;
import java.util.Arrays;

/* JADX INFO: loaded from: classes6.dex */
public final class H263Reader implements ElementaryStreamReader {
    private static final float[] FlutterError = {1.0f, 1.0f, 1.0909091f, 0.90909094f, 1.4545455f, 1.2121212f, 1.0f};
    private boolean ColorUtils;
    private final CsdBuffer ColorUtilsCompanion;
    private TrackOutput IsEnabledMessage;
    private String IsEnabledMessageCompanion;
    private long Messages_gKt;
    private long ToggleMessage;
    private final NalUnitTargetBuffer ToggleMessageCompanion;
    private final boolean[] WakelockPlusApi;
    private final UserDataReader WakelockPlusApiCodec;
    private SampleReader WakelockPlusApiCompanion;
    private final ParsableByteArray WakelockPlusApiCompanionExternalSyntheticLambda0;

    public H263Reader() {
        this(null);
    }

    H263Reader(UserDataReader userDataReader) {
        ParsableByteArray parsableByteArray;
        this.WakelockPlusApiCodec = userDataReader;
        this.WakelockPlusApi = new boolean[4];
        this.ColorUtilsCompanion = new CsdBuffer();
        this.Messages_gKt = C.TIME_UNSET;
        if (userDataReader != null) {
            this.ToggleMessageCompanion = new NalUnitTargetBuffer(178);
            parsableByteArray = new ParsableByteArray();
        } else {
            parsableByteArray = null;
            this.ToggleMessageCompanion = null;
        }
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = parsableByteArray;
    }

    @Override // androidx.media3.extractor.ts.ElementaryStreamReader
    public final void IsEnabledMessage() {
        NalUnitUtil.ColorUtilsCompanion(this.WakelockPlusApi);
        CsdBuffer csdBuffer = this.ColorUtilsCompanion;
        csdBuffer.IsEnabledMessage = false;
        csdBuffer.ColorUtils = 0;
        csdBuffer.ColorUtilsCompanion = 0;
        SampleReader sampleReader = this.WakelockPlusApiCompanion;
        if (sampleReader != null) {
            sampleReader.IsEnabledMessage = false;
            sampleReader.ColorUtilsCompanion = false;
            sampleReader.IsEnabledMessageCompanion = false;
            sampleReader.FlutterError = -1;
        }
        NalUnitTargetBuffer nalUnitTargetBuffer = this.ToggleMessageCompanion;
        if (nalUnitTargetBuffer != null) {
            nalUnitTargetBuffer.ColorUtils = false;
            nalUnitTargetBuffer.IsEnabledMessageCompanion = false;
        }
        this.ToggleMessage = 0L;
        this.Messages_gKt = C.TIME_UNSET;
    }

    @Override // androidx.media3.extractor.ts.ElementaryStreamReader
    public final void FlutterError(ExtractorOutput extractorOutput, TsPayloadReader.TrackIdGenerator trackIdGenerator) {
        trackIdGenerator.FlutterError();
        if (trackIdGenerator.ColorUtils != Integer.MIN_VALUE) {
            this.IsEnabledMessageCompanion = trackIdGenerator.IsEnabledMessage;
            if (trackIdGenerator.ColorUtils != Integer.MIN_VALUE) {
                TrackOutput trackOutputIsEnabledMessage = extractorOutput.IsEnabledMessage(trackIdGenerator.ColorUtils, 2);
                this.IsEnabledMessage = trackOutputIsEnabledMessage;
                this.WakelockPlusApiCompanion = new SampleReader(trackOutputIsEnabledMessage);
                UserDataReader userDataReader = this.WakelockPlusApiCodec;
                if (userDataReader != null) {
                    userDataReader.ColorUtilsCompanion(extractorOutput, trackIdGenerator);
                    return;
                }
                return;
            }
            throw new IllegalStateException("generateNewId() must be called before retrieving ids.");
        }
        throw new IllegalStateException("generateNewId() must be called before retrieving ids.");
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0251  */
    @Override // androidx.media3.extractor.ts.ElementaryStreamReader
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void IsEnabledMessage(androidx.media3.common.util.ParsableByteArray r18) {
        /*
            Method dump skipped, instruction units count: 645
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.extractor.ts.H263Reader.IsEnabledMessage(androidx.media3.common.util.ParsableByteArray):void");
    }

    @Override // androidx.media3.extractor.ts.ElementaryStreamReader
    public final void ColorUtilsCompanion(boolean z) {
        Assertions.IsEnabledMessageCompanion(this.WakelockPlusApiCompanion);
        if (z) {
            this.WakelockPlusApiCompanion.IsEnabledMessage(this.ToggleMessage, 0, this.ColorUtils);
            SampleReader sampleReader = this.WakelockPlusApiCompanion;
            sampleReader.IsEnabledMessage = false;
            sampleReader.ColorUtilsCompanion = false;
            sampleReader.IsEnabledMessageCompanion = false;
            sampleReader.FlutterError = -1;
        }
    }

    static final class CsdBuffer {
        static final byte[] FlutterError = {0, 0, 1};
        public int ColorUtils;
        int ColorUtilsCompanion;
        boolean IsEnabledMessage;
        public byte[] IsEnabledMessageCompanion = new byte[128];
        public int Messages_gKt;

        public final void IsEnabledMessageCompanion(byte[] bArr, int i, int i2) {
            if (this.IsEnabledMessage) {
                int i3 = i2 - i;
                byte[] bArr2 = this.IsEnabledMessageCompanion;
                int length = bArr2.length;
                int i4 = this.ColorUtils + i3;
                if (length < i4) {
                    this.IsEnabledMessageCompanion = Arrays.copyOf(bArr2, i4 * 2);
                }
                System.arraycopy(bArr, i, this.IsEnabledMessageCompanion, this.ColorUtils, i3);
                this.ColorUtils += i3;
            }
        }
    }

    static final class SampleReader {
        long ColorUtils;
        boolean ColorUtilsCompanion;
        int FlutterError;
        boolean IsEnabledMessage;
        boolean IsEnabledMessageCompanion;
        private final TrackOutput Messages_gKt;
        private long ToggleMessageCompanion;
        int WakelockPlusApiCompanion;

        public SampleReader(TrackOutput trackOutput) {
            this.Messages_gKt = trackOutput;
        }

        public final void ColorUtils(byte[] bArr, int i, int i2) {
            if (this.ColorUtilsCompanion) {
                int i3 = this.WakelockPlusApiCompanion;
                int i4 = (i + 1) - i3;
                if (i4 >= i2) {
                    this.WakelockPlusApiCompanion = i3 + (i2 - i);
                } else {
                    this.IsEnabledMessageCompanion = ((bArr[i4] & 192) >> 6) == 0;
                    this.ColorUtilsCompanion = false;
                }
            }
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        public final void IsEnabledMessage(long j, int i, boolean z) {
            Assertions.FlutterError(this.ColorUtils != C.TIME_UNSET);
            if (this.FlutterError == 182 && z && this.IsEnabledMessage) {
                this.Messages_gKt.ColorUtilsCompanion(this.ColorUtils, this.IsEnabledMessageCompanion ? 1 : 0, (int) (j - this.ToggleMessageCompanion), i, null);
            }
            if (this.FlutterError != 179) {
                this.ToggleMessageCompanion = j;
            }
        }
    }

    @Override // androidx.media3.extractor.ts.ElementaryStreamReader
    public final void FlutterError(long j, int i) {
        this.Messages_gKt = j;
    }
}

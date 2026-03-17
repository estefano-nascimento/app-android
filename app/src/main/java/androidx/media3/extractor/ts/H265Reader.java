package androidx.media3.extractor.ts;

import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.Util;
import androidx.media3.container.NalUnitUtil;
import androidx.media3.extractor.ExtractorOutput;
import androidx.media3.extractor.TrackOutput;
import androidx.media3.extractor.ts.TsPayloadReader;
import com.appsamurai.storyly.exoplayer2.common.C;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;

/* JADX INFO: loaded from: classes6.dex */
public final class H265Reader implements ElementaryStreamReader {
    private String ColorUtils;
    private boolean FlutterError;
    private TrackOutput IsEnabledMessage;
    private SampleReader ToggleMessageCompanion;
    private final SeiReader WakelockPlusApi;
    private long WakelockPlusApiCompanioncodec2;
    private final boolean[] WakelockPlusApiCompanion = new boolean[3];
    private final NalUnitTargetBuffer ArtificialStackFrames = new NalUnitTargetBuffer(32);
    private final NalUnitTargetBuffer WakelockPlusApiCompanionExternalSyntheticLambda0 = new NalUnitTargetBuffer(33);
    private final NalUnitTargetBuffer IsEnabledMessageCompanion = new NalUnitTargetBuffer(34);
    private final NalUnitTargetBuffer Messages_gKt = new NalUnitTargetBuffer(39);
    private final NalUnitTargetBuffer WakelockPlusApiCompanionExternalSyntheticLambda1 = new NalUnitTargetBuffer(40);
    private long ColorUtilsCompanion = C.TIME_UNSET;
    private final ParsableByteArray ToggleMessage = new ParsableByteArray();

    public H265Reader(SeiReader seiReader) {
        this.WakelockPlusApi = seiReader;
    }

    @Override // androidx.media3.extractor.ts.ElementaryStreamReader
    public final void IsEnabledMessage() {
        this.WakelockPlusApiCompanioncodec2 = 0L;
        this.ColorUtilsCompanion = C.TIME_UNSET;
        NalUnitUtil.ColorUtilsCompanion(this.WakelockPlusApiCompanion);
        NalUnitTargetBuffer nalUnitTargetBuffer = this.ArtificialStackFrames;
        nalUnitTargetBuffer.ColorUtils = false;
        nalUnitTargetBuffer.IsEnabledMessageCompanion = false;
        NalUnitTargetBuffer nalUnitTargetBuffer2 = this.WakelockPlusApiCompanionExternalSyntheticLambda0;
        nalUnitTargetBuffer2.ColorUtils = false;
        nalUnitTargetBuffer2.IsEnabledMessageCompanion = false;
        NalUnitTargetBuffer nalUnitTargetBuffer3 = this.IsEnabledMessageCompanion;
        nalUnitTargetBuffer3.ColorUtils = false;
        nalUnitTargetBuffer3.IsEnabledMessageCompanion = false;
        NalUnitTargetBuffer nalUnitTargetBuffer4 = this.Messages_gKt;
        nalUnitTargetBuffer4.ColorUtils = false;
        nalUnitTargetBuffer4.IsEnabledMessageCompanion = false;
        NalUnitTargetBuffer nalUnitTargetBuffer5 = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
        nalUnitTargetBuffer5.ColorUtils = false;
        nalUnitTargetBuffer5.IsEnabledMessageCompanion = false;
        SampleReader sampleReader = this.ToggleMessageCompanion;
        if (sampleReader != null) {
            sampleReader.ColorUtils = false;
            sampleReader.IsEnabledMessage = false;
            sampleReader.FlutterError = false;
            sampleReader.Messages_gKt = false;
            sampleReader.ToggleMessageCompanion = false;
        }
    }

    @Override // androidx.media3.extractor.ts.ElementaryStreamReader
    public final void FlutterError(ExtractorOutput extractorOutput, TsPayloadReader.TrackIdGenerator trackIdGenerator) {
        trackIdGenerator.FlutterError();
        if (trackIdGenerator.ColorUtils != Integer.MIN_VALUE) {
            this.ColorUtils = trackIdGenerator.IsEnabledMessage;
            if (trackIdGenerator.ColorUtils != Integer.MIN_VALUE) {
                TrackOutput trackOutputIsEnabledMessage = extractorOutput.IsEnabledMessage(trackIdGenerator.ColorUtils, 2);
                this.IsEnabledMessage = trackOutputIsEnabledMessage;
                this.ToggleMessageCompanion = new SampleReader(trackOutputIsEnabledMessage);
                this.WakelockPlusApi.IsEnabledMessage(extractorOutput, trackIdGenerator);
                return;
            }
            throw new IllegalStateException("generateNewId() must be called before retrieving ids.");
        }
        throw new IllegalStateException("generateNewId() must be called before retrieving ids.");
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x018d  */
    /* JADX WARN: Type inference failed for: r1v29 */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9, types: [boolean, int] */
    @Override // androidx.media3.extractor.ts.ElementaryStreamReader
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void IsEnabledMessage(androidx.media3.common.util.ParsableByteArray r28) {
        /*
            Method dump skipped, instruction units count: 655
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.extractor.ts.H265Reader.IsEnabledMessage(androidx.media3.common.util.ParsableByteArray):void");
    }

    @Override // androidx.media3.extractor.ts.ElementaryStreamReader
    public final void ColorUtilsCompanion(boolean z) {
        Assertions.IsEnabledMessageCompanion(this.IsEnabledMessage);
        Util.ColorUtilsCompanion(this.ToggleMessageCompanion);
        if (z) {
            SampleReader sampleReader = this.ToggleMessageCompanion;
            long j = this.WakelockPlusApiCompanioncodec2;
            sampleReader.WakelockPlusApiCompanion = sampleReader.IsEnabledMessageCompanion;
            sampleReader.IsEnabledMessageCompanion((int) (j - sampleReader.WakelockPlusApi));
            sampleReader.WakelockPlusApiCompanionExternalSyntheticLambda0 = sampleReader.WakelockPlusApi;
            sampleReader.WakelockPlusApi = j;
            sampleReader.IsEnabledMessageCompanion(0);
            sampleReader.Messages_gKt = false;
        }
    }

    @RequiresNonNull
    private void ColorUtilsCompanion(byte[] bArr, int i, int i2) {
        SampleReader sampleReader = this.ToggleMessageCompanion;
        if (sampleReader.ColorUtils) {
            int i3 = sampleReader.ColorUtilsCompanion;
            int i4 = (i + 2) - i3;
            if (i4 < i2) {
                sampleReader.IsEnabledMessage = (bArr[i4] & 128) != 0;
                sampleReader.ColorUtils = false;
            } else {
                sampleReader.ColorUtilsCompanion = i3 + (i2 - i);
            }
        }
        if (!this.FlutterError) {
            this.ArtificialStackFrames.ColorUtils(bArr, i, i2);
            this.WakelockPlusApiCompanionExternalSyntheticLambda0.ColorUtils(bArr, i, i2);
            this.IsEnabledMessageCompanion.ColorUtils(bArr, i, i2);
        }
        this.Messages_gKt.ColorUtils(bArr, i, i2);
        this.WakelockPlusApiCompanionExternalSyntheticLambda1.ColorUtils(bArr, i, i2);
    }

    static final class SampleReader {
        boolean ColorUtils;
        int ColorUtilsCompanion;
        boolean FlutterError;
        boolean IsEnabledMessage;
        boolean IsEnabledMessageCompanion;
        boolean Messages_gKt;
        long ToggleMessage;
        boolean ToggleMessageCompanion;
        long WakelockPlusApi;
        long WakelockPlusApiCodec;
        boolean WakelockPlusApiCompanion;
        long WakelockPlusApiCompanionExternalSyntheticLambda0;
        private final TrackOutput WakelockPlusApiCompanionExternalSyntheticLambda1;

        static boolean FlutterError(int i) {
            return (32 <= i && i <= 35) || i == 39;
        }

        static boolean IsEnabledMessage(int i) {
            return i < 32 || i == 40;
        }

        public SampleReader(TrackOutput trackOutput) {
            this.WakelockPlusApiCompanionExternalSyntheticLambda1 = trackOutput;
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
        final void IsEnabledMessageCompanion(int i) {
            long j = this.WakelockPlusApiCodec;
            if (j == C.TIME_UNSET) {
                return;
            }
            boolean z = this.WakelockPlusApiCompanion;
            this.WakelockPlusApiCompanionExternalSyntheticLambda1.ColorUtilsCompanion(j, z ? 1 : 0, (int) (this.WakelockPlusApi - this.WakelockPlusApiCompanionExternalSyntheticLambda0), i, null);
        }
    }

    @Override // androidx.media3.extractor.ts.ElementaryStreamReader
    public final void FlutterError(long j, int i) {
        this.ColorUtilsCompanion = j;
    }
}

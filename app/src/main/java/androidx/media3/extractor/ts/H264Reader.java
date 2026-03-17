package androidx.media3.extractor.ts;

import android.util.SparseArray;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.Util;
import androidx.media3.container.NalUnitUtil;
import androidx.media3.container.ParsableNalUnitBitArray;
import androidx.media3.extractor.ExtractorOutput;
import androidx.media3.extractor.TrackOutput;
import androidx.media3.extractor.ts.TsPayloadReader;
import com.appsamurai.storyly.exoplayer2.common.C;

/* JADX INFO: loaded from: classes6.dex */
public final class H264Reader implements ElementaryStreamReader {
    private final boolean ColorUtils;
    private TrackOutput ColorUtilsCompanion;
    private String FlutterError;
    private final boolean IsEnabledMessage;
    private boolean IsEnabledMessageCompanion;
    private boolean Messages_gKt;
    private SampleReader WakelockPlusApi;
    private long WakelockPlusApiCodec;
    private final SeiReader WakelockPlusApiCompanionExternalSyntheticLambda0;
    private final boolean[] ToggleMessageCompanion = new boolean[3];
    private final NalUnitTargetBuffer WakelockPlusApiCompanioncodec2 = new NalUnitTargetBuffer(7);
    private final NalUnitTargetBuffer WakelockPlusApiCompanion = new NalUnitTargetBuffer(8);
    private final NalUnitTargetBuffer WakelockPlusApiCompanionExternalSyntheticLambda1 = new NalUnitTargetBuffer(6);
    private long ToggleMessage = C.TIME_UNSET;
    private final ParsableByteArray ArtificialStackFrames = new ParsableByteArray();

    public H264Reader(SeiReader seiReader, boolean z, boolean z2) {
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = seiReader;
        this.ColorUtils = z;
        this.IsEnabledMessage = z2;
    }

    @Override // androidx.media3.extractor.ts.ElementaryStreamReader
    public final void IsEnabledMessage() {
        this.WakelockPlusApiCodec = 0L;
        this.Messages_gKt = false;
        this.ToggleMessage = C.TIME_UNSET;
        NalUnitUtil.ColorUtilsCompanion(this.ToggleMessageCompanion);
        NalUnitTargetBuffer nalUnitTargetBuffer = this.WakelockPlusApiCompanioncodec2;
        nalUnitTargetBuffer.ColorUtils = false;
        nalUnitTargetBuffer.IsEnabledMessageCompanion = false;
        NalUnitTargetBuffer nalUnitTargetBuffer2 = this.WakelockPlusApiCompanion;
        nalUnitTargetBuffer2.ColorUtils = false;
        nalUnitTargetBuffer2.IsEnabledMessageCompanion = false;
        NalUnitTargetBuffer nalUnitTargetBuffer3 = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
        nalUnitTargetBuffer3.ColorUtils = false;
        nalUnitTargetBuffer3.IsEnabledMessageCompanion = false;
        SampleReader sampleReader = this.WakelockPlusApi;
        if (sampleReader != null) {
            sampleReader.WakelockPlusApi = false;
            sampleReader.WakelockPlusApiCompanionExternalSyntheticLambda1 = false;
            SampleReader.SliceHeaderData sliceHeaderData = sampleReader._CREATION;
            sliceHeaderData.ToggleMessageCompanion = false;
            sliceHeaderData.WakelockPlusApiCompanionExternalSyntheticLambda1 = false;
        }
    }

    @Override // androidx.media3.extractor.ts.ElementaryStreamReader
    public final void FlutterError(ExtractorOutput extractorOutput, TsPayloadReader.TrackIdGenerator trackIdGenerator) {
        trackIdGenerator.FlutterError();
        if (trackIdGenerator.ColorUtils != Integer.MIN_VALUE) {
            this.FlutterError = trackIdGenerator.IsEnabledMessage;
            if (trackIdGenerator.ColorUtils != Integer.MIN_VALUE) {
                TrackOutput trackOutputIsEnabledMessage = extractorOutput.IsEnabledMessage(trackIdGenerator.ColorUtils, 2);
                this.ColorUtilsCompanion = trackOutputIsEnabledMessage;
                this.WakelockPlusApi = new SampleReader(trackOutputIsEnabledMessage, this.ColorUtils, this.IsEnabledMessage);
                this.WakelockPlusApiCompanionExternalSyntheticLambda0.IsEnabledMessage(extractorOutput, trackIdGenerator);
                return;
            }
            throw new IllegalStateException("generateNewId() must be called before retrieving ids.");
        }
        throw new IllegalStateException("generateNewId() must be called before retrieving ids.");
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0259  */
    @Override // androidx.media3.extractor.ts.ElementaryStreamReader
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void IsEnabledMessage(androidx.media3.common.util.ParsableByteArray r19) {
        /*
            Method dump skipped, instruction units count: 627
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.extractor.ts.H264Reader.IsEnabledMessage(androidx.media3.common.util.ParsableByteArray):void");
    }

    @Override // androidx.media3.extractor.ts.ElementaryStreamReader
    public final void ColorUtilsCompanion(boolean z) {
        Assertions.IsEnabledMessageCompanion(this.ColorUtilsCompanion);
        Util.ColorUtilsCompanion(this.WakelockPlusApi);
        if (z) {
            SampleReader sampleReader = this.WakelockPlusApi;
            long j = this.WakelockPlusApiCodec;
            sampleReader.IsEnabledMessageCompanion();
            sampleReader.ToggleMessage = j;
            sampleReader.IsEnabledMessageCompanion(0);
            sampleReader.WakelockPlusApiCompanionExternalSyntheticLambda1 = false;
        }
    }

    static final class SampleReader {
        boolean ArtificialStackFrames;
        final ParsableNalUnitBitArray ColorUtils;
        final boolean ColorUtilsCompanion;
        int FlutterError;
        long ICustomTabsCallback;
        final boolean IsEnabledMessage;
        byte[] IsEnabledMessageCompanion;
        long Messages_gKt;
        long ToggleMessage;
        SliceHeaderData WakelockPlusApiCodec;
        int WakelockPlusApiCompanion;
        boolean WakelockPlusApiCompanionExternalSyntheticLambda0;
        long WakelockPlusApiCompanioncodec2;
        private final TrackOutput _BOUNDARY;
        SliceHeaderData _CREATION;
        final SparseArray<NalUnitUtil.SpsData> CoroutineDebuggingKt = new SparseArray<>();
        final SparseArray<NalUnitUtil.PpsData> ToggleMessageCompanion = new SparseArray<>();
        boolean WakelockPlusApi = false;
        boolean WakelockPlusApiCompanionExternalSyntheticLambda1 = false;

        public SampleReader(TrackOutput trackOutput, boolean z, boolean z2) {
            this._BOUNDARY = trackOutput;
            this.IsEnabledMessage = z;
            this.ColorUtilsCompanion = z2;
            byte b = 0;
            this.WakelockPlusApiCodec = new SliceHeaderData(b);
            this._CREATION = new SliceHeaderData(b);
            byte[] bArr = new byte[128];
            this.IsEnabledMessageCompanion = bArr;
            this.ColorUtils = new ParsableNalUnitBitArray(bArr, 0, 0);
            SliceHeaderData sliceHeaderData = this._CREATION;
            sliceHeaderData.ToggleMessageCompanion = false;
            sliceHeaderData.WakelockPlusApiCompanionExternalSyntheticLambda1 = false;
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
            long j = this.ICustomTabsCallback;
            if (j == C.TIME_UNSET) {
                return;
            }
            boolean z = this.ArtificialStackFrames;
            this._BOUNDARY.ColorUtilsCompanion(j, z ? 1 : 0, (int) (this.ToggleMessage - this.WakelockPlusApiCompanioncodec2), i, null);
        }

        static final class SliceHeaderData {
            int ArtificialStackFrames;
            int ColorUtils;
            int ColorUtilsCompanion;
            boolean FlutterError;
            NalUnitUtil.SpsData ICustomTabsCallback;
            boolean IsEnabledMessage;
            int IsEnabledMessageCompanion;
            boolean Messages_gKt;
            int ToggleMessage;
            boolean ToggleMessageCompanion;
            boolean WakelockPlusApi;
            int WakelockPlusApiCodec;
            int WakelockPlusApiCompanion;
            int WakelockPlusApiCompanionExternalSyntheticLambda0;
            boolean WakelockPlusApiCompanionExternalSyntheticLambda1;
            int WakelockPlusApiCompanioncodec2;

            private SliceHeaderData() {
            }

            /* synthetic */ SliceHeaderData(byte b) {
                this();
            }

            static /* synthetic */ boolean FlutterError(SliceHeaderData sliceHeaderData, SliceHeaderData sliceHeaderData2) {
                int i;
                int i2;
                boolean z;
                if (!sliceHeaderData.WakelockPlusApiCompanionExternalSyntheticLambda1) {
                    return false;
                }
                if (!sliceHeaderData2.WakelockPlusApiCompanionExternalSyntheticLambda1) {
                    return true;
                }
                NalUnitUtil.SpsData spsData = (NalUnitUtil.SpsData) Assertions.IsEnabledMessageCompanion(sliceHeaderData.ICustomTabsCallback);
                NalUnitUtil.SpsData spsData2 = (NalUnitUtil.SpsData) Assertions.IsEnabledMessageCompanion(sliceHeaderData2.ICustomTabsCallback);
                return (sliceHeaderData.WakelockPlusApiCompanion == sliceHeaderData2.WakelockPlusApiCompanion && sliceHeaderData.WakelockPlusApiCodec == sliceHeaderData2.WakelockPlusApiCodec && sliceHeaderData.Messages_gKt == sliceHeaderData2.Messages_gKt && (!sliceHeaderData.IsEnabledMessage || !sliceHeaderData2.IsEnabledMessage || sliceHeaderData.FlutterError == sliceHeaderData2.FlutterError) && (((i = sliceHeaderData.ArtificialStackFrames) == (i2 = sliceHeaderData2.ArtificialStackFrames) || (i != 0 && i2 != 0)) && ((spsData.WakelockPlusApiCodec != 0 || spsData2.WakelockPlusApiCodec != 0 || (sliceHeaderData.WakelockPlusApiCompanioncodec2 == sliceHeaderData2.WakelockPlusApiCompanioncodec2 && sliceHeaderData.ColorUtils == sliceHeaderData2.ColorUtils)) && ((spsData.WakelockPlusApiCodec != 1 || spsData2.WakelockPlusApiCodec != 1 || (sliceHeaderData.IsEnabledMessageCompanion == sliceHeaderData2.IsEnabledMessageCompanion && sliceHeaderData.ColorUtilsCompanion == sliceHeaderData2.ColorUtilsCompanion)) && (z = sliceHeaderData.WakelockPlusApi) == sliceHeaderData2.WakelockPlusApi && (!z || sliceHeaderData.ToggleMessage == sliceHeaderData2.ToggleMessage))))) ? false : true;
            }
        }

        final void IsEnabledMessageCompanion() {
            boolean z;
            int i;
            boolean z2 = false;
            if (!this.IsEnabledMessage) {
                z = this.WakelockPlusApiCompanionExternalSyntheticLambda0;
            } else {
                SliceHeaderData sliceHeaderData = this._CREATION;
                z = sliceHeaderData.ToggleMessageCompanion && ((i = sliceHeaderData.WakelockPlusApiCompanionExternalSyntheticLambda0) == 7 || i == 2);
            }
            boolean z3 = this.ArtificialStackFrames;
            int i2 = this.WakelockPlusApiCompanion;
            if (i2 == 5 || (z && i2 == 1)) {
                z2 = true;
            }
            this.ArtificialStackFrames = z3 | z2;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x015f  */
    @org.checkerframework.checker.nullness.qual.RequiresNonNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void ColorUtilsCompanion(byte[] r19, int r20, int r21) {
        /*
            Method dump skipped, instruction units count: 473
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.extractor.ts.H264Reader.ColorUtilsCompanion(byte[], int, int):void");
    }

    @Override // androidx.media3.extractor.ts.ElementaryStreamReader
    public final void FlutterError(long j, int i) {
        this.ToggleMessage = j;
        this.Messages_gKt |= (i & 2) != 0;
    }
}

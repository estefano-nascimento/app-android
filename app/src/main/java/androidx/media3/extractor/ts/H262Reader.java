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
public final class H262Reader implements ElementaryStreamReader {
    private static final double[] FlutterError = {23.976023976023978d, 24.0d, 25.0d, 29.97002997002997d, 30.0d, 50.0d, 59.94005994005994d, 60.0d};
    private long ArtificialStackFrames;
    private boolean ColorUtils;
    private final CsdBuffer ColorUtilsCompanion;
    private final ParsableByteArray ICustomTabsCallback;
    private String IsEnabledMessage;
    private long IsEnabledMessageCompanion;
    private boolean Messages_gKt;
    private TrackOutput ToggleMessage;
    private final boolean[] ToggleMessageCompanion;
    private long WakelockPlusApi;
    private long WakelockPlusApiCodec;
    private boolean WakelockPlusApiCompanion;
    private final NalUnitTargetBuffer WakelockPlusApiCompanionExternalSyntheticLambda0;
    private boolean WakelockPlusApiCompanionExternalSyntheticLambda1;
    private long WakelockPlusApiCompanioncodec2;
    private final UserDataReader _CREATION;

    public H262Reader() {
        this(null);
    }

    H262Reader(UserDataReader userDataReader) {
        ParsableByteArray parsableByteArray;
        this._CREATION = userDataReader;
        this.ToggleMessageCompanion = new boolean[4];
        this.ColorUtilsCompanion = new CsdBuffer();
        if (userDataReader != null) {
            this.WakelockPlusApiCompanionExternalSyntheticLambda0 = new NalUnitTargetBuffer(178);
            parsableByteArray = new ParsableByteArray();
        } else {
            parsableByteArray = null;
            this.WakelockPlusApiCompanionExternalSyntheticLambda0 = null;
        }
        this.ICustomTabsCallback = parsableByteArray;
        this.WakelockPlusApi = C.TIME_UNSET;
        this.ArtificialStackFrames = C.TIME_UNSET;
    }

    @Override // androidx.media3.extractor.ts.ElementaryStreamReader
    public final void IsEnabledMessage() {
        NalUnitUtil.ColorUtilsCompanion(this.ToggleMessageCompanion);
        CsdBuffer csdBuffer = this.ColorUtilsCompanion;
        csdBuffer.ColorUtils = false;
        csdBuffer.IsEnabledMessage = 0;
        csdBuffer.FlutterError = 0;
        NalUnitTargetBuffer nalUnitTargetBuffer = this.WakelockPlusApiCompanionExternalSyntheticLambda0;
        if (nalUnitTargetBuffer != null) {
            nalUnitTargetBuffer.ColorUtils = false;
            nalUnitTargetBuffer.IsEnabledMessageCompanion = false;
        }
        this.WakelockPlusApiCompanioncodec2 = 0L;
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = false;
        this.WakelockPlusApi = C.TIME_UNSET;
        this.ArtificialStackFrames = C.TIME_UNSET;
    }

    @Override // androidx.media3.extractor.ts.ElementaryStreamReader
    public final void FlutterError(ExtractorOutput extractorOutput, TsPayloadReader.TrackIdGenerator trackIdGenerator) {
        trackIdGenerator.FlutterError();
        if (trackIdGenerator.ColorUtils != Integer.MIN_VALUE) {
            this.IsEnabledMessage = trackIdGenerator.IsEnabledMessage;
            if (trackIdGenerator.ColorUtils != Integer.MIN_VALUE) {
                this.ToggleMessage = extractorOutput.IsEnabledMessage(trackIdGenerator.ColorUtils, 2);
                UserDataReader userDataReader = this._CREATION;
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

    /* JADX WARN: Removed duplicated region for block: B:38:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x01a7  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x01e5  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x01f5  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0201  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0219  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x021b  */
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
    @Override // androidx.media3.extractor.ts.ElementaryStreamReader
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void IsEnabledMessage(androidx.media3.common.util.ParsableByteArray r20) {
        /*
            Method dump skipped, instruction units count: 549
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.extractor.ts.H262Reader.IsEnabledMessage(androidx.media3.common.util.ParsableByteArray):void");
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
    @Override // androidx.media3.extractor.ts.ElementaryStreamReader
    public final void ColorUtilsCompanion(boolean z) {
        Assertions.IsEnabledMessageCompanion(this.ToggleMessage);
        if (z) {
            boolean z2 = this.WakelockPlusApiCompanion;
            this.ToggleMessage.ColorUtilsCompanion(this.ArtificialStackFrames, z2 ? 1 : 0, (int) (this.WakelockPlusApiCompanioncodec2 - this.WakelockPlusApiCodec), 0, null);
        }
    }

    static final class CsdBuffer {
        static final byte[] ColorUtilsCompanion = {0, 0, 1};
        boolean ColorUtils;
        public int FlutterError;
        public int IsEnabledMessage;
        public byte[] IsEnabledMessageCompanion = new byte[128];

        public final void ColorUtils(byte[] bArr, int i, int i2) {
            if (this.ColorUtils) {
                int i3 = i2 - i;
                byte[] bArr2 = this.IsEnabledMessageCompanion;
                int length = bArr2.length;
                int i4 = this.IsEnabledMessage + i3;
                if (length < i4) {
                    this.IsEnabledMessageCompanion = Arrays.copyOf(bArr2, i4 * 2);
                }
                System.arraycopy(bArr, i, this.IsEnabledMessageCompanion, this.IsEnabledMessage, i3);
                this.IsEnabledMessage += i3;
            }
        }
    }

    @Override // androidx.media3.extractor.ts.ElementaryStreamReader
    public final void FlutterError(long j, int i) {
        this.WakelockPlusApi = j;
    }
}

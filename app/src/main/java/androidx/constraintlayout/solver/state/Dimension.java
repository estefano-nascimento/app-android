package androidx.constraintlayout.solver.state;

/* JADX INFO: loaded from: classes6.dex */
public class Dimension {
    int ArtificialStackFrames;
    Object Messages_gKt;
    int ToggleMessage;
    boolean ToggleMessageCompanion;
    int WakelockPlusApi;
    float WakelockPlusApiCodec;
    float WakelockPlusApiCompanion;
    private final int WakelockPlusApiCompanionExternalSyntheticLambda0;
    public static final Object FlutterError = new Object();
    public static final Object ColorUtils = new Object();
    public static final Object IsEnabledMessage = new Object();
    public static final Object IsEnabledMessageCompanion = new Object();
    public static final Object ColorUtilsCompanion = new Object();

    public enum Type {
        FIXED,
        WRAP,
        MATCH_PARENT,
        MATCH_CONSTRAINT
    }

    private Dimension() {
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = -2;
        this.WakelockPlusApi = 0;
        this.ToggleMessage = Integer.MAX_VALUE;
        this.WakelockPlusApiCompanion = 1.0f;
        this.ArtificialStackFrames = 0;
        this.WakelockPlusApiCodec = 1.0f;
        this.Messages_gKt = ColorUtils;
        this.ToggleMessageCompanion = false;
    }

    private Dimension(Object obj) {
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = -2;
        this.WakelockPlusApi = 0;
        this.ToggleMessage = Integer.MAX_VALUE;
        this.WakelockPlusApiCompanion = 1.0f;
        this.ArtificialStackFrames = 0;
        this.WakelockPlusApiCodec = 1.0f;
        this.ToggleMessageCompanion = false;
        this.Messages_gKt = obj;
    }

    public static Dimension IsEnabledMessageCompanion(Object obj) {
        Dimension dimension = new Dimension(FlutterError);
        dimension.Messages_gKt = obj;
        if (obj instanceof Integer) {
            dimension.ArtificialStackFrames = ((Integer) obj).intValue();
            dimension.Messages_gKt = null;
        }
        return dimension;
    }
}

package androidx.media3.exoplayer.video.spherical;

import androidx.media3.common.util.GlProgram;
import androidx.media3.common.util.GlUtil;
import androidx.media3.exoplayer.video.spherical.Projection;
import java.nio.FloatBuffer;

/* JADX INFO: loaded from: classes6.dex */
final class ProjectionRenderer {
    int ArtificialStackFrames;
    int Messages_gKt;
    MeshData ToggleMessage;
    MeshData ToggleMessageCompanion;
    GlProgram WakelockPlusApi;
    int WakelockPlusApiCodec;
    int WakelockPlusApiCompanion;
    int WakelockPlusApiCompanionExternalSyntheticLambda0;
    int WakelockPlusApiCompanionExternalSyntheticLambda1;
    static final float[] FlutterError = {1.0f, 0.0f, 0.0f, 0.0f, -1.0f, 0.0f, 0.0f, 1.0f, 1.0f};
    static final float[] ColorUtilsCompanion = {1.0f, 0.0f, 0.0f, 0.0f, -0.5f, 0.0f, 0.0f, 0.5f, 1.0f};
    static final float[] IsEnabledMessage = {1.0f, 0.0f, 0.0f, 0.0f, -0.5f, 0.0f, 0.0f, 1.0f, 1.0f};
    static final float[] ColorUtils = {0.5f, 0.0f, 0.0f, 0.0f, -1.0f, 0.0f, 0.0f, 1.0f, 1.0f};
    static final float[] IsEnabledMessageCompanion = {0.5f, 0.0f, 0.0f, 0.0f, -1.0f, 0.0f, 0.5f, 1.0f, 1.0f};

    ProjectionRenderer() {
    }

    public static boolean ColorUtilsCompanion(Projection projection) {
        Projection.Mesh mesh = projection.IsEnabledMessage;
        Projection.Mesh mesh2 = projection.ColorUtils;
        return mesh.ColorUtils.length == 1 && mesh.ColorUtils[0].IsEnabledMessage == 0 && mesh2.ColorUtils.length == 1 && mesh2.ColorUtils[0].IsEnabledMessage == 0;
    }

    static class MeshData {
        private final FloatBuffer ColorUtilsCompanion;
        private final int FlutterError;
        private final int IsEnabledMessage;
        private final FloatBuffer IsEnabledMessageCompanion;

        public MeshData(Projection.SubMesh subMesh) {
            this.FlutterError = subMesh.ColorUtils.length / 3;
            this.ColorUtilsCompanion = GlUtil.ColorUtilsCompanion(subMesh.ColorUtils);
            this.IsEnabledMessageCompanion = GlUtil.ColorUtilsCompanion(subMesh.FlutterError);
            int i = subMesh.ColorUtilsCompanion;
            this.IsEnabledMessage = i != 1 ? i != 2 ? 4 : 6 : 5;
        }
    }
}

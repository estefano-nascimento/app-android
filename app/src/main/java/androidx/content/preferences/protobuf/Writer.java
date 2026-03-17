package androidx.content.preferences.protobuf;

import androidx.content.preferences.protobuf.MapEntryLite;
import java.io.IOException;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
interface Writer {

    public enum FieldOrder {
        ASCENDING,
        DESCENDING
    }

    void ArtificialStackFrames(int i, List<Integer> list, boolean z) throws IOException;

    void ColorUtils(int i, float f) throws IOException;

    void ColorUtils(int i, long j) throws IOException;

    void ColorUtils(int i, Object obj) throws IOException;

    @Deprecated
    void ColorUtils(int i, Object obj, Schema schema) throws IOException;

    void ColorUtils(int i, String str) throws IOException;

    void ColorUtils(int i, List<Integer> list, boolean z) throws IOException;

    void ColorUtils(int i, boolean z) throws IOException;

    void ColorUtilsCompanion(int i, int i2) throws IOException;

    void ColorUtilsCompanion(int i, long j) throws IOException;

    void ColorUtilsCompanion(int i, Object obj) throws IOException;

    void ColorUtilsCompanion(int i, List<?> list, Schema schema) throws IOException;

    void ColorUtilsCompanion(int i, List<Double> list, boolean z) throws IOException;

    void FlutterError(int i, int i2) throws IOException;

    void FlutterError(int i, long j) throws IOException;

    void FlutterError(int i, ByteString byteString) throws IOException;

    void FlutterError(int i, Object obj, Schema schema) throws IOException;

    void FlutterError(int i, List<String> list) throws IOException;

    void FlutterError(int i, List<Long> list, boolean z) throws IOException;

    void IsEnabledMessage(int i, int i2) throws IOException;

    void IsEnabledMessage(int i, long j) throws IOException;

    @Deprecated
    void IsEnabledMessage(int i, List<?> list, Schema schema) throws IOException;

    void IsEnabledMessage(int i, List<Integer> list, boolean z) throws IOException;

    FieldOrder IsEnabledMessageCompanion();

    void IsEnabledMessageCompanion(int i, double d) throws IOException;

    void IsEnabledMessageCompanion(int i, int i2) throws IOException;

    void IsEnabledMessageCompanion(int i, long j) throws IOException;

    <K, V> void IsEnabledMessageCompanion(int i, MapEntryLite.Metadata<K, V> metadata, Map<K, V> map) throws IOException;

    void IsEnabledMessageCompanion(int i, List<ByteString> list) throws IOException;

    void IsEnabledMessageCompanion(int i, List<Boolean> list, boolean z) throws IOException;

    void Messages_gKt(int i, List<Long> list, boolean z) throws IOException;

    void ToggleMessage(int i, int i2) throws IOException;

    void ToggleMessage(int i, List<Integer> list, boolean z) throws IOException;

    @Deprecated
    void ToggleMessageCompanion(int i) throws IOException;

    void ToggleMessageCompanion(int i, List<Float> list, boolean z) throws IOException;

    @Deprecated
    void WakelockPlusApi(int i) throws IOException;

    void WakelockPlusApi(int i, int i2) throws IOException;

    void WakelockPlusApi(int i, List<Long> list, boolean z) throws IOException;

    void WakelockPlusApiCodec(int i, List<Long> list, boolean z) throws IOException;

    void WakelockPlusApiCompanion(int i, List<Integer> list, boolean z) throws IOException;

    void WakelockPlusApiCompanionExternalSyntheticLambda1(int i, List<Long> list, boolean z) throws IOException;

    void WakelockPlusApiCompanioncodec2(int i, List<Integer> list, boolean z) throws IOException;
}

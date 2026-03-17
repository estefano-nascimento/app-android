package androidx.content.preferences.protobuf;

import androidx.content.preferences.protobuf.MapEntryLite;
import java.io.IOException;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
interface Reader {
    int ArtificialStackFrames() throws IOException;

    void ArtificialStackFrames(List<Integer> list) throws IOException;

    double ColorUtils() throws IOException;

    <T> T ColorUtils(Schema<T> schema, ExtensionRegistryLite extensionRegistryLite) throws IOException;

    void ColorUtils(List<Integer> list) throws IOException;

    <K, V> void ColorUtils(Map<K, V> map, MapEntryLite.Metadata<K, V> metadata, ExtensionRegistryLite extensionRegistryLite) throws IOException;

    ByteString ColorUtilsCompanion() throws IOException;

    @Deprecated
    <T> T ColorUtilsCompanion(Class<T> cls, ExtensionRegistryLite extensionRegistryLite) throws IOException;

    void ColorUtilsCompanion(List<Boolean> list) throws IOException;

    int CoroutineDebuggingKt() throws IOException;

    void CoroutineDebuggingKt(List<Integer> list) throws IOException;

    int FlutterError() throws IOException;

    @Deprecated
    <T> T FlutterError(Schema<T> schema, ExtensionRegistryLite extensionRegistryLite) throws IOException;

    void FlutterError(List<Integer> list) throws IOException;

    boolean ICustomTabsCallback() throws IOException;

    long ICustomTabsCallbackDefault() throws IOException;

    int IsEnabledMessage();

    void IsEnabledMessage(List<ByteString> list) throws IOException;

    @Deprecated
    <T> void IsEnabledMessage(List<T> list, Schema<T> schema, ExtensionRegistryLite extensionRegistryLite) throws IOException;

    <T> T IsEnabledMessageCompanion(Class<T> cls, ExtensionRegistryLite extensionRegistryLite) throws IOException;

    void IsEnabledMessageCompanion(List<Double> list) throws IOException;

    <T> void IsEnabledMessageCompanion(List<T> list, Schema<T> schema, ExtensionRegistryLite extensionRegistryLite) throws IOException;

    boolean IsEnabledMessageCompanion() throws IOException;

    long Messages_gKt() throws IOException;

    void Messages_gKt(List<Long> list) throws IOException;

    int ToggleMessage() throws IOException;

    void ToggleMessage(List<Long> list) throws IOException;

    int ToggleMessageCompanion() throws IOException;

    void ToggleMessageCompanion(List<Integer> list) throws IOException;

    int WakelockPlusApi() throws IOException;

    void WakelockPlusApi(List<Integer> list) throws IOException;

    long WakelockPlusApiCodec() throws IOException;

    void WakelockPlusApiCodec(List<String> list) throws IOException;

    float WakelockPlusApiCompanion() throws IOException;

    void WakelockPlusApiCompanion(List<Float> list) throws IOException;

    long WakelockPlusApiCompanionExternalSyntheticLambda0() throws IOException;

    void WakelockPlusApiCompanionExternalSyntheticLambda0(List<Long> list) throws IOException;

    int WakelockPlusApiCompanionExternalSyntheticLambda1() throws IOException;

    void WakelockPlusApiCompanionExternalSyntheticLambda1(List<String> list) throws IOException;

    long WakelockPlusApiCompanioncodec2() throws IOException;

    void WakelockPlusApiCompanioncodec2(List<Long> list) throws IOException;

    String _BOUNDARY() throws IOException;

    void _BOUNDARY(List<Long> list) throws IOException;

    String _CREATION() throws IOException;
}

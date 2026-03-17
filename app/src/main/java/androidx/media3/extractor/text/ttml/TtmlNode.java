package androidx.media3.extractor.text.ttml;

import android.text.SpannableStringBuilder;
import android.util.Pair;
import androidx.media3.common.text.Cue;
import androidx.media3.common.util.Assertions;
import com.appsamurai.storyly.exoplayer2.common.C;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeSet;

/* JADX INFO: loaded from: classes6.dex */
final class TtmlNode {
    List<TtmlNode> ColorUtils;
    public final String ColorUtilsCompanion;
    public final boolean FlutterError;
    public final long IsEnabledMessage;
    public final TtmlNode IsEnabledMessageCompanion;
    public final long Messages_gKt;
    public final String ToggleMessage;
    final String[] ToggleMessageCompanion;
    public final TtmlStyle WakelockPlusApi;
    public final String WakelockPlusApiCompanion;
    public final String WakelockPlusApiCompanionExternalSyntheticLambda0;
    private final HashMap<String, Integer> WakelockPlusApiCompanionExternalSyntheticLambda1;
    private final HashMap<String, Integer> WakelockPlusApiCompanioncodec2;

    public static TtmlNode IsEnabledMessageCompanion(String str) {
        return new TtmlNode(null, TtmlRenderUtil.IsEnabledMessage(str), C.TIME_UNSET, C.TIME_UNSET, null, null, "", null, null);
    }

    public static TtmlNode ColorUtils(String str, long j, long j2, TtmlStyle ttmlStyle, String[] strArr, String str2, String str3, TtmlNode ttmlNode) {
        return new TtmlNode(str, null, j, j2, ttmlStyle, strArr, str2, str3, ttmlNode);
    }

    private TtmlNode(String str, String str2, long j, long j2, TtmlStyle ttmlStyle, String[] strArr, String str3, String str4, TtmlNode ttmlNode) {
        this.ToggleMessage = str;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = str2;
        this.ColorUtilsCompanion = str4;
        this.WakelockPlusApi = ttmlStyle;
        this.ToggleMessageCompanion = strArr;
        this.FlutterError = str2 != null;
        this.Messages_gKt = j;
        this.IsEnabledMessage = j2;
        this.WakelockPlusApiCompanion = (String) Assertions.FlutterError(str3);
        this.IsEnabledMessageCompanion = ttmlNode;
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = new HashMap<>();
        this.WakelockPlusApiCompanioncodec2 = new HashMap<>();
    }

    final void ColorUtils(TreeSet<Long> treeSet, boolean z) {
        boolean zEquals = com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode.TAG_P.equals(this.ToggleMessage);
        boolean zEquals2 = com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode.TAG_DIV.equals(this.ToggleMessage);
        if (z || zEquals || (zEquals2 && this.ColorUtilsCompanion != null)) {
            long j = this.Messages_gKt;
            if (j != C.TIME_UNSET) {
                treeSet.add(Long.valueOf(j));
            }
            long j2 = this.IsEnabledMessage;
            if (j2 != C.TIME_UNSET) {
                treeSet.add(Long.valueOf(j2));
            }
        }
        if (this.ColorUtils == null) {
            return;
        }
        for (int i = 0; i < this.ColorUtils.size(); i++) {
            this.ColorUtils.get(i).ColorUtils(treeSet, z || zEquals);
        }
    }

    final void ColorUtilsCompanion(long j, String str, List<Pair<String, String>> list) {
        if (!"".equals(this.WakelockPlusApiCompanion)) {
            str = this.WakelockPlusApiCompanion;
        }
        if (IsEnabledMessageCompanion(j) && com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode.TAG_DIV.equals(this.ToggleMessage) && this.ColorUtilsCompanion != null) {
            list.add(new Pair<>(str, this.ColorUtilsCompanion));
            return;
        }
        int i = 0;
        while (true) {
            List<TtmlNode> list2 = this.ColorUtils;
            if (i >= (list2 == null ? 0 : list2.size())) {
                return;
            }
            List<TtmlNode> list3 = this.ColorUtils;
            if (list3 != null) {
                list3.get(i).ColorUtilsCompanion(j, str, list);
                i++;
            } else {
                throw new IndexOutOfBoundsException();
            }
        }
    }

    final void ColorUtilsCompanion(long j, boolean z, String str, Map<String, Cue.Builder> map) {
        this.WakelockPlusApiCompanionExternalSyntheticLambda1.clear();
        this.WakelockPlusApiCompanioncodec2.clear();
        if ("metadata".equals(this.ToggleMessage)) {
            return;
        }
        if (!"".equals(this.WakelockPlusApiCompanion)) {
            str = this.WakelockPlusApiCompanion;
        }
        if (this.FlutterError && z) {
            ColorUtils(str, map).append((CharSequence) Assertions.FlutterError(this.WakelockPlusApiCompanionExternalSyntheticLambda0));
            return;
        }
        if (com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode.TAG_BR.equals(this.ToggleMessage) && z) {
            ColorUtils(str, map).append('\n');
            return;
        }
        if (!IsEnabledMessageCompanion(j)) {
            return;
        }
        for (Map.Entry<String, Cue.Builder> entry : map.entrySet()) {
            this.WakelockPlusApiCompanionExternalSyntheticLambda1.put(entry.getKey(), Integer.valueOf(((CharSequence) Assertions.FlutterError(entry.getValue().WakelockPlusApiCompanioncodec2)).length()));
        }
        boolean zEquals = com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode.TAG_P.equals(this.ToggleMessage);
        int i = 0;
        while (true) {
            List<TtmlNode> list = this.ColorUtils;
            if (i < (list == null ? 0 : list.size())) {
                List<TtmlNode> list2 = this.ColorUtils;
                if (list2 != null) {
                    list2.get(i).ColorUtilsCompanion(j, z || zEquals, str, map);
                    i++;
                } else {
                    throw new IndexOutOfBoundsException();
                }
            } else {
                if (zEquals) {
                    TtmlRenderUtil.ColorUtilsCompanion(ColorUtils(str, map));
                }
                for (Map.Entry<String, Cue.Builder> entry2 : map.entrySet()) {
                    this.WakelockPlusApiCompanioncodec2.put(entry2.getKey(), Integer.valueOf(((CharSequence) Assertions.FlutterError(entry2.getValue().WakelockPlusApiCompanioncodec2)).length()));
                }
                return;
            }
        }
    }

    private static SpannableStringBuilder ColorUtils(String str, Map<String, Cue.Builder> map) {
        if (!map.containsKey(str)) {
            Cue.Builder builder = new Cue.Builder();
            builder.WakelockPlusApiCompanioncodec2 = new SpannableStringBuilder();
            map.put(str, builder);
        }
        return (SpannableStringBuilder) Assertions.FlutterError(map.get(str).WakelockPlusApiCompanioncodec2);
    }

    final void IsEnabledMessage(long j, Map<String, TtmlStyle> map, Map<String, TtmlRegion> map2, String str, Map<String, Cue.Builder> map3) {
        if (!IsEnabledMessageCompanion(j)) {
            return;
        }
        String str2 = !"".equals(this.WakelockPlusApiCompanion) ? this.WakelockPlusApiCompanion : str;
        Iterator<Map.Entry<String, Integer>> it = this.WakelockPlusApiCompanioncodec2.entrySet().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Map.Entry<String, Integer> next = it.next();
            String key = next.getKey();
            int iIntValue = this.WakelockPlusApiCompanionExternalSyntheticLambda1.containsKey(key) ? this.WakelockPlusApiCompanionExternalSyntheticLambda1.get(key).intValue() : 0;
            int iIntValue2 = next.getValue().intValue();
            if (iIntValue != iIntValue2) {
                Cue.Builder builder = (Cue.Builder) Assertions.FlutterError(map3.get(key));
                int i = ((TtmlRegion) Assertions.FlutterError(map2.get(str2))).Messages_gKt;
                TtmlStyle ttmlStyleFlutterError = TtmlRenderUtil.FlutterError(this.WakelockPlusApi, this.ToggleMessageCompanion, map);
                SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) builder.WakelockPlusApiCompanioncodec2;
                if (spannableStringBuilder == null) {
                    spannableStringBuilder = new SpannableStringBuilder();
                    builder.WakelockPlusApiCompanioncodec2 = spannableStringBuilder;
                }
                SpannableStringBuilder spannableStringBuilder2 = spannableStringBuilder;
                if (ttmlStyleFlutterError != null) {
                    TtmlRenderUtil.ColorUtils(spannableStringBuilder2, iIntValue, iIntValue2, ttmlStyleFlutterError, this.IsEnabledMessageCompanion, map, i);
                    if (com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode.TAG_P.equals(this.ToggleMessage)) {
                        if (ttmlStyleFlutterError.WakelockPlusApiCompanionExternalSyntheticLambda1 != Float.MAX_VALUE) {
                            builder.Messages_gKt = (ttmlStyleFlutterError.WakelockPlusApiCompanionExternalSyntheticLambda1 * (-90.0f)) / 100.0f;
                        }
                        if (ttmlStyleFlutterError.ICustomTabsCallbackDefault != null) {
                            builder.WakelockPlusApiCodec = ttmlStyleFlutterError.ICustomTabsCallbackDefault;
                        }
                        if (ttmlStyleFlutterError.WakelockPlusApiCodec != null) {
                            builder.WakelockPlusApi = ttmlStyleFlutterError.WakelockPlusApiCodec;
                        }
                    }
                }
            }
        }
        int i2 = 0;
        while (true) {
            List<TtmlNode> list = this.ColorUtils;
            if (i2 >= (list == null ? 0 : list.size())) {
                return;
            }
            List<TtmlNode> list2 = this.ColorUtils;
            if (list2 != null) {
                list2.get(i2).IsEnabledMessage(j, map, map2, str2, map3);
                i2++;
            } else {
                throw new IndexOutOfBoundsException();
            }
        }
    }

    private boolean IsEnabledMessageCompanion(long j) {
        long j2 = this.Messages_gKt;
        return (j2 == C.TIME_UNSET && this.IsEnabledMessage == C.TIME_UNSET) || (j2 <= j && this.IsEnabledMessage == C.TIME_UNSET) || ((j2 == C.TIME_UNSET && j < this.IsEnabledMessage) || (j2 <= j && j < this.IsEnabledMessage));
    }
}

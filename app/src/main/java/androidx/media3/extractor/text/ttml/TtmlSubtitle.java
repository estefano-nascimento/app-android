package androidx.media3.extractor.text.ttml;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.text.SpannableStringBuilder;
import android.util.Base64;
import android.util.Pair;
import androidx.media3.common.text.Cue;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Util;
import androidx.media3.extractor.text.Subtitle;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.TreeSet;

/* JADX INFO: loaded from: classes6.dex */
final class TtmlSubtitle implements Subtitle {
    private final Map<String, TtmlRegion> ColorUtils;
    private final long[] ColorUtilsCompanion;
    private final TtmlNode FlutterError;
    private final Map<String, String> IsEnabledMessage;
    private final Map<String, TtmlStyle> IsEnabledMessageCompanion;

    public TtmlSubtitle(TtmlNode ttmlNode, Map<String, TtmlStyle> map, Map<String, TtmlRegion> map2, Map<String, String> map3) {
        this.FlutterError = ttmlNode;
        this.ColorUtils = map2;
        this.IsEnabledMessage = map3;
        this.IsEnabledMessageCompanion = Collections.unmodifiableMap(map);
        TreeSet<Long> treeSet = new TreeSet<>();
        int i = 0;
        ttmlNode.ColorUtils(treeSet, false);
        long[] jArr = new long[treeSet.size()];
        Iterator<Long> it = treeSet.iterator();
        while (it.hasNext()) {
            jArr[i] = it.next().longValue();
            i++;
        }
        this.ColorUtilsCompanion = jArr;
    }

    @Override // androidx.media3.extractor.text.Subtitle
    public final int IsEnabledMessageCompanion(long j) {
        int iColorUtils = Util.ColorUtils(this.ColorUtilsCompanion, j, false);
        if (iColorUtils >= this.ColorUtilsCompanion.length) {
            return -1;
        }
        return iColorUtils;
    }

    @Override // androidx.media3.extractor.text.Subtitle
    public final int IsEnabledMessage() {
        return this.ColorUtilsCompanion.length;
    }

    @Override // androidx.media3.extractor.text.Subtitle
    public final long IsEnabledMessage(int i) {
        return this.ColorUtilsCompanion[i];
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
    @Override // androidx.media3.extractor.text.Subtitle
    public final List<Cue> FlutterError(long j) {
        TtmlNode ttmlNode = this.FlutterError;
        Map<String, TtmlStyle> map = this.IsEnabledMessageCompanion;
        Map<String, TtmlRegion> map2 = this.ColorUtils;
        Map<String, String> map3 = this.IsEnabledMessage;
        ArrayList<Pair> arrayList = new ArrayList();
        ttmlNode.ColorUtilsCompanion(j, ttmlNode.WakelockPlusApiCompanion, arrayList);
        TreeMap treeMap = new TreeMap();
        ttmlNode.ColorUtilsCompanion(j, false, ttmlNode.WakelockPlusApiCompanion, treeMap);
        ttmlNode.IsEnabledMessage(j, map, map2, ttmlNode.WakelockPlusApiCompanion, treeMap);
        ArrayList arrayList2 = new ArrayList();
        for (Pair pair : arrayList) {
            String str = map3.get(pair.second);
            if (str != null) {
                byte[] bArrDecode = Base64.decode(str, 0);
                Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length);
                TtmlRegion ttmlRegion = (TtmlRegion) Assertions.FlutterError(map2.get(pair.first));
                Cue.Builder builder = new Cue.Builder();
                builder.FlutterError = bitmapDecodeByteArray;
                builder.ToggleMessageCompanion = ttmlRegion.ToggleMessage;
                builder.WakelockPlusApiCompanion = 0;
                builder.ColorUtilsCompanion = ttmlRegion.IsEnabledMessageCompanion;
                builder.IsEnabledMessage = 0;
                builder.ColorUtils = ttmlRegion.IsEnabledMessage;
                builder.ToggleMessage = ttmlRegion.WakelockPlusApi;
                builder.IsEnabledMessageCompanion = ttmlRegion.FlutterError;
                builder.ArtificialStackFrames = ttmlRegion.Messages_gKt;
                arrayList2.add(builder.ColorUtilsCompanion());
            }
        }
        for (Map.Entry entry : treeMap.entrySet()) {
            TtmlRegion ttmlRegion2 = (TtmlRegion) Assertions.FlutterError(map2.get(entry.getKey()));
            Cue.Builder builder2 = (Cue.Builder) entry.getValue();
            SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) Assertions.FlutterError(builder2.WakelockPlusApiCompanioncodec2);
            for (DeleteTextSpan deleteTextSpan : (DeleteTextSpan[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), DeleteTextSpan.class)) {
                spannableStringBuilder.replace(spannableStringBuilder.getSpanStart(deleteTextSpan), spannableStringBuilder.getSpanEnd(deleteTextSpan), (CharSequence) "");
            }
            for (int i = 0; i < spannableStringBuilder.length(); i++) {
                if (spannableStringBuilder.charAt(i) == ' ') {
                    int i2 = i + 1;
                    int i3 = i2;
                    while (i3 < spannableStringBuilder.length() && spannableStringBuilder.charAt(i3) == ' ') {
                        i3++;
                    }
                    int i4 = i3 - i2;
                    if (i4 > 0) {
                        spannableStringBuilder.delete(i, i4 + i);
                    }
                }
            }
            if (spannableStringBuilder.length() > 0 && spannableStringBuilder.charAt(0) == ' ') {
                spannableStringBuilder.delete(0, 1);
            }
            for (int i5 = 0; i5 < spannableStringBuilder.length() - 1; i5++) {
                if (spannableStringBuilder.charAt(i5) == '\n') {
                    int i6 = i5 + 1;
                    if (spannableStringBuilder.charAt(i6) == ' ') {
                        spannableStringBuilder.delete(i6, i5 + 2);
                    }
                }
            }
            if (spannableStringBuilder.length() > 0 && spannableStringBuilder.charAt(spannableStringBuilder.length() - 1) == ' ') {
                spannableStringBuilder.delete(spannableStringBuilder.length() - 1, spannableStringBuilder.length());
            }
            for (int i7 = 0; i7 < spannableStringBuilder.length() - 1; i7++) {
                if (spannableStringBuilder.charAt(i7) == ' ') {
                    int i8 = i7 + 1;
                    if (spannableStringBuilder.charAt(i8) == '\n') {
                        spannableStringBuilder.delete(i7, i8);
                    }
                }
            }
            if (spannableStringBuilder.length() > 0 && spannableStringBuilder.charAt(spannableStringBuilder.length() - 1) == '\n') {
                spannableStringBuilder.delete(spannableStringBuilder.length() - 1, spannableStringBuilder.length());
            }
            float f = ttmlRegion2.IsEnabledMessageCompanion;
            int i9 = ttmlRegion2.ColorUtilsCompanion;
            builder2.ColorUtilsCompanion = f;
            builder2.IsEnabledMessage = i9;
            builder2.ColorUtils = ttmlRegion2.IsEnabledMessage;
            builder2.ToggleMessageCompanion = ttmlRegion2.ToggleMessage;
            builder2.ToggleMessage = ttmlRegion2.WakelockPlusApi;
            float f2 = ttmlRegion2.ToggleMessageCompanion;
            int i10 = ttmlRegion2.WakelockPlusApiCompanion;
            builder2.WakelockPlusApiCompanionExternalSyntheticLambda0 = f2;
            builder2.WakelockPlusApiCompanionExternalSyntheticLambda1 = i10;
            builder2.ArtificialStackFrames = ttmlRegion2.Messages_gKt;
            arrayList2.add(builder2.ColorUtilsCompanion());
        }
        return arrayList2;
    }
}

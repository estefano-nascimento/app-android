package androidx.compose.ui.text;

import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0003\u001a\u0004\u0018\u00010\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "", "p0", "FlutterError", "(Ljava/util/List;)Ljava/lang/Integer;"}, k = 3, mv = {1, 8, 0}, xi = 48)
final class JvmAnnotatedString_jvmKt$transform$1 extends Lambda implements Function1<List<? extends Integer>, Integer> {
    final /* synthetic */ Ref.ObjectRef<String> $ColorUtils;
    final /* synthetic */ AnnotatedString $ColorUtilsCompanion;
    final /* synthetic */ Map<Integer, Integer> $FlutterError;
    final /* synthetic */ Function3<String, Integer, Integer, String> $IsEnabledMessage;

    /* JADX WARN: Type inference failed for: r0v7, types: [T, java.lang.String] */
    @Override // kotlin.jvm.functions.Function1
    /* JADX INFO: renamed from: FlutterError, reason: merged with bridge method [inline-methods] */
    public final Integer invoke(List<Integer> list) {
        int iIntValue = list.get(0).intValue();
        int iIntValue2 = list.get(1).intValue();
        Ref.ObjectRef<String> objectRef = this.$ColorUtils;
        StringBuilder sb = new StringBuilder();
        sb.append(this.$ColorUtils.element);
        sb.append(this.$IsEnabledMessage.invoke(this.$ColorUtilsCompanion.getColorUtils(), Integer.valueOf(iIntValue), Integer.valueOf(iIntValue2)));
        objectRef.element = sb.toString();
        return this.$FlutterError.put(Integer.valueOf(iIntValue2), Integer.valueOf(this.$ColorUtils.element.length()));
    }
}

package androidx.compose.foundation.text.selection;

import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\b\b`\u0018\u00002\u00020\u0001J#\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0006\u0010\u0007J#\u0010\u0006\u001a\u00020\n2\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bH&¢\u0006\u0004\b\u0006\u0010\u000bJ\u0019\u0010\r\u001a\u00020\f2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0000H&¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0012\u001a\u00020\u000f8'X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u0014\u0010\r\u001a\u00020\t8'X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0013R\u0014\u0010\u0014\u001a\u00020\t8'X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0013R\u0014\u0010\u0006\u001a\u00020\u00158'X¦\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u0016R\u0014\u0010\u0010\u001a\u00020\t8'X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0019\u001a\u00020\f8'X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018R\u0016\u0010\u001c\u001a\u0004\u0018\u00010\u00028'X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001d\u001a\u00020\u00158'X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u0016R\u0014\u0010\u0017\u001a\u00020\t8'X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u0013R\u0014\u0010\u001a\u001a\u00020\u00158'X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u0016ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001À\u0006\u0001"}, d2 = {"Landroidx/compose/foundation/text/selection/SelectionLayout;", "", "Landroidx/compose/foundation/text/selection/Selection;", "p0", "", "", "ColorUtilsCompanion", "(Landroidx/compose/foundation/text/selection/Selection;)Ljava/util/Map;", "Lkotlin/Function1;", "Landroidx/compose/foundation/text/selection/SelectableInfo;", "", "(Lkotlin/jvm/functions/Function1;)V", "", "IsEnabledMessage", "(Landroidx/compose/foundation/text/selection/SelectionLayout;)Z", "Landroidx/compose/foundation/text/selection/CrossStatus;", "ColorUtils", "()Landroidx/compose/foundation/text/selection/CrossStatus;", "FlutterError", "()Landroidx/compose/foundation/text/selection/SelectableInfo;", "IsEnabledMessageCompanion", "", "()I", "WakelockPlusApiCompanion", "()Z", "ToggleMessageCompanion", "Messages_gKt", "()Landroidx/compose/foundation/text/selection/Selection;", "WakelockPlusApi", "ToggleMessage"}, k = 1, mv = {1, 8, 0}, xi = 48)
public interface SelectionLayout {
    CrossStatus ColorUtils();

    SelectableInfo ColorUtilsCompanion();

    Map<Long, Selection> ColorUtilsCompanion(Selection p0);

    void ColorUtilsCompanion(Function1<? super SelectableInfo, Unit> p0);

    SelectableInfo FlutterError();

    int IsEnabledMessage();

    boolean IsEnabledMessage(SelectionLayout p0);

    SelectableInfo IsEnabledMessageCompanion();

    Selection Messages_gKt();

    int ToggleMessage();

    int ToggleMessageCompanion();

    SelectableInfo WakelockPlusApi();

    boolean WakelockPlusApiCompanion();
}

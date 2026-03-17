package androidx.compose.ui.node;

import androidx.compose.ui.layout.AlignmentLine;
import androidx.compose.ui.layout.Measurable;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\b`\u0018\u00002\u00020\u0001J\u001b\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J#\u0010\n\u001a\u00020\b2\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\b0\u0007H&¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\bH&¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\bH&¢\u0006\u0004\b\u000e\u0010\rJ\u000f\u0010\u000f\u001a\u00020\bH&¢\u0006\u0004\b\u000f\u0010\rR\u0014\u0010\n\u001a\u00020\u00108'X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0011\u001a\u00020\u00138'X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0019\u001a\u00020\u00168'X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00008'X¦\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u001aø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001À\u0006\u0001"}, d2 = {"Landroidx/compose/ui/node/AlignmentLinesOwner;", "Landroidx/compose/ui/layout/Measurable;", "", "Landroidx/compose/ui/layout/AlignmentLine;", "", "IsEnabledMessageCompanion", "()Ljava/util/Map;", "Lkotlin/Function1;", "", "p0", "ColorUtilsCompanion", "(Lkotlin/jvm/functions/Function1;)V", "ToggleMessageCompanion", "()V", "Messages_gKt", "WakelockPlusApiCompanion", "Landroidx/compose/ui/node/AlignmentLines;", "IsEnabledMessage", "()Landroidx/compose/ui/node/AlignmentLines;", "Landroidx/compose/ui/node/NodeCoordinator;", "ColorUtils", "()Landroidx/compose/ui/node/NodeCoordinator;", "", "WakelockPlusApi", "()Z", "FlutterError", "()Landroidx/compose/ui/node/AlignmentLinesOwner;"}, k = 1, mv = {1, 8, 0}, xi = 48)
public interface AlignmentLinesOwner extends Measurable {
    NodeCoordinator ColorUtils();

    AlignmentLinesOwner ColorUtilsCompanion();

    void ColorUtilsCompanion(Function1<? super AlignmentLinesOwner, Unit> p0);

    /* JADX INFO: renamed from: IsEnabledMessage */
    AlignmentLines getColorUtilsCompanion();

    Map<AlignmentLine, Integer> IsEnabledMessageCompanion();

    void Messages_gKt();

    void ToggleMessageCompanion();

    /* JADX INFO: renamed from: WakelockPlusApi */
    boolean getToggleMessage();

    void WakelockPlusApiCompanion();
}

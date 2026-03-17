package androidx.compose.runtime.changelist;

import androidx.compose.runtime.CompositionContext;
import androidx.compose.runtime.ControlledComposition;
import androidx.compose.runtime.MovableContentStateReference;
import androidx.compose.runtime.changelist.Operation;
import androidx.compose.runtime.changelist.Operations;
import androidx.compose.runtime.internal.IntRef;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\u000b\u001a\u00020\u00062\u000e\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\t¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00002\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000b\u0010\u000fJ\u0015\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0010\u0010\bJ%\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0007\u0010\u0015J\u001d\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\u0016J\u0017\u0010\u0010\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0010\u0010\u0017J\u001f\u0010\u000b\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000e\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\u0018J\u0015\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0019\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u001a2\u0006\u0010\u0005\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u000b\u0010\u001bR\u0014\u0010\u001e\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001d"}, d2 = {"Landroidx/compose/runtime/changelist/ChangeList;", "Landroidx/compose/runtime/changelist/OperationsDebugStringFormattable;", "<init>", "()V", "", "p0", "", "ColorUtilsCompanion", "(I)V", "", "", "FlutterError", "([Ljava/lang/Object;)V", "Landroidx/compose/runtime/internal/IntRef;", "p1", "(Landroidx/compose/runtime/changelist/ChangeList;Landroidx/compose/runtime/internal/IntRef;)V", "IsEnabledMessageCompanion", "Landroidx/compose/runtime/ControlledComposition;", "Landroidx/compose/runtime/CompositionContext;", "Landroidx/compose/runtime/MovableContentStateReference;", "p2", "(Landroidx/compose/runtime/ControlledComposition;Landroidx/compose/runtime/CompositionContext;Landroidx/compose/runtime/MovableContentStateReference;)V", "(II)V", "(Ljava/lang/Object;)V", "(Ljava/lang/Object;I)V", "IsEnabledMessage", "", "(Ljava/lang/String;)Ljava/lang/String;", "Landroidx/compose/runtime/changelist/Operations;", "Landroidx/compose/runtime/changelist/Operations;", "ColorUtils"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class ChangeList implements OperationsDebugStringFormattable {

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    public final Operations ColorUtils = new Operations();

    public final void FlutterError(Object p0, int p1) {
        Operations operations = this.ColorUtils;
        Operation.UpdateValue updateValue = Operation.UpdateValue.INSTANCE;
        operations.IsEnabledMessageCompanion(updateValue);
        Operations operationsColorUtilsCompanion = Operations.WriteScope.ColorUtilsCompanion(operations);
        Operation.UpdateValue updateValue2 = Operation.UpdateValue.INSTANCE;
        Operations.WriteScope.FlutterError(operationsColorUtilsCompanion, Operation.ObjectParameter.FlutterError(0), p0);
        Operation.UpdateValue updateValue3 = Operation.UpdateValue.INSTANCE;
        Operations.WriteScope.FlutterError(operationsColorUtilsCompanion, Operation.IntParameter.IsEnabledMessage(0), p1);
        if (operations.ToggleMessage == Operations.ColorUtils(updateValue.getColorUtilsCompanion()) && operations.WakelockPlusApi == Operations.ColorUtils(updateValue.getIsEnabledMessage())) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        int colorUtilsCompanion = updateValue.getColorUtilsCompanion();
        int i = 0;
        for (int i2 = 0; i2 < colorUtilsCompanion; i2++) {
            if (((1 << i2) & operations.ToggleMessage) != 0) {
                if (i > 0) {
                    sb.append(", ");
                }
                sb.append(updateValue.IsEnabledMessageCompanion(Operation.IntParameter.IsEnabledMessage(i2)));
                i++;
            }
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "");
        StringBuilder sb2 = new StringBuilder();
        int isEnabledMessage = updateValue.getIsEnabledMessage();
        int i3 = 0;
        for (int i4 = 0; i4 < isEnabledMessage; i4++) {
            if (((1 << i4) & operations.WakelockPlusApi) != 0) {
                if (i > 0) {
                    sb2.append(", ");
                }
                sb2.append(updateValue.ColorUtilsCompanion(Operation.ObjectParameter.FlutterError(i4)));
                i3++;
            }
        }
        String string2 = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string2, "");
        StringBuilder sb3 = new StringBuilder("Error while pushing ");
        sb3.append(updateValue);
        sb3.append(". Not all arguments were provided. Missing ");
        sb3.append(i);
        sb3.append(" int arguments (");
        sb3.append(string);
        sb3.append(") and ");
        sb3.append(i3);
        sb3.append(" object arguments (");
        sb3.append(string2);
        sb3.append(").");
        throw new IllegalStateException(sb3.toString().toString());
    }

    public final void IsEnabledMessageCompanion(Object p0) {
        Operations operations = this.ColorUtils;
        Operation.UpdateAuxData updateAuxData = Operation.UpdateAuxData.INSTANCE;
        operations.IsEnabledMessageCompanion(updateAuxData);
        Operations operationsColorUtilsCompanion = Operations.WriteScope.ColorUtilsCompanion(operations);
        Operation.UpdateAuxData updateAuxData2 = Operation.UpdateAuxData.INSTANCE;
        Operations.WriteScope.FlutterError(operationsColorUtilsCompanion, Operation.ObjectParameter.FlutterError(0), p0);
        if (operations.ToggleMessage == Operations.ColorUtils(updateAuxData.getColorUtilsCompanion()) && operations.WakelockPlusApi == Operations.ColorUtils(updateAuxData.getIsEnabledMessage())) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        int colorUtilsCompanion = updateAuxData.getColorUtilsCompanion();
        int i = 0;
        for (int i2 = 0; i2 < colorUtilsCompanion; i2++) {
            if (((1 << i2) & operations.ToggleMessage) != 0) {
                if (i > 0) {
                    sb.append(", ");
                }
                sb.append(updateAuxData.IsEnabledMessageCompanion(Operation.IntParameter.IsEnabledMessage(i2)));
                i++;
            }
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "");
        StringBuilder sb2 = new StringBuilder();
        int isEnabledMessage = updateAuxData.getIsEnabledMessage();
        int i3 = 0;
        for (int i4 = 0; i4 < isEnabledMessage; i4++) {
            if (((1 << i4) & operations.WakelockPlusApi) != 0) {
                if (i > 0) {
                    sb2.append(", ");
                }
                sb2.append(updateAuxData.ColorUtilsCompanion(Operation.ObjectParameter.FlutterError(i4)));
                i3++;
            }
        }
        String string2 = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string2, "");
        StringBuilder sb3 = new StringBuilder("Error while pushing ");
        sb3.append(updateAuxData);
        sb3.append(". Not all arguments were provided. Missing ");
        sb3.append(i);
        sb3.append(" int arguments (");
        sb3.append(string);
        sb3.append(") and ");
        sb3.append(i3);
        sb3.append(" object arguments (");
        sb3.append(string2);
        sb3.append(").");
        throw new IllegalStateException(sb3.toString().toString());
    }

    public final void IsEnabledMessageCompanion(int p0) {
        Operations operations = this.ColorUtils;
        Operation.MoveCurrentGroup moveCurrentGroup = Operation.MoveCurrentGroup.INSTANCE;
        operations.IsEnabledMessageCompanion(moveCurrentGroup);
        Operations operationsColorUtilsCompanion = Operations.WriteScope.ColorUtilsCompanion(operations);
        Operation.MoveCurrentGroup moveCurrentGroup2 = Operation.MoveCurrentGroup.INSTANCE;
        Operations.WriteScope.FlutterError(operationsColorUtilsCompanion, Operation.IntParameter.IsEnabledMessage(0), p0);
        if (operations.ToggleMessage == Operations.ColorUtils(moveCurrentGroup.getColorUtilsCompanion()) && operations.WakelockPlusApi == Operations.ColorUtils(moveCurrentGroup.getIsEnabledMessage())) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        int colorUtilsCompanion = moveCurrentGroup.getColorUtilsCompanion();
        int i = 0;
        for (int i2 = 0; i2 < colorUtilsCompanion; i2++) {
            if (((1 << i2) & operations.ToggleMessage) != 0) {
                if (i > 0) {
                    sb.append(", ");
                }
                sb.append(moveCurrentGroup.IsEnabledMessageCompanion(Operation.IntParameter.IsEnabledMessage(i2)));
                i++;
            }
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "");
        StringBuilder sb2 = new StringBuilder();
        int isEnabledMessage = moveCurrentGroup.getIsEnabledMessage();
        int i3 = 0;
        for (int i4 = 0; i4 < isEnabledMessage; i4++) {
            if (((1 << i4) & operations.WakelockPlusApi) != 0) {
                if (i > 0) {
                    sb2.append(", ");
                }
                sb2.append(moveCurrentGroup.ColorUtilsCompanion(Operation.ObjectParameter.FlutterError(i4)));
                i3++;
            }
        }
        String string2 = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string2, "");
        StringBuilder sb3 = new StringBuilder("Error while pushing ");
        sb3.append(moveCurrentGroup);
        sb3.append(". Not all arguments were provided. Missing ");
        sb3.append(i);
        sb3.append(" int arguments (");
        sb3.append(string);
        sb3.append(") and ");
        sb3.append(i3);
        sb3.append(" object arguments (");
        sb3.append(string2);
        sb3.append(").");
        throw new IllegalStateException(sb3.toString().toString());
    }

    public final void FlutterError(int p0, int p1) {
        Operations operations = this.ColorUtils;
        Operation.RemoveNode removeNode = Operation.RemoveNode.INSTANCE;
        operations.IsEnabledMessageCompanion(removeNode);
        Operations operationsColorUtilsCompanion = Operations.WriteScope.ColorUtilsCompanion(operations);
        Operation.RemoveNode removeNode2 = Operation.RemoveNode.INSTANCE;
        Operations.WriteScope.FlutterError(operationsColorUtilsCompanion, Operation.IntParameter.IsEnabledMessage(0), p0);
        Operation.RemoveNode removeNode3 = Operation.RemoveNode.INSTANCE;
        Operations.WriteScope.FlutterError(operationsColorUtilsCompanion, Operation.IntParameter.IsEnabledMessage(1), p1);
        if (operations.ToggleMessage == Operations.ColorUtils(removeNode.getColorUtilsCompanion()) && operations.WakelockPlusApi == Operations.ColorUtils(removeNode.getIsEnabledMessage())) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        int colorUtilsCompanion = removeNode.getColorUtilsCompanion();
        int i = 0;
        for (int i2 = 0; i2 < colorUtilsCompanion; i2++) {
            if (((1 << i2) & operations.ToggleMessage) != 0) {
                if (i > 0) {
                    sb.append(", ");
                }
                sb.append(removeNode.IsEnabledMessageCompanion(Operation.IntParameter.IsEnabledMessage(i2)));
                i++;
            }
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "");
        StringBuilder sb2 = new StringBuilder();
        int isEnabledMessage = removeNode.getIsEnabledMessage();
        int i3 = 0;
        for (int i4 = 0; i4 < isEnabledMessage; i4++) {
            if (((1 << i4) & operations.WakelockPlusApi) != 0) {
                if (i > 0) {
                    sb2.append(", ");
                }
                sb2.append(removeNode.ColorUtilsCompanion(Operation.ObjectParameter.FlutterError(i4)));
                i3++;
            }
        }
        String string2 = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string2, "");
        StringBuilder sb3 = new StringBuilder("Error while pushing ");
        sb3.append(removeNode);
        sb3.append(". Not all arguments were provided. Missing ");
        sb3.append(i);
        sb3.append(" int arguments (");
        sb3.append(string);
        sb3.append(") and ");
        sb3.append(i3);
        sb3.append(" object arguments (");
        sb3.append(string2);
        sb3.append(").");
        throw new IllegalStateException(sb3.toString().toString());
    }

    public final void ColorUtilsCompanion(int p0) {
        Operations operations = this.ColorUtils;
        Operation.AdvanceSlotsBy advanceSlotsBy = Operation.AdvanceSlotsBy.INSTANCE;
        operations.IsEnabledMessageCompanion(advanceSlotsBy);
        Operations operationsColorUtilsCompanion = Operations.WriteScope.ColorUtilsCompanion(operations);
        Operation.AdvanceSlotsBy advanceSlotsBy2 = Operation.AdvanceSlotsBy.INSTANCE;
        Operations.WriteScope.FlutterError(operationsColorUtilsCompanion, Operation.IntParameter.IsEnabledMessage(0), p0);
        if (operations.ToggleMessage == Operations.ColorUtils(advanceSlotsBy.getColorUtilsCompanion()) && operations.WakelockPlusApi == Operations.ColorUtils(advanceSlotsBy.getIsEnabledMessage())) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        int colorUtilsCompanion = advanceSlotsBy.getColorUtilsCompanion();
        int i = 0;
        for (int i2 = 0; i2 < colorUtilsCompanion; i2++) {
            if (((1 << i2) & operations.ToggleMessage) != 0) {
                if (i > 0) {
                    sb.append(", ");
                }
                sb.append(advanceSlotsBy.IsEnabledMessageCompanion(Operation.IntParameter.IsEnabledMessage(i2)));
                i++;
            }
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "");
        StringBuilder sb2 = new StringBuilder();
        int isEnabledMessage = advanceSlotsBy.getIsEnabledMessage();
        int i3 = 0;
        for (int i4 = 0; i4 < isEnabledMessage; i4++) {
            if (((1 << i4) & operations.WakelockPlusApi) != 0) {
                if (i > 0) {
                    sb2.append(", ");
                }
                sb2.append(advanceSlotsBy.ColorUtilsCompanion(Operation.ObjectParameter.FlutterError(i4)));
                i3++;
            }
        }
        String string2 = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string2, "");
        StringBuilder sb3 = new StringBuilder("Error while pushing ");
        sb3.append(advanceSlotsBy);
        sb3.append(". Not all arguments were provided. Missing ");
        sb3.append(i);
        sb3.append(" int arguments (");
        sb3.append(string);
        sb3.append(") and ");
        sb3.append(i3);
        sb3.append(" object arguments (");
        sb3.append(string2);
        sb3.append(").");
        throw new IllegalStateException(sb3.toString().toString());
    }

    public final void IsEnabledMessage(int p0) {
        Operations operations = this.ColorUtils;
        Operation.Ups ups = Operation.Ups.INSTANCE;
        operations.IsEnabledMessageCompanion(ups);
        Operations operationsColorUtilsCompanion = Operations.WriteScope.ColorUtilsCompanion(operations);
        Operation.Ups ups2 = Operation.Ups.INSTANCE;
        Operations.WriteScope.FlutterError(operationsColorUtilsCompanion, Operation.IntParameter.IsEnabledMessage(0), p0);
        if (operations.ToggleMessage == Operations.ColorUtils(ups.getColorUtilsCompanion()) && operations.WakelockPlusApi == Operations.ColorUtils(ups.getIsEnabledMessage())) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        int colorUtilsCompanion = ups.getColorUtilsCompanion();
        int i = 0;
        for (int i2 = 0; i2 < colorUtilsCompanion; i2++) {
            if (((1 << i2) & operations.ToggleMessage) != 0) {
                if (i > 0) {
                    sb.append(", ");
                }
                sb.append(ups.IsEnabledMessageCompanion(Operation.IntParameter.IsEnabledMessage(i2)));
                i++;
            }
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "");
        StringBuilder sb2 = new StringBuilder();
        int isEnabledMessage = ups.getIsEnabledMessage();
        int i3 = 0;
        for (int i4 = 0; i4 < isEnabledMessage; i4++) {
            if (((1 << i4) & operations.WakelockPlusApi) != 0) {
                if (i > 0) {
                    sb2.append(", ");
                }
                sb2.append(ups.ColorUtilsCompanion(Operation.ObjectParameter.FlutterError(i4)));
                i3++;
            }
        }
        String string2 = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string2, "");
        StringBuilder sb3 = new StringBuilder("Error while pushing ");
        sb3.append(ups);
        sb3.append(". Not all arguments were provided. Missing ");
        sb3.append(i);
        sb3.append(" int arguments (");
        sb3.append(string);
        sb3.append(") and ");
        sb3.append(i3);
        sb3.append(" object arguments (");
        sb3.append(string2);
        sb3.append(").");
        throw new IllegalStateException(sb3.toString().toString());
    }

    public final void FlutterError(Object[] p0) {
        if (!(p0.length == 0)) {
            Operations operations = this.ColorUtils;
            Operation.Downs downs = Operation.Downs.INSTANCE;
            operations.IsEnabledMessageCompanion(downs);
            Operations operationsColorUtilsCompanion = Operations.WriteScope.ColorUtilsCompanion(operations);
            Operation.Downs downs2 = Operation.Downs.INSTANCE;
            Operations.WriteScope.FlutterError(operationsColorUtilsCompanion, Operation.ObjectParameter.FlutterError(0), p0);
            if (operations.ToggleMessage == Operations.ColorUtils(downs.getColorUtilsCompanion()) && operations.WakelockPlusApi == Operations.ColorUtils(downs.getIsEnabledMessage())) {
                return;
            }
            StringBuilder sb = new StringBuilder();
            int colorUtilsCompanion = downs.getColorUtilsCompanion();
            int i = 0;
            for (int i2 = 0; i2 < colorUtilsCompanion; i2++) {
                if (((1 << i2) & operations.ToggleMessage) != 0) {
                    if (i > 0) {
                        sb.append(", ");
                    }
                    sb.append(downs.IsEnabledMessageCompanion(Operation.IntParameter.IsEnabledMessage(i2)));
                    i++;
                }
            }
            String string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "");
            StringBuilder sb2 = new StringBuilder();
            int isEnabledMessage = downs.getIsEnabledMessage();
            int i3 = 0;
            for (int i4 = 0; i4 < isEnabledMessage; i4++) {
                if (((1 << i4) & operations.WakelockPlusApi) != 0) {
                    if (i > 0) {
                        sb2.append(", ");
                    }
                    sb2.append(downs.ColorUtilsCompanion(Operation.ObjectParameter.FlutterError(i4)));
                    i3++;
                }
            }
            String string2 = sb2.toString();
            Intrinsics.checkNotNullExpressionValue(string2, "");
            StringBuilder sb3 = new StringBuilder("Error while pushing ");
            sb3.append(downs);
            sb3.append(". Not all arguments were provided. Missing ");
            sb3.append(i);
            sb3.append(" int arguments (");
            sb3.append(string);
            sb3.append(") and ");
            sb3.append(i3);
            sb3.append(" object arguments (");
            sb3.append(string2);
            sb3.append(").");
            throw new IllegalStateException(sb3.toString().toString());
        }
    }

    public final void ColorUtilsCompanion(ControlledComposition p0, CompositionContext p1, MovableContentStateReference p2) {
        Operations operations = this.ColorUtils;
        Operation.ReleaseMovableGroupAtCurrent releaseMovableGroupAtCurrent = Operation.ReleaseMovableGroupAtCurrent.INSTANCE;
        operations.IsEnabledMessageCompanion(releaseMovableGroupAtCurrent);
        Operations operationsColorUtilsCompanion = Operations.WriteScope.ColorUtilsCompanion(operations);
        Operation.ReleaseMovableGroupAtCurrent releaseMovableGroupAtCurrent2 = Operation.ReleaseMovableGroupAtCurrent.INSTANCE;
        Operations.WriteScope.FlutterError(operationsColorUtilsCompanion, Operation.ObjectParameter.FlutterError(0), p0);
        Operation.ReleaseMovableGroupAtCurrent releaseMovableGroupAtCurrent3 = Operation.ReleaseMovableGroupAtCurrent.INSTANCE;
        Operations.WriteScope.FlutterError(operationsColorUtilsCompanion, Operation.ObjectParameter.FlutterError(1), p1);
        Operation.ReleaseMovableGroupAtCurrent releaseMovableGroupAtCurrent4 = Operation.ReleaseMovableGroupAtCurrent.INSTANCE;
        Operations.WriteScope.FlutterError(operationsColorUtilsCompanion, Operation.ObjectParameter.FlutterError(2), p2);
        if (operations.ToggleMessage == Operations.ColorUtils(releaseMovableGroupAtCurrent.getColorUtilsCompanion()) && operations.WakelockPlusApi == Operations.ColorUtils(releaseMovableGroupAtCurrent.getIsEnabledMessage())) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        int colorUtilsCompanion = releaseMovableGroupAtCurrent.getColorUtilsCompanion();
        int i = 0;
        for (int i2 = 0; i2 < colorUtilsCompanion; i2++) {
            if (((1 << i2) & operations.ToggleMessage) != 0) {
                if (i > 0) {
                    sb.append(", ");
                }
                sb.append(releaseMovableGroupAtCurrent.IsEnabledMessageCompanion(Operation.IntParameter.IsEnabledMessage(i2)));
                i++;
            }
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "");
        StringBuilder sb2 = new StringBuilder();
        int isEnabledMessage = releaseMovableGroupAtCurrent.getIsEnabledMessage();
        int i3 = 0;
        for (int i4 = 0; i4 < isEnabledMessage; i4++) {
            if (((1 << i4) & operations.WakelockPlusApi) != 0) {
                if (i > 0) {
                    sb2.append(", ");
                }
                sb2.append(releaseMovableGroupAtCurrent.ColorUtilsCompanion(Operation.ObjectParameter.FlutterError(i4)));
                i3++;
            }
        }
        String string2 = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string2, "");
        StringBuilder sb3 = new StringBuilder("Error while pushing ");
        sb3.append(releaseMovableGroupAtCurrent);
        sb3.append(". Not all arguments were provided. Missing ");
        sb3.append(i);
        sb3.append(" int arguments (");
        sb3.append(string);
        sb3.append(") and ");
        sb3.append(i3);
        sb3.append(" object arguments (");
        sb3.append(string2);
        sb3.append(").");
        throw new IllegalStateException(sb3.toString().toString());
    }

    public final void FlutterError(ChangeList p0, IntRef p1) {
        if (p0.ColorUtils.Messages_gKt != 0) {
            Operations operations = this.ColorUtils;
            Operation.ApplyChangeList applyChangeList = Operation.ApplyChangeList.INSTANCE;
            operations.IsEnabledMessageCompanion(applyChangeList);
            Operations operationsColorUtilsCompanion = Operations.WriteScope.ColorUtilsCompanion(operations);
            Operation.ApplyChangeList applyChangeList2 = Operation.ApplyChangeList.INSTANCE;
            Operations.WriteScope.FlutterError(operationsColorUtilsCompanion, Operation.ObjectParameter.FlutterError(0), p0);
            Operation.ApplyChangeList applyChangeList3 = Operation.ApplyChangeList.INSTANCE;
            Operations.WriteScope.FlutterError(operationsColorUtilsCompanion, Operation.ObjectParameter.FlutterError(1), p1);
            if (operations.ToggleMessage == Operations.ColorUtils(applyChangeList.getColorUtilsCompanion()) && operations.WakelockPlusApi == Operations.ColorUtils(applyChangeList.getIsEnabledMessage())) {
                return;
            }
            StringBuilder sb = new StringBuilder();
            int colorUtilsCompanion = applyChangeList.getColorUtilsCompanion();
            int i = 0;
            for (int i2 = 0; i2 < colorUtilsCompanion; i2++) {
                if (((1 << i2) & operations.ToggleMessage) != 0) {
                    if (i > 0) {
                        sb.append(", ");
                    }
                    sb.append(applyChangeList.IsEnabledMessageCompanion(Operation.IntParameter.IsEnabledMessage(i2)));
                    i++;
                }
            }
            String string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "");
            StringBuilder sb2 = new StringBuilder();
            int isEnabledMessage = applyChangeList.getIsEnabledMessage();
            int i3 = 0;
            for (int i4 = 0; i4 < isEnabledMessage; i4++) {
                if (((1 << i4) & operations.WakelockPlusApi) != 0) {
                    if (i > 0) {
                        sb2.append(", ");
                    }
                    sb2.append(applyChangeList.ColorUtilsCompanion(Operation.ObjectParameter.FlutterError(i4)));
                    i3++;
                }
            }
            String string2 = sb2.toString();
            Intrinsics.checkNotNullExpressionValue(string2, "");
            StringBuilder sb3 = new StringBuilder("Error while pushing ");
            sb3.append(applyChangeList);
            sb3.append(". Not all arguments were provided. Missing ");
            sb3.append(i);
            sb3.append(" int arguments (");
            sb3.append(string);
            sb3.append(") and ");
            sb3.append(i3);
            sb3.append(" object arguments (");
            sb3.append(string2);
            sb3.append(").");
            throw new IllegalStateException(sb3.toString().toString());
        }
    }

    @Override // androidx.compose.runtime.changelist.OperationsDebugStringFormattable
    public final String FlutterError(String p0) {
        StringBuilder sb = new StringBuilder();
        sb.append("ChangeList instance containing");
        sb.append(this.ColorUtils.Messages_gKt);
        sb.append(" operations");
        if (sb.length() > 0) {
            sb.append(":\n");
            sb.append(this.ColorUtils.FlutterError(p0));
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "");
        return string;
    }
}

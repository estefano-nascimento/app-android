package androidx.compose.runtime.changelist;

import androidx.compose.runtime.Anchor;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposeNodeLifecycleCallback;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.Composition;
import androidx.compose.runtime.CompositionContext;
import androidx.compose.runtime.ControlledComposition;
import androidx.compose.runtime.MovableContentState;
import androidx.compose.runtime.MovableContentStateReference;
import androidx.compose.runtime.OffsetApplier;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.RecomposeScopeOwner;
import androidx.compose.runtime.RememberManager;
import androidx.compose.runtime.RememberObserver;
import androidx.compose.runtime.RememberObserverHolder;
import androidx.compose.runtime.SlotTable;
import androidx.compose.runtime.SlotTableKt;
import androidx.compose.runtime.SlotWriter;
import androidx.compose.runtime.internal.IntRef;
import com.google.firebase.messaging.Constants;
import io.ktor.http.LinkHeader;
import java.util.ArrayList;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.jvm.JvmInline;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000º\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b'\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b0\u0018\u00002\u00020\u0001:!\u001b\u001c\u001d\u001e\u001f !\"#$%&'()*+,-./0123456789:;B\u001d\b\u0004\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u001a\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u0007H\u0016ø\u0001\u0000¢\u0006\u0004\b\t\u0010\nJ\u001e\u0010\f\u001a\u00020\b2\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u000bH\u0016ø\u0001\u0000¢\u0006\u0004\b\f\u0010\nJ\u000f\u0010\r\u001a\u00020\bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ/\u0010\u0015\u001a\u00020\u0014*\u00020\u000f2\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u00102\u0006\u0010\u0004\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u0012H&¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\f\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\t\u0010\u0019R\u001a\u0010\u0015\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u0018\u001a\u0004\b\u0017\u0010\u0019\u0082\u0001\u001f<=>?@ABCDEFGHIJKLMNOPQRSTUVWXYZ\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001"}, d2 = {"Landroidx/compose/runtime/changelist/Operation;", "", "", "p0", "p1", "<init>", "(II)V", "Landroidx/compose/runtime/changelist/Operation$IntParameter;", "", "IsEnabledMessageCompanion", "(I)Ljava/lang/String;", "Landroidx/compose/runtime/changelist/Operation$ObjectParameter;", "ColorUtilsCompanion", "toString", "()Ljava/lang/String;", "Landroidx/compose/runtime/changelist/OperationArgContainer;", "Landroidx/compose/runtime/Applier;", "Landroidx/compose/runtime/SlotWriter;", "Landroidx/compose/runtime/RememberManager;", "p2", "", "IsEnabledMessage", "(Landroidx/compose/runtime/changelist/OperationArgContainer;Landroidx/compose/runtime/Applier;Landroidx/compose/runtime/SlotWriter;Landroidx/compose/runtime/RememberManager;)V", "ColorUtils", "I", "()I", "FlutterError", "AdvanceSlotsBy", "ApplyChangeList", "CopyNodesToNewAnchorLocation", "CopySlotTableToAnchorLocation", "DeactivateCurrentGroup", "DetermineMovableContentNodeIndex", "Downs", "EndCompositionScope", "EndCurrentGroup", "EndMovableContentPlacement", "EnsureGroupStarted", "EnsureRootGroupStarted", "InsertNodeFixup", "InsertSlots", "InsertSlotsWithFixups", "IntParameter", "MoveCurrentGroup", "MoveNode", "ObjectParameter", "PostInsertNodeFixup", "ReleaseMovableGroupAtCurrent", "Remember", "RemoveCurrentGroup", "RemoveNode", "ResetSlots", "SideEffect", "SkipToEndOfCurrentGroup", "TestOperation", "UpdateAuxData", "UpdateNode", "UpdateValue", "Ups", "UseCurrentNode", "Landroidx/compose/runtime/changelist/Operation$AdvanceSlotsBy;", "Landroidx/compose/runtime/changelist/Operation$ApplyChangeList;", "Landroidx/compose/runtime/changelist/Operation$CopyNodesToNewAnchorLocation;", "Landroidx/compose/runtime/changelist/Operation$CopySlotTableToAnchorLocation;", "Landroidx/compose/runtime/changelist/Operation$DeactivateCurrentGroup;", "Landroidx/compose/runtime/changelist/Operation$DetermineMovableContentNodeIndex;", "Landroidx/compose/runtime/changelist/Operation$Downs;", "Landroidx/compose/runtime/changelist/Operation$EndCompositionScope;", "Landroidx/compose/runtime/changelist/Operation$EndCurrentGroup;", "Landroidx/compose/runtime/changelist/Operation$EndMovableContentPlacement;", "Landroidx/compose/runtime/changelist/Operation$EnsureGroupStarted;", "Landroidx/compose/runtime/changelist/Operation$EnsureRootGroupStarted;", "Landroidx/compose/runtime/changelist/Operation$InsertNodeFixup;", "Landroidx/compose/runtime/changelist/Operation$InsertSlots;", "Landroidx/compose/runtime/changelist/Operation$InsertSlotsWithFixups;", "Landroidx/compose/runtime/changelist/Operation$MoveCurrentGroup;", "Landroidx/compose/runtime/changelist/Operation$MoveNode;", "Landroidx/compose/runtime/changelist/Operation$PostInsertNodeFixup;", "Landroidx/compose/runtime/changelist/Operation$ReleaseMovableGroupAtCurrent;", "Landroidx/compose/runtime/changelist/Operation$Remember;", "Landroidx/compose/runtime/changelist/Operation$RemoveCurrentGroup;", "Landroidx/compose/runtime/changelist/Operation$RemoveNode;", "Landroidx/compose/runtime/changelist/Operation$ResetSlots;", "Landroidx/compose/runtime/changelist/Operation$SideEffect;", "Landroidx/compose/runtime/changelist/Operation$SkipToEndOfCurrentGroup;", "Landroidx/compose/runtime/changelist/Operation$TestOperation;", "Landroidx/compose/runtime/changelist/Operation$UpdateAuxData;", "Landroidx/compose/runtime/changelist/Operation$UpdateNode;", "Landroidx/compose/runtime/changelist/Operation$UpdateValue;", "Landroidx/compose/runtime/changelist/Operation$Ups;", "Landroidx/compose/runtime/changelist/Operation$UseCurrentNode;"}, k = 1, mv = {1, 8, 0}, xi = 48)
public abstract class Operation {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final int ColorUtilsCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final int IsEnabledMessage;

    public abstract void IsEnabledMessage(OperationArgContainer operationArgContainer, Applier<?> applier, SlotWriter slotWriter, RememberManager rememberManager);

    private Operation(int i, int i2) {
        this.ColorUtilsCompanion = i;
        this.IsEnabledMessage = i2;
    }

    public /* synthetic */ Operation(int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? 0 : i, (i3 & 2) != 0 ? 0 : i2, null);
    }

    public String IsEnabledMessageCompanion(int p0) {
        StringBuilder sb = new StringBuilder("IntParameter(");
        sb.append(p0);
        sb.append(')');
        return sb.toString();
    }

    public String ColorUtilsCompanion(int p0) {
        StringBuilder sb = new StringBuilder("ObjectParameter(");
        sb.append(p0);
        sb.append(')');
        return sb.toString();
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0006\b\u0087@\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007\u0088\u0001\b\u0092\u0001\u00020\u0002"}, d2 = {"Landroidx/compose/runtime/changelist/Operation$IntParameter;", "", "", "p0", "IsEnabledMessage", "(I)I", "FlutterError", "I", "offset"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @JvmInline
    public static final class IntParameter {

        /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
        private final int IsEnabledMessage;

        public static final boolean FlutterError(int i, int i2) {
            return i == i2;
        }

        public static int IsEnabledMessage(int i) {
            return i;
        }

        /* JADX INFO: renamed from: hashCode, reason: from getter */
        public final int getIsEnabledMessage() {
            return this.IsEnabledMessage;
        }

        private /* synthetic */ IntParameter(int i) {
            this.IsEnabledMessage = i;
        }

        public final boolean equals(Object obj) {
            return (obj instanceof IntParameter) && this.IsEnabledMessage == ((IntParameter) obj).IsEnabledMessage;
        }

        public final String toString() {
            int i = this.IsEnabledMessage;
            StringBuilder sb = new StringBuilder("IntParameter(offset=");
            sb.append(i);
            sb.append(')');
            return sb.toString();
        }

        public static final /* synthetic */ IntParameter ColorUtilsCompanion(int i) {
            return new IntParameter(i);
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0006\b\u0087@\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0005\u001a\u00020\u00038\u0006¢\u0006\u0006\n\u0004\b\u0007\u0010\b\u0088\u0001\t\u0092\u0001\u00020\u0003"}, d2 = {"Landroidx/compose/runtime/changelist/Operation$ObjectParameter;", "T", "", "", "p0", "FlutterError", "(I)I", "IsEnabledMessage", "I", "offset"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @JvmInline
    public static final class ObjectParameter<T> {

        /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
        private final int FlutterError;

        public static <T> int FlutterError(int i) {
            return i;
        }

        public static final boolean FlutterError(int i, int i2) {
            return i == i2;
        }

        /* JADX INFO: renamed from: hashCode, reason: from getter */
        public final int getFlutterError() {
            return this.FlutterError;
        }

        private /* synthetic */ ObjectParameter(int i) {
            this.FlutterError = i;
        }

        public final boolean equals(Object obj) {
            return (obj instanceof ObjectParameter) && this.FlutterError == ((ObjectParameter) obj).FlutterError;
        }

        public final String toString() {
            int i = this.FlutterError;
            StringBuilder sb = new StringBuilder("ObjectParameter(offset=");
            sb.append(i);
            sb.append(')');
            return sb.toString();
        }

        public static final /* synthetic */ ObjectParameter IsEnabledMessage(int i) {
            return new ObjectParameter(i);
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\bJ/\u0010\u0010\u001a\u00020\u000f*\u00020\t2\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\n2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001"}, d2 = {"Landroidx/compose/runtime/changelist/Operation$Ups;", "Landroidx/compose/runtime/changelist/Operation;", "<init>", "()V", "Landroidx/compose/runtime/changelist/Operation$IntParameter;", "p0", "", "IsEnabledMessageCompanion", "(I)Ljava/lang/String;", "Landroidx/compose/runtime/changelist/OperationArgContainer;", "Landroidx/compose/runtime/Applier;", "Landroidx/compose/runtime/SlotWriter;", "p1", "Landroidx/compose/runtime/RememberManager;", "p2", "", "IsEnabledMessage", "(Landroidx/compose/runtime/changelist/OperationArgContainer;Landroidx/compose/runtime/Applier;Landroidx/compose/runtime/SlotWriter;Landroidx/compose/runtime/RememberManager;)V"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Ups extends Operation {
        public static final Ups INSTANCE = new Ups();

        private Ups() {
            super(1, 0, 2, null);
        }

        @Override // androidx.compose.runtime.changelist.Operation
        public final String IsEnabledMessageCompanion(int p0) {
            return IntParameter.FlutterError(p0, IntParameter.IsEnabledMessage(0)) ? "count" : super.IsEnabledMessageCompanion(p0);
        }

        @Override // androidx.compose.runtime.changelist.Operation
        public final void IsEnabledMessage(OperationArgContainer operationArgContainer, Applier<?> applier, SlotWriter slotWriter, RememberManager rememberManager) {
            int iIsEnabledMessageCompanion = operationArgContainer.IsEnabledMessageCompanion(IntParameter.IsEnabledMessage(0));
            for (int i = 0; i < iIsEnabledMessageCompanion; i++) {
                applier.WakelockPlusApi();
            }
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0007\u001a\u00020\u00062\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0016ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\bJ/\u0010\u0010\u001a\u00020\u000f*\u00020\t2\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\n2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001"}, d2 = {"Landroidx/compose/runtime/changelist/Operation$Downs;", "Landroidx/compose/runtime/changelist/Operation;", "<init>", "()V", "Landroidx/compose/runtime/changelist/Operation$ObjectParameter;", "p0", "", "ColorUtilsCompanion", "(I)Ljava/lang/String;", "Landroidx/compose/runtime/changelist/OperationArgContainer;", "Landroidx/compose/runtime/Applier;", "Landroidx/compose/runtime/SlotWriter;", "p1", "Landroidx/compose/runtime/RememberManager;", "p2", "", "IsEnabledMessage", "(Landroidx/compose/runtime/changelist/OperationArgContainer;Landroidx/compose/runtime/Applier;Landroidx/compose/runtime/SlotWriter;Landroidx/compose/runtime/RememberManager;)V"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Downs extends Operation {
        public static final Downs INSTANCE = new Downs();

        /* JADX WARN: Illegal instructions before constructor call */
        private Downs() {
            int i = 1;
            super(0, i, i, null);
        }

        @Override // androidx.compose.runtime.changelist.Operation
        public final void IsEnabledMessage(OperationArgContainer operationArgContainer, Applier<?> applier, SlotWriter slotWriter, RememberManager rememberManager) {
            Intrinsics.checkNotNull(applier, "");
            for (Object obj : (Object[]) operationArgContainer.ColorUtils(ObjectParameter.FlutterError(0))) {
                applier.ColorUtils(obj);
            }
        }

        @Override // androidx.compose.runtime.changelist.Operation
        public final String ColorUtilsCompanion(int p0) {
            return ObjectParameter.FlutterError(p0, ObjectParameter.FlutterError(0)) ? "nodes" : super.ColorUtilsCompanion(p0);
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\bJ/\u0010\u0010\u001a\u00020\u000f*\u00020\t2\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\n2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001"}, d2 = {"Landroidx/compose/runtime/changelist/Operation$AdvanceSlotsBy;", "Landroidx/compose/runtime/changelist/Operation;", "<init>", "()V", "Landroidx/compose/runtime/changelist/Operation$IntParameter;", "p0", "", "IsEnabledMessageCompanion", "(I)Ljava/lang/String;", "Landroidx/compose/runtime/changelist/OperationArgContainer;", "Landroidx/compose/runtime/Applier;", "Landroidx/compose/runtime/SlotWriter;", "p1", "Landroidx/compose/runtime/RememberManager;", "p2", "", "IsEnabledMessage", "(Landroidx/compose/runtime/changelist/OperationArgContainer;Landroidx/compose/runtime/Applier;Landroidx/compose/runtime/SlotWriter;Landroidx/compose/runtime/RememberManager;)V"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class AdvanceSlotsBy extends Operation {
        public static final AdvanceSlotsBy INSTANCE = new AdvanceSlotsBy();

        private AdvanceSlotsBy() {
            super(1, 0, 2, null);
        }

        @Override // androidx.compose.runtime.changelist.Operation
        public final String IsEnabledMessageCompanion(int p0) {
            return IntParameter.FlutterError(p0, IntParameter.IsEnabledMessage(0)) ? "distance" : super.IsEnabledMessageCompanion(p0);
        }

        @Override // androidx.compose.runtime.changelist.Operation
        public final void IsEnabledMessage(OperationArgContainer operationArgContainer, Applier<?> applier, SlotWriter slotWriter, RememberManager rememberManager) {
            slotWriter.IsEnabledMessageCompanion(operationArgContainer.IsEnabledMessageCompanion(IntParameter.IsEnabledMessage(0)));
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0007\u001a\u00020\u00062\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0016ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\bJ/\u0010\u0010\u001a\u00020\u000f*\u00020\t2\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\n2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001"}, d2 = {"Landroidx/compose/runtime/changelist/Operation$SideEffect;", "Landroidx/compose/runtime/changelist/Operation;", "<init>", "()V", "Landroidx/compose/runtime/changelist/Operation$ObjectParameter;", "p0", "", "ColorUtilsCompanion", "(I)Ljava/lang/String;", "Landroidx/compose/runtime/changelist/OperationArgContainer;", "Landroidx/compose/runtime/Applier;", "Landroidx/compose/runtime/SlotWriter;", "p1", "Landroidx/compose/runtime/RememberManager;", "p2", "", "IsEnabledMessage", "(Landroidx/compose/runtime/changelist/OperationArgContainer;Landroidx/compose/runtime/Applier;Landroidx/compose/runtime/SlotWriter;Landroidx/compose/runtime/RememberManager;)V"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class SideEffect extends Operation {
        public static final SideEffect INSTANCE = new SideEffect();

        /* JADX WARN: Illegal instructions before constructor call */
        private SideEffect() {
            int i = 1;
            super(0, i, i, null);
        }

        @Override // androidx.compose.runtime.changelist.Operation
        public final String ColorUtilsCompanion(int p0) {
            return ObjectParameter.FlutterError(p0, ObjectParameter.FlutterError(0)) ? "effect" : super.ColorUtilsCompanion(p0);
        }

        @Override // androidx.compose.runtime.changelist.Operation
        public final void IsEnabledMessage(OperationArgContainer operationArgContainer, Applier<?> applier, SlotWriter slotWriter, RememberManager rememberManager) {
            rememberManager.IsEnabledMessage((Function0) operationArgContainer.ColorUtils(ObjectParameter.FlutterError(0)));
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0007\u001a\u00020\u00062\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0016ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\bJ/\u0010\u0010\u001a\u00020\u000f*\u00020\t2\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\n2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001"}, d2 = {"Landroidx/compose/runtime/changelist/Operation$Remember;", "Landroidx/compose/runtime/changelist/Operation;", "<init>", "()V", "Landroidx/compose/runtime/changelist/Operation$ObjectParameter;", "p0", "", "ColorUtilsCompanion", "(I)Ljava/lang/String;", "Landroidx/compose/runtime/changelist/OperationArgContainer;", "Landroidx/compose/runtime/Applier;", "Landroidx/compose/runtime/SlotWriter;", "p1", "Landroidx/compose/runtime/RememberManager;", "p2", "", "IsEnabledMessage", "(Landroidx/compose/runtime/changelist/OperationArgContainer;Landroidx/compose/runtime/Applier;Landroidx/compose/runtime/SlotWriter;Landroidx/compose/runtime/RememberManager;)V"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Remember extends Operation {
        public static final Remember INSTANCE = new Remember();

        /* JADX WARN: Illegal instructions before constructor call */
        private Remember() {
            int i = 1;
            super(0, i, i, null);
        }

        @Override // androidx.compose.runtime.changelist.Operation
        public final String ColorUtilsCompanion(int p0) {
            return ObjectParameter.FlutterError(p0, ObjectParameter.FlutterError(0)) ? "value" : super.ColorUtilsCompanion(p0);
        }

        @Override // androidx.compose.runtime.changelist.Operation
        public final void IsEnabledMessage(OperationArgContainer operationArgContainer, Applier<?> applier, SlotWriter slotWriter, RememberManager rememberManager) {
            rememberManager.ColorUtils((RememberObserver) operationArgContainer.ColorUtils(ObjectParameter.FlutterError(0)));
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\bJ\u001e\u0010\n\u001a\u00020\u00062\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\tH\u0016ø\u0001\u0000¢\u0006\u0004\b\n\u0010\bJ/\u0010\u0012\u001a\u00020\u0011*\u00020\u000b2\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\f2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001"}, d2 = {"Landroidx/compose/runtime/changelist/Operation$UpdateValue;", "Landroidx/compose/runtime/changelist/Operation;", "<init>", "()V", "Landroidx/compose/runtime/changelist/Operation$IntParameter;", "p0", "", "IsEnabledMessageCompanion", "(I)Ljava/lang/String;", "Landroidx/compose/runtime/changelist/Operation$ObjectParameter;", "ColorUtilsCompanion", "Landroidx/compose/runtime/changelist/OperationArgContainer;", "Landroidx/compose/runtime/Applier;", "Landroidx/compose/runtime/SlotWriter;", "p1", "Landroidx/compose/runtime/RememberManager;", "p2", "", "IsEnabledMessage", "(Landroidx/compose/runtime/changelist/OperationArgContainer;Landroidx/compose/runtime/Applier;Landroidx/compose/runtime/SlotWriter;Landroidx/compose/runtime/RememberManager;)V"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class UpdateValue extends Operation {
        public static final UpdateValue INSTANCE = new UpdateValue();

        /* JADX WARN: Illegal instructions before constructor call */
        private UpdateValue() {
            int i = 1;
            super(i, i, null);
        }

        @Override // androidx.compose.runtime.changelist.Operation
        public final String IsEnabledMessageCompanion(int p0) {
            return IntParameter.FlutterError(p0, IntParameter.IsEnabledMessage(0)) ? "groupSlotIndex" : super.IsEnabledMessageCompanion(p0);
        }

        @Override // androidx.compose.runtime.changelist.Operation
        public final String ColorUtilsCompanion(int p0) {
            return ObjectParameter.FlutterError(p0, ObjectParameter.FlutterError(0)) ? "value" : super.ColorUtilsCompanion(p0);
        }

        @Override // androidx.compose.runtime.changelist.Operation
        public final void IsEnabledMessage(OperationArgContainer operationArgContainer, Applier<?> applier, SlotWriter slotWriter, RememberManager rememberManager) {
            Object objColorUtils = operationArgContainer.ColorUtils(ObjectParameter.FlutterError(0));
            int iIsEnabledMessageCompanion = operationArgContainer.IsEnabledMessageCompanion(IntParameter.IsEnabledMessage(0));
            if (objColorUtils instanceof RememberObserverHolder) {
                rememberManager.ColorUtils(((RememberObserverHolder) objColorUtils).IsEnabledMessage);
            }
            Object objIsEnabledMessage = slotWriter.IsEnabledMessage(slotWriter.IsEnabledMessage, iIsEnabledMessageCompanion, objColorUtils);
            if (objIsEnabledMessage instanceof RememberObserverHolder) {
                rememberManager.ColorUtilsCompanion(((RememberObserverHolder) objIsEnabledMessage).IsEnabledMessage);
            } else if (objIsEnabledMessage instanceof RecomposeScopeImpl) {
                ((RecomposeScopeImpl) objIsEnabledMessage).IsEnabledMessage();
            }
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0007\u001a\u00020\u00062\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0016ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\bJ/\u0010\u0010\u001a\u00020\u000f*\u00020\t2\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\n2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001"}, d2 = {"Landroidx/compose/runtime/changelist/Operation$UpdateAuxData;", "Landroidx/compose/runtime/changelist/Operation;", "<init>", "()V", "Landroidx/compose/runtime/changelist/Operation$ObjectParameter;", "p0", "", "ColorUtilsCompanion", "(I)Ljava/lang/String;", "Landroidx/compose/runtime/changelist/OperationArgContainer;", "Landroidx/compose/runtime/Applier;", "Landroidx/compose/runtime/SlotWriter;", "p1", "Landroidx/compose/runtime/RememberManager;", "p2", "", "IsEnabledMessage", "(Landroidx/compose/runtime/changelist/OperationArgContainer;Landroidx/compose/runtime/Applier;Landroidx/compose/runtime/SlotWriter;Landroidx/compose/runtime/RememberManager;)V"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class UpdateAuxData extends Operation {
        public static final UpdateAuxData INSTANCE = new UpdateAuxData();

        /* JADX WARN: Illegal instructions before constructor call */
        private UpdateAuxData() {
            int i = 1;
            super(0, i, i, null);
        }

        @Override // androidx.compose.runtime.changelist.Operation
        public final String ColorUtilsCompanion(int p0) {
            return ObjectParameter.FlutterError(p0, ObjectParameter.FlutterError(0)) ? "data" : super.ColorUtilsCompanion(p0);
        }

        @Override // androidx.compose.runtime.changelist.Operation
        public final void IsEnabledMessage(OperationArgContainer operationArgContainer, Applier<?> applier, SlotWriter slotWriter, RememberManager rememberManager) {
            slotWriter.IsEnabledMessageCompanion(operationArgContainer.ColorUtils(ObjectParameter.FlutterError(0)));
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J/\u0010\f\u001a\u00020\u000b*\u00020\u00042\n\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\r"}, d2 = {"Landroidx/compose/runtime/changelist/Operation$EnsureRootGroupStarted;", "Landroidx/compose/runtime/changelist/Operation;", "<init>", "()V", "Landroidx/compose/runtime/changelist/OperationArgContainer;", "Landroidx/compose/runtime/Applier;", "p0", "Landroidx/compose/runtime/SlotWriter;", "p1", "Landroidx/compose/runtime/RememberManager;", "p2", "", "IsEnabledMessage", "(Landroidx/compose/runtime/changelist/OperationArgContainer;Landroidx/compose/runtime/Applier;Landroidx/compose/runtime/SlotWriter;Landroidx/compose/runtime/RememberManager;)V"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class EnsureRootGroupStarted extends Operation {
        public static final EnsureRootGroupStarted INSTANCE = new EnsureRootGroupStarted();

        /* JADX WARN: Illegal instructions before constructor call */
        private EnsureRootGroupStarted() {
            int i = 0;
            super(i, i, 3, null);
        }

        @Override // androidx.compose.runtime.changelist.Operation
        public final void IsEnabledMessage(OperationArgContainer operationArgContainer, Applier<?> applier, SlotWriter slotWriter, RememberManager rememberManager) {
            slotWriter.ColorUtilsCompanion(0);
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0007\u001a\u00020\u00062\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0016ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\bJ/\u0010\u0010\u001a\u00020\u000f*\u00020\t2\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\n2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001"}, d2 = {"Landroidx/compose/runtime/changelist/Operation$EnsureGroupStarted;", "Landroidx/compose/runtime/changelist/Operation;", "<init>", "()V", "Landroidx/compose/runtime/changelist/Operation$ObjectParameter;", "p0", "", "ColorUtilsCompanion", "(I)Ljava/lang/String;", "Landroidx/compose/runtime/changelist/OperationArgContainer;", "Landroidx/compose/runtime/Applier;", "Landroidx/compose/runtime/SlotWriter;", "p1", "Landroidx/compose/runtime/RememberManager;", "p2", "", "IsEnabledMessage", "(Landroidx/compose/runtime/changelist/OperationArgContainer;Landroidx/compose/runtime/Applier;Landroidx/compose/runtime/SlotWriter;Landroidx/compose/runtime/RememberManager;)V"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class EnsureGroupStarted extends Operation {
        public static final EnsureGroupStarted INSTANCE = new EnsureGroupStarted();

        /* JADX WARN: Illegal instructions before constructor call */
        private EnsureGroupStarted() {
            int i = 1;
            super(0, i, i, null);
        }

        @Override // androidx.compose.runtime.changelist.Operation
        public final String ColorUtilsCompanion(int p0) {
            return ObjectParameter.FlutterError(p0, ObjectParameter.FlutterError(0)) ? LinkHeader.Parameters.Anchor : super.ColorUtilsCompanion(p0);
        }

        @Override // androidx.compose.runtime.changelist.Operation
        public final void IsEnabledMessage(OperationArgContainer operationArgContainer, Applier<?> applier, SlotWriter slotWriter, RememberManager rememberManager) {
            slotWriter.ColorUtilsCompanion(((Anchor) operationArgContainer.ColorUtils(ObjectParameter.FlutterError(0))).IsEnabledMessageCompanion(slotWriter));
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J/\u0010\f\u001a\u00020\u000b*\u00020\u00042\n\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\r"}, d2 = {"Landroidx/compose/runtime/changelist/Operation$RemoveCurrentGroup;", "Landroidx/compose/runtime/changelist/Operation;", "<init>", "()V", "Landroidx/compose/runtime/changelist/OperationArgContainer;", "Landroidx/compose/runtime/Applier;", "p0", "Landroidx/compose/runtime/SlotWriter;", "p1", "Landroidx/compose/runtime/RememberManager;", "p2", "", "IsEnabledMessage", "(Landroidx/compose/runtime/changelist/OperationArgContainer;Landroidx/compose/runtime/Applier;Landroidx/compose/runtime/SlotWriter;Landroidx/compose/runtime/RememberManager;)V"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class RemoveCurrentGroup extends Operation {
        public static final RemoveCurrentGroup INSTANCE = new RemoveCurrentGroup();

        /* JADX WARN: Illegal instructions before constructor call */
        private RemoveCurrentGroup() {
            int i = 0;
            super(i, i, 3, null);
        }

        @Override // androidx.compose.runtime.changelist.Operation
        public final void IsEnabledMessage(OperationArgContainer operationArgContainer, Applier<?> applier, SlotWriter slotWriter, RememberManager rememberManager) {
            ComposerKt.ColorUtils(slotWriter, rememberManager);
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\bJ/\u0010\u0010\u001a\u00020\u000f*\u00020\t2\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\n2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001"}, d2 = {"Landroidx/compose/runtime/changelist/Operation$MoveCurrentGroup;", "Landroidx/compose/runtime/changelist/Operation;", "<init>", "()V", "Landroidx/compose/runtime/changelist/Operation$IntParameter;", "p0", "", "IsEnabledMessageCompanion", "(I)Ljava/lang/String;", "Landroidx/compose/runtime/changelist/OperationArgContainer;", "Landroidx/compose/runtime/Applier;", "Landroidx/compose/runtime/SlotWriter;", "p1", "Landroidx/compose/runtime/RememberManager;", "p2", "", "IsEnabledMessage", "(Landroidx/compose/runtime/changelist/OperationArgContainer;Landroidx/compose/runtime/Applier;Landroidx/compose/runtime/SlotWriter;Landroidx/compose/runtime/RememberManager;)V"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class MoveCurrentGroup extends Operation {
        public static final MoveCurrentGroup INSTANCE = new MoveCurrentGroup();

        private MoveCurrentGroup() {
            super(1, 0, 2, null);
        }

        @Override // androidx.compose.runtime.changelist.Operation
        public final String IsEnabledMessageCompanion(int p0) {
            return IntParameter.FlutterError(p0, IntParameter.IsEnabledMessage(0)) ? "offset" : super.IsEnabledMessageCompanion(p0);
        }

        @Override // androidx.compose.runtime.changelist.Operation
        public final void IsEnabledMessage(OperationArgContainer operationArgContainer, Applier<?> applier, SlotWriter slotWriter, RememberManager rememberManager) {
            int i = 0;
            int iIsEnabledMessageCompanion = operationArgContainer.IsEnabledMessageCompanion(IntParameter.IsEnabledMessage(0));
            if (slotWriter.WakelockPlusApiCodec != 0) {
                ComposerKt.IsEnabledMessage("Cannot move a group while inserting".toString());
                throw new KotlinNothingValueException();
            }
            if (iIsEnabledMessageCompanion < 0) {
                ComposerKt.IsEnabledMessage("Parameter offset is out of bounds".toString());
                throw new KotlinNothingValueException();
            }
            if (iIsEnabledMessageCompanion != 0) {
                int i2 = slotWriter.IsEnabledMessage;
                int i3 = slotWriter.WakelockPlusApiCompanioncodec2;
                int i4 = slotWriter.ColorUtilsCompanion;
                int iWakelockPlusApi = i2;
                while (iIsEnabledMessageCompanion > 0) {
                    iWakelockPlusApi += SlotTableKt.WakelockPlusApi(slotWriter.ToggleMessageCompanion, iWakelockPlusApi >= slotWriter.WakelockPlusApiCompanion ? slotWriter.ToggleMessage + iWakelockPlusApi : iWakelockPlusApi);
                    if (iWakelockPlusApi > i4) {
                        ComposerKt.IsEnabledMessage("Parameter offset is out of bounds".toString());
                        throw new KotlinNothingValueException();
                    }
                    iIsEnabledMessageCompanion--;
                }
                int iWakelockPlusApi2 = SlotTableKt.WakelockPlusApi(slotWriter.ToggleMessageCompanion, iWakelockPlusApi >= slotWriter.WakelockPlusApiCompanion ? slotWriter.ToggleMessage + iWakelockPlusApi : iWakelockPlusApi);
                int i5 = slotWriter.IsEnabledMessageCompanion;
                int iIsEnabledMessage = slotWriter.IsEnabledMessage(slotWriter.ToggleMessageCompanion, iWakelockPlusApi >= slotWriter.WakelockPlusApiCompanion ? slotWriter.ToggleMessage + iWakelockPlusApi : iWakelockPlusApi);
                int i6 = iWakelockPlusApi + iWakelockPlusApi2;
                int iIsEnabledMessage2 = slotWriter.IsEnabledMessage(slotWriter.ToggleMessageCompanion, i6 >= slotWriter.WakelockPlusApiCompanion ? slotWriter.ToggleMessage + i6 : i6);
                int i7 = iIsEnabledMessage2 - iIsEnabledMessage;
                slotWriter.IsEnabledMessageCompanion(i7, Math.max(slotWriter.IsEnabledMessage - 1, 0));
                slotWriter.FlutterError(iWakelockPlusApi2);
                int[] iArr = slotWriter.ToggleMessageCompanion;
                int i8 = (i6 >= slotWriter.WakelockPlusApiCompanion ? slotWriter.ToggleMessage + i6 : i6) * 5;
                ArraysKt.copyInto(iArr, iArr, (i2 >= slotWriter.WakelockPlusApiCompanion ? slotWriter.ToggleMessage + i2 : i2) * 5, i8, (iWakelockPlusApi2 * 5) + i8);
                if (i7 > 0) {
                    Object[] objArr = slotWriter.CoroutineDebuggingKt;
                    int i9 = iIsEnabledMessage + i7;
                    if (i9 >= slotWriter.ICustomTabsCallback) {
                        i9 += slotWriter._BOUNDARY;
                    }
                    int i10 = iIsEnabledMessage2 + i7;
                    if (i10 >= slotWriter.ICustomTabsCallback) {
                        i10 += slotWriter._BOUNDARY;
                    }
                    ArraysKt.copyInto(objArr, objArr, i5, i9, i10);
                }
                int i11 = iIsEnabledMessage + i7;
                int i12 = i11 - i5;
                int i13 = slotWriter.ICustomTabsCallback;
                int i14 = slotWriter._BOUNDARY;
                int length = slotWriter.CoroutineDebuggingKt.length;
                int i15 = slotWriter.ICustomTabsCallbackDefault;
                int i16 = i2;
                while (i16 < i2 + iWakelockPlusApi2) {
                    int i17 = i16 >= slotWriter.WakelockPlusApiCompanion ? slotWriter.ToggleMessage + i16 : i16;
                    int iIsEnabledMessage3 = slotWriter.IsEnabledMessage(iArr, i17);
                    int i18 = i13;
                    if (i15 >= i17) {
                        i = i18;
                    }
                    SlotTableKt.IsEnabledMessageCompanion(iArr, i17, SlotWriter.IsEnabledMessageCompanion(SlotWriter.IsEnabledMessageCompanion(iIsEnabledMessage3 - i12, i, i14, length), slotWriter.ICustomTabsCallback, slotWriter._BOUNDARY, slotWriter.CoroutineDebuggingKt.length));
                    i16++;
                    i13 = i18;
                    i12 = i12;
                    i14 = i14;
                    i = 0;
                }
                int length2 = (slotWriter.ToggleMessageCompanion.length / 5) - slotWriter.ToggleMessage;
                int iIsEnabledMessageCompanion2 = SlotTableKt.IsEnabledMessageCompanion(slotWriter.ColorUtils, i6, length2);
                ArrayList arrayList = new ArrayList();
                if (iIsEnabledMessageCompanion2 >= 0) {
                    while (iIsEnabledMessageCompanion2 < slotWriter.ColorUtils.size()) {
                        Anchor anchor = slotWriter.ColorUtils.get(iIsEnabledMessageCompanion2);
                        int length3 = anchor.ColorUtilsCompanion;
                        if (length3 < 0) {
                            length3 += (slotWriter.ToggleMessageCompanion.length / 5) - slotWriter.ToggleMessage;
                        }
                        if (length3 < i6 || length3 >= iWakelockPlusApi2 + i6) {
                            break;
                        }
                        arrayList.add(anchor);
                        slotWriter.ColorUtils.remove(iIsEnabledMessageCompanion2);
                    }
                }
                int size = arrayList.size();
                for (int i19 = 0; i19 < size; i19++) {
                    Anchor anchor2 = (Anchor) arrayList.get(i19);
                    int length4 = anchor2.ColorUtilsCompanion;
                    if (length4 < 0) {
                        length4 += (slotWriter.ToggleMessageCompanion.length / 5) - slotWriter.ToggleMessage;
                    }
                    int i20 = length4 + (i2 - i6);
                    if (i20 >= slotWriter.WakelockPlusApiCompanion) {
                        anchor2.ColorUtilsCompanion = -(length2 - i20);
                    } else {
                        anchor2.ColorUtilsCompanion = i20;
                    }
                    slotWriter.ColorUtils.add(SlotTableKt.IsEnabledMessageCompanion(slotWriter.ColorUtils, i20, length2), anchor2);
                }
                if (!slotWriter.IsEnabledMessage(i6, iWakelockPlusApi2)) {
                    slotWriter.ColorUtilsCompanion(i3, slotWriter.ColorUtilsCompanion, i2);
                    if (i7 > 0) {
                        slotWriter.IsEnabledMessage(i11, i7, i6 - 1);
                        return;
                    }
                    return;
                }
                ComposerKt.IsEnabledMessage("Unexpectedly removed anchors".toString());
                throw new KotlinNothingValueException();
            }
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J/\u0010\f\u001a\u00020\u000b*\u00020\u00042\n\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\r"}, d2 = {"Landroidx/compose/runtime/changelist/Operation$EndCurrentGroup;", "Landroidx/compose/runtime/changelist/Operation;", "<init>", "()V", "Landroidx/compose/runtime/changelist/OperationArgContainer;", "Landroidx/compose/runtime/Applier;", "p0", "Landroidx/compose/runtime/SlotWriter;", "p1", "Landroidx/compose/runtime/RememberManager;", "p2", "", "IsEnabledMessage", "(Landroidx/compose/runtime/changelist/OperationArgContainer;Landroidx/compose/runtime/Applier;Landroidx/compose/runtime/SlotWriter;Landroidx/compose/runtime/RememberManager;)V"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class EndCurrentGroup extends Operation {
        public static final EndCurrentGroup INSTANCE = new EndCurrentGroup();

        /* JADX WARN: Illegal instructions before constructor call */
        private EndCurrentGroup() {
            int i = 0;
            super(i, i, 3, null);
        }

        @Override // androidx.compose.runtime.changelist.Operation
        public final void IsEnabledMessage(OperationArgContainer operationArgContainer, Applier<?> applier, SlotWriter slotWriter, RememberManager rememberManager) {
            slotWriter.IsEnabledMessage();
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J/\u0010\f\u001a\u00020\u000b*\u00020\u00042\n\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\r"}, d2 = {"Landroidx/compose/runtime/changelist/Operation$SkipToEndOfCurrentGroup;", "Landroidx/compose/runtime/changelist/Operation;", "<init>", "()V", "Landroidx/compose/runtime/changelist/OperationArgContainer;", "Landroidx/compose/runtime/Applier;", "p0", "Landroidx/compose/runtime/SlotWriter;", "p1", "Landroidx/compose/runtime/RememberManager;", "p2", "", "IsEnabledMessage", "(Landroidx/compose/runtime/changelist/OperationArgContainer;Landroidx/compose/runtime/Applier;Landroidx/compose/runtime/SlotWriter;Landroidx/compose/runtime/RememberManager;)V"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class SkipToEndOfCurrentGroup extends Operation {
        public static final SkipToEndOfCurrentGroup INSTANCE = new SkipToEndOfCurrentGroup();

        /* JADX WARN: Illegal instructions before constructor call */
        private SkipToEndOfCurrentGroup() {
            int i = 0;
            super(i, i, 3, null);
        }

        @Override // androidx.compose.runtime.changelist.Operation
        public final void IsEnabledMessage(OperationArgContainer operationArgContainer, Applier<?> applier, SlotWriter slotWriter, RememberManager rememberManager) {
            slotWriter.Messages_gKt();
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0007\u001a\u00020\u00062\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0016ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\bJ/\u0010\u0010\u001a\u00020\u000f*\u00020\t2\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\n2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001"}, d2 = {"Landroidx/compose/runtime/changelist/Operation$EndCompositionScope;", "Landroidx/compose/runtime/changelist/Operation;", "<init>", "()V", "Landroidx/compose/runtime/changelist/Operation$ObjectParameter;", "p0", "", "ColorUtilsCompanion", "(I)Ljava/lang/String;", "Landroidx/compose/runtime/changelist/OperationArgContainer;", "Landroidx/compose/runtime/Applier;", "Landroidx/compose/runtime/SlotWriter;", "p1", "Landroidx/compose/runtime/RememberManager;", "p2", "", "IsEnabledMessage", "(Landroidx/compose/runtime/changelist/OperationArgContainer;Landroidx/compose/runtime/Applier;Landroidx/compose/runtime/SlotWriter;Landroidx/compose/runtime/RememberManager;)V"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class EndCompositionScope extends Operation {
        public static final EndCompositionScope INSTANCE = new EndCompositionScope();

        private EndCompositionScope() {
            super(0, 2, 1, null);
        }

        @Override // androidx.compose.runtime.changelist.Operation
        public final String ColorUtilsCompanion(int p0) {
            return ObjectParameter.FlutterError(p0, ObjectParameter.FlutterError(0)) ? LinkHeader.Parameters.Anchor : ObjectParameter.FlutterError(p0, ObjectParameter.FlutterError(1)) ? "composition" : super.ColorUtilsCompanion(p0);
        }

        @Override // androidx.compose.runtime.changelist.Operation
        public final void IsEnabledMessage(OperationArgContainer operationArgContainer, Applier<?> applier, SlotWriter slotWriter, RememberManager rememberManager) {
            ((Function1) operationArgContainer.ColorUtils(ObjectParameter.FlutterError(0))).invoke((Composition) operationArgContainer.ColorUtils(ObjectParameter.FlutterError(1)));
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J/\u0010\f\u001a\u00020\u000b*\u00020\u00042\n\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\r"}, d2 = {"Landroidx/compose/runtime/changelist/Operation$UseCurrentNode;", "Landroidx/compose/runtime/changelist/Operation;", "<init>", "()V", "Landroidx/compose/runtime/changelist/OperationArgContainer;", "Landroidx/compose/runtime/Applier;", "p0", "Landroidx/compose/runtime/SlotWriter;", "p1", "Landroidx/compose/runtime/RememberManager;", "p2", "", "IsEnabledMessage", "(Landroidx/compose/runtime/changelist/OperationArgContainer;Landroidx/compose/runtime/Applier;Landroidx/compose/runtime/SlotWriter;Landroidx/compose/runtime/RememberManager;)V"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class UseCurrentNode extends Operation {
        public static final UseCurrentNode INSTANCE = new UseCurrentNode();

        /* JADX WARN: Illegal instructions before constructor call */
        private UseCurrentNode() {
            int i = 0;
            super(i, i, 3, null);
        }

        @Override // androidx.compose.runtime.changelist.Operation
        public final void IsEnabledMessage(OperationArgContainer operationArgContainer, Applier<?> applier, SlotWriter slotWriter, RememberManager rememberManager) {
            Object objIsEnabledMessageCompanion = applier.IsEnabledMessageCompanion();
            Intrinsics.checkNotNull(objIsEnabledMessageCompanion, "");
            ((ComposeNodeLifecycleCallback) objIsEnabledMessageCompanion).s_();
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0007\u001a\u00020\u00062\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0016ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\bJ/\u0010\u0010\u001a\u00020\u000f*\u00020\t2\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\n2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001"}, d2 = {"Landroidx/compose/runtime/changelist/Operation$UpdateNode;", "Landroidx/compose/runtime/changelist/Operation;", "<init>", "()V", "Landroidx/compose/runtime/changelist/Operation$ObjectParameter;", "p0", "", "ColorUtilsCompanion", "(I)Ljava/lang/String;", "Landroidx/compose/runtime/changelist/OperationArgContainer;", "Landroidx/compose/runtime/Applier;", "Landroidx/compose/runtime/SlotWriter;", "p1", "Landroidx/compose/runtime/RememberManager;", "p2", "", "IsEnabledMessage", "(Landroidx/compose/runtime/changelist/OperationArgContainer;Landroidx/compose/runtime/Applier;Landroidx/compose/runtime/SlotWriter;Landroidx/compose/runtime/RememberManager;)V"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class UpdateNode extends Operation {
        public static final UpdateNode INSTANCE = new UpdateNode();

        private UpdateNode() {
            super(0, 2, 1, null);
        }

        @Override // androidx.compose.runtime.changelist.Operation
        public final String ColorUtilsCompanion(int p0) {
            return ObjectParameter.FlutterError(p0, ObjectParameter.FlutterError(0)) ? "value" : ObjectParameter.FlutterError(p0, ObjectParameter.FlutterError(1)) ? "block" : super.ColorUtilsCompanion(p0);
        }

        @Override // androidx.compose.runtime.changelist.Operation
        public final void IsEnabledMessage(OperationArgContainer operationArgContainer, Applier<?> applier, SlotWriter slotWriter, RememberManager rememberManager) {
            ((Function2) operationArgContainer.ColorUtils(ObjectParameter.FlutterError(1))).invoke(applier.IsEnabledMessageCompanion(), operationArgContainer.ColorUtils(ObjectParameter.FlutterError(0)));
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\bJ/\u0010\u0010\u001a\u00020\u000f*\u00020\t2\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\n2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001"}, d2 = {"Landroidx/compose/runtime/changelist/Operation$RemoveNode;", "Landroidx/compose/runtime/changelist/Operation;", "<init>", "()V", "Landroidx/compose/runtime/changelist/Operation$IntParameter;", "p0", "", "IsEnabledMessageCompanion", "(I)Ljava/lang/String;", "Landroidx/compose/runtime/changelist/OperationArgContainer;", "Landroidx/compose/runtime/Applier;", "Landroidx/compose/runtime/SlotWriter;", "p1", "Landroidx/compose/runtime/RememberManager;", "p2", "", "IsEnabledMessage", "(Landroidx/compose/runtime/changelist/OperationArgContainer;Landroidx/compose/runtime/Applier;Landroidx/compose/runtime/SlotWriter;Landroidx/compose/runtime/RememberManager;)V"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class RemoveNode extends Operation {
        public static final RemoveNode INSTANCE = new RemoveNode();

        /* JADX WARN: Illegal instructions before constructor call */
        private RemoveNode() {
            int i = 2;
            super(i, 0, i, null);
        }

        @Override // androidx.compose.runtime.changelist.Operation
        public final String IsEnabledMessageCompanion(int p0) {
            return IntParameter.FlutterError(p0, IntParameter.IsEnabledMessage(0)) ? "removeIndex" : IntParameter.FlutterError(p0, IntParameter.IsEnabledMessage(1)) ? "count" : super.IsEnabledMessageCompanion(p0);
        }

        @Override // androidx.compose.runtime.changelist.Operation
        public final void IsEnabledMessage(OperationArgContainer operationArgContainer, Applier<?> applier, SlotWriter slotWriter, RememberManager rememberManager) {
            applier.IsEnabledMessage(operationArgContainer.IsEnabledMessageCompanion(IntParameter.IsEnabledMessage(0)), operationArgContainer.IsEnabledMessageCompanion(IntParameter.IsEnabledMessage(1)));
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\bJ/\u0010\u0010\u001a\u00020\u000f*\u00020\t2\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\n2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001"}, d2 = {"Landroidx/compose/runtime/changelist/Operation$MoveNode;", "Landroidx/compose/runtime/changelist/Operation;", "<init>", "()V", "Landroidx/compose/runtime/changelist/Operation$IntParameter;", "p0", "", "IsEnabledMessageCompanion", "(I)Ljava/lang/String;", "Landroidx/compose/runtime/changelist/OperationArgContainer;", "Landroidx/compose/runtime/Applier;", "Landroidx/compose/runtime/SlotWriter;", "p1", "Landroidx/compose/runtime/RememberManager;", "p2", "", "IsEnabledMessage", "(Landroidx/compose/runtime/changelist/OperationArgContainer;Landroidx/compose/runtime/Applier;Landroidx/compose/runtime/SlotWriter;Landroidx/compose/runtime/RememberManager;)V"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class MoveNode extends Operation {
        public static final MoveNode INSTANCE = new MoveNode();

        private MoveNode() {
            super(3, 0, 2, null);
        }

        @Override // androidx.compose.runtime.changelist.Operation
        public final String IsEnabledMessageCompanion(int p0) {
            return IntParameter.FlutterError(p0, IntParameter.IsEnabledMessage(0)) ? Constants.MessagePayloadKeys.FROM : IntParameter.FlutterError(p0, IntParameter.IsEnabledMessage(1)) ? "to" : IntParameter.FlutterError(p0, IntParameter.IsEnabledMessage(2)) ? "count" : super.IsEnabledMessageCompanion(p0);
        }

        @Override // androidx.compose.runtime.changelist.Operation
        public final void IsEnabledMessage(OperationArgContainer operationArgContainer, Applier<?> applier, SlotWriter slotWriter, RememberManager rememberManager) {
            applier.IsEnabledMessage(operationArgContainer.IsEnabledMessageCompanion(IntParameter.IsEnabledMessage(0)), operationArgContainer.IsEnabledMessageCompanion(IntParameter.IsEnabledMessage(1)), operationArgContainer.IsEnabledMessageCompanion(IntParameter.IsEnabledMessage(2)));
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0007\u001a\u00020\u00062\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0016ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\bJ/\u0010\u0010\u001a\u00020\u000f*\u00020\t2\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\n2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001"}, d2 = {"Landroidx/compose/runtime/changelist/Operation$InsertSlots;", "Landroidx/compose/runtime/changelist/Operation;", "<init>", "()V", "Landroidx/compose/runtime/changelist/Operation$ObjectParameter;", "p0", "", "ColorUtilsCompanion", "(I)Ljava/lang/String;", "Landroidx/compose/runtime/changelist/OperationArgContainer;", "Landroidx/compose/runtime/Applier;", "Landroidx/compose/runtime/SlotWriter;", "p1", "Landroidx/compose/runtime/RememberManager;", "p2", "", "IsEnabledMessage", "(Landroidx/compose/runtime/changelist/OperationArgContainer;Landroidx/compose/runtime/Applier;Landroidx/compose/runtime/SlotWriter;Landroidx/compose/runtime/RememberManager;)V"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class InsertSlots extends Operation {
        public static final InsertSlots INSTANCE = new InsertSlots();

        private InsertSlots() {
            super(0, 2, 1, null);
        }

        @Override // androidx.compose.runtime.changelist.Operation
        public final String ColorUtilsCompanion(int p0) {
            return ObjectParameter.FlutterError(p0, ObjectParameter.FlutterError(0)) ? LinkHeader.Parameters.Anchor : ObjectParameter.FlutterError(p0, ObjectParameter.FlutterError(1)) ? Constants.MessagePayloadKeys.FROM : super.ColorUtilsCompanion(p0);
        }

        @Override // androidx.compose.runtime.changelist.Operation
        public final void IsEnabledMessage(OperationArgContainer operationArgContainer, Applier<?> applier, SlotWriter slotWriter, RememberManager rememberManager) {
            SlotTable slotTable = (SlotTable) operationArgContainer.ColorUtils(ObjectParameter.FlutterError(1));
            Anchor anchor = (Anchor) operationArgContainer.ColorUtils(ObjectParameter.FlutterError(0));
            slotWriter.ColorUtils();
            slotWriter.ColorUtils(slotTable, slotTable.ColorUtils(anchor));
            slotWriter.ColorUtilsCompanion();
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0007\u001a\u00020\u00062\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0016ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\bJ/\u0010\u0010\u001a\u00020\u000f*\u00020\t2\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\n2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001"}, d2 = {"Landroidx/compose/runtime/changelist/Operation$InsertSlotsWithFixups;", "Landroidx/compose/runtime/changelist/Operation;", "<init>", "()V", "Landroidx/compose/runtime/changelist/Operation$ObjectParameter;", "p0", "", "ColorUtilsCompanion", "(I)Ljava/lang/String;", "Landroidx/compose/runtime/changelist/OperationArgContainer;", "Landroidx/compose/runtime/Applier;", "Landroidx/compose/runtime/SlotWriter;", "p1", "Landroidx/compose/runtime/RememberManager;", "p2", "", "IsEnabledMessage", "(Landroidx/compose/runtime/changelist/OperationArgContainer;Landroidx/compose/runtime/Applier;Landroidx/compose/runtime/SlotWriter;Landroidx/compose/runtime/RememberManager;)V"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class InsertSlotsWithFixups extends Operation {
        public static final InsertSlotsWithFixups INSTANCE = new InsertSlotsWithFixups();

        private InsertSlotsWithFixups() {
            super(0, 3, 1, null);
        }

        @Override // androidx.compose.runtime.changelist.Operation
        public final String ColorUtilsCompanion(int p0) {
            return ObjectParameter.FlutterError(p0, ObjectParameter.FlutterError(0)) ? LinkHeader.Parameters.Anchor : ObjectParameter.FlutterError(p0, ObjectParameter.FlutterError(1)) ? Constants.MessagePayloadKeys.FROM : ObjectParameter.FlutterError(p0, ObjectParameter.FlutterError(2)) ? "fixups" : super.ColorUtilsCompanion(p0);
        }

        @Override // androidx.compose.runtime.changelist.Operation
        public final void IsEnabledMessage(OperationArgContainer operationArgContainer, Applier<?> applier, SlotWriter slotWriter, RememberManager rememberManager) {
            SlotTable slotTable = (SlotTable) operationArgContainer.ColorUtils(ObjectParameter.FlutterError(1));
            Anchor anchor = (Anchor) operationArgContainer.ColorUtils(ObjectParameter.FlutterError(0));
            FixupList fixupList = (FixupList) operationArgContainer.ColorUtils(ObjectParameter.FlutterError(2));
            SlotWriter slotWriterColorUtils = slotTable.ColorUtils();
            try {
                if (fixupList.IsEnabledMessage.Messages_gKt == 0) {
                    fixupList.ColorUtils.FlutterError(applier, slotWriterColorUtils, rememberManager);
                    Unit unit = Unit.INSTANCE;
                    slotWriterColorUtils.IsEnabledMessageCompanion();
                    slotWriter.ColorUtils();
                    slotWriter.ColorUtils(slotTable, slotTable.ColorUtils(anchor));
                    slotWriter.ColorUtilsCompanion();
                    return;
                }
                ComposerKt.IsEnabledMessage("FixupList has pending fixup operations that were not realized. Were there mismatched insertNode() and endNodeInsert() calls?".toString());
                throw new KotlinNothingValueException();
            } catch (Throwable th) {
                slotWriterColorUtils.IsEnabledMessageCompanion();
                throw th;
            }
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\bJ\u001e\u0010\n\u001a\u00020\u00062\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\tH\u0016ø\u0001\u0000¢\u0006\u0004\b\n\u0010\bJ/\u0010\u0012\u001a\u00020\u0011*\u00020\u000b2\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\f2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001"}, d2 = {"Landroidx/compose/runtime/changelist/Operation$InsertNodeFixup;", "Landroidx/compose/runtime/changelist/Operation;", "<init>", "()V", "Landroidx/compose/runtime/changelist/Operation$IntParameter;", "p0", "", "IsEnabledMessageCompanion", "(I)Ljava/lang/String;", "Landroidx/compose/runtime/changelist/Operation$ObjectParameter;", "ColorUtilsCompanion", "Landroidx/compose/runtime/changelist/OperationArgContainer;", "Landroidx/compose/runtime/Applier;", "Landroidx/compose/runtime/SlotWriter;", "p1", "Landroidx/compose/runtime/RememberManager;", "p2", "", "IsEnabledMessage", "(Landroidx/compose/runtime/changelist/OperationArgContainer;Landroidx/compose/runtime/Applier;Landroidx/compose/runtime/SlotWriter;Landroidx/compose/runtime/RememberManager;)V"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class InsertNodeFixup extends Operation {
        public static final InsertNodeFixup INSTANCE = new InsertNodeFixup();

        private InsertNodeFixup() {
            super(1, 2, null);
        }

        @Override // androidx.compose.runtime.changelist.Operation
        public final String IsEnabledMessageCompanion(int p0) {
            return IntParameter.FlutterError(p0, IntParameter.IsEnabledMessage(0)) ? "insertIndex" : super.IsEnabledMessageCompanion(p0);
        }

        @Override // androidx.compose.runtime.changelist.Operation
        public final String ColorUtilsCompanion(int p0) {
            return ObjectParameter.FlutterError(p0, ObjectParameter.FlutterError(0)) ? "factory" : ObjectParameter.FlutterError(p0, ObjectParameter.FlutterError(1)) ? "groupAnchor" : super.ColorUtilsCompanion(p0);
        }

        @Override // androidx.compose.runtime.changelist.Operation
        public final void IsEnabledMessage(OperationArgContainer operationArgContainer, Applier<?> applier, SlotWriter slotWriter, RememberManager rememberManager) {
            Object objInvoke = ((Function0) operationArgContainer.ColorUtils(ObjectParameter.FlutterError(0))).invoke();
            Anchor anchor = (Anchor) operationArgContainer.ColorUtils(ObjectParameter.FlutterError(1));
            operationArgContainer.IsEnabledMessageCompanion(IntParameter.IsEnabledMessage(0));
            Intrinsics.checkNotNull(applier, "");
            slotWriter.ColorUtils(anchor.IsEnabledMessageCompanion(slotWriter), objInvoke);
            applier.ColorUtils(objInvoke);
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\bJ\u001e\u0010\n\u001a\u00020\u00062\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\tH\u0016ø\u0001\u0000¢\u0006\u0004\b\n\u0010\bJ/\u0010\u0012\u001a\u00020\u0011*\u00020\u000b2\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\f2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001"}, d2 = {"Landroidx/compose/runtime/changelist/Operation$PostInsertNodeFixup;", "Landroidx/compose/runtime/changelist/Operation;", "<init>", "()V", "Landroidx/compose/runtime/changelist/Operation$IntParameter;", "p0", "", "IsEnabledMessageCompanion", "(I)Ljava/lang/String;", "Landroidx/compose/runtime/changelist/Operation$ObjectParameter;", "ColorUtilsCompanion", "Landroidx/compose/runtime/changelist/OperationArgContainer;", "Landroidx/compose/runtime/Applier;", "Landroidx/compose/runtime/SlotWriter;", "p1", "Landroidx/compose/runtime/RememberManager;", "p2", "", "IsEnabledMessage", "(Landroidx/compose/runtime/changelist/OperationArgContainer;Landroidx/compose/runtime/Applier;Landroidx/compose/runtime/SlotWriter;Landroidx/compose/runtime/RememberManager;)V"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class PostInsertNodeFixup extends Operation {
        public static final PostInsertNodeFixup INSTANCE = new PostInsertNodeFixup();

        /* JADX WARN: Illegal instructions before constructor call */
        private PostInsertNodeFixup() {
            int i = 1;
            super(i, i, null);
        }

        @Override // androidx.compose.runtime.changelist.Operation
        public final String IsEnabledMessageCompanion(int p0) {
            return IntParameter.FlutterError(p0, IntParameter.IsEnabledMessage(0)) ? "insertIndex" : super.IsEnabledMessageCompanion(p0);
        }

        @Override // androidx.compose.runtime.changelist.Operation
        public final String ColorUtilsCompanion(int p0) {
            return ObjectParameter.FlutterError(p0, ObjectParameter.FlutterError(0)) ? "groupAnchor" : super.ColorUtilsCompanion(p0);
        }

        @Override // androidx.compose.runtime.changelist.Operation
        public final void IsEnabledMessage(OperationArgContainer operationArgContainer, Applier<?> applier, SlotWriter slotWriter, RememberManager rememberManager) {
            Anchor anchor = (Anchor) operationArgContainer.ColorUtils(ObjectParameter.FlutterError(0));
            int iIsEnabledMessageCompanion = operationArgContainer.IsEnabledMessageCompanion(IntParameter.IsEnabledMessage(0));
            applier.WakelockPlusApi();
            Intrinsics.checkNotNull(applier, "");
            applier.ColorUtils(iIsEnabledMessageCompanion, slotWriter.WakelockPlusApiCompanionExternalSyntheticLambda0(anchor.IsEnabledMessageCompanion(slotWriter)));
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J/\u0010\f\u001a\u00020\u000b*\u00020\u00042\n\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\r"}, d2 = {"Landroidx/compose/runtime/changelist/Operation$DeactivateCurrentGroup;", "Landroidx/compose/runtime/changelist/Operation;", "<init>", "()V", "Landroidx/compose/runtime/changelist/OperationArgContainer;", "Landroidx/compose/runtime/Applier;", "p0", "Landroidx/compose/runtime/SlotWriter;", "p1", "Landroidx/compose/runtime/RememberManager;", "p2", "", "IsEnabledMessage", "(Landroidx/compose/runtime/changelist/OperationArgContainer;Landroidx/compose/runtime/Applier;Landroidx/compose/runtime/SlotWriter;Landroidx/compose/runtime/RememberManager;)V"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class DeactivateCurrentGroup extends Operation {
        public static final DeactivateCurrentGroup INSTANCE = new DeactivateCurrentGroup();

        /* JADX WARN: Illegal instructions before constructor call */
        private DeactivateCurrentGroup() {
            int i = 0;
            super(i, i, 3, null);
        }

        @Override // androidx.compose.runtime.changelist.Operation
        public final void IsEnabledMessage(OperationArgContainer operationArgContainer, Applier<?> applier, SlotWriter slotWriter, RememberManager rememberManager) {
            ComposerKt.IsEnabledMessageCompanion(slotWriter, rememberManager);
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J/\u0010\f\u001a\u00020\u000b*\u00020\u00042\n\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\r"}, d2 = {"Landroidx/compose/runtime/changelist/Operation$ResetSlots;", "Landroidx/compose/runtime/changelist/Operation;", "<init>", "()V", "Landroidx/compose/runtime/changelist/OperationArgContainer;", "Landroidx/compose/runtime/Applier;", "p0", "Landroidx/compose/runtime/SlotWriter;", "p1", "Landroidx/compose/runtime/RememberManager;", "p2", "", "IsEnabledMessage", "(Landroidx/compose/runtime/changelist/OperationArgContainer;Landroidx/compose/runtime/Applier;Landroidx/compose/runtime/SlotWriter;Landroidx/compose/runtime/RememberManager;)V"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class ResetSlots extends Operation {
        public static final ResetSlots INSTANCE = new ResetSlots();

        /* JADX WARN: Illegal instructions before constructor call */
        private ResetSlots() {
            int i = 0;
            super(i, i, 3, null);
        }

        @Override // androidx.compose.runtime.changelist.Operation
        public final void IsEnabledMessage(OperationArgContainer operationArgContainer, Applier<?> applier, SlotWriter slotWriter, RememberManager rememberManager) {
            if (slotWriter.WakelockPlusApiCodec == 0) {
                slotWriter.FlutterError();
                slotWriter.IsEnabledMessage = 0;
                slotWriter.ColorUtilsCompanion = (slotWriter.ToggleMessageCompanion.length / 5) - slotWriter.ToggleMessage;
                slotWriter.IsEnabledMessageCompanion = 0;
                slotWriter.Messages_gKt = 0;
                slotWriter.ArtificialStackFrames = 0;
                return;
            }
            ComposerKt.IsEnabledMessage("Cannot reset when inserting".toString());
            throw new KotlinNothingValueException();
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0007\u001a\u00020\u00062\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0016ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\bJ/\u0010\u0010\u001a\u00020\u000f*\u00020\t2\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\n2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001"}, d2 = {"Landroidx/compose/runtime/changelist/Operation$DetermineMovableContentNodeIndex;", "Landroidx/compose/runtime/changelist/Operation;", "<init>", "()V", "Landroidx/compose/runtime/changelist/Operation$ObjectParameter;", "p0", "", "ColorUtilsCompanion", "(I)Ljava/lang/String;", "Landroidx/compose/runtime/changelist/OperationArgContainer;", "Landroidx/compose/runtime/Applier;", "Landroidx/compose/runtime/SlotWriter;", "p1", "Landroidx/compose/runtime/RememberManager;", "p2", "", "IsEnabledMessage", "(Landroidx/compose/runtime/changelist/OperationArgContainer;Landroidx/compose/runtime/Applier;Landroidx/compose/runtime/SlotWriter;Landroidx/compose/runtime/RememberManager;)V"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class DetermineMovableContentNodeIndex extends Operation {
        public static final DetermineMovableContentNodeIndex INSTANCE = new DetermineMovableContentNodeIndex();

        private DetermineMovableContentNodeIndex() {
            super(0, 2, 1, null);
        }

        @Override // androidx.compose.runtime.changelist.Operation
        public final String ColorUtilsCompanion(int p0) {
            return ObjectParameter.FlutterError(p0, ObjectParameter.FlutterError(0)) ? "effectiveNodeIndexOut" : ObjectParameter.FlutterError(p0, ObjectParameter.FlutterError(1)) ? LinkHeader.Parameters.Anchor : super.ColorUtilsCompanion(p0);
        }

        @Override // androidx.compose.runtime.changelist.Operation
        public final void IsEnabledMessage(OperationArgContainer operationArgContainer, Applier<?> applier, SlotWriter slotWriter, RememberManager rememberManager) {
            IntRef intRef = (IntRef) operationArgContainer.ColorUtils(ObjectParameter.FlutterError(0));
            Anchor anchor = (Anchor) operationArgContainer.ColorUtils(ObjectParameter.FlutterError(1));
            Intrinsics.checkNotNull(applier, "");
            intRef.ColorUtilsCompanion = OperationKt.FlutterError(slotWriter, anchor, applier);
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0007\u001a\u00020\u00062\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0016ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\bJ/\u0010\u0010\u001a\u00020\u000f*\u00020\t2\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\n2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001"}, d2 = {"Landroidx/compose/runtime/changelist/Operation$CopyNodesToNewAnchorLocation;", "Landroidx/compose/runtime/changelist/Operation;", "<init>", "()V", "Landroidx/compose/runtime/changelist/Operation$ObjectParameter;", "p0", "", "ColorUtilsCompanion", "(I)Ljava/lang/String;", "Landroidx/compose/runtime/changelist/OperationArgContainer;", "Landroidx/compose/runtime/Applier;", "Landroidx/compose/runtime/SlotWriter;", "p1", "Landroidx/compose/runtime/RememberManager;", "p2", "", "IsEnabledMessage", "(Landroidx/compose/runtime/changelist/OperationArgContainer;Landroidx/compose/runtime/Applier;Landroidx/compose/runtime/SlotWriter;Landroidx/compose/runtime/RememberManager;)V"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class CopyNodesToNewAnchorLocation extends Operation {
        public static final CopyNodesToNewAnchorLocation INSTANCE = new CopyNodesToNewAnchorLocation();

        private CopyNodesToNewAnchorLocation() {
            super(0, 2, 1, null);
        }

        @Override // androidx.compose.runtime.changelist.Operation
        public final String ColorUtilsCompanion(int p0) {
            return ObjectParameter.FlutterError(p0, ObjectParameter.FlutterError(0)) ? "effectiveNodeIndex" : ObjectParameter.FlutterError(p0, ObjectParameter.FlutterError(1)) ? "nodes" : super.ColorUtilsCompanion(p0);
        }

        @Override // androidx.compose.runtime.changelist.Operation
        public final void IsEnabledMessage(OperationArgContainer operationArgContainer, Applier<?> applier, SlotWriter slotWriter, RememberManager rememberManager) {
            int i = ((IntRef) operationArgContainer.ColorUtils(ObjectParameter.FlutterError(0))).ColorUtilsCompanion;
            List list = (List) operationArgContainer.ColorUtils(ObjectParameter.FlutterError(1));
            int size = list.size();
            for (int i2 = 0; i2 < size; i2++) {
                Object obj = list.get(i2);
                Intrinsics.checkNotNull(applier, "");
                applier.ColorUtils(i + i2, obj);
            }
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0007\u001a\u00020\u00062\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0016ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\bJ/\u0010\u0010\u001a\u00020\u000f*\u00020\t2\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\n2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001"}, d2 = {"Landroidx/compose/runtime/changelist/Operation$CopySlotTableToAnchorLocation;", "Landroidx/compose/runtime/changelist/Operation;", "<init>", "()V", "Landroidx/compose/runtime/changelist/Operation$ObjectParameter;", "p0", "", "ColorUtilsCompanion", "(I)Ljava/lang/String;", "Landroidx/compose/runtime/changelist/OperationArgContainer;", "Landroidx/compose/runtime/Applier;", "Landroidx/compose/runtime/SlotWriter;", "p1", "Landroidx/compose/runtime/RememberManager;", "p2", "", "IsEnabledMessage", "(Landroidx/compose/runtime/changelist/OperationArgContainer;Landroidx/compose/runtime/Applier;Landroidx/compose/runtime/SlotWriter;Landroidx/compose/runtime/RememberManager;)V"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class CopySlotTableToAnchorLocation extends Operation {
        public static final CopySlotTableToAnchorLocation INSTANCE = new CopySlotTableToAnchorLocation();

        private CopySlotTableToAnchorLocation() {
            super(0, 4, 1, null);
        }

        @Override // androidx.compose.runtime.changelist.Operation
        public final String ColorUtilsCompanion(int p0) {
            return ObjectParameter.FlutterError(p0, ObjectParameter.FlutterError(0)) ? "resolvedState" : ObjectParameter.FlutterError(p0, ObjectParameter.FlutterError(1)) ? "resolvedCompositionContext" : ObjectParameter.FlutterError(p0, ObjectParameter.FlutterError(2)) ? Constants.MessagePayloadKeys.FROM : ObjectParameter.FlutterError(p0, ObjectParameter.FlutterError(3)) ? "to" : super.ColorUtilsCompanion(p0);
        }

        @Override // androidx.compose.runtime.changelist.Operation
        public final void IsEnabledMessage(OperationArgContainer operationArgContainer, Applier<?> applier, SlotWriter slotWriter, RememberManager rememberManager) {
            MovableContentStateReference movableContentStateReference = (MovableContentStateReference) operationArgContainer.ColorUtils(ObjectParameter.FlutterError(2));
            MovableContentStateReference movableContentStateReference2 = (MovableContentStateReference) operationArgContainer.ColorUtils(ObjectParameter.FlutterError(3));
            CompositionContext compositionContext = (CompositionContext) operationArgContainer.ColorUtils(ObjectParameter.FlutterError(1));
            MovableContentState movableContentStateIsEnabledMessageCompanion = (MovableContentState) operationArgContainer.ColorUtils(ObjectParameter.FlutterError(0));
            if (movableContentStateIsEnabledMessageCompanion == null && (movableContentStateIsEnabledMessageCompanion = compositionContext.IsEnabledMessageCompanion(movableContentStateReference)) == null) {
                ComposerKt.IsEnabledMessage("Could not resolve state for movable content");
                throw new KotlinNothingValueException();
            }
            List<Anchor> listColorUtilsCompanion = slotWriter.ColorUtilsCompanion(movableContentStateIsEnabledMessageCompanion.getIsEnabledMessageCompanion());
            RecomposeScopeImpl.Companion companion = RecomposeScopeImpl.INSTANCE;
            ControlledComposition colorUtilsCompanion = movableContentStateReference2.getColorUtilsCompanion();
            Intrinsics.checkNotNull(colorUtilsCompanion, "");
            RecomposeScopeImpl.Companion.IsEnabledMessageCompanion(slotWriter, listColorUtilsCompanion, (RecomposeScopeOwner) colorUtilsCompanion);
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J/\u0010\f\u001a\u00020\u000b*\u00020\u00042\n\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\r"}, d2 = {"Landroidx/compose/runtime/changelist/Operation$EndMovableContentPlacement;", "Landroidx/compose/runtime/changelist/Operation;", "<init>", "()V", "Landroidx/compose/runtime/changelist/OperationArgContainer;", "Landroidx/compose/runtime/Applier;", "p0", "Landroidx/compose/runtime/SlotWriter;", "p1", "Landroidx/compose/runtime/RememberManager;", "p2", "", "IsEnabledMessage", "(Landroidx/compose/runtime/changelist/OperationArgContainer;Landroidx/compose/runtime/Applier;Landroidx/compose/runtime/SlotWriter;Landroidx/compose/runtime/RememberManager;)V"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class EndMovableContentPlacement extends Operation {
        public static final EndMovableContentPlacement INSTANCE = new EndMovableContentPlacement();

        /* JADX WARN: Illegal instructions before constructor call */
        private EndMovableContentPlacement() {
            int i = 0;
            super(i, i, 3, null);
        }

        @Override // androidx.compose.runtime.changelist.Operation
        public final void IsEnabledMessage(OperationArgContainer operationArgContainer, Applier<?> applier, SlotWriter slotWriter, RememberManager rememberManager) {
            Intrinsics.checkNotNull(applier, "");
            OperationKt.IsEnabledMessageCompanion(slotWriter, applier, 0);
            slotWriter.IsEnabledMessage();
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0007\u001a\u00020\u00062\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0016ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\bJ/\u0010\u0010\u001a\u00020\u000f*\u00020\t2\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\n2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001"}, d2 = {"Landroidx/compose/runtime/changelist/Operation$ReleaseMovableGroupAtCurrent;", "Landroidx/compose/runtime/changelist/Operation;", "<init>", "()V", "Landroidx/compose/runtime/changelist/Operation$ObjectParameter;", "p0", "", "ColorUtilsCompanion", "(I)Ljava/lang/String;", "Landroidx/compose/runtime/changelist/OperationArgContainer;", "Landroidx/compose/runtime/Applier;", "Landroidx/compose/runtime/SlotWriter;", "p1", "Landroidx/compose/runtime/RememberManager;", "p2", "", "IsEnabledMessage", "(Landroidx/compose/runtime/changelist/OperationArgContainer;Landroidx/compose/runtime/Applier;Landroidx/compose/runtime/SlotWriter;Landroidx/compose/runtime/RememberManager;)V"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class ReleaseMovableGroupAtCurrent extends Operation {
        public static final ReleaseMovableGroupAtCurrent INSTANCE = new ReleaseMovableGroupAtCurrent();

        private ReleaseMovableGroupAtCurrent() {
            super(0, 3, 1, null);
        }

        @Override // androidx.compose.runtime.changelist.Operation
        public final String ColorUtilsCompanion(int p0) {
            return ObjectParameter.FlutterError(p0, ObjectParameter.FlutterError(0)) ? "composition" : ObjectParameter.FlutterError(p0, ObjectParameter.FlutterError(1)) ? "parentCompositionContext" : ObjectParameter.FlutterError(p0, ObjectParameter.FlutterError(2)) ? "reference" : super.ColorUtilsCompanion(p0);
        }

        @Override // androidx.compose.runtime.changelist.Operation
        public final void IsEnabledMessage(OperationArgContainer operationArgContainer, Applier<?> applier, SlotWriter slotWriter, RememberManager rememberManager) {
            OperationKt.ColorUtils((ControlledComposition) operationArgContainer.ColorUtils(ObjectParameter.FlutterError(0)), (CompositionContext) operationArgContainer.ColorUtils(ObjectParameter.FlutterError(1)), (MovableContentStateReference) operationArgContainer.ColorUtils(ObjectParameter.FlutterError(2)), slotWriter);
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0007\u001a\u00020\u00062\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0016ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\bJ/\u0010\u0010\u001a\u00020\u000f*\u00020\t2\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\n2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001"}, d2 = {"Landroidx/compose/runtime/changelist/Operation$ApplyChangeList;", "Landroidx/compose/runtime/changelist/Operation;", "<init>", "()V", "Landroidx/compose/runtime/changelist/Operation$ObjectParameter;", "p0", "", "ColorUtilsCompanion", "(I)Ljava/lang/String;", "Landroidx/compose/runtime/changelist/OperationArgContainer;", "Landroidx/compose/runtime/Applier;", "Landroidx/compose/runtime/SlotWriter;", "p1", "Landroidx/compose/runtime/RememberManager;", "p2", "", "IsEnabledMessage", "(Landroidx/compose/runtime/changelist/OperationArgContainer;Landroidx/compose/runtime/Applier;Landroidx/compose/runtime/SlotWriter;Landroidx/compose/runtime/RememberManager;)V"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class ApplyChangeList extends Operation {
        public static final ApplyChangeList INSTANCE = new ApplyChangeList();

        private ApplyChangeList() {
            super(0, 2, 1, null);
        }

        @Override // androidx.compose.runtime.changelist.Operation
        public final String ColorUtilsCompanion(int p0) {
            return ObjectParameter.FlutterError(p0, ObjectParameter.FlutterError(0)) ? "changes" : ObjectParameter.FlutterError(p0, ObjectParameter.FlutterError(1)) ? "effectiveNodeIndex" : super.ColorUtilsCompanion(p0);
        }

        @Override // androidx.compose.runtime.changelist.Operation
        public final void IsEnabledMessage(OperationArgContainer operationArgContainer, Applier<?> applier, SlotWriter slotWriter, RememberManager rememberManager) {
            IntRef intRef = (IntRef) operationArgContainer.ColorUtils(ObjectParameter.FlutterError(1));
            int i = intRef != null ? intRef.ColorUtilsCompanion : 0;
            ChangeList changeList = (ChangeList) operationArgContainer.ColorUtils(ObjectParameter.FlutterError(0));
            if (i > 0) {
                applier = new OffsetApplier(applier, i);
            }
            changeList.ColorUtils.FlutterError(applier, slotWriter, rememberManager);
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    @Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\u0018\u00002\u00020\u0001BA\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012$\b\u0002\u0010\n\u001a\u001e\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0006\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0005¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ/\u0010\u0011\u001a\u00020\t*\u00020\u00102\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u00062\u0006\u0010\u0004\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0011\u0010\u0012R-\u0010\u0014\u001a\u001e\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0006\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u00058\u0006¢\u0006\u0006\n\u0004\b\u0011\u0010\u0013R\u0017\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00160\u00158\u0006¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u001f\u0010\u001c\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u001b0\u001a0\u00158\u0006¢\u0006\u0006\n\u0004\b\u001c\u0010\u0018"}, d2 = {"Landroidx/compose/runtime/changelist/Operation$TestOperation;", "Landroidx/compose/runtime/changelist/Operation;", "", "p0", "p1", "Lkotlin/Function3;", "Landroidx/compose/runtime/Applier;", "Landroidx/compose/runtime/SlotWriter;", "Landroidx/compose/runtime/RememberManager;", "", "p2", "<init>", "(IILkotlin/jvm/functions/Function3;)V", "", "toString", "()Ljava/lang/String;", "Landroidx/compose/runtime/changelist/OperationArgContainer;", "IsEnabledMessage", "(Landroidx/compose/runtime/changelist/OperationArgContainer;Landroidx/compose/runtime/Applier;Landroidx/compose/runtime/SlotWriter;Landroidx/compose/runtime/RememberManager;)V", "Lkotlin/jvm/functions/Function3;", "FlutterError", "", "Landroidx/compose/runtime/changelist/Operation$IntParameter;", "IsEnabledMessageCompanion", "Ljava/util/List;", "ColorUtils", "Landroidx/compose/runtime/changelist/Operation$ObjectParameter;", "", "ColorUtilsCompanion"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class TestOperation extends Operation {
        private final List<ObjectParameter<Object>> ColorUtilsCompanion;

        /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
        private final Function3<Applier<?>, SlotWriter, RememberManager, Unit> FlutterError;

        /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
        private final List<IntParameter> ColorUtils;

        public /* synthetic */ TestOperation(int i, int i2, AnonymousClass1 anonymousClass1, int i3, DefaultConstructorMarker defaultConstructorMarker) {
            this((i3 & 1) != 0 ? 0 : i, (i3 & 2) != 0 ? 0 : i2, (i3 & 4) != 0 ? new Function3<Applier<?>, SlotWriter, RememberManager, Unit>() { // from class: androidx.compose.runtime.changelist.Operation.TestOperation.1
                public final void FlutterError(Applier<?> applier, SlotWriter slotWriter, RememberManager rememberManager) {
                }

                @Override // kotlin.jvm.functions.Function3
                public final /* synthetic */ Unit invoke(Applier<?> applier, SlotWriter slotWriter, RememberManager rememberManager) {
                    FlutterError(applier, slotWriter, rememberManager);
                    return Unit.INSTANCE;
                }
            } : anonymousClass1);
        }

        /* JADX WARN: Multi-variable type inference failed */
        private TestOperation(int i, int i2, Function3<? super Applier<?>, ? super SlotWriter, ? super RememberManager, Unit> function3) {
            super(i, i2, null);
            this.FlutterError = function3;
            ArrayList arrayList = new ArrayList(i);
            for (int i3 = 0; i3 < i; i3++) {
                arrayList.add(IntParameter.ColorUtilsCompanion(IntParameter.IsEnabledMessage(i3)));
            }
            this.ColorUtils = arrayList;
            ArrayList arrayList2 = new ArrayList(i2);
            for (int i4 = 0; i4 < i2; i4++) {
                arrayList2.add(ObjectParameter.IsEnabledMessage(ObjectParameter.FlutterError(i4)));
            }
            this.ColorUtilsCompanion = arrayList2;
        }

        @Override // androidx.compose.runtime.changelist.Operation
        public final void IsEnabledMessage(OperationArgContainer operationArgContainer, Applier<?> applier, SlotWriter slotWriter, RememberManager rememberManager) {
            this.FlutterError.invoke(applier, slotWriter, rememberManager);
        }

        @Override // androidx.compose.runtime.changelist.Operation
        public final String toString() {
            StringBuilder sb = new StringBuilder("TestOperation(ints = ");
            sb.append(getColorUtilsCompanion());
            sb.append(", objects = ");
            sb.append(getIsEnabledMessage());
            sb.append(")@");
            sb.append(System.identityHashCode(this));
            return sb.toString();
        }

        public TestOperation() {
            this(0, 0, null, 7, null);
        }
    }

    public String toString() {
        String simpleName = Reflection.getOrCreateKotlinClass(getClass()).getSimpleName();
        return simpleName == null ? "" : simpleName;
    }

    /* JADX INFO: renamed from: ColorUtils, reason: from getter */
    public final int getIsEnabledMessage() {
        return this.IsEnabledMessage;
    }

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from getter */
    public final int getColorUtilsCompanion() {
        return this.ColorUtilsCompanion;
    }

    public /* synthetic */ Operation(int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, i2);
    }
}

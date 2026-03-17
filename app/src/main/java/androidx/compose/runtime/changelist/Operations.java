package androidx.compose.runtime.changelist;

import androidx.compose.runtime.Applier;
import androidx.compose.runtime.RememberManager;
import androidx.compose.runtime.SlotWriter;
import androidx.compose.runtime.changelist.Operation;
import com.google.maps.android.BuildConfig;
import java.util.Arrays;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmInline;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u001c\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\t\b\u0000\u0018\u0000 *2\u00020\u0001:\u0003*+,B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0003J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\n\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\n\u0010\tJ)\u0010\b\u001a\u00020\u00042\n\u0010\u0007\u001a\u0006\u0012\u0002\b\u00030\u000b2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\b\u0010\u0010J\u0015\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0011¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0011¢\u0006\u0004\b\u0005\u0010\u0013J\u0017\u0010\b\u001a\u00020\u00142\u0006\u0010\u0007\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\b\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0014H\u0017¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u0012\u001a\u00020\u0014*\u00060\u0018R\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0012\u0010\u0019J\u001d\u0010\b\u001a\u00020\u0014*\u0004\u0018\u00010\u001a2\u0006\u0010\u0007\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\b\u0010\u001bJ'\u0010\u001e\u001a\u00020\u0014\"\u0004\b\u0000\u0010\u001c*\b\u0012\u0004\u0012\u00028\u00000\u001d2\u0006\u0010\u0007\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u001e\u0010\u001fR\u0016\u0010\u001e\u001a\u00020 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010!R\u0016\u0010\u0005\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010\"R\u001e\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001a0#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010$R\u0016\u0010\b\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\"R\u001e\u0010\u0012\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00110#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&R\u0016\u0010(\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010\"R\u0016\u0010%\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010\"R\u0016\u0010)\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010\""}, d2 = {"Landroidx/compose/runtime/changelist/Operations;", "Landroidx/compose/runtime/changelist/OperationsDebugStringFormattable;", "<init>", "()V", "", "IsEnabledMessageCompanion", "", "p0", "FlutterError", "(I)V", "ColorUtilsCompanion", "Landroidx/compose/runtime/Applier;", "Landroidx/compose/runtime/SlotWriter;", "p1", "Landroidx/compose/runtime/RememberManager;", "p2", "(Landroidx/compose/runtime/Applier;Landroidx/compose/runtime/SlotWriter;Landroidx/compose/runtime/RememberManager;)V", "Landroidx/compose/runtime/changelist/Operation;", "ColorUtils", "(Landroidx/compose/runtime/changelist/Operation;)V", "", "(Ljava/lang/String;)Ljava/lang/String;", "toString", "()Ljava/lang/String;", "Landroidx/compose/runtime/changelist/Operations$OpIterator;", "(Landroidx/compose/runtime/changelist/Operations$OpIterator;Ljava/lang/String;)Ljava/lang/String;", "", "(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/String;", "T", "", "IsEnabledMessage", "(Ljava/lang/Iterable;Ljava/lang/String;)Ljava/lang/String;", "", "[I", "I", "", "[Ljava/lang/Object;", "ToggleMessage", "[Landroidx/compose/runtime/changelist/Operation;", "WakelockPlusApiCompanion", "Messages_gKt", "WakelockPlusApi", "Companion", "OpIterator", "WriteScope"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class Operations implements OperationsDebugStringFormattable {
    public static final int FlutterError = 8;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    public int FlutterError;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    public int IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private int ToggleMessage;
    private int WakelockPlusApi;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    public int Messages_gKt;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    public Operation[] ColorUtils = new Operation[16];
    public int[] IsEnabledMessage = new int[16];

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    public Object[] ColorUtilsCompanion = new Object[16];

    public static final /* synthetic */ int ColorUtils(int i) {
        if (i == 0) {
            return 0;
        }
        return (-1) >>> (32 - i);
    }

    public static final /* synthetic */ int ColorUtils(Operations operations, int i) {
        int i2 = operations.FlutterError;
        Operation operation = operations.ColorUtils[operations.Messages_gKt - 1];
        Intrinsics.checkNotNull(operation);
        return (i2 - operation.getIsEnabledMessage()) + i;
    }

    public static final /* synthetic */ int ColorUtilsCompanion(Operations operations, int i) {
        int i2 = operations.IsEnabledMessageCompanion;
        Operation operation = operations.ColorUtils[operations.Messages_gKt - 1];
        Intrinsics.checkNotNull(operation);
        return (i2 - operation.getColorUtilsCompanion()) + i;
    }

    public static final /* synthetic */ Operation WakelockPlusApiCompanion(Operations operations) {
        Operation operation = operations.ColorUtils[operations.Messages_gKt - 1];
        Intrinsics.checkNotNull(operation);
        return operation;
    }

    public final void IsEnabledMessageCompanion() {
        this.Messages_gKt = 0;
        this.IsEnabledMessageCompanion = 0;
        ArraysKt.fill(this.ColorUtilsCompanion, (Object) null, 0, this.FlutterError);
        this.FlutterError = 0;
    }

    public final void IsEnabledMessageCompanion(Operation p0) {
        this.ToggleMessage = 0;
        this.WakelockPlusApi = 0;
        int i = this.Messages_gKt;
        if (i == this.ColorUtils.length) {
            Object[] objArrCopyOf = Arrays.copyOf(this.ColorUtils, this.Messages_gKt + RangesKt.coerceAtMost(i, 1024));
            Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "");
            this.ColorUtils = (Operation[]) objArrCopyOf;
        }
        FlutterError(this.IsEnabledMessageCompanion + p0.getColorUtilsCompanion());
        ColorUtilsCompanion(this.FlutterError + p0.getIsEnabledMessage());
        Operation[] operationArr = this.ColorUtils;
        int i2 = this.Messages_gKt;
        this.Messages_gKt = i2 + 1;
        operationArr[i2] = p0;
        this.IsEnabledMessageCompanion += p0.getColorUtilsCompanion();
        this.FlutterError += p0.getIsEnabledMessage();
    }

    private final void FlutterError(int p0) {
        int[] iArr = this.IsEnabledMessage;
        int length = iArr.length;
        if (p0 > length) {
            int[] iArrCopyOf = Arrays.copyOf(iArr, RangesKt.coerceAtLeast(length + RangesKt.coerceAtMost(length, 1024), p0));
            Intrinsics.checkNotNullExpressionValue(iArrCopyOf, "");
            this.IsEnabledMessage = iArrCopyOf;
        }
    }

    private final void ColorUtilsCompanion(int p0) {
        Object[] objArr = this.ColorUtilsCompanion;
        int length = objArr.length;
        if (p0 > length) {
            Object[] objArrCopyOf = Arrays.copyOf(objArr, RangesKt.coerceAtLeast(length + RangesKt.coerceAtMost(length, 1024), p0));
            Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "");
            this.ColorUtilsCompanion = objArrCopyOf;
        }
    }

    public final void ColorUtils(Operation p0) {
        if (p0.getColorUtilsCompanion() != 0 || p0.getIsEnabledMessage() != 0) {
            StringBuilder sb = new StringBuilder("Cannot push ");
            sb.append(p0);
            sb.append(" without arguments because it expects ");
            sb.append(p0.getColorUtilsCompanion());
            sb.append(" ints and ");
            sb.append(p0.getIsEnabledMessage());
            sb.append(" objects.");
            throw new IllegalArgumentException(sb.toString().toString());
        }
        IsEnabledMessageCompanion(p0);
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087@\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J \u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0007ø\u0001\u0000¢\u0006\u0004\b\n\u0010\u000bJ,\u0010\n\u001a\u00020\t\"\u0004\b\u0000\u0010\f2\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\r2\u0006\u0010\b\u001a\u00028\u0000ø\u0001\u0000¢\u0006\u0004\b\n\u0010\u000eR\u0014\u0010\u0010\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000f\u0088\u0001\u0011\u0092\u0001\u00020\u0002\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001"}, d2 = {"Landroidx/compose/runtime/changelist/Operations$WriteScope;", "", "Landroidx/compose/runtime/changelist/Operations;", "p0", "ColorUtilsCompanion", "(Landroidx/compose/runtime/changelist/Operations;)Landroidx/compose/runtime/changelist/Operations;", "Landroidx/compose/runtime/changelist/Operation$IntParameter;", "", "p1", "", "FlutterError", "(Landroidx/compose/runtime/changelist/Operations;II)V", "T", "Landroidx/compose/runtime/changelist/Operation$ObjectParameter;", "(Landroidx/compose/runtime/changelist/Operations;ILjava/lang/Object;)V", "Landroidx/compose/runtime/changelist/Operations;", "IsEnabledMessage", "stack"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @JvmInline
    public static final class WriteScope {

        /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
        private final Operations IsEnabledMessage;

        public static Operations ColorUtilsCompanion(Operations operations) {
            return operations;
        }

        public static final void FlutterError(Operations operations, int i, int i2) {
            int i3 = 1 << i;
            if ((operations.ToggleMessage & i3) == 0) {
                operations.ToggleMessage = i3 | operations.ToggleMessage;
                operations.IsEnabledMessage[Operations.ColorUtilsCompanion(operations, i)] = i2;
            } else {
                StringBuilder sb = new StringBuilder("Already pushed argument ");
                sb.append(Operations.WakelockPlusApiCompanion(operations).IsEnabledMessageCompanion(i));
                throw new IllegalStateException(sb.toString().toString());
            }
        }

        public static final <T> void FlutterError(Operations operations, int i, T t) {
            int i2 = 1 << i;
            if ((operations.WakelockPlusApi & i2) == 0) {
                operations.WakelockPlusApi = i2 | operations.WakelockPlusApi;
                operations.ColorUtilsCompanion[Operations.ColorUtils(operations, i)] = t;
            } else {
                StringBuilder sb = new StringBuilder("Already pushed argument ");
                sb.append(Operations.WakelockPlusApiCompanion(operations).ColorUtilsCompanion(i));
                throw new IllegalStateException(sb.toString().toString());
            }
        }

        public final boolean equals(Object obj) {
            return (obj instanceof WriteScope) && Intrinsics.areEqual(this.IsEnabledMessage, ((WriteScope) obj).IsEnabledMessage);
        }

        public final int hashCode() {
            return this.IsEnabledMessage.hashCode();
        }

        public final String toString() {
            Operations operations = this.IsEnabledMessage;
            StringBuilder sb = new StringBuilder("WriteScope(stack=");
            sb.append(operations);
            sb.append(')');
            return sb.toString();
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\bJ&\u0010\u000b\u001a\u00028\u0000\"\u0004\b\u0000\u0010\t2\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\nH\u0016ø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fR\u0016\u0010\u000b\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u0010R\u0016\u0010\u0011\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0010R\u0016\u0010\u0007\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0010\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001"}, d2 = {"Landroidx/compose/runtime/changelist/Operations$OpIterator;", "Landroidx/compose/runtime/changelist/OperationArgContainer;", "<init>", "(Landroidx/compose/runtime/changelist/Operations;)V", "Landroidx/compose/runtime/changelist/Operation$IntParameter;", "p0", "", "IsEnabledMessageCompanion", "(I)I", "T", "Landroidx/compose/runtime/changelist/Operation$ObjectParameter;", "ColorUtils", "(I)Ljava/lang/Object;", "", "ColorUtilsCompanion", "()Z", "I", "IsEnabledMessage", "FlutterError"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public final class OpIterator implements OperationArgContainer {

        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
        int ColorUtils;

        /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
        int IsEnabledMessageCompanion;
        int IsEnabledMessage;

        public OpIterator() {
        }

        public final boolean ColorUtilsCompanion() {
            if (this.IsEnabledMessageCompanion >= Operations.this.Messages_gKt) {
                return false;
            }
            Operation operation = Operations.this.ColorUtils[this.IsEnabledMessageCompanion];
            Intrinsics.checkNotNull(operation);
            this.ColorUtils += operation.getColorUtilsCompanion();
            this.IsEnabledMessage += operation.getIsEnabledMessage();
            int i = this.IsEnabledMessageCompanion + 1;
            this.IsEnabledMessageCompanion = i;
            return i < Operations.this.Messages_gKt;
        }

        @Override // androidx.compose.runtime.changelist.OperationArgContainer
        public final int IsEnabledMessageCompanion(int p0) {
            return Operations.this.IsEnabledMessage[this.ColorUtils + p0];
        }

        @Override // androidx.compose.runtime.changelist.OperationArgContainer
        public final <T> T ColorUtils(int p0) {
            return (T) Operations.this.ColorUtilsCompanion[this.IsEnabledMessage + p0];
        }
    }

    @Deprecated(message = "toString() will return the default implementation from Any. Did you mean to use toDebugString()?", replaceWith = @ReplaceWith(expression = "toDebugString()", imports = {}))
    public final String toString() {
        return super.toString();
    }

    @Override // androidx.compose.runtime.changelist.OperationsDebugStringFormattable
    public final String FlutterError(String p0) {
        StringBuilder sb = new StringBuilder();
        if (this.Messages_gKt != 0) {
            OpIterator opIterator = new OpIterator();
            int i = 1;
            while (true) {
                sb.append(p0);
                sb.append(i);
                sb.append(". ");
                sb.append(ColorUtils(opIterator, p0));
                Intrinsics.checkNotNullExpressionValue(sb, "");
                sb.append('\n');
                Intrinsics.checkNotNullExpressionValue(sb, "");
                if (!opIterator.ColorUtilsCompanion()) {
                    break;
                }
                i++;
            }
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "");
        return string;
    }

    private final String ColorUtils(OpIterator opIterator, String str) {
        Operation operation = Operations.this.ColorUtils[opIterator.IsEnabledMessageCompanion];
        Intrinsics.checkNotNull(operation);
        if (operation.getColorUtilsCompanion() != 0 || operation.getIsEnabledMessage() != 0) {
            StringBuilder sb = new StringBuilder();
            String simpleName = Reflection.getOrCreateKotlinClass(operation.getClass()).getSimpleName();
            if (simpleName == null) {
                simpleName = "";
            }
            sb.append(simpleName);
            sb.append('(');
            StringBuilder sb2 = new StringBuilder();
            sb2.append(str);
            sb2.append("    ");
            String string = sb2.toString();
            int colorUtilsCompanion = operation.getColorUtilsCompanion();
            boolean z = true;
            for (int i = 0; i < colorUtilsCompanion; i++) {
                int iIsEnabledMessage = Operation.IntParameter.IsEnabledMessage(i);
                String strIsEnabledMessageCompanion = operation.IsEnabledMessageCompanion(iIsEnabledMessage);
                if (z) {
                    z = false;
                } else {
                    sb.append(", ");
                }
                sb.append('\n');
                Intrinsics.checkNotNullExpressionValue(sb, "");
                sb.append(string);
                sb.append(strIsEnabledMessageCompanion);
                sb.append(" = ");
                sb.append(Operations.this.IsEnabledMessage[opIterator.ColorUtils + iIsEnabledMessage]);
            }
            int isEnabledMessage = operation.getIsEnabledMessage();
            for (int i2 = 0; i2 < isEnabledMessage; i2++) {
                int iFlutterError = Operation.ObjectParameter.FlutterError(i2);
                String strColorUtilsCompanion = operation.ColorUtilsCompanion(iFlutterError);
                if (z) {
                    z = false;
                } else {
                    sb.append(", ");
                }
                sb.append('\n');
                Intrinsics.checkNotNullExpressionValue(sb, "");
                sb.append(string);
                sb.append(strColorUtilsCompanion);
                sb.append(" = ");
                sb.append(FlutterError(Operations.this.ColorUtilsCompanion[opIterator.IsEnabledMessage + iFlutterError], string));
            }
            sb.append('\n');
            Intrinsics.checkNotNullExpressionValue(sb, "");
            sb.append(str);
            sb.append(")");
            String string2 = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string2, "");
            return string2;
        }
        String simpleName2 = Reflection.getOrCreateKotlinClass(operation.getClass()).getSimpleName();
        return simpleName2 != null ? simpleName2 : "";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String FlutterError(Object obj, String str) {
        return obj == null ? BuildConfig.TRAVIS : obj instanceof Object[] ? IsEnabledMessage(ArraysKt.asIterable((Object[]) obj), str) : obj instanceof int[] ? IsEnabledMessage(ArraysKt.asIterable((int[]) obj), str) : obj instanceof long[] ? IsEnabledMessage(ArraysKt.asIterable((long[]) obj), str) : obj instanceof float[] ? IsEnabledMessage(ArraysKt.asIterable((float[]) obj), str) : obj instanceof double[] ? IsEnabledMessage(ArraysKt.asIterable((double[]) obj), str) : obj instanceof Iterable ? IsEnabledMessage((Iterable) obj, str) : obj instanceof OperationsDebugStringFormattable ? ((OperationsDebugStringFormattable) obj).FlutterError(str) : obj.toString();
    }

    private final <T> String IsEnabledMessage(Iterable<? extends T> iterable, final String str) {
        return CollectionsKt.joinToString$default(iterable, ", ", "[", "]", 0, null, new Function1<T, CharSequence>() { // from class: androidx.compose.runtime.changelist.Operations$toCollectionString$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: ColorUtils, reason: merged with bridge method [inline-methods] */
            public final CharSequence invoke(T t) {
                return this.IsEnabledMessageCompanion.FlutterError(t, str);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }
        }, 24, null);
    }

    public final void FlutterError(Applier<?> p0, SlotWriter p1, RememberManager p2) {
        if (this.Messages_gKt != 0) {
            OpIterator opIterator = new OpIterator();
            do {
                Operation operation = Operations.this.ColorUtils[opIterator.IsEnabledMessageCompanion];
                Intrinsics.checkNotNull(operation);
                operation.IsEnabledMessage(opIterator, p0, p1, p2);
            } while (opIterator.ColorUtilsCompanion());
        }
        IsEnabledMessageCompanion();
    }
}

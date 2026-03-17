package androidx.compose.foundation.layout;

import androidx.compose.ui.Modifier;
import androidx.compose.ui.node.ModifierNodeElement;
import androidx.compose.ui.platform.InspectorInfo;
import androidx.compose.ui.unit.Dp;
import com.adobe.marketing.mobile.internal.CoreConstants;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\f\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001BP\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0017\u0010\u000e\u001a\u0013\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n¢\u0006\u0002\b\r¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0012\u001a\u00020\b2\b\u0010\u0004\u001a\u0004\u0018\u00010\u0011H\u0096\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0019\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R%\u0010\u0017\u001a\u0013\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n¢\u0006\u0002\b\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0017\u0010\u001d\u001a\u00020\u00038\u0002X\u0082\u0004ø\u0001\u0000¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0017\u0010\u001e\u001a\u00020\u00038\u0002X\u0082\u0004ø\u0001\u0000¢\u0006\u0006\n\u0004\b\u001d\u0010\u001cR\u0017\u0010\u001b\u001a\u00020\u00038\u0002X\u0082\u0004ø\u0001\u0000¢\u0006\u0006\n\u0004\b\u001e\u0010\u001cR\u0017\u0010 \u001a\u00020\u00038\u0002X\u0082\u0004ø\u0001\u0000¢\u0006\u0006\n\u0004\b\u001f\u0010\u001c\u0082\u0002\u0004\n\u0002\b!"}, d2 = {"Landroidx/compose/foundation/layout/SizeElement;", "Landroidx/compose/ui/node/ModifierNodeElement;", "Landroidx/compose/foundation/layout/SizeNode;", "Landroidx/compose/ui/unit/Dp;", "p0", "p1", "p2", "p3", "", "p4", "Lkotlin/Function1;", "Landroidx/compose/ui/platform/InspectorInfo;", "", "Lkotlin/ExtensionFunctionType;", "p5", "<init>", "(FFFFZLkotlin/jvm/functions/Function1;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "IsEnabledMessageCompanion", "Z", "FlutterError", "Lkotlin/jvm/functions/Function1;", "ColorUtilsCompanion", CoreConstants.Wrapper.Type.FLUTTER, "IsEnabledMessage", "ColorUtils", "Messages_gKt", "WakelockPlusApi"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class SizeElement extends ModifierNodeElement<SizeNode> {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final float ColorUtilsCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final float IsEnabledMessage;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final Function1<InspectorInfo, Unit> IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final float ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final boolean FlutterError;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private final float WakelockPlusApi;

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public final /* bridge */ /* synthetic */ void ColorUtilsCompanion(Modifier.Node node) {
        SizeNode sizeNode = (SizeNode) node;
        sizeNode.ColorUtils = this.WakelockPlusApi;
        sizeNode.ColorUtilsCompanion = this.ColorUtilsCompanion;
        sizeNode.IsEnabledMessage = this.ColorUtils;
        sizeNode.FlutterError = this.IsEnabledMessage;
        sizeNode.IsEnabledMessageCompanion = this.FlutterError;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ SizeElement(float f, float f2, float f3, float f4, boolean z, Function1 function1, int i, DefaultConstructorMarker defaultConstructorMarker) {
        float fColorUtils;
        float fColorUtils2;
        float fColorUtils3;
        float fColorUtils4;
        if ((i & 1) != 0) {
            Dp.Companion companion = Dp.INSTANCE;
            fColorUtils = Dp.Companion.ColorUtils();
        } else {
            fColorUtils = f;
        }
        if ((i & 2) != 0) {
            Dp.Companion companion2 = Dp.INSTANCE;
            fColorUtils2 = Dp.Companion.ColorUtils();
        } else {
            fColorUtils2 = f2;
        }
        if ((i & 4) != 0) {
            Dp.Companion companion3 = Dp.INSTANCE;
            fColorUtils3 = Dp.Companion.ColorUtils();
        } else {
            fColorUtils3 = f3;
        }
        if ((i & 8) != 0) {
            Dp.Companion companion4 = Dp.INSTANCE;
            fColorUtils4 = Dp.Companion.ColorUtils();
        } else {
            fColorUtils4 = f4;
        }
        this(fColorUtils, fColorUtils2, fColorUtils3, fColorUtils4, z, function1, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private SizeElement(float f, float f2, float f3, float f4, boolean z, Function1<? super InspectorInfo, Unit> function1) {
        this.WakelockPlusApi = f;
        this.ColorUtilsCompanion = f2;
        this.ColorUtils = f3;
        this.IsEnabledMessage = f4;
        this.FlutterError = z;
        this.IsEnabledMessageCompanion = function1;
    }

    public final boolean equals(Object p0) {
        if (this == p0) {
            return true;
        }
        if (!(p0 instanceof SizeElement)) {
            return false;
        }
        SizeElement sizeElement = (SizeElement) p0;
        return Dp.ColorUtils(this.WakelockPlusApi, sizeElement.WakelockPlusApi) && Dp.ColorUtils(this.ColorUtilsCompanion, sizeElement.ColorUtilsCompanion) && Dp.ColorUtils(this.ColorUtils, sizeElement.ColorUtils) && Dp.ColorUtils(this.IsEnabledMessage, sizeElement.IsEnabledMessage) && this.FlutterError == sizeElement.FlutterError;
    }

    public final int hashCode() {
        int iIsEnabledMessage = Dp.IsEnabledMessage(this.WakelockPlusApi);
        int iIsEnabledMessage2 = Dp.IsEnabledMessage(this.ColorUtilsCompanion);
        int iIsEnabledMessage3 = Dp.IsEnabledMessage(this.ColorUtils);
        return (((((((iIsEnabledMessage * 31) + iIsEnabledMessage2) * 31) + iIsEnabledMessage3) * 31) + Dp.IsEnabledMessage(this.IsEnabledMessage)) * 31) + UByte$$ExternalSyntheticBackport0.m(this.FlutterError);
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public final /* synthetic */ Modifier.Node IsEnabledMessage() {
        return new SizeNode(this.WakelockPlusApi, this.ColorUtilsCompanion, this.ColorUtils, this.IsEnabledMessage, this.FlutterError, null);
    }

    public /* synthetic */ SizeElement(float f, float f2, float f3, float f4, boolean z, Function1 function1, DefaultConstructorMarker defaultConstructorMarker) {
        this(f, f2, f3, f4, z, function1);
    }
}

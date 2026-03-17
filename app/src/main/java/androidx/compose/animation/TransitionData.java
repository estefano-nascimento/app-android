package androidx.compose.animation;

import androidx.compose.ui.Modifier;
import androidx.compose.ui.node.ModifierNodeElement;
import java.util.Map;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0015\b\u0080\b\u0018\u00002\u00020\u0001B_\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\u001c\b\u0002\u0010\u000f\u001a\u0016\u0012\u0004\u0012\u00020\u0001\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u000e0\r0\f¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0012\u001a\u00020\n2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019R\u0019\u0010\u001e\u001a\u0004\u0018\u00010\u00068\u0007¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR.\u0010\u001a\u001a\u0016\u0012\u0004\u0012\u00020\u0001\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u000e0\r0\f8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u001c\u0010\u001c\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b\"\u0010$R\u001a\u0010\"\u001a\u00020\n8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u001c\u0010%\u001a\u0004\b\u001e\u0010&R\u001c\u0010 \u001a\u0004\u0018\u00010\b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b \u0010'\u001a\u0004\b\u001a\u0010(R\u001c\u0010+\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,"}, d2 = {"Landroidx/compose/animation/TransitionData;", "", "Landroidx/compose/animation/Fade;", "p0", "Landroidx/compose/animation/Slide;", "p1", "Landroidx/compose/animation/ChangeSize;", "p2", "Landroidx/compose/animation/Scale;", "p3", "", "p4", "", "Landroidx/compose/ui/node/ModifierNodeElement;", "Landroidx/compose/ui/Modifier$Node;", "p5", "<init>", "(Landroidx/compose/animation/Fade;Landroidx/compose/animation/Slide;Landroidx/compose/animation/ChangeSize;Landroidx/compose/animation/Scale;ZLjava/util/Map;)V", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "ColorUtilsCompanion", "Landroidx/compose/animation/ChangeSize;", "IsEnabledMessage", "()Landroidx/compose/animation/ChangeSize;", "IsEnabledMessageCompanion", "Ljava/util/Map;", "ColorUtils", "()Ljava/util/Map;", "FlutterError", "Landroidx/compose/animation/Fade;", "()Landroidx/compose/animation/Fade;", "Z", "()Z", "Landroidx/compose/animation/Scale;", "()Landroidx/compose/animation/Scale;", "ToggleMessageCompanion", "Landroidx/compose/animation/Slide;", "Messages_gKt", "()Landroidx/compose/animation/Slide;"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class TransitionData {
    private final Scale ColorUtils;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final ChangeSize IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final Fade IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final boolean FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final Map<Object, ModifierNodeElement<? extends Modifier.Node>> ColorUtilsCompanion;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private final Slide Messages_gKt;

    /* JADX WARN: Multi-variable type inference failed */
    public TransitionData(Fade fade, Slide slide, ChangeSize changeSize, Scale scale, boolean z, Map<Object, ? extends ModifierNodeElement<? extends Modifier.Node>> map) {
        this.IsEnabledMessage = fade;
        this.Messages_gKt = slide;
        this.IsEnabledMessageCompanion = changeSize;
        this.ColorUtils = scale;
        this.FlutterError = z;
        this.ColorUtilsCompanion = map;
    }

    public /* synthetic */ TransitionData(Fade fade, Slide slide, ChangeSize changeSize, Scale scale, boolean z, Map map, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : fade, (i & 2) != 0 ? null : slide, (i & 4) != 0 ? null : changeSize, (i & 8) == 0 ? scale : null, (i & 16) != 0 ? false : z, (i & 32) != 0 ? MapsKt.emptyMap() : map);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TransitionData(IsEnabledMessage=");
        sb.append(this.IsEnabledMessage);
        sb.append(", Messages_gKt=");
        sb.append(this.Messages_gKt);
        sb.append(", IsEnabledMessageCompanion=");
        sb.append(this.IsEnabledMessageCompanion);
        sb.append(", ColorUtils=");
        sb.append(this.ColorUtils);
        sb.append(", FlutterError=");
        sb.append(this.FlutterError);
        sb.append(", ColorUtilsCompanion=");
        sb.append(this.ColorUtilsCompanion);
        sb.append(')');
        return sb.toString();
    }

    public final int hashCode() {
        Fade fade = this.IsEnabledMessage;
        int iHashCode = fade == null ? 0 : fade.hashCode();
        Slide slide = this.Messages_gKt;
        int iHashCode2 = slide == null ? 0 : slide.hashCode();
        ChangeSize changeSize = this.IsEnabledMessageCompanion;
        int iHashCode3 = changeSize == null ? 0 : changeSize.hashCode();
        Scale scale = this.ColorUtils;
        return (((((((((iHashCode * 31) + iHashCode2) * 31) + iHashCode3) * 31) + (scale != null ? scale.hashCode() : 0)) * 31) + UByte$$ExternalSyntheticBackport0.m(this.FlutterError)) * 31) + this.ColorUtilsCompanion.hashCode();
    }

    /* JADX INFO: renamed from: Messages_gKt, reason: from getter */
    public final Slide getMessages_gKt() {
        return this.Messages_gKt;
    }

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from getter */
    public final Scale getColorUtils() {
        return this.ColorUtils;
    }

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from getter */
    public final boolean getFlutterError() {
        return this.FlutterError;
    }

    /* JADX INFO: renamed from: FlutterError, reason: from getter */
    public final Fade getIsEnabledMessage() {
        return this.IsEnabledMessage;
    }

    public final Map<Object, ModifierNodeElement<? extends Modifier.Node>> ColorUtils() {
        return this.ColorUtilsCompanion;
    }

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from getter */
    public final ChangeSize getIsEnabledMessageCompanion() {
        return this.IsEnabledMessageCompanion;
    }

    public final boolean equals(Object p0) {
        if (this == p0) {
            return true;
        }
        if (!(p0 instanceof TransitionData)) {
            return false;
        }
        TransitionData transitionData = (TransitionData) p0;
        return Intrinsics.areEqual(this.IsEnabledMessage, transitionData.IsEnabledMessage) && Intrinsics.areEqual(this.Messages_gKt, transitionData.Messages_gKt) && Intrinsics.areEqual(this.IsEnabledMessageCompanion, transitionData.IsEnabledMessageCompanion) && Intrinsics.areEqual(this.ColorUtils, transitionData.ColorUtils) && this.FlutterError == transitionData.FlutterError && Intrinsics.areEqual(this.ColorUtilsCompanion, transitionData.ColorUtilsCompanion);
    }

    public TransitionData() {
        this(null, null, null, null, false, null, 63, null);
    }
}

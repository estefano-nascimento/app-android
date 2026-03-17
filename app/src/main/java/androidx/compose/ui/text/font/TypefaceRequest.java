package androidx.compose.ui.text.font;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\r\b\u0080\b\u0018\u00002\u00020\u0001B3\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015R\u0019\u0010\u001a\u001a\u0004\u0018\u00010\u00028\u0007¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001d\u0010\u001d\u001a\u00020\u00068\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\u0018\u0010\u001b\u001a\u0004\b\u001c\u0010\u0012R\u001d\u0010\u0016\u001a\u00020\b8\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\u001d\u0010\u001b\u001a\u0004\b\u0016\u0010\u0012R\u001a\u0010\u0018\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u001c\u0010\u001e\u001a\u0004\b\u001d\u0010\u001fR\u0016\u0010\u001c\u001a\u0004\u0018\u00010\u00018\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010 \u0082\u0002\u0004\n\u0002\b!"}, d2 = {"Landroidx/compose/ui/text/font/TypefaceRequest;", "", "Landroidx/compose/ui/text/font/FontFamily;", "p0", "Landroidx/compose/ui/text/font/FontWeight;", "p1", "Landroidx/compose/ui/text/font/FontStyle;", "p2", "Landroidx/compose/ui/text/font/FontSynthesis;", "p3", "p4", "<init>", "(Landroidx/compose/ui/text/font/FontFamily;Landroidx/compose/ui/text/font/FontWeight;IILjava/lang/Object;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "ColorUtils", "Landroidx/compose/ui/text/font/FontFamily;", "FlutterError", "()Landroidx/compose/ui/text/font/FontFamily;", "IsEnabledMessageCompanion", "I", "IsEnabledMessage", "ColorUtilsCompanion", "Landroidx/compose/ui/text/font/FontWeight;", "()Landroidx/compose/ui/text/font/FontWeight;", "Ljava/lang/Object;"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class TypefaceRequest {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final FontFamily IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final int ColorUtils;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final int ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final FontWeight FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final Object IsEnabledMessage;

    private TypefaceRequest(FontFamily fontFamily, FontWeight fontWeight, int i, int i2, Object obj) {
        this.IsEnabledMessageCompanion = fontFamily;
        this.FlutterError = fontWeight;
        this.ColorUtilsCompanion = i;
        this.ColorUtils = i2;
        this.IsEnabledMessage = obj;
    }

    public static /* synthetic */ TypefaceRequest IsEnabledMessage(TypefaceRequest typefaceRequest) {
        return new TypefaceRequest(null, typefaceRequest.FlutterError, typefaceRequest.ColorUtilsCompanion, typefaceRequest.ColorUtils, typefaceRequest.IsEnabledMessage, null);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TypefaceRequest(IsEnabledMessageCompanion=");
        sb.append(this.IsEnabledMessageCompanion);
        sb.append(", FlutterError=");
        sb.append(this.FlutterError);
        sb.append(", ColorUtilsCompanion=");
        sb.append((Object) FontStyle.IsEnabledMessage(this.ColorUtilsCompanion));
        sb.append(", ColorUtils=");
        sb.append((Object) FontSynthesis.IsEnabledMessage(this.ColorUtils));
        sb.append(", IsEnabledMessage=");
        sb.append(this.IsEnabledMessage);
        sb.append(')');
        return sb.toString();
    }

    public final int hashCode() {
        FontFamily fontFamily = this.IsEnabledMessageCompanion;
        int iHashCode = fontFamily == null ? 0 : fontFamily.hashCode();
        int iHashCode2 = this.FlutterError.hashCode();
        int iFlutterError = FontStyle.FlutterError(this.ColorUtilsCompanion);
        int iFlutterError2 = FontSynthesis.FlutterError(this.ColorUtils);
        Object obj = this.IsEnabledMessage;
        return (((((((iHashCode * 31) + iHashCode2) * 31) + iFlutterError) * 31) + iFlutterError2) * 31) + (obj != null ? obj.hashCode() : 0);
    }

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from getter */
    public final FontWeight getFlutterError() {
        return this.FlutterError;
    }

    /* JADX INFO: renamed from: ColorUtils, reason: from getter */
    public final int getColorUtils() {
        return this.ColorUtils;
    }

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from getter */
    public final int getColorUtilsCompanion() {
        return this.ColorUtilsCompanion;
    }

    /* JADX INFO: renamed from: FlutterError, reason: from getter */
    public final FontFamily getIsEnabledMessageCompanion() {
        return this.IsEnabledMessageCompanion;
    }

    public final boolean equals(Object p0) {
        if (this == p0) {
            return true;
        }
        if (!(p0 instanceof TypefaceRequest)) {
            return false;
        }
        TypefaceRequest typefaceRequest = (TypefaceRequest) p0;
        return Intrinsics.areEqual(this.IsEnabledMessageCompanion, typefaceRequest.IsEnabledMessageCompanion) && Intrinsics.areEqual(this.FlutterError, typefaceRequest.FlutterError) && FontStyle.IsEnabledMessageCompanion(this.ColorUtilsCompanion, typefaceRequest.ColorUtilsCompanion) && FontSynthesis.FlutterError(this.ColorUtils, typefaceRequest.ColorUtils) && Intrinsics.areEqual(this.IsEnabledMessage, typefaceRequest.IsEnabledMessage);
    }

    public /* synthetic */ TypefaceRequest(FontFamily fontFamily, FontWeight fontWeight, int i, int i2, Object obj, DefaultConstructorMarker defaultConstructorMarker) {
        this(fontFamily, fontWeight, i, i2, obj);
    }
}

package androidx.compose.ui.graphics.colorspace;

import androidx.compose.ui.graphics.ColorKt;
import io.flutter.embedding.android.KeyboardMap;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0014\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\b&\u0018\u0000 &2\u00020\u0001:\u0001&B!\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\u000b\u001a\u00020\n2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\rH&¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0003\u001a\u00020\u0006H&¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0003\u001a\u00020\u0006H&¢\u0006\u0004\b\u0013\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J'\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0003\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u00102\u0006\u0010\u0007\u001a\u00020\u0010H\u0010¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\rH&¢\u0006\u0004\b\u0013\u0010\u000fJ'\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0003\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u00102\u0006\u0010\u0007\u001a\u00020\u0010H\u0010¢\u0006\u0004\b\u0013\u0010\u001bJ:\u0010\u0013\u001a\u00020\u001e2\u0006\u0010\u0003\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u00102\u0006\u0010\u0007\u001a\u00020\u00102\u0006\u0010\u001c\u001a\u00020\u00102\u0006\u0010\u001d\u001a\u00020\u0000H\u0010ø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u001fR\u001a\u0010!\u001a\u00020\u00068\u0001X\u0080\u0004¢\u0006\f\n\u0004\b\u000e\u0010 \u001a\u0004\b\u0011\u0010\u0015R\u0014\u0010\u0011\u001a\u00020\n8WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\"R\u001d\u0010\u0019\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0001¢\u0006\f\n\u0004\b!\u0010#\u001a\u0004\b!\u0010$R\u001a\u0010\u000e\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0019\u0010%\u001a\u0004\b\u0013\u0010\u0017\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!"}, d2 = {"Landroidx/compose/ui/graphics/colorspace/ColorSpace;", "", "", "p0", "Landroidx/compose/ui/graphics/colorspace/ColorModel;", "p1", "", "p2", "<init>", "(Ljava/lang/String;JILkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "equals", "(Ljava/lang/Object;)Z", "", "ColorUtilsCompanion", "([F)[F", "", "FlutterError", "(I)F", "IsEnabledMessage", "hashCode", "()I", "toString", "()Ljava/lang/String;", "", "IsEnabledMessageCompanion", "(FFF)J", "(FFF)F", "p3", "p4", "Landroidx/compose/ui/graphics/Color;", "(FFFFLandroidx/compose/ui/graphics/colorspace/ColorSpace;)J", "I", "ColorUtils", "()Z", "J", "()J", "Ljava/lang/String;", "Companion"}, k = 1, mv = {1, 8, 0}, xi = 48)
public abstract class ColorSpace {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    public final long IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final int ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final String ColorUtilsCompanion;

    public abstract float[] ColorUtilsCompanion(float[] p0);

    public abstract float FlutterError(int p0);

    public abstract float IsEnabledMessage(int p0);

    public abstract float[] IsEnabledMessage(float[] p0);

    /* JADX INFO: renamed from: IsEnabledMessageCompanion */
    public boolean getIsEnabledMessage() {
        return false;
    }

    private ColorSpace(String str, long j, int i) {
        this.ColorUtilsCompanion = str;
        this.IsEnabledMessageCompanion = j;
        this.ColorUtils = i;
        if (str.length() == 0) {
            throw new IllegalArgumentException("The name of a color space cannot be null and must contain at least 1 character");
        }
        if (i < -1 || i > 63) {
            throw new IllegalArgumentException("The id must be between -1 and 63");
        }
    }

    public long IsEnabledMessageCompanion(float p0, float p1, float p2) {
        float[] fArrIsEnabledMessage = IsEnabledMessage(new float[]{p0, p1, p2});
        return (((long) Float.floatToRawIntBits(fArrIsEnabledMessage[0])) << 32) | (((long) Float.floatToRawIntBits(fArrIsEnabledMessage[1])) & KeyboardMap.kValueMask);
    }

    public float IsEnabledMessage(float p0, float p1, float p2) {
        return IsEnabledMessage(new float[]{p0, p1, p2})[2];
    }

    public long IsEnabledMessage(float p0, float p1, float p2, float p3, ColorSpace p4) {
        float[] fArr = new float[ColorModel.IsEnabledMessage(this.IsEnabledMessageCompanion)];
        fArr[0] = p0;
        fArr[1] = p1;
        fArr[2] = p2;
        float[] fArrColorUtilsCompanion = ColorUtilsCompanion(fArr);
        return ColorKt.IsEnabledMessage(fArrColorUtilsCompanion[0], fArrColorUtilsCompanion[1], fArrColorUtilsCompanion[2], p3, p4);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.ColorUtilsCompanion);
        sb.append(" (id=");
        sb.append(this.ColorUtils);
        sb.append(", model=");
        sb.append((Object) ColorModel.ColorUtils(this.IsEnabledMessageCompanion));
        sb.append(')');
        return sb.toString();
    }

    public boolean equals(Object p0) {
        if (this == p0) {
            return true;
        }
        if (p0 == null || getClass() != p0.getClass()) {
            return false;
        }
        ColorSpace colorSpace = (ColorSpace) p0;
        if (this.ColorUtils == colorSpace.ColorUtils && Intrinsics.areEqual(this.ColorUtilsCompanion, colorSpace.ColorUtilsCompanion)) {
            return ColorModel.FlutterError(this.IsEnabledMessageCompanion, colorSpace.IsEnabledMessageCompanion);
        }
        return false;
    }

    public int hashCode() {
        return (((this.ColorUtilsCompanion.hashCode() * 31) + ColorModel.FlutterError(this.IsEnabledMessageCompanion)) * 31) + this.ColorUtils;
    }

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from getter */
    public final String getColorUtilsCompanion() {
        return this.ColorUtilsCompanion;
    }

    /* JADX INFO: renamed from: ColorUtils, reason: from getter */
    public final long getIsEnabledMessageCompanion() {
        return this.IsEnabledMessageCompanion;
    }

    /* JADX INFO: renamed from: FlutterError, reason: from getter */
    public final int getColorUtils() {
        return this.ColorUtils;
    }

    public /* synthetic */ ColorSpace(String str, long j, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, j, i);
    }
}

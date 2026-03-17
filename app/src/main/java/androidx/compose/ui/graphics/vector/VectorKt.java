package androidx.compose.ui.graphics.vector;

import androidx.compose.ui.graphics.BlendMode;
import androidx.compose.ui.graphics.BlendModeColorFilter;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.PathFillType;
import androidx.compose.ui.graphics.StrokeCap;
import androidx.compose.ui.graphics.StrokeJoin;
import io.flutter.embedding.android.KeyboardMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001e\u0010\b\u001a\u00020\u0007*\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u0006H\u0000ø\u0001\u0000¢\u0006\u0004\b\b\u0010\t\u001a\u0015\u0010\u000b\u001a\u00020\u0007*\u0004\u0018\u00010\nH\u0000¢\u0006\u0004\b\u000b\u0010\f\"\u0017\u0010\u000b\u001a\u00020\r8\u0007¢\u0006\f\n\u0004\b\u000b\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u001a\u0010\u0012\u001a\u00020\u00118\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u000e\u001a\u0004\b\u0004\u0010\u0010\"\u001a\u0010\u000f\u001a\u00020\u00138\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u000e\u001a\u0004\b\u000b\u0010\u0010\"\u0014\u0010\b\u001a\u00020\u00148\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u000e\"\u0014\u0010\u0004\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0015\" \u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0012\u0010\u0018\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001"}, d2 = {"", "p0", "", "Landroidx/compose/ui/graphics/vector/PathNode;", "ColorUtilsCompanion", "(Ljava/lang/String;)Ljava/util/List;", "Landroidx/compose/ui/graphics/Color;", "", "IsEnabledMessageCompanion", "(JJ)Z", "Landroidx/compose/ui/graphics/ColorFilter;", "IsEnabledMessage", "(Landroidx/compose/ui/graphics/ColorFilter;)Z", "Landroidx/compose/ui/graphics/PathFillType;", "I", "ColorUtils", "()I", "Landroidx/compose/ui/graphics/StrokeCap;", "FlutterError", "Landroidx/compose/ui/graphics/StrokeJoin;", "Landroidx/compose/ui/graphics/BlendMode;", "J", "ToggleMessage", "Ljava/util/List;", "()Ljava/util/List;"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class VectorKt {
    private static final int ColorUtils;
    private static final int ColorUtilsCompanion;
    private static final int FlutterError;
    private static final int IsEnabledMessage;
    private static final long IsEnabledMessageCompanion;
    private static final List<PathNode> ToggleMessage = CollectionsKt.emptyList();

    static {
        StrokeCap.Companion companion = StrokeCap.INSTANCE;
        ColorUtils = StrokeCap.Companion.IsEnabledMessageCompanion();
        StrokeJoin.Companion companion2 = StrokeJoin.INSTANCE;
        FlutterError = StrokeJoin.Companion.IsEnabledMessage();
        BlendMode.Companion companion3 = BlendMode.INSTANCE;
        ColorUtilsCompanion = BlendMode.Companion.ICustomTabsServiceStubProxy();
        Color.Companion companion4 = Color.INSTANCE;
        IsEnabledMessageCompanion = Color.Companion.IsEnabledMessage();
        PathFillType.Companion companion5 = PathFillType.INSTANCE;
        IsEnabledMessage = PathFillType.Companion.ColorUtils();
    }

    public static final List<PathNode> ColorUtilsCompanion(String str) {
        int i;
        char cCharAt;
        int i2;
        if (str == null) {
            return ToggleMessage;
        }
        PathParser pathParser = new PathParser();
        pathParser.ColorUtilsCompanion.clear();
        int length = str.length();
        int i3 = 0;
        while (i3 < length && Intrinsics.compare((int) str.charAt(i3), 32) <= 0) {
            i3++;
        }
        while (length > i3 && Intrinsics.compare((int) str.charAt(length - 1), 32) <= 0) {
            length--;
        }
        int i4 = 0;
        while (i3 < length) {
            while (true) {
                i = i3 + 1;
                cCharAt = str.charAt(i3);
                int i5 = cCharAt | ' ';
                if ((i5 - 97) * (i5 - 122) <= 0 && i5 != 101) {
                    break;
                }
                if (i >= length) {
                    cCharAt = 0;
                    break;
                }
                i3 = i;
            }
            if (cCharAt != 0) {
                if ((cCharAt | ' ') != 122) {
                    i4 = 0;
                    while (true) {
                        if (i >= length || Intrinsics.compare((int) str.charAt(i), 32) > 0) {
                            long jColorUtilsCompanion = FastFloatParserKt.ColorUtilsCompanion(str, i, length);
                            i2 = (int) (jColorUtilsCompanion >>> 32);
                            float fIntBitsToFloat = Float.intBitsToFloat((int) (jColorUtilsCompanion & KeyboardMap.kValueMask));
                            if (!Float.isNaN(fIntBitsToFloat)) {
                                float[] fArr = pathParser.ColorUtils;
                                int i6 = i4 + 1;
                                fArr[i4] = fIntBitsToFloat;
                                if (i6 >= fArr.length) {
                                    float[] fArr2 = new float[i6 * 2];
                                    pathParser.ColorUtils = fArr2;
                                    ArraysKt.copyInto(fArr, fArr2, 0, 0, fArr.length);
                                }
                                i4 = i6;
                            }
                            while (i2 < length && str.charAt(i2) == ',') {
                                i2++;
                            }
                            if (i2 >= length || Float.isNaN(fIntBitsToFloat)) {
                                break;
                            }
                            i = i2;
                        } else {
                            i++;
                        }
                    }
                    i = i2;
                }
                PathNodeKt.IsEnabledMessage(cCharAt, pathParser.ColorUtilsCompanion, pathParser.ColorUtils, i4);
            }
            i3 = i;
        }
        return pathParser.ColorUtilsCompanion;
    }

    public static final boolean IsEnabledMessageCompanion(long j, long j2) {
        return Color.ArtificialStackFrames(j) == Color.ArtificialStackFrames(j2) && Color.WakelockPlusApiCompanion(j) == Color.WakelockPlusApiCompanion(j2) && Color.Messages_gKt(j) == Color.Messages_gKt(j2);
    }

    public static final boolean IsEnabledMessage(ColorFilter colorFilter) {
        if (colorFilter instanceof BlendModeColorFilter) {
            BlendModeColorFilter blendModeColorFilter = (BlendModeColorFilter) colorFilter;
            int colorUtils = blendModeColorFilter.getColorUtils();
            BlendMode.Companion companion = BlendMode.INSTANCE;
            if (BlendMode.IsEnabledMessage(colorUtils, BlendMode.Companion.ICustomTabsServiceStubProxy())) {
                return true;
            }
            int colorUtils2 = blendModeColorFilter.getColorUtils();
            BlendMode.Companion companion2 = BlendMode.INSTANCE;
            if (BlendMode.IsEnabledMessage(colorUtils2, BlendMode.Companion.ICustomTabsServiceStub())) {
                return true;
            }
        } else if (colorFilter == null) {
            return true;
        }
        return false;
    }

    public static final List<PathNode> FlutterError() {
        return ToggleMessage;
    }

    public static final int IsEnabledMessage() {
        return FlutterError;
    }

    public static final int ColorUtilsCompanion() {
        return ColorUtils;
    }

    public static final int ColorUtils() {
        return IsEnabledMessage;
    }
}

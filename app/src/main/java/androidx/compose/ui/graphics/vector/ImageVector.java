package androidx.compose.ui.graphics.vector;

import androidx.compose.ui.graphics.BlendMode;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.unit.Dp;
import com.adobe.marketing.mobile.internal.CoreConstants;
import com.appsamurai.storyly.exoplayer2.core.analytics.AnalyticsListener;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b \u0018\u0000 12\u00020\u0001:\u000221B[\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0016\u001a\u00020\u00102\b\u0010\u0003\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u001a\u001a\u00020\u00108\u0007¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001a\u0010\u001cR\u001d\u0010!\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u001d\u0010\"\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b!\u0010\u001e\u001a\u0004\b!\u0010 R\u001a\u0010\u001f\u001a\u00020\u00128\u0001X\u0081\u0004¢\u0006\f\n\u0004\b\u001f\u0010#\u001a\u0004\b\u001d\u0010\u0019R\u001a\u0010\u001d\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b$\u0010&R\u001a\u0010$\u001a\u00020\n8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b'\u0010)R\u001d\u0010*\u001a\u00020\u000e8\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b*\u0010#\u001a\u0004\b+\u0010\u0019R\u001d\u0010+\u001a\u00020\f8\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.R\u001a\u0010-\u001a\u00020\u00078\u0007X\u0087\u0004¢\u0006\f\n\u0004\b-\u0010\u001e\u001a\u0004\b*\u0010 R\u001a\u0010'\u001a\u00020\u00078\u0007X\u0087\u0004¢\u0006\f\n\u0004\b/\u0010\u001e\u001a\u0004\b0\u0010 \u0082\u0002\u0004\n\u0002\b!"}, d2 = {"Landroidx/compose/ui/graphics/vector/ImageVector;", "", "", "p0", "Landroidx/compose/ui/unit/Dp;", "p1", "p2", "", "p3", "p4", "Landroidx/compose/ui/graphics/vector/VectorGroup;", "p5", "Landroidx/compose/ui/graphics/Color;", "p6", "Landroidx/compose/ui/graphics/BlendMode;", "p7", "", "p8", "", "p9", "<init>", "(Ljava/lang/String;FFFFLandroidx/compose/ui/graphics/vector/VectorGroup;JIZILkotlin/jvm/internal/DefaultConstructorMarker;)V", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "FlutterError", "Z", "()Z", "IsEnabledMessage", CoreConstants.Wrapper.Type.FLUTTER, "IsEnabledMessageCompanion", "()F", "ColorUtils", "ColorUtilsCompanion", "I", "Messages_gKt", "Ljava/lang/String;", "()Ljava/lang/String;", "WakelockPlusApiCompanion", "Landroidx/compose/ui/graphics/vector/VectorGroup;", "()Landroidx/compose/ui/graphics/vector/VectorGroup;", "ToggleMessage", "WakelockPlusApi", "J", "ToggleMessageCompanion", "()J", "WakelockPlusApiCodec", "ArtificialStackFrames", "Companion", "Builder"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class ImageVector {
    private static int ColorUtilsCompanion;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: ColorUtils */
    private final float ColorUtilsCompanion;
    private final boolean FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessage */
    private final float ColorUtils;
    private final int IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private final String IsEnabledMessage;
    private final int ToggleMessage;
    private final float ToggleMessageCompanion;
    private final long WakelockPlusApi;

    /* JADX INFO: renamed from: WakelockPlusApiCodec */
    private final float WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private final VectorGroup Messages_gKt;

    private ImageVector(String str, float f, float f2, float f3, float f4, VectorGroup vectorGroup, long j, int i, boolean z, int i2) {
        this.IsEnabledMessage = str;
        this.ColorUtilsCompanion = f;
        this.ColorUtils = f2;
        this.WakelockPlusApiCompanion = f3;
        this.ToggleMessageCompanion = f4;
        this.Messages_gKt = vectorGroup;
        this.WakelockPlusApi = j;
        this.ToggleMessage = i;
        this.FlutterError = z;
        this.IsEnabledMessageCompanion = i2;
    }

    public /* synthetic */ ImageVector(String str, float f, float f2, float f3, float f4, VectorGroup vectorGroup, long j, int i, boolean z, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, f, f2, f3, f4, vectorGroup, j, i, z, (i3 & 512) != 0 ? INSTANCE.IsEnabledMessageCompanion() : i2, null);
    }

    /* JADX INFO: loaded from: classes6.dex */
    @Metadata(d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001DBE\b\u0017\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\r¢\u0006\u0002\u0010\u000eBM\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\r\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0010¢\u0006\u0002\u0010\u0011Jf\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u001f\u001a\u00020\b2\b\b\u0002\u0010 \u001a\u00020\b2\b\b\u0002\u0010!\u001a\u00020\b2\b\b\u0002\u0010\"\u001a\u00020\b2\b\b\u0002\u0010#\u001a\u00020\b2\b\b\u0002\u0010$\u001a\u00020\b2\b\b\u0002\u0010%\u001a\u00020\b2\u000e\b\u0002\u0010&\u001a\b\u0012\u0004\u0012\u00020(0'J¤\u0001\u0010)\u001a\u00020\u00002\f\u0010*\u001a\b\u0012\u0004\u0012\u00020(0'2\b\b\u0002\u0010+\u001a\u00020,2\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010-\u001a\u0004\u0018\u00010.2\b\b\u0002\u0010/\u001a\u00020\b2\n\b\u0002\u00100\u001a\u0004\u0018\u00010.2\b\b\u0002\u00101\u001a\u00020\b2\b\b\u0002\u00102\u001a\u00020\b2\b\b\u0002\u00103\u001a\u0002042\b\b\u0002\u00105\u001a\u0002062\b\b\u0002\u00107\u001a\u00020\b2\b\b\u0002\u00108\u001a\u00020\b2\b\b\u0002\u00109\u001a\u00020\b2\b\b\u0002\u0010:\u001a\u00020\bø\u0001\u0000¢\u0006\u0004\b;\u0010<J\u0006\u0010=\u001a\u00020>J\u0006\u0010?\u001a\u00020\u0000J\b\u0010@\u001a\u00020AH\u0002J\f\u0010B\u001a\u00020C*\u00020\u0013H\u0002R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0012\u001a\u00020\u00138BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015R\u0016\u0010\u0006\u001a\u00020\u0005X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\n\u0002\u0010\u0016R\u0016\u0010\u0004\u001a\u00020\u0005X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\n\u0002\u0010\u0016R\u000e\u0010\u0017\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u0018\u001a\u0012\u0012\u0004\u0012\u00020\u00130\u0019j\b\u0012\u0004\u0012\u00020\u0013`\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\f\u001a\u00020\rX\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\n\u0002\u0010\u001cR\u0016\u0010\n\u001a\u00020\u000bX\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\n\u0002\u0010\u001dR\u000e\u0010\t\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006E"}, d2 = {"Landroidx/compose/ui/graphics/vector/ImageVector$Builder;", "", "name", "", "defaultWidth", "Landroidx/compose/ui/unit/Dp;", "defaultHeight", "viewportWidth", "", "viewportHeight", "tintColor", "Landroidx/compose/ui/graphics/Color;", "tintBlendMode", "Landroidx/compose/ui/graphics/BlendMode;", "(Ljava/lang/String;FFFFJILkotlin/jvm/internal/DefaultConstructorMarker;)V", "autoMirror", "", "(Ljava/lang/String;FFFFJIZLkotlin/jvm/internal/DefaultConstructorMarker;)V", "currentGroup", "Landroidx/compose/ui/graphics/vector/ImageVector$Builder$GroupParams;", "getCurrentGroup", "()Landroidx/compose/ui/graphics/vector/ImageVector$Builder$GroupParams;", CoreConstants.Wrapper.Type.FLUTTER, "isConsumed", "nodes", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "root", "I", "J", "addGroup", "rotate", "pivotX", "pivotY", "scaleX", "scaleY", "translationX", "translationY", "clipPathData", "", "Landroidx/compose/ui/graphics/vector/PathNode;", "addPath", "pathData", "pathFillType", "Landroidx/compose/ui/graphics/PathFillType;", "fill", "Landroidx/compose/ui/graphics/Brush;", "fillAlpha", "stroke", "strokeAlpha", "strokeLineWidth", "strokeLineCap", "Landroidx/compose/ui/graphics/StrokeCap;", "strokeLineJoin", "Landroidx/compose/ui/graphics/StrokeJoin;", "strokeLineMiter", "trimPathStart", "trimPathEnd", "trimPathOffset", "addPath-oIyEayM", "(Ljava/util/List;ILjava/lang/String;Landroidx/compose/ui/graphics/Brush;FLandroidx/compose/ui/graphics/Brush;FFIIFFFF)Landroidx/compose/ui/graphics/vector/ImageVector$Builder;", JsonPOJOBuilder.DEFAULT_BUILD_METHOD, "Landroidx/compose/ui/graphics/vector/ImageVector;", "clearGroup", "ensureNotConsumed", "", "asVectorGroup", "Landroidx/compose/ui/graphics/vector/VectorGroup;", "GroupParams", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Builder {
        private final float ArtificialStackFrames;
        private boolean ColorUtils;
        private final String ColorUtilsCompanion;
        private final float FlutterError;
        private final boolean IsEnabledMessage;
        private final float IsEnabledMessageCompanion;
        private final float Messages_gKt;
        private final ArrayList<GroupParams> ToggleMessage;
        private final int ToggleMessageCompanion;
        private GroupParams WakelockPlusApi;
        private final long WakelockPlusApiCompanion;

        private Builder(String str, float f, float f2, float f3, float f4, long j, int i, boolean z) {
            this.ColorUtilsCompanion = str;
            this.IsEnabledMessageCompanion = f;
            this.FlutterError = f2;
            this.ArtificialStackFrames = f3;
            this.Messages_gKt = f4;
            this.WakelockPlusApiCompanion = j;
            this.ToggleMessageCompanion = i;
            this.IsEnabledMessage = z;
            ArrayList<GroupParams> arrayList = new ArrayList<>();
            this.ToggleMessage = arrayList;
            GroupParams groupParams = new GroupParams(null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, AnalyticsListener.EVENT_DRM_KEYS_LOADED, null);
            this.WakelockPlusApi = groupParams;
            arrayList.add(groupParams);
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public /* synthetic */ Builder(String str, float f, float f2, float f3, float f4, long j, int i, boolean z, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            long jFlutterError;
            int iICustomTabsServiceStubProxy;
            String str2 = (i2 & 1) != 0 ? "" : str;
            if ((i2 & 32) != 0) {
                Color.Companion companion = Color.INSTANCE;
                jFlutterError = Color.Companion.FlutterError();
            } else {
                jFlutterError = j;
            }
            if ((i2 & 64) != 0) {
                BlendMode.Companion companion2 = BlendMode.INSTANCE;
                iICustomTabsServiceStubProxy = BlendMode.Companion.ICustomTabsServiceStubProxy();
            } else {
                iICustomTabsServiceStubProxy = i;
            }
            this(str2, f, f2, f3, f4, jFlutterError, iICustomTabsServiceStubProxy, (i2 & 128) != 0 ? false : z, null);
        }

        public final Builder ColorUtilsCompanion(String str, float f, float f2, float f3, float f4, float f5, float f6, float f7, List<? extends PathNode> list) {
            if (!this.ColorUtils) {
                this.ToggleMessage.add(new GroupParams(str, f, f2, f3, f4, f5, f6, f7, list, null, 512, null));
                return this;
            }
            throw new IllegalStateException("ImageVector.Builder is single use, create a new instance to create a new ImageVector".toString());
        }

        public final Builder ColorUtilsCompanion() {
            if (!this.ColorUtils) {
                ((GroupParams) this.ToggleMessage.get(r1.size() - 1)).ColorUtilsCompanion.add(ColorUtils((GroupParams) this.ToggleMessage.remove(r0.size() - 1)));
                return this;
            }
            throw new IllegalStateException("ImageVector.Builder is single use, create a new instance to create a new ImageVector".toString());
        }

        public final Builder IsEnabledMessage(List<? extends PathNode> list, int i, String str, Brush brush, float f, Brush brush2, float f2, float f3, int i2, int i3, float f4, float f5, float f6, float f7) {
            if (!this.ColorUtils) {
                ((GroupParams) this.ToggleMessage.get(r1.size() - 1)).ColorUtilsCompanion.add(new VectorPath(str, list, i, brush, f, brush2, f2, f3, i2, i3, f4, f5, f6, f7, null));
                return this;
            }
            throw new IllegalStateException("ImageVector.Builder is single use, create a new instance to create a new ImageVector".toString());
        }

        public final ImageVector IsEnabledMessageCompanion() {
            if (!this.ColorUtils) {
                while (this.ToggleMessage.size() > 1) {
                    ColorUtilsCompanion();
                }
                ImageVector imageVector = new ImageVector(this.ColorUtilsCompanion, this.IsEnabledMessageCompanion, this.FlutterError, this.ArtificialStackFrames, this.Messages_gKt, ColorUtils(this.WakelockPlusApi), this.WakelockPlusApiCompanion, this.ToggleMessageCompanion, this.IsEnabledMessage, 0, 512, null);
                this.ColorUtils = true;
                return imageVector;
            }
            throw new IllegalStateException("ImageVector.Builder is single use, create a new instance to create a new ImageVector".toString());
        }

        @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0002\u0018\u00002\u00020\u0001Bw\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0004\u0012\b\b\u0002\u0010\b\u001a\u00020\u0004\u0012\b\b\u0002\u0010\t\u001a\u00020\u0004\u0012\b\b\u0002\u0010\n\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0004\u0012\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f\u0012\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f¢\u0006\u0004\b\u0012\u0010\u0013R\u001c\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f8\u0007@\u0006X\u0086\f¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u001c\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\r0\f8\u0007@\u0006X\u0086\f¢\u0006\u0006\n\u0004\b\u0017\u0010\u0015R\u0016\u0010\u0014\u001a\u00020\u00028\u0007@\u0006X\u0086\f¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0016\u0010\u0017\u001a\u00020\u00048\u0007@\u0006X\u0086\f¢\u0006\u0006\n\u0004\b\u0018\u0010\u001bR\u0016\u0010\u0019\u001a\u00020\u00048\u0007@\u0006X\u0086\f¢\u0006\u0006\n\u0004\b\u0016\u0010\u001bR\u0016\u0010\u001d\u001a\u00020\u00048\u0007@\u0006X\u0086\f¢\u0006\u0006\n\u0004\b\u001c\u0010\u001bR\u0016\u0010\u001e\u001a\u00020\u00048\u0007@\u0006X\u0086\f¢\u0006\u0006\n\u0004\b\u001d\u0010\u001bR\u0016\u0010\u001f\u001a\u00020\u00048\u0007@\u0006X\u0086\f¢\u0006\u0006\n\u0004\b\u001e\u0010\u001bR\u0016\u0010\u001c\u001a\u00020\u00048\u0007@\u0006X\u0086\f¢\u0006\u0006\n\u0004\b\u001f\u0010\u001bR\u0016\u0010 \u001a\u00020\u00048\u0007@\u0006X\u0086\f¢\u0006\u0006\n\u0004\b \u0010\u001b"}, d2 = {"Landroidx/compose/ui/graphics/vector/ImageVector$Builder$GroupParams;", "", "", "p0", "", "p1", "p2", "p3", "p4", "p5", "p6", "p7", "", "Landroidx/compose/ui/graphics/vector/PathNode;", "p8", "", "Landroidx/compose/ui/graphics/vector/VectorNode;", "p9", "<init>", "(Ljava/lang/String;FFFFFFFLjava/util/List;Ljava/util/List;)V", "IsEnabledMessageCompanion", "Ljava/util/List;", "ColorUtilsCompanion", "IsEnabledMessage", "ColorUtils", "FlutterError", "Ljava/lang/String;", CoreConstants.Wrapper.Type.FLUTTER, "ToggleMessageCompanion", "WakelockPlusApi", "WakelockPlusApiCompanion", "Messages_gKt", "ToggleMessage"}, k = 1, mv = {1, 8, 0}, xi = 48)
        static final class GroupParams {

            /* JADX INFO: renamed from: ColorUtils */
            float IsEnabledMessage;

            /* JADX INFO: renamed from: ColorUtilsCompanion */
            float FlutterError;

            /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
            String IsEnabledMessageCompanion;

            /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
            List<? extends PathNode> ColorUtils;

            /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
            List<VectorNode> ColorUtilsCompanion;

            /* JADX INFO: renamed from: Messages_gKt */
            float ToggleMessageCompanion;
            float ToggleMessage;

            /* JADX INFO: renamed from: ToggleMessageCompanion */
            float WakelockPlusApi;

            /* JADX INFO: renamed from: WakelockPlusApi */
            float WakelockPlusApiCompanion;

            /* JADX INFO: renamed from: WakelockPlusApiCompanion */
            float Messages_gKt;

            private GroupParams(String str, float f, float f2, float f3, float f4, float f5, float f6, float f7, List<? extends PathNode> list, List<VectorNode> list2) {
                this.IsEnabledMessageCompanion = str;
                this.WakelockPlusApi = f;
                this.IsEnabledMessage = f2;
                this.FlutterError = f3;
                this.WakelockPlusApiCompanion = f4;
                this.Messages_gKt = f5;
                this.ToggleMessageCompanion = f6;
                this.ToggleMessage = f7;
                this.ColorUtils = list;
                this.ColorUtilsCompanion = list2;
            }

            public /* synthetic */ GroupParams(String str, float f, float f2, float f3, float f4, float f5, float f6, float f7, List list, List list2, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? 0.0f : f, (i & 4) != 0 ? 0.0f : f2, (i & 8) != 0 ? 0.0f : f3, (i & 16) != 0 ? 1.0f : f4, (i & 32) == 0 ? f5 : 1.0f, (i & 64) != 0 ? 0.0f : f6, (i & 128) == 0 ? f7 : 0.0f, (i & 256) != 0 ? VectorKt.FlutterError() : list, (i & 512) != 0 ? new ArrayList() : list2);
            }

            public GroupParams() {
                this(null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, AnalyticsListener.EVENT_DRM_KEYS_LOADED, null);
            }
        }

        private static VectorGroup ColorUtils(GroupParams groupParams) {
            return new VectorGroup(groupParams.IsEnabledMessageCompanion, groupParams.WakelockPlusApi, groupParams.IsEnabledMessage, groupParams.FlutterError, groupParams.WakelockPlusApiCompanion, groupParams.Messages_gKt, groupParams.ToggleMessageCompanion, groupParams.ToggleMessage, groupParams.ColorUtils, groupParams.ColorUtilsCompanion);
        }

        public /* synthetic */ Builder(String str, float f, float f2, float f3, float f4, long j, int i, boolean z, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, f, f2, f3, f4, j, i, z);
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0005\u0010\u0006R\u0016\u0010\t\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\b"}, d2 = {"Landroidx/compose/ui/graphics/vector/ImageVector$Companion;", "", "<init>", "()V", "", "IsEnabledMessageCompanion", "()I", "ColorUtilsCompanion", "I", "FlutterError"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public final int IsEnabledMessageCompanion() {
            int i;
            synchronized (this) {
                Companion companion = ImageVector.INSTANCE;
                i = ImageVector.ColorUtilsCompanion;
                ImageVector.ColorUtilsCompanion = i + 1;
            }
            return i;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public final boolean equals(Object p0) {
        if (this == p0) {
            return true;
        }
        if (!(p0 instanceof ImageVector)) {
            return false;
        }
        ImageVector imageVector = (ImageVector) p0;
        return Intrinsics.areEqual(this.IsEnabledMessage, imageVector.IsEnabledMessage) && Dp.ColorUtils(this.ColorUtilsCompanion, imageVector.ColorUtilsCompanion) && Dp.ColorUtils(this.ColorUtils, imageVector.ColorUtils) && this.WakelockPlusApiCompanion == imageVector.WakelockPlusApiCompanion && this.ToggleMessageCompanion == imageVector.ToggleMessageCompanion && Intrinsics.areEqual(this.Messages_gKt, imageVector.Messages_gKt) && Color.ColorUtils(this.WakelockPlusApi, imageVector.WakelockPlusApi) && BlendMode.IsEnabledMessage(this.ToggleMessage, imageVector.ToggleMessage) && this.FlutterError == imageVector.FlutterError;
    }

    public final int hashCode() {
        int iHashCode = this.IsEnabledMessage.hashCode();
        int iIsEnabledMessage = Dp.IsEnabledMessage(this.ColorUtilsCompanion);
        int iIsEnabledMessage2 = Dp.IsEnabledMessage(this.ColorUtils);
        int iFloatToIntBits = Float.floatToIntBits(this.WakelockPlusApiCompanion);
        int iFloatToIntBits2 = Float.floatToIntBits(this.ToggleMessageCompanion);
        int iHashCode2 = this.Messages_gKt.hashCode();
        int iWakelockPlusApiCompanionExternalSyntheticLambda0 = Color.WakelockPlusApiCompanionExternalSyntheticLambda0(this.WakelockPlusApi);
        return (((((((((((((((iHashCode * 31) + iIsEnabledMessage) * 31) + iIsEnabledMessage2) * 31) + iFloatToIntBits) * 31) + iFloatToIntBits2) * 31) + iHashCode2) * 31) + iWakelockPlusApiCompanionExternalSyntheticLambda0) * 31) + BlendMode.IsEnabledMessage(this.ToggleMessage)) * 31) + UByte$$ExternalSyntheticBackport0.m(this.FlutterError);
    }

    /* JADX INFO: renamed from: ArtificialStackFrames, reason: from getter */
    public final float getWakelockPlusApiCompanion() {
        return this.WakelockPlusApiCompanion;
    }

    /* JADX INFO: renamed from: ToggleMessage, reason: from getter */
    public final float getToggleMessageCompanion() {
        return this.ToggleMessageCompanion;
    }

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from getter */
    public final long getWakelockPlusApi() {
        return this.WakelockPlusApi;
    }

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from getter */
    public final int getToggleMessage() {
        return this.ToggleMessage;
    }

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from getter */
    public final VectorGroup getMessages_gKt() {
        return this.Messages_gKt;
    }

    /* JADX INFO: renamed from: Messages_gKt, reason: from getter */
    public final String getIsEnabledMessage() {
        return this.IsEnabledMessage;
    }

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from getter */
    public final int getIsEnabledMessageCompanion() {
        return this.IsEnabledMessageCompanion;
    }

    /* JADX INFO: renamed from: ColorUtils, reason: from getter */
    public final float getColorUtilsCompanion() {
        return this.ColorUtilsCompanion;
    }

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from getter */
    public final float getColorUtils() {
        return this.ColorUtils;
    }

    /* JADX INFO: renamed from: FlutterError, reason: from getter */
    public final boolean getFlutterError() {
        return this.FlutterError;
    }

    public /* synthetic */ ImageVector(String str, float f, float f2, float f3, float f4, VectorGroup vectorGroup, long j, int i, boolean z, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, f, f2, f3, f4, vectorGroup, j, i, z, i2);
    }
}

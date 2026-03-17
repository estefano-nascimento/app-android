package br.com.xpinc.stock.widget.xpviewcomponents.shimmer;

import android.content.res.TypedArray;
import android.graphics.RectF;
import br.com.xpinc.riskgenius.library.R;
import com.adobe.marketing.mobile.internal.CoreConstants;
import com.google.android.flexbox.FlexItem;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import kotlin.Metadata;
import kotlin.annotation.AnnotationRetention;
import kotlin.collections.ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0014\n\u0002\b\u0005\n\u0002\u0010\u0015\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\t\u0018\u0000 62\u00020\u0001:\u0006789:;6B\t\b\u0000¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\b\u0010\u0007J\u000f\u0010\n\u001a\u00020\tH\u0000¢\u0006\u0004\b\n\u0010\u0003J\u000f\u0010\u000b\u001a\u00020\tH\u0000¢\u0006\u0004\b\u000b\u0010\u0003R\u0017\u0010\u0011\u001a\u00020\f8\u0007¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0017\u001a\u00020\u00128\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0014\u0010\u001b\u001a\u00020\u00188\u0000X\u0081\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\"\u0010\u001f\u001a\u00020\u00048\u0001@\u0001X\u0081\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u001c\u001a\u0004\b\u0019\u0010\u001d\"\u0004\b\u001b\u0010\u001eR\"\u0010\b\u001a\u00020\u00048\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u001c\u001a\u0004\b \u0010\u001d\"\u0004\b\u0013\u0010\u001eR\"\u0010\u0013\u001a\u00020\u00048\u0001@\u0001X\u0081\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u0011\u0010\u001d\"\u0004\b\u0011\u0010\u001eR\"\u0010\u0019\u001a\u00020\u00048\u0001@\u0001X\u0081\u000e¢\u0006\u0012\n\u0004\b!\u0010\u001c\u001a\u0004\b!\u0010\u001d\"\u0004\b\u0019\u0010\u001eR\"\u0010#\u001a\u00020\u00048\u0001@\u0001X\u0081\u000e¢\u0006\u0012\n\u0004\b\"\u0010\u001c\u001a\u0004\b#\u0010\u001d\"\u0004\b\u0017\u0010\u001eR\"\u0010\u0015\u001a\u00020\u00048\u0001@\u0001X\u0081\u000e¢\u0006\u0012\n\u0004\b$\u0010\u001c\u001a\u0004\b\u0006\u0010\u001d\"\u0004\b\u001f\u0010\u001eR\"\u0010\u0006\u001a\u00020%8\u0001@\u0001X\u0081\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010&\u001a\u0004\b'\u0010(\"\u0004\b\u0017\u0010)R\"\u0010\"\u001a\u00020%8\u0001@\u0001X\u0081\u000e¢\u0006\u0012\n\u0004\b \u0010&\u001a\u0004\b*\u0010(\"\u0004\b\u0011\u0010)R\"\u0010*\u001a\u00020%8\u0001@\u0001X\u0081\u000e¢\u0006\u0012\n\u0004\b*\u0010&\u001a\u0004\b$\u0010(\"\u0004\b\b\u0010)R\"\u0010\u000f\u001a\u00020%8\u0001@\u0001X\u0081\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010&\u001a\u0004\b\u0013\u0010(\"\u0004\b\u001f\u0010)R\"\u0010 \u001a\u00020%8\u0001@\u0001X\u0081\u000e¢\u0006\u0012\n\u0004\b+\u0010&\u001a\u0004\b,\u0010(\"\u0004\b\u001b\u0010)R\"\u0010$\u001a\u00020-8\u0001@\u0001X\u0081\u000e¢\u0006\u0012\n\u0004\b#\u0010.\u001a\u0004\b\u0017\u0010/\"\u0004\b\u001f\u00100R\"\u0010!\u001a\u00020-8\u0001@\u0001X\u0081\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010.\u001a\u0004\b\b\u0010/\"\u0004\b\b\u00100R\"\u00101\u001a\u00020-8\u0001@\u0001X\u0081\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010.\u001a\u0004\b\u001b\u0010/\"\u0004\b\u0017\u00100R\"\u0010'\u001a\u00020\u00048\u0001@\u0001X\u0081\u000e¢\u0006\u0012\n\u0004\b'\u0010\u001c\u001a\u0004\b\"\u0010\u001d\"\u0004\b#\u0010\u001eR\"\u0010\r\u001a\u00020\u00048\u0001@\u0001X\u0081\u000e¢\u0006\u0012\n\u0004\b,\u0010\u001c\u001a\u0004\b1\u0010\u001d\"\u0004\b\u0015\u0010\u001eR\"\u0010,\u001a\u0002028\u0001@\u0001X\u0081\u000e¢\u0006\u0012\n\u0004\b\u0011\u00103\u001a\u0004\b\u001f\u00104\"\u0004\b\u0011\u00105R\"\u0010+\u001a\u0002028\u0001@\u0001X\u0081\u000e¢\u0006\u0012\n\u0004\b1\u00103\u001a\u0004\b\r\u00104\"\u0004\b\u001f\u00105"}, d2 = {"Lbr/com/xpinc/stock/widget/xpviewcomponents/shimmer/Shimmer;", "", "<init>", "()V", "", "p0", "ToggleMessage", "(I)I", "ColorUtilsCompanion", "", "ICustomTabsCallback_Parcel", "ICustomTabsCallbackStubProxy", "", "_BOUNDARY", "[F", "WakelockPlusApiCodec", "()[F", "ColorUtils", "", "Messages_gKt", "[I", "ToggleMessageCompanion", "()[I", "IsEnabledMessage", "Landroid/graphics/RectF;", "WakelockPlusApi", "Landroid/graphics/RectF;", "IsEnabledMessageCompanion", "I", "()I", "(I)V", "FlutterError", "WakelockPlusApiCompanioncodec2", "ICustomTabsCallback", "ArtificialStackFrames", "WakelockPlusApiCompanion", "WakelockPlusApiCompanionExternalSyntheticLambda0", "", CoreConstants.Wrapper.Type.FLUTTER, "_CREATION", "()F", "(F)V", "WakelockPlusApiCompanionExternalSyntheticLambda1", "ICustomTabsService", "CoroutineDebuggingKt", "", "Z", "()Z", "(Z)V", "ICustomTabsCallbackDefault", "", "J", "()J", "(J)V", "Companion", "Shape", "Direction", "Builder", "AlphaHighlightBuilder", "ColorHighlightBuilder"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class Shimmer {
    private static final int ColorUtilsCompanion = 4;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static int ICustomTabsCallbackStub = 0;
    private static int ICustomTabsCallback_Parcel = 1;
    private static int ICustomTabsServiceDefault = 0;
    private static int IEngagementSignalsCallbackDefault = 1;

    /* JADX INFO: renamed from: ArtificialStackFrames, reason: from kotlin metadata */
    private int WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private long CoroutineDebuggingKt;

    /* JADX INFO: renamed from: CoroutineDebuggingKt, reason: from kotlin metadata */
    private int _BOUNDARY;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private boolean ICustomTabsCallbackDefault;

    /* JADX INFO: renamed from: ICustomTabsCallback, reason: from kotlin metadata */
    private int WakelockPlusApi;

    /* JADX INFO: renamed from: ICustomTabsCallbackDefault, reason: from kotlin metadata */
    private long ICustomTabsService;

    /* JADX INFO: renamed from: ICustomTabsCallbackStubProxy, reason: from kotlin metadata */
    private float ToggleMessage;

    /* JADX INFO: renamed from: ICustomTabsService, reason: from kotlin metadata */
    private float WakelockPlusApiCompanioncodec2;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private boolean ICustomTabsCallback;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private int Messages_gKt;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private final int[] IsEnabledMessage;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private int FlutterError;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private float WakelockPlusApiCodec;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private final RectF IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCodec, reason: from kotlin metadata */
    private int ColorUtilsCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private boolean WakelockPlusApiCompanionExternalSyntheticLambda0;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda0, reason: from kotlin metadata */
    private int ToggleMessageCompanion;
    private float WakelockPlusApiCompanionExternalSyntheticLambda1;

    /* JADX INFO: renamed from: WakelockPlusApiCompanioncodec2, reason: from kotlin metadata */
    private float ArtificialStackFrames;

    /* JADX INFO: renamed from: _BOUNDARY, reason: from kotlin metadata */
    private final float[] ColorUtils;
    private int _CREATION;

    public static /* synthetic */ Object IsEnabledMessageCompanion(int i, Object[] objArr, int i2, int i3, int i4, int i5, int i6) {
        int i7 = i5 | i2;
        int i8 = ~((~i2) | i5);
        int i9 = ~i5;
        int i10 = i8 | (~(i9 | i4 | i2));
        int i11 = (~(i2 | i9)) | i4;
        int i12 = i5 + i4 + i6 + (2127773517 * i) + (1026174006 * i3);
        int i13 = i12 * i12;
        int i14 = (i5 * (-484454144)) + 743702528 + ((-484454144) * i4) + (i7 * (-1605095679)) + (1605095679 * i10) + ((-1605095679) * i11) + ((-2089549824) * i6) + (367263744 * i) + ((-1434976256) * i3) + (1105526784 * i13);
        int i15 = (i5 * 21308160) + 1622758390 + (i4 * 21308160) + (i7 * 947) + (i10 * (-947)) + (i11 * 947) + (i6 * 21309107) + (i * 1708896471) + (i3 * 664464834) + (i13 * 287244288);
        switch (i14 + (i15 * i15 * 966983680)) {
            case 1:
                return IsEnabledMessageCompanion(objArr);
            case 2:
                return FlutterError(objArr);
            case 3:
                Shimmer shimmer = (Shimmer) objArr[0];
                int i16 = 2 % 2;
                int i17 = IEngagementSignalsCallbackDefault;
                int i18 = i17 + 13;
                ICustomTabsServiceDefault = i18 % 128;
                int i19 = i18 % 2;
                float f = shimmer.WakelockPlusApiCodec;
                int i20 = i17 + 7;
                ICustomTabsServiceDefault = i20 % 128;
                int i21 = i20 % 2;
                return Float.valueOf(f);
            case 4:
                return IsEnabledMessage(objArr);
            case 5:
                return ColorUtils(objArr);
            case 6:
                return Messages_gKt(objArr);
            case 7:
                return ToggleMessageCompanion(objArr);
            default:
                return ColorUtilsCompanion(objArr);
        }
    }

    public Shimmer() {
        int i = ColorUtilsCompanion;
        this.ColorUtils = new float[i];
        this.IsEnabledMessage = new int[i];
        this.IsEnabledMessageCompanion = new RectF();
        this.ColorUtilsCompanion = -1;
        this.Messages_gKt = 1291845631;
        this.ToggleMessage = 1.0f;
        this.ArtificialStackFrames = 1.0f;
        this.WakelockPlusApiCodec = 0.5f;
        this.WakelockPlusApiCompanioncodec2 = 20.0f;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = true;
        this.ICustomTabsCallback = true;
        this.ICustomTabsCallbackDefault = true;
        this._CREATION = -1;
        this._BOUNDARY = 1;
        this.CoroutineDebuggingKt = 1000L;
    }

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0000\b\u0087\u0002\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002B\u0000"}, d2 = {"Lbr/com/xpinc/stock/widget/xpviewcomponents/shimmer/Shimmer$Shape;", "", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @Retention(RetentionPolicy.SOURCE)
    @kotlin.annotation.Retention(AnnotationRetention.SOURCE)
    public @interface Shape {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = Companion.FlutterError;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/widget/xpviewcomponents/shimmer/Shimmer$Shape$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final class Companion {
            private static int ColorUtilsCompanion = 0;
            static final /* synthetic */ Companion FlutterError = new Companion();
            private static int IsEnabledMessageCompanion = 1;

            private Companion() {
            }

            static {
                int i = ColorUtilsCompanion + 61;
                IsEnabledMessageCompanion = i % 128;
                if (i % 2 == 0) {
                    throw null;
                }
            }
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0000\b\u0087\u0002\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002B\u0000"}, d2 = {"Lbr/com/xpinc/stock/widget/xpviewcomponents/shimmer/Shimmer$Direction;", "", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @Retention(RetentionPolicy.SOURCE)
    @kotlin.annotation.Retention(AnnotationRetention.SOURCE)
    public @interface Direction {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = Companion.FlutterError;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/widget/xpviewcomponents/shimmer/Shimmer$Direction$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final class Companion {
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;
            static final /* synthetic */ Companion FlutterError = new Companion();

            private Companion() {
            }

            static {
                int i = ColorUtilsCompanion + 75;
                ColorUtils = i % 128;
                int i2 = i % 2;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x001b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int ToggleMessage(int r4) {
        /*
            r3 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.stock.widget.xpviewcomponents.shimmer.Shimmer.ICustomTabsServiceDefault
            int r1 = r1 + 125
            int r2 = r1 % 128
            br.com.xpinc.stock.widget.xpviewcomponents.shimmer.Shimmer.IEngagementSignalsCallbackDefault = r2
            int r1 = r1 % r0
            if (r1 != 0) goto L16
            int r1 = r3.WakelockPlusApiCompanion
            r2 = 4
            int r2 = r2 / 0
            if (r1 <= 0) goto L1b
            goto L23
        L16:
            int r1 = r3.WakelockPlusApiCompanion
            if (r1 <= 0) goto L1b
            goto L23
        L1b:
            float r1 = r3.ToggleMessage
            float r4 = (float) r4
            float r1 = r1 * r4
            int r1 = java.lang.Math.round(r1)
        L23:
            int r4 = br.com.xpinc.stock.widget.xpviewcomponents.shimmer.Shimmer.IEngagementSignalsCallbackDefault
            int r4 = r4 + 65
            int r2 = r4 % 128
            br.com.xpinc.stock.widget.xpviewcomponents.shimmer.Shimmer.ICustomTabsServiceDefault = r2
            int r4 = r4 % r0
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.widget.xpviewcomponents.shimmer.Shimmer.ToggleMessage(int):int");
    }

    public final int ColorUtilsCompanion(int p0) {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackDefault;
        int i3 = i2 + 51;
        ICustomTabsServiceDefault = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.ToggleMessageCompanion;
        if (i5 <= 0) {
            return Math.round(this.ArtificialStackFrames * p0);
        }
        int i6 = i2 + 107;
        ICustomTabsServiceDefault = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    public final void ICustomTabsCallback_Parcel() {
        int i = 2 % 2;
        int i2 = ICustomTabsServiceDefault;
        int i3 = i2 + 125;
        IEngagementSignalsCallbackDefault = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        int i4 = this.WakelockPlusApi;
        if (i4 == 0 || i4 != 1) {
            int[] iArr = this.IsEnabledMessage;
            int i5 = this.Messages_gKt;
            iArr[0] = i5;
            int i6 = this.ColorUtilsCompanion;
            iArr[1] = i6;
            iArr[2] = i6;
            iArr[3] = i5;
            return;
        }
        int[] iArr2 = this.IsEnabledMessage;
        int i7 = this.ColorUtilsCompanion;
        iArr2[0] = i7;
        iArr2[1] = i7;
        int i8 = this.Messages_gKt;
        iArr2[2] = i8;
        iArr2[3] = i8;
        int i9 = i2 + 77;
        IEngagementSignalsCallbackDefault = i9 % 128;
        int i10 = i9 % 2;
    }

    public final void ICustomTabsCallbackStubProxy() {
        int i = 2 % 2;
        int i2 = this.WakelockPlusApi;
        if (i2 != 0) {
            int i3 = ICustomTabsServiceDefault + 63;
            IEngagementSignalsCallbackDefault = i3 % 128;
            if (i3 % 2 != 0 ? i2 == 1 : i2 == 1) {
                float[] fArr = this.ColorUtils;
                fArr[0] = 0.0f;
                fArr[1] = Math.min(this.WakelockPlusApiCompanionExternalSyntheticLambda1, 1.0f);
                this.ColorUtils[2] = Math.min(this.WakelockPlusApiCompanionExternalSyntheticLambda1 + this.WakelockPlusApiCodec, 1.0f);
                this.ColorUtils[3] = 1.0f;
                int i4 = IEngagementSignalsCallbackDefault + 29;
                ICustomTabsServiceDefault = i4 % 128;
                int i5 = i4 % 2;
                return;
            }
        }
        this.ColorUtils[0] = Math.max(((1.0f - this.WakelockPlusApiCompanionExternalSyntheticLambda1) - this.WakelockPlusApiCodec) / 2.0f, 0.0f);
        this.ColorUtils[1] = Math.max(((1.0f - this.WakelockPlusApiCompanionExternalSyntheticLambda1) - 0.001f) / 2.0f, 0.0f);
        this.ColorUtils[2] = Math.min(((this.WakelockPlusApiCompanionExternalSyntheticLambda1 + 1.0f) + 0.001f) / 2.0f, 1.0f);
        this.ColorUtils[3] = Math.min(((this.WakelockPlusApiCompanionExternalSyntheticLambda1 + 1.0f) + this.WakelockPlusApiCodec) / 2.0f, 1.0f);
    }

    /* JADX INFO: loaded from: classes4.dex */
    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b&\u0018\u0000*\u000e\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00002\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00028\u00002\u0006\u0010\u0006\u001a\u00020\u0005H\u0010¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\n\u001a\u00028\u00002\u0006\u0010\u0006\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\u0007\u001a\u00028\u00002\u0006\u0010\u0006\u001a\u00020\t¢\u0006\u0004\b\u0007\u0010\u000bJ\u0015\u0010\f\u001a\u00028\u00002\u0006\u0010\u0006\u001a\u00020\t¢\u0006\u0004\b\f\u0010\u000bJ\u0015\u0010\r\u001a\u00028\u00002\u0006\u0010\u0006\u001a\u00020\t¢\u0006\u0004\b\r\u0010\u000bJ\u0015\u0010\u000f\u001a\u00028\u00002\u0006\u0010\u0006\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\n\u001a\u00028\u00002\u0006\u0010\u0006\u001a\u00020\u000e¢\u0006\u0004\b\n\u0010\u0010J\u0015\u0010\u0011\u001a\u00028\u00002\u0006\u0010\u0006\u001a\u00020\u000e¢\u0006\u0004\b\u0011\u0010\u0010J\u0015\u0010\u0007\u001a\u00028\u00002\u0006\u0010\u0006\u001a\u00020\u000e¢\u0006\u0004\b\u0007\u0010\u0010J\u0015\u0010\u0012\u001a\u00028\u00002\u0006\u0010\u0006\u001a\u00020\u000e¢\u0006\u0004\b\u0012\u0010\u0010J\u0015\u0010\f\u001a\u00028\u00002\u0006\u0010\u0006\u001a\u00020\u000e¢\u0006\u0004\b\f\u0010\u0010J\u0015\u0010\u0013\u001a\u00028\u00002\u0006\u0010\u0006\u001a\u00020\u000e¢\u0006\u0004\b\u0013\u0010\u0010J\u0015\u0010\u0007\u001a\u00028\u00002\u0006\u0010\u0006\u001a\u00020\u0014¢\u0006\u0004\b\u0007\u0010\u0015J\u0015\u0010\u0011\u001a\u00028\u00002\u0006\u0010\u0006\u001a\u00020\u0014¢\u0006\u0004\b\u0011\u0010\u0015J\u0015\u0010\u0011\u001a\u00028\u00002\u0006\u0010\u0006\u001a\u00020\t¢\u0006\u0004\b\u0011\u0010\u000bJ\u0015\u0010\u0016\u001a\u00028\u00002\u0006\u0010\u0006\u001a\u00020\t¢\u0006\u0004\b\u0016\u0010\u000bJ\u0015\u0010\f\u001a\u00028\u00002\u0006\u0010\u0006\u001a\u00020\u0017¢\u0006\u0004\b\f\u0010\u0018J\u0015\u0010\u0007\u001a\u00028\u00002\u0006\u0010\u0006\u001a\u00020\u0017¢\u0006\u0004\b\u0007\u0010\u0018J\r\u0010\r\u001a\u00020\u0019¢\u0006\u0004\b\r\u0010\u001aJ'\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u000e2\u0006\u0010\u001b\u001a\u00020\u000e2\u0006\u0010\u001c\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\r\u0010\u001dR\u001a\u0010\r\u001a\u00020\u00198\u0001X\u0080\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u001e\u001a\u0004\b\f\u0010\u001aR\u0014\u0010\u0007\u001a\u00028\u00008%X¤\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u001f"}, d2 = {"Lbr/com/xpinc/stock/widget/xpviewcomponents/shimmer/Shimmer$Builder;", "T", "", "<init>", "()V", "Landroid/content/res/TypedArray;", "p0", "IsEnabledMessageCompanion", "(Landroid/content/res/TypedArray;)Lbr/com/xpinc/stock/widget/xpviewcomponents/shimmer/Shimmer$Builder;", "", "ColorUtils", "(I)Lbr/com/xpinc/stock/widget/xpviewcomponents/shimmer/Shimmer$Builder;", "ColorUtilsCompanion", "FlutterError", "", "Messages_gKt", "(F)Lbr/com/xpinc/stock/widget/xpviewcomponents/shimmer/Shimmer$Builder;", "IsEnabledMessage", "WakelockPlusApi", "ToggleMessage", "", "(Z)Lbr/com/xpinc/stock/widget/xpviewcomponents/shimmer/Shimmer$Builder;", "WakelockPlusApiCompanion", "", "(J)Lbr/com/xpinc/stock/widget/xpviewcomponents/shimmer/Shimmer$Builder;", "Lbr/com/xpinc/stock/widget/xpviewcomponents/shimmer/Shimmer;", "()Lbr/com/xpinc/stock/widget/xpviewcomponents/shimmer/Shimmer;", "p1", "p2", "(F)F", "Lbr/com/xpinc/stock/widget/xpviewcomponents/shimmer/Shimmer;", "()Lbr/com/xpinc/stock/widget/xpviewcomponents/shimmer/Shimmer$Builder;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static abstract class Builder<T extends Builder<T>> {
        private static int ColorUtils = 1;
        private static int IsEnabledMessageCompanion;

        /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
        private final Shimmer FlutterError = new Shimmer();

        public static /* synthetic */ Object FlutterError(int i, int i2, int i3, int i4, Object[] objArr, int i5, int i6) {
            int i7 = ~i5;
            int i8 = ~i;
            int i9 = ~(i7 | i8);
            int i10 = ~i2;
            int i11 = i9 | (~(i10 | i));
            int i12 = (~(i | i7)) | (~(i8 | i10));
            int i13 = ~(i5 | i2);
            int i14 = i12 | i13;
            int i15 = i13 | i11;
            int i16 = i5 + i2 + i3 + ((-1585779005) * i6) + (640148872 * i4);
            int i17 = i16 * i16;
            int i18 = (i5 * 308833806) + 153878528 + (308833806 * i2) + ((-448846874) * i11) + ((-224423437) * i14) + (224423437 * i15) + (84410368 * i3) + (1159200768 * i6) + ((-734003200) * i4) + (2089549824 * i17);
            int i19 = (i5 * (-1291220770)) + 263398195 + (i2 * (-1291220770)) + (i11 * (-1802)) + (i14 * (-901)) + (i15 * 901) + (i3 * (-1291221671)) + (i6 * (-1079815989)) + (i4 * 669414472) + (i17 * 145489920);
            int i20 = i18 + (i19 * i19 * (-1699479552));
            if (i20 == 1) {
                return FlutterError(objArr);
            }
            if (i20 != 2) {
                return i20 != 3 ? IsEnabledMessageCompanion(objArr) : ColorUtils(objArr);
            }
            Builder builder = (Builder) objArr[0];
            float fFloatValue = ((Number) objArr[1]).floatValue();
            int i21 = 2 % 2;
            int i22 = IsEnabledMessageCompanion + 73;
            ColorUtils = i22 % 128;
            int i23 = i22 % 2;
            int iFloatValue = (int) (((Float) FlutterError(ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), 1461241259, ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), new Object[]{Float.valueOf(fFloatValue)}, -1461241256, ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils())).floatValue() * 255.0f);
            Shimmer shimmer = builder.FlutterError;
            Shimmer.IsEnabledMessageCompanion(R.drawable.ColorUtils(), new Object[]{shimmer, Integer.valueOf((iFloatValue << 24) | (shimmer.WakelockPlusApiCompanioncodec2() & FlexItem.MAX_SIZE))}, R.drawable.ColorUtils(), R.drawable.ColorUtils(), -1444484181, 1444484186, R.drawable.ColorUtils());
            Builder builderColorUtils = builder.ColorUtils();
            int i24 = ColorUtils + 3;
            IsEnabledMessageCompanion = i24 % 128;
            int i25 = i24 % 2;
            return builderColorUtils;
        }

        protected abstract T ColorUtils();

        public T IsEnabledMessageCompanion(TypedArray p0) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            if (!(!p0.hasValue(br.com.xpinc.stock.widget.R.styleable.ensureViewModelStore))) {
                IsEnabledMessageCompanion(p0.getBoolean(br.com.xpinc.stock.widget.R.styleable.ensureViewModelStore, this.FlutterError.IsEnabledMessage()));
            }
            if (p0.hasValue(br.com.xpinc.stock.widget.R.styleable.accessaddObserverForBackInvoker)) {
                IsEnabledMessage(p0.getBoolean(br.com.xpinc.stock.widget.R.styleable.accessaddObserverForBackInvoker, ((Boolean) Shimmer.IsEnabledMessageCompanion(R.drawable.ColorUtils(), new Object[]{this.FlutterError}, R.drawable.ColorUtils(), R.drawable.ColorUtils(), -712810399, 712810406, R.drawable.ColorUtils())).booleanValue()));
                int i2 = ColorUtils + 125;
                IsEnabledMessageCompanion = i2 % 128;
                int i3 = i2 % 2;
            }
            if (p0.hasValue(br.com.xpinc.stock.widget.R.styleable.createFullyDrawnExecutor)) {
                int i4 = IsEnabledMessageCompanion + 123;
                ColorUtils = i4 % 128;
                int i5 = i4 % 2;
                ColorUtilsCompanion(p0.getFloat(br.com.xpinc.stock.widget.R.styleable.createFullyDrawnExecutor, 0.3f));
            }
            if (p0.hasValue(br.com.xpinc.stock.widget.R.styleable.addOnMultiWindowModeChangedListener)) {
                int i6 = IsEnabledMessageCompanion + 115;
                ColorUtils = i6 % 128;
                int i7 = i6 % 2;
                int i8 = ColorUtils + 93;
                IsEnabledMessageCompanion = i8 % 128;
                int i9 = i8 % 2;
            }
            if (p0.hasValue(br.com.xpinc.stock.widget.R.styleable.getOnBackPressedDispatcherannotations)) {
                IsEnabledMessageCompanion(p0.getInt(br.com.xpinc.stock.widget.R.styleable.getOnBackPressedDispatcherannotations, (int) this.FlutterError.FlutterError()));
            }
            if (p0.hasValue(br.com.xpinc.stock.widget.R.styleable.addOnConfigurationChangedListener)) {
            }
            if (p0.hasValue(br.com.xpinc.stock.widget.R.styleable.addOnPictureInPictureModeChangedListener)) {
                ColorUtilsCompanion(p0.getInt(br.com.xpinc.stock.widget.R.styleable.addOnPictureInPictureModeChangedListener, (int) ((Long) Shimmer.IsEnabledMessageCompanion(R.drawable.ColorUtils(), new Object[]{this.FlutterError}, R.drawable.ColorUtils(), R.drawable.ColorUtils(), 1456876226, -1456876226, R.drawable.ColorUtils())).longValue()));
            }
            if (p0.hasValue(br.com.xpinc.stock.widget.R.styleable.addOnUserLeaveHintListener)) {
                WakelockPlusApiCompanion(p0.getInt(br.com.xpinc.stock.widget.R.styleable.addOnUserLeaveHintListener, this.FlutterError.ICustomTabsCallbackDefault()));
            }
            if (p0.hasValue(br.com.xpinc.stock.widget.R.styleable.addObserverForBackInvoker)) {
                int i10 = p0.getInt(br.com.xpinc.stock.widget.R.styleable.addObserverForBackInvoker, this.FlutterError.WakelockPlusApi());
                if (i10 != 0) {
                    int i11 = IsEnabledMessageCompanion + 37;
                    ColorUtils = i11 % 128;
                    if (i11 % 2 != 0 ? i10 == 1 : i10 == 1) {
                    } else if (i10 == 2) {
                    } else if (i10 != 3) {
                    }
                }
            }
            if (!(!p0.hasValue(br.com.xpinc.stock.widget.R.styleable.getDefaultViewModelCreationExtras))) {
                int i12 = p0.getInt(br.com.xpinc.stock.widget.R.styleable.getDefaultViewModelCreationExtras, this.FlutterError.ICustomTabsCallback());
                if (i12 == 0) {
                    IsEnabledMessageCompanion(0);
                } else if (i12 != 1) {
                    int i13 = IsEnabledMessageCompanion + 39;
                    ColorUtils = i13 % 128;
                    int i14 = i13 % 2;
                    IsEnabledMessageCompanion(0);
                } else {
                    IsEnabledMessageCompanion(1);
                }
            }
            if (p0.hasValue(br.com.xpinc.stock.widget.R.styleable.addContentView)) {
                int i15 = ColorUtils + 87;
                IsEnabledMessageCompanion = i15 % 128;
                if (i15 % 2 != 0) {
                    IsEnabledMessageCompanion(p0.getFloat(br.com.xpinc.stock.widget.R.styleable.addContentView, ((Float) Shimmer.IsEnabledMessageCompanion(R.drawable.ColorUtils(), new Object[]{this.FlutterError}, R.drawable.ColorUtils(), R.drawable.ColorUtils(), 1298925040, -1298925037, R.drawable.ColorUtils())).floatValue()));
                    throw null;
                }
                IsEnabledMessageCompanion(p0.getFloat(br.com.xpinc.stock.widget.R.styleable.addContentView, ((Float) Shimmer.IsEnabledMessageCompanion(R.drawable.ColorUtils(), new Object[]{this.FlutterError}, R.drawable.ColorUtils(), R.drawable.ColorUtils(), 1298925040, -1298925037, R.drawable.ColorUtils())).floatValue()));
            }
            if (p0.hasValue(br.com.xpinc.stock.widget.R.styleable.addMenuProvider)) {
                int i16 = IsEnabledMessageCompanion + 21;
                ColorUtils = i16 % 128;
                int i17 = i16 % 2;
                ColorUtilsCompanion(p0.getDimensionPixelSize(br.com.xpinc.stock.widget.R.styleable.addMenuProvider, this.FlutterError.WakelockPlusApiCompanion()));
            }
            if (p0.hasValue(br.com.xpinc.stock.widget.R.styleable.getSavedStateRegistryControllerannotations)) {
                int i18 = ColorUtils + 87;
                IsEnabledMessageCompanion = i18 % 128;
                int i19 = i18 % 2;
                FlutterError(p0.getDimensionPixelSize(br.com.xpinc.stock.widget.R.styleable.getSavedStateRegistryControllerannotations, this.FlutterError.ToggleMessage()));
            }
            if (p0.hasValue(br.com.xpinc.stock.widget.R.styleable.addOnNewIntentListener)) {
                IsEnabledMessage(p0.getFloat(br.com.xpinc.stock.widget.R.styleable.addOnNewIntentListener, this.FlutterError.WakelockPlusApiCompanionExternalSyntheticLambda0()));
            }
            if (p0.hasValue(br.com.xpinc.stock.widget.R.styleable.addOnTrimMemoryListener)) {
                int i20 = IsEnabledMessageCompanion + 27;
                ColorUtils = i20 % 128;
                int i21 = i20 % 2;
                Messages_gKt(p0.getFloat(br.com.xpinc.stock.widget.R.styleable.addOnTrimMemoryListener, this.FlutterError._CREATION()));
            }
            if (p0.hasValue(br.com.xpinc.stock.widget.R.styleable.menuHostHelperlambda0)) {
                ColorUtils(p0.getFloat(br.com.xpinc.stock.widget.R.styleable.menuHostHelperlambda0, ((Float) Shimmer.IsEnabledMessageCompanion(R.drawable.ColorUtils(), new Object[]{this.FlutterError}, R.drawable.ColorUtils(), R.drawable.ColorUtils(), 1401719011, -1401719007, R.drawable.ColorUtils())).floatValue()));
            }
            if (p0.hasValue(br.com.xpinc.stock.widget.R.styleable.getActivityResultRegistry)) {
                WakelockPlusApi(p0.getFloat(br.com.xpinc.stock.widget.R.styleable.getActivityResultRegistry, this.FlutterError.CoroutineDebuggingKt()));
            }
            return (T) ColorUtils();
        }

        private static /* synthetic */ Object FlutterError(Object[] objArr) {
            Builder builder = (Builder) objArr[0];
            int iIntValue = ((Number) objArr[1]).intValue();
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 27;
            ColorUtils = i2 % 128;
            if (i2 % 2 == 0) {
                builder.FlutterError.IsEnabledMessageCompanion(iIntValue);
                builder.ColorUtils();
                throw null;
            }
            builder.FlutterError.IsEnabledMessageCompanion(iIntValue);
            Builder builderColorUtils = builder.ColorUtils();
            int i3 = IsEnabledMessageCompanion + 45;
            ColorUtils = i3 % 128;
            if (i3 % 2 != 0) {
                return builderColorUtils;
            }
            throw null;
        }

        public final T IsEnabledMessageCompanion(int p0) {
            T t;
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 119;
            ColorUtils = i2 % 128;
            if (i2 % 2 == 0) {
                this.FlutterError.WakelockPlusApi(p0);
                t = (T) ColorUtils();
                int i3 = 32 / 0;
            } else {
                this.FlutterError.WakelockPlusApi(p0);
                t = (T) ColorUtils();
            }
            int i4 = IsEnabledMessageCompanion + 125;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            return t;
        }

        private T ColorUtilsCompanion(int p0) {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 103;
            int i3 = i2 % 128;
            ColorUtils = i3;
            int i4 = i2 % 2;
            if (p0 < 0) {
                StringBuilder sb = new StringBuilder("Given invalid width: ");
                sb.append(p0);
                throw new IllegalArgumentException(sb.toString().toString());
            }
            int i5 = i3 + 109;
            IsEnabledMessageCompanion = i5 % 128;
            if (i5 % 2 == 0) {
                this.FlutterError.IsEnabledMessage(p0);
                return (T) ColorUtils();
            }
            this.FlutterError.IsEnabledMessage(p0);
            ColorUtils();
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        private T FlutterError(int p0) {
            int i = 2 % 2;
            int i2 = ColorUtils + 87;
            int i3 = i2 % 128;
            IsEnabledMessageCompanion = i3;
            if (i2 % 2 != 0) {
                throw null;
            }
            if (p0 < 0) {
                StringBuilder sb = new StringBuilder("Given invalid height: ");
                sb.append(p0);
                throw new IllegalArgumentException(sb.toString().toString());
            }
            int i4 = i3 + 57;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            this.FlutterError.FlutterError(p0);
            return (T) ColorUtils();
        }

        private T Messages_gKt(float p0) {
            int i = 2 % 2;
            int i2 = ColorUtils;
            int i3 = i2 + 123;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            if (p0 < 0.0f) {
                StringBuilder sb = new StringBuilder("Given invalid width ratio: ");
                sb.append(p0);
                throw new IllegalArgumentException(sb.toString().toString());
            }
            int i5 = i2 + 23;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            this.FlutterError.IsEnabledMessage(p0);
            return (T) ColorUtils();
        }

        private T ColorUtils(float p0) {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 83;
            ColorUtils = i2 % 128;
            if (i2 % 2 != 0 ? p0 < 0.0f : p0 < 2.0f) {
                StringBuilder sb = new StringBuilder("Given invalid height ratio: ");
                sb.append(p0);
                throw new IllegalArgumentException(sb.toString().toString());
            }
            this.FlutterError.ColorUtils(p0);
            T t = (T) ColorUtils();
            int i3 = IsEnabledMessageCompanion + 115;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            return t;
        }

        public final T IsEnabledMessage(float p0) {
            int i = 2 % 2;
            if (p0 < 0.0f) {
                StringBuilder sb = new StringBuilder("Given invalid intensity value: ");
                sb.append(p0);
                throw new IllegalArgumentException(sb.toString().toString());
            }
            int i2 = IsEnabledMessageCompanion + 103;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            this.FlutterError.ColorUtilsCompanion(p0);
            T t = (T) ColorUtils();
            int i4 = ColorUtils + 31;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            return t;
        }

        public final T IsEnabledMessageCompanion(float p0) {
            int i = 2 % 2;
            if (p0 < 0.0f) {
                StringBuilder sb = new StringBuilder("Given invalid dropoff value: ");
                sb.append(p0);
                throw new IllegalArgumentException(sb.toString().toString());
            }
            int i2 = ColorUtils + 19;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            Shimmer.IsEnabledMessageCompanion(R.drawable.ColorUtils(), new Object[]{this.FlutterError, Float.valueOf(p0)}, R.drawable.ColorUtils(), R.drawable.ColorUtils(), -148341962, 148341963, R.drawable.ColorUtils());
            T t = (T) ColorUtils();
            int i4 = ColorUtils + 69;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            return t;
        }

        private T WakelockPlusApi(float p0) {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 33;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            this.FlutterError.IsEnabledMessageCompanion(p0);
            T t = (T) ColorUtils();
            int i4 = IsEnabledMessageCompanion + 123;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            return t;
        }

        public final T ColorUtilsCompanion(float p0) {
            int i = 2 % 2;
            int i2 = ColorUtils + 23;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            int iFloatValue = (int) (((Float) FlutterError(ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), 1461241259, ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), new Object[]{Float.valueOf(p0)}, -1461241256, ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils())).floatValue() * 255.0f);
            Shimmer shimmer = this.FlutterError;
            shimmer.ColorUtils((iFloatValue << 24) | (shimmer.ColorUtils() & FlexItem.MAX_SIZE));
            T t = (T) ColorUtils();
            int i4 = IsEnabledMessageCompanion + 101;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            return t;
        }

        private T IsEnabledMessageCompanion(boolean p0) {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 39;
            ColorUtils = i2 % 128;
            if (i2 % 2 == 0) {
                this.FlutterError.FlutterError(p0);
                ColorUtils();
                throw null;
            }
            this.FlutterError.FlutterError(p0);
            T t = (T) ColorUtils();
            int i3 = IsEnabledMessageCompanion + 69;
            ColorUtils = i3 % 128;
            if (i3 % 2 == 0) {
                int i4 = 51 / 0;
            }
            return t;
        }

        private T IsEnabledMessage(boolean p0) {
            int i = 2 % 2;
            int i2 = ColorUtils + 83;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            this.FlutterError.ColorUtilsCompanion(p0);
            T t = (T) ColorUtils();
            int i4 = ColorUtils + 87;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                return t;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
            Builder builder = (Builder) objArr[0];
            int iIntValue = ((Number) objArr[1]).intValue();
            int i = 2 % 2;
            int i2 = ColorUtils + 61;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                Shimmer.IsEnabledMessageCompanion(R.drawable.ColorUtils(), new Object[]{builder.FlutterError, Integer.valueOf(iIntValue)}, R.drawable.ColorUtils(), R.drawable.ColorUtils(), -163147746, 163147748, R.drawable.ColorUtils());
                return builder.ColorUtils();
            }
            Shimmer.IsEnabledMessageCompanion(R.drawable.ColorUtils(), new Object[]{builder.FlutterError, Integer.valueOf(iIntValue)}, R.drawable.ColorUtils(), R.drawable.ColorUtils(), -163147746, 163147748, R.drawable.ColorUtils());
            builder.ColorUtils();
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        private T WakelockPlusApiCompanion(int p0) {
            int i = 2 % 2;
            int i2 = ColorUtils + 43;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                this.FlutterError.ToggleMessageCompanion(p0);
                ColorUtils();
                throw null;
            }
            this.FlutterError.ToggleMessageCompanion(p0);
            T t = (T) ColorUtils();
            int i3 = IsEnabledMessageCompanion + 5;
            ColorUtils = i3 % 128;
            if (i3 % 2 != 0) {
                return t;
            }
            throw null;
        }

        private T ColorUtilsCompanion(long p0) {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 29;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            if (p0 < 0) {
                StringBuilder sb = new StringBuilder("Given a negative repeat delay: ");
                sb.append(p0);
                throw new IllegalArgumentException(sb.toString().toString());
            }
            this.FlutterError.FlutterError(p0);
            T t = (T) ColorUtils();
            int i4 = ColorUtils + 63;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                return t;
            }
            throw null;
        }

        public final T IsEnabledMessageCompanion(long p0) {
            int i = 2 % 2;
            int i2 = ColorUtils + 117;
            int i3 = i2 % 128;
            IsEnabledMessageCompanion = i3;
            int i4 = i2 % 2;
            if (p0 < 0) {
                StringBuilder sb = new StringBuilder("Given a negative duration: ");
                sb.append(p0);
                throw new IllegalArgumentException(sb.toString().toString());
            }
            int i5 = i3 + 65;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            this.FlutterError.ColorUtils(p0);
            T t = (T) ColorUtils();
            int i7 = IsEnabledMessageCompanion + 37;
            ColorUtils = i7 % 128;
            int i8 = i7 % 2;
            return t;
        }

        public final Shimmer FlutterError() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 69;
            ColorUtils = i2 % 128;
            if (i2 % 2 != 0) {
                this.FlutterError.ICustomTabsCallback_Parcel();
                this.FlutterError.ICustomTabsCallbackStubProxy();
                return this.FlutterError;
            }
            this.FlutterError.ICustomTabsCallback_Parcel();
            this.FlutterError.ICustomTabsCallbackStubProxy();
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        private static /* synthetic */ Object ColorUtils(Object[] objArr) {
            float fFloatValue = ((Number) objArr[0]).floatValue();
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 13;
            ColorUtils = i2 % 128;
            return Float.valueOf(i2 % 2 == 0 ? Math.min(0.0f, Math.max(1.0f, fFloatValue)) : Math.min(1.0f, Math.max(0.0f, fFloatValue)));
        }

        public final T IsEnabledMessage(int p0) {
            return (T) FlutterError(ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), -285969165, ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), new Object[]{this, Integer.valueOf(p0)}, 285969165, ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils());
        }

        private T ToggleMessage(float p0) {
            return (T) FlutterError(ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), 1431360791, ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), new Object[]{this, Float.valueOf(p0)}, -1431360789, ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils());
        }

        private T ColorUtils(int p0) {
            return (T) FlutterError(ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), 458716590, ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), new Object[]{this, Integer.valueOf(p0)}, -458716589, ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils());
        }

        public final Shimmer ColorUtilsCompanion() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 19;
            ColorUtils = i2 % 128;
            if (i2 % 2 != 0) {
                return this.FlutterError;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        private static float FlutterError(float f) {
            return ((Float) FlutterError(ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), 1461241259, ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), new Object[]{Float.valueOf(f)}, -1461241256, ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils())).floatValue();
        }
    }

    /* JADX INFO: loaded from: classes9.dex */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0006\u001a\u00020\u00008UX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005"}, d2 = {"Lbr/com/xpinc/stock/widget/xpviewcomponents/shimmer/Shimmer$AlphaHighlightBuilder;", "Lbr/com/xpinc/stock/widget/xpviewcomponents/shimmer/Shimmer$Builder;", "<init>", "()V", "IsEnabledMessage", "()Lbr/com/xpinc/stock/widget/xpviewcomponents/shimmer/Shimmer$AlphaHighlightBuilder;", "IsEnabledMessageCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class AlphaHighlightBuilder extends Builder<AlphaHighlightBuilder> {
        private static int ColorUtils = 0;
        private static int ColorUtilsCompanion = 1;

        public AlphaHighlightBuilder() {
            ColorUtilsCompanion().IsEnabledMessage(true);
        }

        @Override // br.com.xpinc.stock.widget.xpviewcomponents.shimmer.Shimmer.Builder
        public final /* synthetic */ Builder ColorUtils() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 37;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            AlphaHighlightBuilder alphaHighlightBuilderIsEnabledMessage = IsEnabledMessage();
            int i4 = ColorUtilsCompanion + 3;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            return alphaHighlightBuilderIsEnabledMessage;
        }

        private AlphaHighlightBuilder IsEnabledMessage() {
            int i = 2 % 2;
            int i2 = ColorUtils;
            int i3 = i2 + 95;
            ColorUtilsCompanion = i3 % 128;
            if (i3 % 2 == 0) {
                int i4 = 49 / 0;
            }
            int i5 = i2 + 91;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            return this;
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\b\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\u0007J\u0017\u0010\n\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\tH\u0010¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\n\u001a\u00020\u00008UX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\r"}, d2 = {"Lbr/com/xpinc/stock/widget/xpviewcomponents/shimmer/Shimmer$ColorHighlightBuilder;", "Lbr/com/xpinc/stock/widget/xpviewcomponents/shimmer/Shimmer$Builder;", "<init>", "()V", "", "p0", "ColorUtilsCompanion", "(I)Lbr/com/xpinc/stock/widget/xpviewcomponents/shimmer/Shimmer$ColorHighlightBuilder;", "FlutterError", "Landroid/content/res/TypedArray;", "IsEnabledMessage", "(Landroid/content/res/TypedArray;)Lbr/com/xpinc/stock/widget/xpviewcomponents/shimmer/Shimmer$ColorHighlightBuilder;", "IsEnabledMessageCompanion", "()Lbr/com/xpinc/stock/widget/xpviewcomponents/shimmer/Shimmer$ColorHighlightBuilder;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class ColorHighlightBuilder extends Builder<ColorHighlightBuilder> {
        private static int FlutterError = 1;
        private static int IsEnabledMessageCompanion;

        public ColorHighlightBuilder() {
            ColorUtilsCompanion().IsEnabledMessage(false);
        }

        @Override // br.com.xpinc.stock.widget.xpviewcomponents.shimmer.Shimmer.Builder
        public final /* synthetic */ Builder ColorUtils() {
            int i = 2 % 2;
            int i2 = FlutterError + 101;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            ColorHighlightBuilder colorHighlightBuilderIsEnabledMessageCompanion = IsEnabledMessageCompanion();
            if (i3 == 0) {
                return colorHighlightBuilderIsEnabledMessageCompanion;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        @Override // br.com.xpinc.stock.widget.xpviewcomponents.shimmer.Shimmer.Builder
        public final /* synthetic */ Builder IsEnabledMessageCompanion(TypedArray typedArray) {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 13;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            ColorHighlightBuilder colorHighlightBuilderIsEnabledMessage = IsEnabledMessage(typedArray);
            int i4 = FlutterError + 11;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            return colorHighlightBuilderIsEnabledMessage;
        }

        public final ColorHighlightBuilder ColorUtilsCompanion(int p0) {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 85;
            FlutterError = i2 % 128;
            if (i2 % 2 != 0) {
                Shimmer.IsEnabledMessageCompanion(R.drawable.ColorUtils(), new Object[]{ColorUtilsCompanion(), Integer.valueOf(p0)}, R.drawable.ColorUtils(), R.drawable.ColorUtils(), -1444484181, 1444484186, R.drawable.ColorUtils());
                return IsEnabledMessageCompanion();
            }
            Shimmer.IsEnabledMessageCompanion(R.drawable.ColorUtils(), new Object[]{ColorUtilsCompanion(), Integer.valueOf(p0)}, R.drawable.ColorUtils(), R.drawable.ColorUtils(), -1444484181, 1444484186, R.drawable.ColorUtils());
            IsEnabledMessageCompanion();
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final ColorHighlightBuilder FlutterError(int p0) {
            int i = 2 % 2;
            int i2 = FlutterError + 47;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                ColorUtilsCompanion().ColorUtils((16777215 & p0) | ((-16777216) & ColorUtilsCompanion().ColorUtils()));
                ColorUtilsCompanion().ColorUtils(p0);
                return IsEnabledMessageCompanion();
            }
            ColorUtilsCompanion().ColorUtils((16777215 & p0) | ((-16777216) & ColorUtilsCompanion().ColorUtils()));
            ColorUtilsCompanion().ColorUtils(p0);
            IsEnabledMessageCompanion();
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        /* JADX WARN: Removed duplicated region for block: B:10:0x0035  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        private br.com.xpinc.stock.widget.xpviewcomponents.shimmer.Shimmer.ColorHighlightBuilder IsEnabledMessage(android.content.res.TypedArray r5) {
            /*
                r4 = this;
                r0 = 2
                int r1 = r0 % r0
                int r1 = br.com.xpinc.stock.widget.xpviewcomponents.shimmer.Shimmer.ColorHighlightBuilder.FlutterError
                int r1 = r1 + 99
                int r2 = r1 % 128
                br.com.xpinc.stock.widget.xpviewcomponents.shimmer.Shimmer.ColorHighlightBuilder.IsEnabledMessageCompanion = r2
                int r1 = r1 % r0
                java.lang.String r2 = ""
                r3 = 0
                if (r1 == 0) goto L24
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r2)
                super.IsEnabledMessageCompanion(r5)
                int r1 = br.com.xpinc.stock.widget.R.styleable.accessonBackPresseds1027565324
                boolean r1 = r5.hasValue(r1)
                r2 = 66
                int r2 = r2 / 0
                if (r1 == 0) goto L51
                goto L35
            L24:
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r2)
                super.IsEnabledMessageCompanion(r5)
                int r1 = br.com.xpinc.stock.widget.R.styleable.accessonBackPresseds1027565324
                boolean r1 = r5.hasValue(r1)
                r1 = r1 ^ 1
                if (r1 == 0) goto L35
                goto L51
            L35:
                int r1 = br.com.xpinc.stock.widget.xpviewcomponents.shimmer.Shimmer.ColorHighlightBuilder.FlutterError
                int r1 = r1 + 111
                int r2 = r1 % 128
                br.com.xpinc.stock.widget.xpviewcomponents.shimmer.Shimmer.ColorHighlightBuilder.IsEnabledMessageCompanion = r2
                int r1 = r1 % r0
                if (r1 != 0) goto L8d
                int r1 = br.com.xpinc.stock.widget.R.styleable.accessonBackPresseds1027565324
                br.com.xpinc.stock.widget.xpviewcomponents.shimmer.Shimmer r2 = r4.ColorUtilsCompanion()
                int r2 = r2.ColorUtils()
                int r1 = r5.getColor(r1, r2)
                r4.FlutterError(r1)
            L51:
                int r1 = br.com.xpinc.stock.widget.R.styleable.addOnContextAvailableListener
                boolean r1 = r5.hasValue(r1)
                if (r1 == 0) goto L88
                int r1 = br.com.xpinc.stock.widget.xpviewcomponents.shimmer.Shimmer.ColorHighlightBuilder.FlutterError
                int r1 = r1 + 71
                int r2 = r1 % 128
                br.com.xpinc.stock.widget.xpviewcomponents.shimmer.Shimmer.ColorHighlightBuilder.IsEnabledMessageCompanion = r2
                int r1 = r1 % r0
                if (r1 != 0) goto L76
                int r0 = br.com.xpinc.stock.widget.R.styleable.addOnContextAvailableListener
                br.com.xpinc.stock.widget.xpviewcomponents.shimmer.Shimmer r1 = r4.ColorUtilsCompanion()
                int r1 = r1.WakelockPlusApiCompanioncodec2()
                int r5 = r5.getColor(r0, r1)
                r4.ColorUtilsCompanion(r5)
                goto L88
            L76:
                int r0 = br.com.xpinc.stock.widget.R.styleable.addOnContextAvailableListener
                br.com.xpinc.stock.widget.xpviewcomponents.shimmer.Shimmer r1 = r4.ColorUtilsCompanion()
                int r1 = r1.WakelockPlusApiCompanioncodec2()
                int r5 = r5.getColor(r0, r1)
                r4.ColorUtilsCompanion(r5)
                throw r3
            L88:
                br.com.xpinc.stock.widget.xpviewcomponents.shimmer.Shimmer$ColorHighlightBuilder r5 = r4.IsEnabledMessageCompanion()
                return r5
            L8d:
                int r0 = br.com.xpinc.stock.widget.R.styleable.accessonBackPresseds1027565324
                br.com.xpinc.stock.widget.xpviewcomponents.shimmer.Shimmer r1 = r4.ColorUtilsCompanion()
                int r1 = r1.ColorUtils()
                int r5 = r5.getColor(r0, r1)
                r4.FlutterError(r5)
                r3.hashCode()
                throw r3
            */
            throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.widget.xpviewcomponents.shimmer.Shimmer.ColorHighlightBuilder.IsEnabledMessage(android.content.res.TypedArray):br.com.xpinc.stock.widget.xpviewcomponents.shimmer.Shimmer$ColorHighlightBuilder");
        }

        private ColorHighlightBuilder IsEnabledMessageCompanion() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 17;
            int i3 = i2 % 128;
            FlutterError = i3;
            if (i2 % 2 == 0) {
                int i4 = 2 / 0;
            }
            int i5 = i3 + 33;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            return this;
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0007\u001a\u00020\u00048\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006"}, d2 = {"Lbr/com/xpinc/stock/widget/xpviewcomponents/shimmer/Shimmer$Companion;", "", "<init>", "()V", "", "ColorUtilsCompanion", "I", "FlutterError"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private static /* synthetic */ Object ToggleMessageCompanion(Object[] objArr) {
        Shimmer shimmer = (Shimmer) objArr[0];
        int i = 2 % 2;
        int i2 = ICustomTabsServiceDefault + 41;
        IEngagementSignalsCallbackDefault = i2 % 128;
        int i3 = i2 % 2;
        boolean z = shimmer.ICustomTabsCallback;
        if (i3 == 0) {
            int i4 = 27 / 0;
        }
        return Boolean.valueOf(z);
    }

    private static /* synthetic */ Object Messages_gKt(Object[] objArr) {
        Shimmer shimmer = (Shimmer) objArr[0];
        int i = 2 % 2;
        int i2 = ICustomTabsServiceDefault + 35;
        IEngagementSignalsCallbackDefault = i2 % 128;
        int i3 = i2 % 2;
        float[] fArr = shimmer.ColorUtils;
        if (i3 == 0) {
            int i4 = 15 / 0;
        }
        return fArr;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        Shimmer shimmer = (Shimmer) objArr[0];
        int iIntValue = ((Number) objArr[1]).intValue();
        int i = 2 % 2;
        int i2 = ICustomTabsServiceDefault + 21;
        IEngagementSignalsCallbackDefault = i2 % 128;
        int i3 = i2 % 2;
        Object obj = null;
        shimmer.ColorUtilsCompanion = iIntValue;
        if (i3 != 0) {
            return null;
        }
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        Shimmer shimmer = (Shimmer) objArr[0];
        int i = 2 % 2;
        int i2 = ICustomTabsServiceDefault;
        int i3 = i2 + 65;
        IEngagementSignalsCallbackDefault = i3 % 128;
        int i4 = i3 % 2;
        float f = shimmer.ArtificialStackFrames;
        int i5 = i2 + 5;
        IEngagementSignalsCallbackDefault = i5 % 128;
        int i6 = i5 % 2;
        return Float.valueOf(f);
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        Shimmer shimmer = (Shimmer) objArr[0];
        int iIntValue = ((Number) objArr[1]).intValue();
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackDefault + 29;
        int i3 = i2 % 128;
        ICustomTabsServiceDefault = i3;
        int i4 = i2 % 2;
        shimmer._CREATION = iIntValue;
        int i5 = i3 + 73;
        IEngagementSignalsCallbackDefault = i5 % 128;
        int i6 = i5 % 2;
        return null;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        Shimmer shimmer = (Shimmer) objArr[0];
        float fFloatValue = ((Number) objArr[1]).floatValue();
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackDefault + 103;
        ICustomTabsServiceDefault = i2 % 128;
        int i3 = i2 % 2;
        shimmer.WakelockPlusApiCodec = fFloatValue;
        if (i3 == 0) {
            return null;
        }
        throw null;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        Shimmer shimmer = (Shimmer) objArr[0];
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackDefault;
        int i3 = i2 + 57;
        ICustomTabsServiceDefault = i3 % 128;
        if (i3 % 2 != 0) {
            long j = shimmer.ICustomTabsService;
            throw null;
        }
        long j2 = shimmer.ICustomTabsService;
        int i4 = i2 + 125;
        ICustomTabsServiceDefault = i4 % 128;
        int i5 = i4 % 2;
        return Long.valueOf(j2);
    }

    public final void IsEnabledMessage(float f) {
        int i = 2 % 2;
        int i2 = ICustomTabsServiceDefault + 121;
        IEngagementSignalsCallbackDefault = i2 % 128;
        int i3 = i2 % 2;
        this.ToggleMessage = f;
        if (i3 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void IsEnabledMessageCompanion(float f) {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackDefault + 71;
        int i3 = i2 % 128;
        ICustomTabsServiceDefault = i3;
        int i4 = i2 % 2;
        this.WakelockPlusApiCompanioncodec2 = f;
        if (i4 != 0) {
            int i5 = 16 / 0;
        }
        int i6 = i3 + 77;
        IEngagementSignalsCallbackDefault = i6 % 128;
        if (i6 % 2 == 0) {
            throw null;
        }
    }

    public final void WakelockPlusApi(int i) {
        int i2 = 2 % 2;
        int i3 = ICustomTabsServiceDefault;
        int i4 = i3 + 25;
        IEngagementSignalsCallbackDefault = i4 % 128;
        int i5 = i4 % 2;
        this.WakelockPlusApi = i;
        int i6 = i3 + 19;
        IEngagementSignalsCallbackDefault = i6 % 128;
        if (i6 % 2 == 0) {
            int i7 = 94 / 0;
        }
    }

    public final void ToggleMessageCompanion(int i) {
        int i2 = 2 % 2;
        int i3 = ICustomTabsServiceDefault + 87;
        IEngagementSignalsCallbackDefault = i3 % 128;
        int i4 = i3 % 2;
        this._BOUNDARY = i;
        if (i4 == 0) {
            int i5 = 18 / 0;
        }
    }

    public final void FlutterError(long j) {
        int i = 2 % 2;
        int i2 = ICustomTabsServiceDefault + 115;
        IEngagementSignalsCallbackDefault = i2 % 128;
        int i3 = i2 % 2;
        this.ICustomTabsService = j;
        if (i3 == 0) {
            throw null;
        }
    }

    public final void WakelockPlusApiCompanion(int i) {
        IsEnabledMessageCompanion(R.drawable.ColorUtils(), new Object[]{this, Integer.valueOf(i)}, R.drawable.ColorUtils(), R.drawable.ColorUtils(), -163147746, 163147748, R.drawable.ColorUtils());
    }

    public final void ColorUtilsCompanion(float f) {
        int i = 2 % 2;
        int i2 = ICustomTabsServiceDefault;
        int i3 = i2 + 67;
        IEngagementSignalsCallbackDefault = i3 % 128;
        int i4 = i3 % 2;
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = f;
        if (i4 == 0) {
            int i5 = 75 / 0;
        }
        int i6 = i2 + 43;
        IEngagementSignalsCallbackDefault = i6 % 128;
        if (i6 % 2 == 0) {
            throw null;
        }
    }

    public final void Messages_gKt(int i) {
        IsEnabledMessageCompanion(R.drawable.ColorUtils(), new Object[]{this, Integer.valueOf(i)}, R.drawable.ColorUtils(), R.drawable.ColorUtils(), -1444484181, 1444484186, R.drawable.ColorUtils());
    }

    public final void ColorUtils(float f) {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackDefault + 75;
        ICustomTabsServiceDefault = i2 % 128;
        int i3 = i2 % 2;
        this.ArtificialStackFrames = f;
        if (i3 != 0) {
            throw null;
        }
    }

    public final void IsEnabledMessage(int i) {
        int i2 = 2 % 2;
        int i3 = IEngagementSignalsCallbackDefault + 91;
        int i4 = i3 % 128;
        ICustomTabsServiceDefault = i4;
        int i5 = i3 % 2;
        this.WakelockPlusApiCompanion = i;
        if (i5 != 0) {
            int i6 = 74 / 0;
        }
        int i7 = i4 + 73;
        IEngagementSignalsCallbackDefault = i7 % 128;
        int i8 = i7 % 2;
    }

    public final void FlutterError(int i) {
        int i2 = 2 % 2;
        int i3 = ICustomTabsServiceDefault + 39;
        int i4 = i3 % 128;
        IEngagementSignalsCallbackDefault = i4;
        int i5 = i3 % 2;
        this.ToggleMessageCompanion = i;
        int i6 = i4 + 111;
        ICustomTabsServiceDefault = i6 % 128;
        int i7 = i6 % 2;
    }

    public final void FlutterError(float f) {
        IsEnabledMessageCompanion(R.drawable.ColorUtils(), new Object[]{this, Float.valueOf(f)}, R.drawable.ColorUtils(), R.drawable.ColorUtils(), -148341962, 148341963, R.drawable.ColorUtils());
    }

    public final void IsEnabledMessageCompanion(int i) {
        int i2 = 2 % 2;
        int i3 = IEngagementSignalsCallbackDefault + 117;
        int i4 = i3 % 128;
        ICustomTabsServiceDefault = i4;
        int i5 = i3 % 2;
        this.FlutterError = i;
        int i6 = i4 + 7;
        IEngagementSignalsCallbackDefault = i6 % 128;
        if (i6 % 2 == 0) {
            int i7 = 96 / 0;
        }
    }

    public final void FlutterError(boolean z) {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackDefault + 47;
        ICustomTabsServiceDefault = i2 % 128;
        int i3 = i2 % 2;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = z;
        if (i3 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void ColorUtils(int i) {
        int i2 = 2 % 2;
        int i3 = IEngagementSignalsCallbackDefault + 53;
        ICustomTabsServiceDefault = i3 % 128;
        int i4 = i3 % 2;
        this.Messages_gKt = i;
        if (i4 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void ColorUtilsCompanion(boolean z) {
        int i = 2 % 2;
        int i2 = ICustomTabsServiceDefault;
        int i3 = i2 + 89;
        IEngagementSignalsCallbackDefault = i3 % 128;
        int i4 = i3 % 2;
        this.ICustomTabsCallback = z;
        if (i4 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i5 = i2 + 63;
        IEngagementSignalsCallbackDefault = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void ColorUtils(long j) {
        int i = 2 % 2;
        int i2 = ICustomTabsServiceDefault + 121;
        int i3 = i2 % 128;
        IEngagementSignalsCallbackDefault = i3;
        int i4 = i2 % 2;
        this.CoroutineDebuggingKt = j;
        int i5 = i3 + 69;
        ICustomTabsServiceDefault = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void IsEnabledMessage(boolean z) {
        int i = 2 % 2;
        int i2 = ICustomTabsServiceDefault + 123;
        int i3 = i2 % 128;
        IEngagementSignalsCallbackDefault = i3;
        int i4 = i2 % 2;
        this.ICustomTabsCallbackDefault = z;
        int i5 = i3 + 123;
        ICustomTabsServiceDefault = i5 % 128;
        if (i5 % 2 != 0) {
            throw null;
        }
    }

    public final float _CREATION() {
        int i = 2 % 2;
        int i2 = ICustomTabsServiceDefault + 1;
        int i3 = i2 % 128;
        IEngagementSignalsCallbackDefault = i3;
        int i4 = i2 % 2;
        float f = this.ToggleMessage;
        int i5 = i3 + 71;
        ICustomTabsServiceDefault = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 63 / 0;
        }
        return f;
    }

    public final float CoroutineDebuggingKt() {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackDefault;
        int i3 = i2 + 25;
        ICustomTabsServiceDefault = i3 % 128;
        int i4 = i3 % 2;
        float f = this.WakelockPlusApiCompanioncodec2;
        int i5 = i2 + 71;
        ICustomTabsServiceDefault = i5 % 128;
        if (i5 % 2 == 0) {
            return f;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int ICustomTabsCallback() {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackDefault + 21;
        int i3 = i2 % 128;
        ICustomTabsServiceDefault = i3;
        int i4 = i2 % 2;
        int i5 = this.WakelockPlusApi;
        int i6 = i3 + 25;
        IEngagementSignalsCallbackDefault = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    public final int ICustomTabsCallbackDefault() {
        int i;
        int i2 = 2 % 2;
        int i3 = IEngagementSignalsCallbackDefault + 13;
        int i4 = i3 % 128;
        ICustomTabsServiceDefault = i4;
        if (i3 % 2 != 0) {
            i = this._BOUNDARY;
            int i5 = 82 / 0;
        } else {
            i = this._BOUNDARY;
        }
        int i6 = i4 + 21;
        IEngagementSignalsCallbackDefault = i6 % 128;
        int i7 = i6 % 2;
        return i;
    }

    public final long _BOUNDARY() {
        return ((Long) IsEnabledMessageCompanion(R.drawable.ColorUtils(), new Object[]{this}, R.drawable.ColorUtils(), R.drawable.ColorUtils(), 1456876226, -1456876226, R.drawable.ColorUtils())).longValue();
    }

    public final int ArtificialStackFrames() {
        int i = 2 % 2;
        int i2 = ICustomTabsServiceDefault + 39;
        int i3 = i2 % 128;
        IEngagementSignalsCallbackDefault = i3;
        int i4 = i2 % 2;
        int i5 = this._CREATION;
        int i6 = i3 + 53;
        ICustomTabsServiceDefault = i6 % 128;
        if (i6 % 2 != 0) {
            int i7 = 72 / 0;
        }
        return i5;
    }

    public final float[] WakelockPlusApiCodec() {
        return (float[]) IsEnabledMessageCompanion(R.drawable.ColorUtils(), new Object[]{this}, R.drawable.ColorUtils(), R.drawable.ColorUtils(), -1996020201, 1996020207, R.drawable.ColorUtils());
    }

    public final float WakelockPlusApiCompanionExternalSyntheticLambda0() {
        float f;
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackDefault + 117;
        int i3 = i2 % 128;
        ICustomTabsServiceDefault = i3;
        if (i2 % 2 != 0) {
            f = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
            int i4 = 85 / 0;
        } else {
            f = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
        }
        int i5 = i3 + 71;
        IEngagementSignalsCallbackDefault = i5 % 128;
        int i6 = i5 % 2;
        return f;
    }

    public final int WakelockPlusApiCompanioncodec2() {
        int i = 2 % 2;
        int i2 = ICustomTabsServiceDefault + 33;
        IEngagementSignalsCallbackDefault = i2 % 128;
        int i3 = i2 % 2;
        int i4 = this.ColorUtilsCompanion;
        if (i3 == 0) {
            int i5 = 54 / 0;
        }
        return i4;
    }

    public final float WakelockPlusApiCompanionExternalSyntheticLambda1() {
        return ((Float) IsEnabledMessageCompanion(R.drawable.ColorUtils(), new Object[]{this}, R.drawable.ColorUtils(), R.drawable.ColorUtils(), 1401719011, -1401719007, R.drawable.ColorUtils())).floatValue();
    }

    public final int WakelockPlusApiCompanion() {
        int i;
        int i2 = 2 % 2;
        int i3 = ICustomTabsServiceDefault;
        int i4 = i3 + 9;
        IEngagementSignalsCallbackDefault = i4 % 128;
        if (i4 % 2 == 0) {
            i = this.WakelockPlusApiCompanion;
            int i5 = 55 / 0;
        } else {
            i = this.WakelockPlusApiCompanion;
        }
        int i6 = i3 + 41;
        IEngagementSignalsCallbackDefault = i6 % 128;
        int i7 = i6 % 2;
        return i;
    }

    public final int ToggleMessage() {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackDefault + 115;
        int i3 = i2 % 128;
        ICustomTabsServiceDefault = i3;
        int i4 = i2 % 2;
        int i5 = this.ToggleMessageCompanion;
        int i6 = i3 + 33;
        IEngagementSignalsCallbackDefault = i6 % 128;
        if (i6 % 2 != 0) {
            return i5;
        }
        throw null;
    }

    public final float Messages_gKt() {
        return ((Float) IsEnabledMessageCompanion(R.drawable.ColorUtils(), new Object[]{this}, R.drawable.ColorUtils(), R.drawable.ColorUtils(), 1298925040, -1298925037, R.drawable.ColorUtils())).floatValue();
    }

    public final int WakelockPlusApi() {
        int i = 2 % 2;
        int i2 = ICustomTabsServiceDefault + 53;
        int i3 = i2 % 128;
        IEngagementSignalsCallbackDefault = i3;
        Object obj = null;
        if (i2 % 2 == 0) {
            obj.hashCode();
            throw null;
        }
        int i4 = this.FlutterError;
        int i5 = i3 + 19;
        ICustomTabsServiceDefault = i5 % 128;
        if (i5 % 2 == 0) {
            return i4;
        }
        obj.hashCode();
        throw null;
    }

    public final int[] ToggleMessageCompanion() {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackDefault + 43;
        int i3 = i2 % 128;
        ICustomTabsServiceDefault = i3;
        int i4 = i2 % 2;
        int[] iArr = this.IsEnabledMessage;
        int i5 = i3 + 59;
        IEngagementSignalsCallbackDefault = i5 % 128;
        if (i5 % 2 != 0) {
            return iArr;
        }
        throw null;
    }

    public final boolean IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackDefault;
        int i3 = i2 + 109;
        ICustomTabsServiceDefault = i3 % 128;
        int i4 = i3 % 2;
        boolean z = this.WakelockPlusApiCompanionExternalSyntheticLambda0;
        int i5 = i2 + 87;
        ICustomTabsServiceDefault = i5 % 128;
        if (i5 % 2 == 0) {
            return z;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int ColorUtils() {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackDefault + 65;
        int i3 = i2 % 128;
        ICustomTabsServiceDefault = i3;
        int i4 = i2 % 2;
        int i5 = this.Messages_gKt;
        int i6 = i3 + 65;
        IEngagementSignalsCallbackDefault = i6 % 128;
        if (i6 % 2 != 0) {
            return i5;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean ColorUtilsCompanion() {
        return ((Boolean) IsEnabledMessageCompanion(R.drawable.ColorUtils(), new Object[]{this}, R.drawable.ColorUtils(), R.drawable.ColorUtils(), -712810399, 712810406, R.drawable.ColorUtils())).booleanValue();
    }

    public final long FlutterError() {
        int i = 2 % 2;
        int i2 = IEngagementSignalsCallbackDefault + 21;
        ICustomTabsServiceDefault = i2 % 128;
        if (i2 % 2 == 0) {
            return this.CoroutineDebuggingKt;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = ICustomTabsServiceDefault + 111;
        int i3 = i2 % 128;
        IEngagementSignalsCallbackDefault = i3;
        int i4 = i2 % 2;
        boolean z = this.ICustomTabsCallbackDefault;
        int i5 = i3 + 101;
        ICustomTabsServiceDefault = i5 % 128;
        if (i5 % 2 == 0) {
            return z;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    static {
        DefaultConstructorMarker defaultConstructorMarker = null;
        INSTANCE = new Companion(defaultConstructorMarker);
        int i = ICustomTabsCallback_Parcel + 43;
        ICustomTabsCallbackStub = i % 128;
        if (i % 2 == 0) {
            return;
        }
        defaultConstructorMarker.hashCode();
        throw null;
    }
}

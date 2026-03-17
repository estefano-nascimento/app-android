package br.com.xpinc.mobile.soma.sliders;

import android.widget.ImageView;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b3\b\u0086\b\u0018\u00002\u00020\u0001:\u0001EB\u0089\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0001\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u000f\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0006¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u0018J\u0010\u0010\u001a\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u0018J\u0010\u0010\u001b\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001cJ\u0012\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001fJ\u0012\u0010 \u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b \u0010\u0018J\u0010\u0010!\u001a\u00020\u000bHÆ\u0003¢\u0006\u0004\b!\u0010\"J\u0010\u0010#\u001a\u00020\rHÆ\u0003¢\u0006\u0004\b#\u0010$J\u0010\u0010%\u001a\u00020\u000fHÆ\u0003¢\u0006\u0004\b%\u0010&J\u0010\u0010'\u001a\u00020\u000fHÆ\u0003¢\u0006\u0004\b'\u0010&J\u0012\u0010(\u001a\u0004\u0018\u00010\u0012HÆ\u0003¢\u0006\u0004\b(\u0010)J\u0010\u0010*\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b*\u0010\u001cJ\u0098\u0001\u0010+\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0011\u001a\u00020\u000f2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\b\u0002\u0010\u0014\u001a\u00020\u0006HÆ\u0001¢\u0006\u0004\b+\u0010,J\u001a\u0010.\u001a\u00020\u000b2\b\u0010-\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b.\u0010/J\u0010\u00100\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b0\u0010\u001cJ\u0010\u00101\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b1\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u00102\u001a\u0004\b3\u0010\u0018R\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u00102\u001a\u0004\b4\u0010\u0018R\u001a\u0010\u0005\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u00102\u001a\u0004\b5\u0010\u0018R\u001a\u0010\u0007\u001a\u00020\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u00106\u001a\u0004\b7\u0010\u001cR\u001a\u0010\b\u001a\u00020\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u00106\u001a\u0004\b8\u0010\u001cR\u001c\u0010\t\u001a\u0004\u0018\u00010\u00018\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u00109\u001a\u0004\b:\u0010\u001fR\u001c\u0010\n\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\n\u00102\u001a\u0004\b;\u0010\u0018R\u001a\u0010\f\u001a\u00020\u000b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010<\u001a\u0004\b\f\u0010\"R\u001a\u0010\u000e\u001a\u00020\r8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010=\u001a\u0004\b>\u0010$R\u001a\u0010\u0010\u001a\u00020\u000f8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010?\u001a\u0004\b@\u0010&R\u001a\u0010\u0011\u001a\u00020\u000f8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010?\u001a\u0004\bA\u0010&R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010B\u001a\u0004\bC\u0010)R\u001a\u0010\u0014\u001a\u00020\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u00106\u001a\u0004\bD\u0010\u001c"}, d2 = {"Lbr/com/xpinc/mobile/soma/sliders/PresentationVO;", "", "", "analyticsScreenName", "title", "description", "", "image", "background", "buttonAction", "buttonText", "", "isButtonActionVisible", "Lbr/com/xpinc/mobile/soma/sliders/PresentationVO$ImagePosition;", "imagePosition", "Landroid/widget/ImageView$ScaleType;", "backgroundScaleType", "imageScaleType", "Lbr/com/xpinc/mobile/soma/sliders/MarginsVO;", "imageCustomMargins", "animationBackground", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IILjava/lang/Object;Ljava/lang/String;ZLbr/com/xpinc/mobile/soma/sliders/PresentationVO$ImagePosition;Landroid/widget/ImageView$ScaleType;Landroid/widget/ImageView$ScaleType;Lbr/com/xpinc/mobile/soma/sliders/MarginsVO;I)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "()I", "component5", "component6", "()Ljava/lang/Object;", "component7", "component8", "()Z", "component9", "()Lbr/com/xpinc/mobile/soma/sliders/PresentationVO$ImagePosition;", "component10", "()Landroid/widget/ImageView$ScaleType;", "component11", "component12", "()Lbr/com/xpinc/mobile/soma/sliders/MarginsVO;", "component13", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IILjava/lang/Object;Ljava/lang/String;ZLbr/com/xpinc/mobile/soma/sliders/PresentationVO$ImagePosition;Landroid/widget/ImageView$ScaleType;Landroid/widget/ImageView$ScaleType;Lbr/com/xpinc/mobile/soma/sliders/MarginsVO;I)Lbr/com/xpinc/mobile/soma/sliders/PresentationVO;", "other", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "Ljava/lang/String;", "getAnalyticsScreenName", "getTitle", "getDescription", "I", "getImage", "getBackground", "Ljava/lang/Object;", "getButtonAction", "getButtonText", "Z", "Lbr/com/xpinc/mobile/soma/sliders/PresentationVO$ImagePosition;", "getImagePosition", "Landroid/widget/ImageView$ScaleType;", "getBackgroundScaleType", "getImageScaleType", "Lbr/com/xpinc/mobile/soma/sliders/MarginsVO;", "getImageCustomMargins", "getAnimationBackground", "ImagePosition"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class PresentationVO {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessage;
    private final String analyticsScreenName;
    private final int animationBackground;
    private final int background;
    private final ImageView.ScaleType backgroundScaleType;
    private final Object buttonAction;
    private final String buttonText;
    private final String description;
    private final int image;
    private final MarginsVO imageCustomMargins;
    private final ImagePosition imagePosition;
    private final ImageView.ScaleType imageScaleType;
    private final boolean isButtonActionVisible;
    private final String title;

    public PresentationVO(String str, String str2, String str3, int i, int i2, Object obj, String str4, boolean z, ImagePosition imagePosition, ImageView.ScaleType scaleType, ImageView.ScaleType scaleType2, MarginsVO marginsVO, int i3) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        Intrinsics.checkNotNullParameter(imagePosition, "");
        Intrinsics.checkNotNullParameter(scaleType, "");
        Intrinsics.checkNotNullParameter(scaleType2, "");
        this.analyticsScreenName = str;
        this.title = str2;
        this.description = str3;
        this.image = i;
        this.background = i2;
        this.buttonAction = obj;
        this.buttonText = str4;
        this.isButtonActionVisible = z;
        this.imagePosition = imagePosition;
        this.backgroundScaleType = scaleType;
        this.imageScaleType = scaleType2;
        this.imageCustomMargins = marginsVO;
        this.animationBackground = i3;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ PresentationVO(String str, String str2, String str3, int i, int i2, Object obj, String str4, boolean z, ImagePosition imagePosition, ImageView.ScaleType scaleType, ImageView.ScaleType scaleType2, MarginsVO marginsVO, int i3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        ImageView.ScaleType scaleType3;
        ImageView.ScaleType scaleType4;
        MarginsVO marginsVO2;
        int i5 = (i4 & 8) != 0 ? 0 : i;
        int i6 = (i4 & 16) != 0 ? 0 : i2;
        Object obj2 = (i4 & 32) != 0 ? null : obj;
        String str5 = (i4 & 64) != 0 ? null : str4;
        boolean z2 = (i4 & 128) != 0 ? false : z;
        ImagePosition imagePosition2 = (i4 & 256) != 0 ? ImagePosition.ColorUtilsCompanion : imagePosition;
        if ((i4 & 512) != 0) {
            int i7 = IsEnabledMessage + 89;
            ColorUtilsCompanion = i7 % 128;
            if (i7 % 2 == 0) {
                ImageView.ScaleType scaleType5 = ImageView.ScaleType.FIT_CENTER;
                throw null;
            }
            scaleType3 = ImageView.ScaleType.FIT_CENTER;
        } else {
            scaleType3 = scaleType;
        }
        if ((i4 & 1024) != 0) {
            int i8 = IsEnabledMessage + 39;
            ColorUtilsCompanion = i8 % 128;
            if (i8 % 2 != 0) {
                int i9 = 2 % 2;
                scaleType4 = ImageView.ScaleType.FIT_CENTER;
            } else {
                ImageView.ScaleType scaleType6 = ImageView.ScaleType.FIT_CENTER;
                throw null;
            }
        } else {
            scaleType4 = scaleType2;
        }
        if ((i4 & 2048) != 0) {
            int i10 = 2 % 2;
            marginsVO2 = null;
        } else {
            marginsVO2 = marginsVO;
        }
        this(str, str2, str3, i5, i6, obj2, str5, z2, imagePosition2, scaleType3, scaleType4, marginsVO2, (i4 & 4096) != 0 ? 0 : i3);
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007"}, d2 = {"Lbr/com/xpinc/mobile/soma/sliders/PresentationVO$ImagePosition;", "", "<init>", "(Ljava/lang/String;I)V", "ColorUtilsCompanion", "ColorUtils", "IsEnabledMessageCompanion", "IsEnabledMessage"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class ImagePosition {
        private static final /* synthetic */ EnumEntries FlutterError;
        private static int Messages_gKt = 0;
        private static int ToggleMessage = 1;
        private static int ToggleMessageCompanion = 1;
        private static int WakelockPlusApi;
        private static final /* synthetic */ ImagePosition[] WakelockPlusApiCompanion;
        public static final ImagePosition ColorUtilsCompanion = new ImagePosition("CENTER", 0);
        public static final ImagePosition ColorUtils = new ImagePosition("BOTTOM", 1);
        public static final ImagePosition IsEnabledMessageCompanion = new ImagePosition("BOTTOM_PARENT", 2);
        public static final ImagePosition IsEnabledMessage = new ImagePosition("CENTER_NO_MARGIN", 3);

        static {
            ImagePosition[] imagePositionArrColorUtils = ColorUtils();
            WakelockPlusApiCompanion = imagePositionArrColorUtils;
            FlutterError = EnumEntriesKt.enumEntries(imagePositionArrColorUtils);
            int i = Messages_gKt + 65;
            ToggleMessageCompanion = i % 128;
            int i2 = i % 2;
        }

        private ImagePosition(String str, int i) {
        }

        public static ImagePosition valueOf(String str) {
            int i = 2 % 2;
            int i2 = ToggleMessage + 23;
            WakelockPlusApi = i2 % 128;
            int i3 = i2 % 2;
            ImagePosition imagePosition = (ImagePosition) Enum.valueOf(ImagePosition.class, str);
            int i4 = WakelockPlusApi + 47;
            ToggleMessage = i4 % 128;
            int i5 = i4 % 2;
            return imagePosition;
        }

        public static ImagePosition[] values() {
            int i = 2 % 2;
            int i2 = ToggleMessage + 23;
            WakelockPlusApi = i2 % 128;
            int i3 = i2 % 2;
            ImagePosition[] imagePositionArr = (ImagePosition[]) WakelockPlusApiCompanion.clone();
            int i4 = WakelockPlusApi + 47;
            ToggleMessage = i4 % 128;
            int i5 = i4 % 2;
            return imagePositionArr;
        }

        private static final /* synthetic */ ImagePosition[] ColorUtils() {
            int i = 2 % 2;
            int i2 = WakelockPlusApi + 41;
            int i3 = i2 % 128;
            ToggleMessage = i3;
            int i4 = i2 % 2;
            ImagePosition[] imagePositionArr = {ColorUtilsCompanion, ColorUtils, IsEnabledMessageCompanion, IsEnabledMessage};
            int i5 = i3 + 77;
            WakelockPlusApi = i5 % 128;
            if (i5 % 2 != 0) {
                int i6 = 73 / 0;
            }
            return imagePositionArr;
        }
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.analyticsScreenName;
        String str2 = this.title;
        String str3 = this.description;
        int i2 = this.image;
        int i3 = this.background;
        Object obj = this.buttonAction;
        String str4 = this.buttonText;
        boolean z = this.isButtonActionVisible;
        ImagePosition imagePosition = this.imagePosition;
        ImageView.ScaleType scaleType = this.backgroundScaleType;
        ImageView.ScaleType scaleType2 = this.imageScaleType;
        MarginsVO marginsVO = this.imageCustomMargins;
        int i4 = this.animationBackground;
        StringBuilder sb = new StringBuilder("PresentationVO(analyticsScreenName=");
        sb.append(str);
        sb.append(", title=");
        sb.append(str2);
        sb.append(", description=");
        sb.append(str3);
        sb.append(", image=");
        sb.append(i2);
        sb.append(", background=");
        sb.append(i3);
        sb.append(", buttonAction=");
        sb.append(obj);
        sb.append(", buttonText=");
        sb.append(str4);
        sb.append(", isButtonActionVisible=");
        sb.append(z);
        sb.append(", imagePosition=");
        sb.append(imagePosition);
        sb.append(", backgroundScaleType=");
        sb.append(scaleType);
        sb.append(", imageScaleType=");
        sb.append(scaleType2);
        sb.append(", imageCustomMargins=");
        sb.append(marginsVO);
        sb.append(", animationBackground=");
        sb.append(i4);
        sb.append(")");
        String string = sb.toString();
        int i5 = IsEnabledMessage + 43;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return string;
    }

    public final boolean isButtonActionVisible() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 37;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        boolean z = this.isButtonActionVisible;
        int i5 = i2 + 51;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 76 / 0;
        }
        return z;
    }

    public final int hashCode() {
        int iHashCode;
        int iHashCode2;
        int i = 2 % 2;
        int iHashCode3 = this.analyticsScreenName.hashCode();
        int iHashCode4 = this.title.hashCode();
        int iHashCode5 = this.description.hashCode();
        int i2 = this.image;
        int i3 = this.background;
        Object obj = this.buttonAction;
        int iHashCode6 = 0;
        if (obj == null) {
            int i4 = ColorUtilsCompanion + 97;
            IsEnabledMessage = i4 % 128;
            iHashCode = i4 % 2 != 0 ? 1 : 0;
        } else {
            iHashCode = obj.hashCode();
        }
        String str = this.buttonText;
        if (str == null) {
            int i5 = IsEnabledMessage + 123;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            iHashCode2 = 0;
        } else {
            iHashCode2 = str.hashCode();
        }
        int iM = UByte$$ExternalSyntheticBackport0.m(this.isButtonActionVisible);
        int iHashCode7 = this.imagePosition.hashCode();
        int iHashCode8 = this.backgroundScaleType.hashCode();
        int iHashCode9 = this.imageScaleType.hashCode();
        MarginsVO marginsVO = this.imageCustomMargins;
        if (marginsVO != null) {
            int i7 = IsEnabledMessage + 5;
            ColorUtilsCompanion = i7 % 128;
            int i8 = i7 % 2;
            iHashCode6 = marginsVO.hashCode();
        }
        return (((((((((((((((((((((((iHashCode3 * 31) + iHashCode4) * 31) + iHashCode5) * 31) + i2) * 31) + i3) * 31) + iHashCode) * 31) + iHashCode2) * 31) + iM) * 31) + iHashCode7) * 31) + iHashCode8) * 31) + iHashCode9) * 31) + iHashCode6) * 31) + this.animationBackground;
    }

    public final String getTitle() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 105;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.title;
        int i5 = i3 + 13;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final ImageView.ScaleType getImageScaleType() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 65;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.imageScaleType;
        }
        throw null;
    }

    public final ImagePosition getImagePosition() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 15;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        ImagePosition imagePosition = this.imagePosition;
        int i5 = i2 + 107;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return imagePosition;
    }

    public final MarginsVO getImageCustomMargins() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 53;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        MarginsVO marginsVO = this.imageCustomMargins;
        int i5 = i3 + 75;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return marginsVO;
    }

    public final int getImage() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 61;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        int i4 = this.image;
        if (i3 == 0) {
            int i5 = 61 / 0;
        }
        return i4;
    }

    public final String getDescription() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 77;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.description;
        int i5 = i2 + 123;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getButtonText() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 69;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.buttonText;
        int i4 = i2 + 95;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final Object getButtonAction() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 3;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        Object obj = this.buttonAction;
        int i4 = i3 + 103;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return obj;
    }

    public final ImageView.ScaleType getBackgroundScaleType() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 7;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.backgroundScaleType;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int getBackground() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 49;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        int i4 = this.background;
        int i5 = i3 + 77;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return i4;
    }

    public final int getAnimationBackground() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 123;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.animationBackground;
        int i6 = i2 + 1;
        IsEnabledMessage = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    public final String getAnalyticsScreenName() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 29;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.analyticsScreenName;
        int i5 = i3 + 5;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof PresentationVO)) {
            int i2 = ColorUtilsCompanion + 11;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 != 0) {
                int i3 = 45 / 0;
            }
            return false;
        }
        PresentationVO presentationVO = (PresentationVO) other;
        if (!Intrinsics.areEqual(this.analyticsScreenName, presentationVO.analyticsScreenName) || !Intrinsics.areEqual(this.title, presentationVO.title)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.description, presentationVO.description)) {
            int i4 = ColorUtilsCompanion + 11;
            IsEnabledMessage = i4 % 128;
            return i4 % 2 != 0;
        }
        if (this.image != presentationVO.image) {
            return false;
        }
        if (this.background != presentationVO.background) {
            int i5 = IsEnabledMessage + 35;
            ColorUtilsCompanion = i5 % 128;
            if (i5 % 2 == 0) {
                int i6 = 68 / 0;
            }
            return false;
        }
        if (!Intrinsics.areEqual(this.buttonAction, presentationVO.buttonAction)) {
            int i7 = ColorUtilsCompanion + 109;
            IsEnabledMessage = i7 % 128;
            int i8 = i7 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.buttonText, presentationVO.buttonText)) {
            int i9 = IsEnabledMessage + 83;
            ColorUtilsCompanion = i9 % 128;
            int i10 = i9 % 2;
            return false;
        }
        if (this.isButtonActionVisible == presentationVO.isButtonActionVisible) {
            return this.imagePosition == presentationVO.imagePosition && this.backgroundScaleType == presentationVO.backgroundScaleType && this.imageScaleType == presentationVO.imageScaleType && Intrinsics.areEqual(this.imageCustomMargins, presentationVO.imageCustomMargins) && this.animationBackground == presentationVO.animationBackground;
        }
        int i11 = IsEnabledMessage + 15;
        ColorUtilsCompanion = i11 % 128;
        int i12 = i11 % 2;
        return false;
    }

    public final PresentationVO copy(String analyticsScreenName, String title, String description, int image, int background, Object buttonAction, String buttonText, boolean isButtonActionVisible, ImagePosition imagePosition, ImageView.ScaleType backgroundScaleType, ImageView.ScaleType imageScaleType, MarginsVO imageCustomMargins, int animationBackground) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(analyticsScreenName, "");
        Intrinsics.checkNotNullParameter(title, "");
        Intrinsics.checkNotNullParameter(description, "");
        Intrinsics.checkNotNullParameter(imagePosition, "");
        Intrinsics.checkNotNullParameter(backgroundScaleType, "");
        Intrinsics.checkNotNullParameter(imageScaleType, "");
        PresentationVO presentationVO = new PresentationVO(analyticsScreenName, title, description, image, background, buttonAction, buttonText, isButtonActionVisible, imagePosition, backgroundScaleType, imageScaleType, imageCustomMargins, animationBackground);
        int i2 = IsEnabledMessage + 69;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return presentationVO;
        }
        throw null;
    }

    public final ImagePosition component9() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 69;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        ImagePosition imagePosition = this.imagePosition;
        int i5 = i3 + 51;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return imagePosition;
    }

    public final boolean component8() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 7;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        boolean z = this.isButtonActionVisible;
        int i4 = i3 + 113;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return z;
    }

    public final String component7() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 69;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.buttonText;
        int i4 = i3 + 5;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 32 / 0;
        }
        return str;
    }

    public final Object component6() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 69;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        Object obj = this.buttonAction;
        int i4 = i3 + 103;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 7 / 0;
        }
        return obj;
    }

    public final int component5() {
        int i;
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage;
        int i4 = i3 + 101;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            i = this.background;
            int i5 = 58 / 0;
        } else {
            i = this.background;
        }
        int i6 = i3 + 99;
        ColorUtilsCompanion = i6 % 128;
        if (i6 % 2 == 0) {
            int i7 = 38 / 0;
        }
        return i;
    }

    public final int component4() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 51;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        int i4 = this.image;
        if (i3 != 0) {
            int i5 = 96 / 0;
        }
        return i4;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 41;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.description;
        int i5 = i3 + 53;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 83 / 0;
        }
        return str;
    }

    public final String component2() {
        String str;
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 91;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            str = this.title;
            int i4 = 42 / 0;
        } else {
            str = this.title;
        }
        int i5 = i2 + 65;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final int component13() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 35;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        int i4 = this.animationBackground;
        int i5 = i3 + 55;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 36 / 0;
        }
        return i4;
    }

    public final MarginsVO component12() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 85;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        MarginsVO marginsVO = this.imageCustomMargins;
        int i5 = i2 + 15;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return marginsVO;
    }

    public final ImageView.ScaleType component11() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 49;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return this.imageScaleType;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final ImageView.ScaleType component10() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 15;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.backgroundScaleType;
        }
        throw null;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 111;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.analyticsScreenName;
        int i5 = i2 + 59;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ PresentationVO copy$default(PresentationVO presentationVO, String str, String str2, String str3, int i, int i2, Object obj, String str4, boolean z, ImagePosition imagePosition, ImageView.ScaleType scaleType, ImageView.ScaleType scaleType2, MarginsVO marginsVO, int i3, int i4, Object obj2) {
        Object obj3;
        String str5;
        ImageView.ScaleType scaleType3;
        MarginsVO marginsVO2;
        int i5 = 2 % 2;
        String str6 = (i4 & 1) != 0 ? presentationVO.analyticsScreenName : str;
        String str7 = (i4 & 2) != 0 ? presentationVO.title : str2;
        String str8 = (i4 & 4) != 0 ? presentationVO.description : str3;
        int i6 = (i4 & 8) != 0 ? presentationVO.image : i;
        int i7 = (i4 & 16) != 0 ? presentationVO.background : i2;
        if ((i4 & 32) != 0) {
            int i8 = ColorUtilsCompanion + 1;
            IsEnabledMessage = i8 % 128;
            if (i8 % 2 != 0) {
                obj3 = presentationVO.buttonAction;
                int i9 = 14 / 0;
            } else {
                obj3 = presentationVO.buttonAction;
            }
        } else {
            obj3 = obj;
        }
        if ((i4 & 64) != 0) {
            int i10 = ColorUtilsCompanion + 25;
            IsEnabledMessage = i10 % 128;
            int i11 = i10 % 2;
            str5 = presentationVO.buttonText;
        } else {
            str5 = str4;
        }
        boolean z2 = (i4 & 128) != 0 ? presentationVO.isButtonActionVisible : z;
        ImagePosition imagePosition2 = (i4 & 256) != 0 ? presentationVO.imagePosition : imagePosition;
        if ((i4 & 512) != 0) {
            int i12 = ColorUtilsCompanion + 81;
            IsEnabledMessage = i12 % 128;
            if (i12 % 2 != 0) {
                ImageView.ScaleType scaleType4 = presentationVO.backgroundScaleType;
                Object obj4 = null;
                obj4.hashCode();
                throw null;
            }
            scaleType3 = presentationVO.backgroundScaleType;
        } else {
            scaleType3 = scaleType;
        }
        ImageView.ScaleType scaleType5 = (i4 & 1024) != 0 ? presentationVO.imageScaleType : scaleType2;
        if ((i4 & 2048) != 0) {
            marginsVO2 = presentationVO.imageCustomMargins;
            int i13 = IsEnabledMessage + 93;
            ColorUtilsCompanion = i13 % 128;
            int i14 = i13 % 2;
        } else {
            marginsVO2 = marginsVO;
        }
        return presentationVO.copy(str6, str7, str8, i6, i7, obj3, str5, z2, imagePosition2, scaleType3, scaleType5, marginsVO2, (i4 & 4096) != 0 ? presentationVO.animationBackground : i3);
    }
}

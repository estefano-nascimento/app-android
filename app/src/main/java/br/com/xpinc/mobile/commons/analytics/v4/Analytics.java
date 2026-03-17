package br.com.xpinc.mobile.commons.analytics.v4;

import android.app.Activity;
import androidx.fragment.app.Fragment;
import br.com.xpinc.mobile.commons.analytics.v4.builders.CustomAnalyticsEventBuilder;
import br.com.xpinc.mobile.commons.analytics.v4.builders.ErrorAnalyticsEventBuilder;
import br.com.xpinc.mobile.commons.analytics.v4.builders.LoginAnalyticsEventBuilder;
import br.com.xpinc.mobile.commons.analytics.v4.builders.ScreenViewAnalyticsEventBuilder;
import br.com.xpinc.mobile.commons.analytics.v4.builders.SelectContentAnalyticsEventBuilder;
import br.com.xpinc.mobile.commons.analytics.v4.builders.base.AnalyticsEventBuilder;
import br.com.xpinc.mobile.commons.analytics.v4.builders.ecommerce.BeginCheckoutAnalyticsEventBuilder;
import br.com.xpinc.mobile.commons.analytics.v4.builders.ecommerce.ItemAnalyticsEventBuilder;
import br.com.xpinc.mobile.commons.analytics.v4.builders.ecommerce.OperationPerformedAnalyticsEventBuilder;
import br.com.xpinc.mobile.commons.analytics.v4.builders.ecommerce.ProductCartAnalyticsEventBuilder;
import br.com.xpinc.mobile.commons.analytics.v4.builders.ecommerce.PromotionAnalyticsEventBuilder;
import com.dynatrace.android.agent.Global;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001:\u0001-J#\u0010\u0005\u001a\u00020\u00032\u0012\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u0002\"\u00020\u0003H&¢\u0006\u0004\b\u0005\u0010\u0006J#\u0010\u0007\u001a\u00020\u00032\u0012\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u0002\"\u00020\u0003H&¢\u0006\u0004\b\u0007\u0010\u0006J(\u0010\r\u001a\u00020\f2\u0017\u0010\u0004\u001a\u0013\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b¢\u0006\u0002\b\u000bH&¢\u0006\u0004\b\r\u0010\u000eJ(\u0010\u0010\u001a\u00020\f2\u0017\u0010\u0004\u001a\u0013\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\n0\b¢\u0006\u0002\b\u000bH&¢\u0006\u0004\b\u0010\u0010\u000eJ(\u0010\u0007\u001a\u00020\f2\u0017\u0010\u0004\u001a\u0013\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\n0\b¢\u0006\u0002\b\u000bH&¢\u0006\u0004\b\u0007\u0010\u000eJ(\u0010\u0013\u001a\u00020\f2\u0017\u0010\u0004\u001a\u0013\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\n0\b¢\u0006\u0002\b\u000bH&¢\u0006\u0004\b\u0013\u0010\u000eJ(\u0010\u0015\u001a\u00020\f2\u0017\u0010\u0004\u001a\u0013\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\n0\b¢\u0006\u0002\b\u000bH&¢\u0006\u0004\b\u0015\u0010\u000eJ(\u0010\u0016\u001a\u00020\f2\u0017\u0010\u0004\u001a\u0013\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\n0\b¢\u0006\u0002\b\u000bH&¢\u0006\u0004\b\u0016\u0010\u000eJ(\u0010\u0017\u001a\u00020\f2\u0017\u0010\u0004\u001a\u0013\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\n0\b¢\u0006\u0002\b\u000bH&¢\u0006\u0004\b\u0017\u0010\u000eJ(\u0010\u0005\u001a\u00020\f2\u0017\u0010\u0004\u001a\u0013\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\n0\b¢\u0006\u0002\b\u000bH&¢\u0006\u0004\b\u0005\u0010\u000eJ(\u0010\u0019\u001a\u00020\f2\u0017\u0010\u0004\u001a\u0013\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\n0\b¢\u0006\u0002\b\u000bH&¢\u0006\u0004\b\u0019\u0010\u000eJ(\u0010\u001b\u001a\u00020\f2\u0017\u0010\u0004\u001a\u0013\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\n0\b¢\u0006\u0002\b\u000bH&¢\u0006\u0004\b\u001b\u0010\u000eJ(\u0010\u001d\u001a\u00020\f2\u0017\u0010\u0004\u001a\u0013\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\n0\b¢\u0006\u0002\b\u000bH&¢\u0006\u0004\b\u001d\u0010\u000eJ(\u0010\u001e\u001a\u00020\f2\u0017\u0010\u0004\u001a\u0013\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\n0\b¢\u0006\u0002\b\u000bH&¢\u0006\u0004\b\u001e\u0010\u000eJ(\u0010 \u001a\u00020\f2\u0017\u0010\u0004\u001a\u0013\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\n0\b¢\u0006\u0002\b\u000bH&¢\u0006\u0004\b \u0010\u000eJ(\u0010!\u001a\u00020\f2\u0017\u0010\u0004\u001a\u0013\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\n0\b¢\u0006\u0002\b\u000bH&¢\u0006\u0004\b!\u0010\u000eJ0\u0010\u0005\u001a\u00020\f2\u0006\u0010\u0004\u001a\u00020\u00032\u0017\u0010#\u001a\u0013\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020\n0\b¢\u0006\u0002\b\u000bH&¢\u0006\u0004\b\u0005\u0010$JO\u0010\u001e\u001a\u00020\f2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010#\u001a\u00020\u00032.\u0010&\u001a\u0018\u0012\u0014\b\u0001\u0012\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00010%0\u0002\"\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00010%H&¢\u0006\u0004\b\u001e\u0010'J)\u0010\u0005\u001a\u00020\f2\u0006\u0010\u0004\u001a\u00020(2\u0006\u0010#\u001a\u00020\u00032\b\u0010&\u001a\u0004\u0018\u00010\u0003H&¢\u0006\u0004\b\u0005\u0010)J)\u0010\u0007\u001a\u00020\f2\u0006\u0010\u0004\u001a\u00020*2\u0006\u0010#\u001a\u00020\u00032\b\u0010&\u001a\u0004\u0018\u00010\u0003H&¢\u0006\u0004\b\u0007\u0010+J)\u0010\u0007\u001a\u00020\f2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010#\u001a\u00020\u00032\b\u0010&\u001a\u0004\u0018\u00010\u0003H&¢\u0006\u0004\b\u0007\u0010,"}, d2 = {"Lbr/com/xpinc/mobile/commons/analytics/v4/Analytics;", "", "", "", "p0", "IsEnabledMessage", "([Ljava/lang/String;)Ljava/lang/String;", "ColorUtils", "Lkotlin/Function1;", "Lbr/com/xpinc/mobile/commons/analytics/v4/builders/ScreenViewAnalyticsEventBuilder;", "Lbr/com/xpinc/mobile/commons/analytics/v4/builders/base/AnalyticsEventBuilder;", "Lkotlin/ExtensionFunctionType;", "", "WakelockPlusApiCompanionExternalSyntheticLambda1", "(Lkotlin/jvm/functions/Function1;)Z", "Lbr/com/xpinc/mobile/commons/analytics/v4/builders/SelectContentAnalyticsEventBuilder;", "ToggleMessage", "Lbr/com/xpinc/mobile/commons/analytics/v4/builders/LoginAnalyticsEventBuilder;", "Lbr/com/xpinc/mobile/commons/analytics/v4/builders/ErrorAnalyticsEventBuilder;", "IsEnabledMessageCompanion", "Lbr/com/xpinc/mobile/commons/analytics/v4/builders/ecommerce/ItemAnalyticsEventBuilder;", "WakelockPlusApiCompanionExternalSyntheticLambda0", "ToggleMessageCompanion", "ArtificialStackFrames", "Lbr/com/xpinc/mobile/commons/analytics/v4/builders/ecommerce/ProductCartAnalyticsEventBuilder;", "Messages_gKt", "Lbr/com/xpinc/mobile/commons/analytics/v4/builders/ecommerce/BeginCheckoutAnalyticsEventBuilder;", "FlutterError", "Lbr/com/xpinc/mobile/commons/analytics/v4/builders/ecommerce/OperationPerformedAnalyticsEventBuilder;", "WakelockPlusApi", "ColorUtilsCompanion", "Lbr/com/xpinc/mobile/commons/analytics/v4/builders/ecommerce/PromotionAnalyticsEventBuilder;", "WakelockPlusApiCodec", "WakelockPlusApiCompanion", "Lbr/com/xpinc/mobile/commons/analytics/v4/builders/CustomAnalyticsEventBuilder;", "p1", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)Z", "Lkotlin/Pair;", "p2", "(Ljava/lang/String;Ljava/lang/String;[Lkotlin/Pair;)Z", "Landroid/app/Activity;", "(Landroid/app/Activity;Ljava/lang/String;Ljava/lang/String;)Z", "Landroidx/fragment/app/Fragment;", "(Landroidx/fragment/app/Fragment;Ljava/lang/String;Ljava/lang/String;)Z", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Z", "TagPattern"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface Analytics {
    boolean ArtificialStackFrames(Function1<? super ItemAnalyticsEventBuilder, ? extends AnalyticsEventBuilder> p0);

    String ColorUtils(String... p0);

    boolean ColorUtils(Fragment p0, String p1, String p2);

    boolean ColorUtils(String p0, String p1, String p2);

    boolean ColorUtils(Function1<? super LoginAnalyticsEventBuilder, ? extends AnalyticsEventBuilder> p0);

    boolean ColorUtilsCompanion(String p0, String p1, Pair<String, ? extends Object>... p2);

    boolean ColorUtilsCompanion(Function1<? super OperationPerformedAnalyticsEventBuilder, ? extends AnalyticsEventBuilder> p0);

    boolean FlutterError(Function1<? super BeginCheckoutAnalyticsEventBuilder, ? extends AnalyticsEventBuilder> p0);

    String IsEnabledMessage(String... p0);

    boolean IsEnabledMessage(Activity p0, String p1, String p2);

    boolean IsEnabledMessage(String p0, Function1<? super CustomAnalyticsEventBuilder, ? extends AnalyticsEventBuilder> p1);

    boolean IsEnabledMessage(Function1<? super ProductCartAnalyticsEventBuilder, ? extends AnalyticsEventBuilder> p0);

    boolean IsEnabledMessageCompanion(Function1<? super ErrorAnalyticsEventBuilder, ? extends AnalyticsEventBuilder> p0);

    boolean Messages_gKt(Function1<? super ProductCartAnalyticsEventBuilder, ? extends AnalyticsEventBuilder> p0);

    boolean ToggleMessage(Function1<? super SelectContentAnalyticsEventBuilder, ? extends AnalyticsEventBuilder> p0);

    boolean ToggleMessageCompanion(Function1<? super ItemAnalyticsEventBuilder, ? extends AnalyticsEventBuilder> p0);

    boolean WakelockPlusApi(Function1<? super OperationPerformedAnalyticsEventBuilder, ? extends AnalyticsEventBuilder> p0);

    boolean WakelockPlusApiCodec(Function1<? super PromotionAnalyticsEventBuilder, ? extends AnalyticsEventBuilder> p0);

    boolean WakelockPlusApiCompanion(Function1<? super PromotionAnalyticsEventBuilder, ? extends AnalyticsEventBuilder> p0);

    boolean WakelockPlusApiCompanionExternalSyntheticLambda0(Function1<? super ItemAnalyticsEventBuilder, ? extends AnalyticsEventBuilder> p0);

    boolean WakelockPlusApiCompanionExternalSyntheticLambda1(Function1<? super ScreenViewAnalyticsEventBuilder, ? extends AnalyticsEventBuilder> p0);

    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\n\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\bj\u0002\b\u000b"}, d2 = {"Lbr/com/xpinc/mobile/commons/analytics/v4/Analytics$TagPattern;", "", "", "p0", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "ColorUtils", "Ljava/lang/String;", "IsEnabledMessageCompanion", "()Ljava/lang/String;", "ColorUtilsCompanion", "FlutterError"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class TagPattern extends Enum<TagPattern> {
        private static final /* synthetic */ TagPattern[] ColorUtilsCompanion;
        private static final /* synthetic */ EnumEntries IsEnabledMessage;
        private static int ToggleMessage = 0;
        private static int ToggleMessageCompanion = 0;
        private static int WakelockPlusApi = 1;
        private static int WakelockPlusApiCompanion = 1;

        /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
        private final String ColorUtilsCompanion;
        public static final TagPattern IsEnabledMessageCompanion = new TagPattern("SCREEN_NAME", 0, " - ");
        public static final TagPattern FlutterError = new TagPattern("TAG_NAME", 1, Global.UNDERSCORE);

        private TagPattern(String str, int i, String str2) {
            super(str, i);
            this.ColorUtilsCompanion = str2;
        }

        static {
            TagPattern[] tagPatternArrColorUtils = ColorUtils();
            ColorUtilsCompanion = tagPatternArrColorUtils;
            IsEnabledMessage = EnumEntriesKt.enumEntries(tagPatternArrColorUtils);
            int i = WakelockPlusApi + 19;
            ToggleMessageCompanion = i % 128;
            int i2 = i % 2;
        }

        public static TagPattern valueOf(String str) {
            TagPattern tagPattern;
            int i = 2 % 2;
            int i2 = WakelockPlusApiCompanion + 31;
            ToggleMessage = i2 % 128;
            if (i2 % 2 != 0) {
                tagPattern = (TagPattern) Enum.valueOf(TagPattern.class, str);
                int i3 = 27 / 0;
            } else {
                tagPattern = (TagPattern) Enum.valueOf(TagPattern.class, str);
            }
            int i4 = ToggleMessage + 29;
            WakelockPlusApiCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                return tagPattern;
            }
            throw null;
        }

        public static TagPattern[] values() {
            int i = 2 % 2;
            int i2 = WakelockPlusApiCompanion + 23;
            ToggleMessage = i2 % 128;
            if (i2 % 2 == 0) {
                return (TagPattern[]) ColorUtilsCompanion.clone();
            }
            int i3 = 39 / 0;
            return (TagPattern[]) ColorUtilsCompanion.clone();
        }

        public final String IsEnabledMessageCompanion() {
            int i = 2 % 2;
            int i2 = WakelockPlusApiCompanion + 89;
            ToggleMessage = i2 % 128;
            if (i2 % 2 == 0) {
                return this.ColorUtilsCompanion;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        private static final /* synthetic */ TagPattern[] ColorUtils() {
            int i = 2 % 2;
            int i2 = ToggleMessage + 7;
            int i3 = i2 % 128;
            WakelockPlusApiCompanion = i3;
            int i4 = i2 % 2;
            TagPattern[] tagPatternArr = {IsEnabledMessageCompanion, FlutterError};
            int i5 = i3 + 31;
            ToggleMessage = i5 % 128;
            int i6 = i5 % 2;
            return tagPatternArr;
        }
    }
}

package androidx.compose.material3;

import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.material3.ListItemType;
import androidx.compose.material3.tokens.ListTokens;
import androidx.compose.material3.tokens.TypographyKeyTokens;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SkippableUpdater;
import androidx.compose.runtime.Updater;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.AlignmentLineKt;
import androidx.compose.ui.layout.IntrinsicMeasureScope;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.MultiContentMeasurePolicy;
import androidx.compose.ui.layout.MultiContentMeasurePolicyKt;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.ConstraintsKt;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.LayoutDirection;
import com.adobe.marketing.mobile.internal.CoreConstants;
import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\u001a©\u0001\u0010\u0016\u001a\u00020\u00172\u0011\u0010\u0018\u001a\r\u0012\u0004\u0012\u00020\u00170\u0019¢\u0006\u0002\b\u001a2\b\b\u0002\u0010\u001b\u001a\u00020\u001c2\u0015\b\u0002\u0010\u001d\u001a\u000f\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u0019¢\u0006\u0002\b\u001a2\u0015\b\u0002\u0010\u001e\u001a\u000f\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u0019¢\u0006\u0002\b\u001a2\u0015\b\u0002\u0010\u001f\u001a\u000f\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u0019¢\u0006\u0002\b\u001a2\u0015\b\u0002\u0010 \u001a\u000f\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u0019¢\u0006\u0002\b\u001a2\b\b\u0002\u0010!\u001a\u00020\"2\b\b\u0002\u0010#\u001a\u00020\u00012\b\b\u0002\u0010$\u001a\u00020\u0001H\u0007ø\u0001\u0000¢\u0006\u0004\b%\u0010&\u001at\u0010'\u001a\u00020\u00172\u0013\u0010(\u001a\u000f\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u0019¢\u0006\u0002\b\u001a2\u0013\u0010)\u001a\u000f\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u0019¢\u0006\u0002\b\u001a2\u0011\u0010*\u001a\r\u0012\u0004\u0012\u00020\u00170\u0019¢\u0006\u0002\b\u001a2\u0013\u0010+\u001a\u000f\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u0019¢\u0006\u0002\b\u001a2\u0013\u0010,\u001a\u000f\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u0019¢\u0006\u0002\b\u001aH\u0003¢\u0006\u0002\u0010-\u001a5\u0010.\u001a\u00020\u00172\u0006\u0010/\u001a\u0002002\u0006\u00101\u001a\u0002022\u0011\u00103\u001a\r\u0012\u0004\u0012\u00020\u00170\u0019¢\u0006\u0002\b\u001aH\u0003ø\u0001\u0000¢\u0006\u0004\b4\u00105\u001a`\u00106\u001a\u000207*\u0002082\b\u00109\u001a\u0004\u0018\u00010:2\b\u0010;\u001a\u0004\u0018\u00010:2\b\u0010<\u001a\u0004\u0018\u00010:2\b\u0010=\u001a\u0004\u0018\u00010:2\b\u0010>\u001a\u0004\u0018\u00010:2\u0006\u0010?\u001a\u00020@2\u0006\u0010A\u001a\u00020B2\u0006\u0010C\u001a\u00020DH\u0002ø\u0001\u0000¢\u0006\u0004\bE\u0010F\u001a`\u0010G\u001a\u000207*\u0002082\b\u00109\u001a\u0004\u0018\u00010:2\b\u0010;\u001a\u0004\u0018\u00010:2\b\u0010<\u001a\u0004\u0018\u00010:2\b\u0010=\u001a\u0004\u0018\u00010:2\b\u0010>\u001a\u0004\u0018\u00010:2\u0006\u0010H\u001a\u00020I2\u0006\u0010A\u001a\u00020B2\u0006\u0010C\u001a\u00020DH\u0002ø\u0001\u0000¢\u0006\u0004\bJ\u0010K\u001af\u0010L\u001a\u00020M*\u0002082\u0006\u0010N\u001a\u0002072\u0006\u0010O\u001a\u0002072\b\u00109\u001a\u0004\u0018\u00010:2\b\u0010;\u001a\u0004\u0018\u00010:2\b\u0010<\u001a\u0004\u0018\u00010:2\b\u0010=\u001a\u0004\u0018\u00010:2\b\u0010>\u001a\u0004\u0018\u00010:2\u0006\u0010P\u001a\u00020Q2\u0006\u0010H\u001a\u00020I2\u0006\u0010A\u001a\u00020BH\u0002\"\u001e\u0010\u0000\u001a\u00020\u00018\u0000X\u0081\u0004¢\u0006\u0010\n\u0002\u0010\u0006\u0012\u0004\b\u0002\u0010\u0003\u001a\u0004\b\u0004\u0010\u0005\"\u001e\u0010\u0007\u001a\u00020\u00018\u0000X\u0081\u0004¢\u0006\u0010\n\u0002\u0010\u0006\u0012\u0004\b\b\u0010\u0003\u001a\u0004\b\t\u0010\u0005\"\u001e\u0010\n\u001a\u00020\u00018\u0000X\u0081\u0004¢\u0006\u0010\n\u0002\u0010\u0006\u0012\u0004\b\u000b\u0010\u0003\u001a\u0004\b\f\u0010\u0005\"\u001e\u0010\r\u001a\u00020\u00018\u0000X\u0081\u0004¢\u0006\u0010\n\u0002\u0010\u0006\u0012\u0004\b\u000e\u0010\u0003\u001a\u0004\b\u000f\u0010\u0005\"\u001e\u0010\u0010\u001a\u00020\u00018\u0000X\u0081\u0004¢\u0006\u0010\n\u0002\u0010\u0006\u0012\u0004\b\u0011\u0010\u0003\u001a\u0004\b\u0012\u0010\u0005\"\u001e\u0010\u0013\u001a\u00020\u00018\u0000X\u0081\u0004¢\u0006\u0010\n\u0002\u0010\u0006\u0012\u0004\b\u0014\u0010\u0003\u001a\u0004\b\u0015\u0010\u0005\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006R"}, d2 = {"LeadingContentEndPadding", "Landroidx/compose/ui/unit/Dp;", "getLeadingContentEndPadding$annotations", "()V", "getLeadingContentEndPadding", "()F", CoreConstants.Wrapper.Type.FLUTTER, "ListItemEndPadding", "getListItemEndPadding$annotations", "getListItemEndPadding", "ListItemStartPadding", "getListItemStartPadding$annotations", "getListItemStartPadding", "ListItemThreeLineVerticalPadding", "getListItemThreeLineVerticalPadding$annotations", "getListItemThreeLineVerticalPadding", "ListItemVerticalPadding", "getListItemVerticalPadding$annotations", "getListItemVerticalPadding", "TrailingContentStartPadding", "getTrailingContentStartPadding$annotations", "getTrailingContentStartPadding", "ListItem", "", "headlineContent", "Lkotlin/Function0;", "Landroidx/compose/runtime/Composable;", "modifier", "Landroidx/compose/ui/Modifier;", "overlineContent", "supportingContent", "leadingContent", "trailingContent", "colors", "Landroidx/compose/material3/ListItemColors;", "tonalElevation", "shadowElevation", "ListItem-HXNGIdc", "(Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/material3/ListItemColors;FFLandroidx/compose/runtime/Composer;II)V", "ListItemLayout", "leading", "trailing", "headline", "overline", "supporting", "(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "ProvideTextStyleFromToken", TtmlNode.ATTR_TTS_COLOR, "Landroidx/compose/ui/graphics/Color;", "textToken", "Landroidx/compose/material3/tokens/TypographyKeyTokens;", "content", "ProvideTextStyleFromToken-3J-VO9M", "(JLandroidx/compose/material3/tokens/TypographyKeyTokens;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "calculateHeight", "", "Landroidx/compose/ui/layout/MeasureScope;", "leadingPlaceable", "Landroidx/compose/ui/layout/Placeable;", "trailingPlaceable", "headlinePlaceable", "overlinePlaceable", "supportingPlaceable", "listItemType", "Landroidx/compose/material3/ListItemType;", "paddingValues", "Landroidx/compose/foundation/layout/PaddingValues;", "constraints", "Landroidx/compose/ui/unit/Constraints;", "calculateHeight-N4Jib3Y", "(Landroidx/compose/ui/layout/MeasureScope;Landroidx/compose/ui/layout/Placeable;Landroidx/compose/ui/layout/Placeable;Landroidx/compose/ui/layout/Placeable;Landroidx/compose/ui/layout/Placeable;Landroidx/compose/ui/layout/Placeable;ILandroidx/compose/foundation/layout/PaddingValues;J)I", "calculateWidth", "layoutDirection", "Landroidx/compose/ui/unit/LayoutDirection;", "calculateWidth-xygx4p4", "(Landroidx/compose/ui/layout/MeasureScope;Landroidx/compose/ui/layout/Placeable;Landroidx/compose/ui/layout/Placeable;Landroidx/compose/ui/layout/Placeable;Landroidx/compose/ui/layout/Placeable;Landroidx/compose/ui/layout/Placeable;Landroidx/compose/ui/unit/LayoutDirection;Landroidx/compose/foundation/layout/PaddingValues;J)I", "place", "Landroidx/compose/ui/layout/MeasureResult;", "width", "height", "isThreeLine", "", "material3_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class ListItemKt {
    private static final float IsEnabledMessage = Dp.FlutterError(8.0f);
    private static final float IsEnabledMessageCompanion = Dp.FlutterError(12.0f);
    private static final float ColorUtilsCompanion = Dp.FlutterError(16.0f);
    private static final float FlutterError = Dp.FlutterError(16.0f);
    private static final float ColorUtils = Dp.FlutterError(16.0f);
    private static final float ToggleMessage = Dp.FlutterError(16.0f);

    /* JADX WARN: Removed duplicated region for block: B:101:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0174  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0186  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0189  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0194  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x019b  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x01b2  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x01c1  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x01c5  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x01d4  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x01d8  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x01e9  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x01ef  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0202  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0273  */
    /* JADX WARN: Removed duplicated region for block: B:155:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x00f8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void IsEnabledMessageCompanion(final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r27, androidx.compose.ui.Modifier r28, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r29, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r30, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r31, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r32, androidx.compose.material3.ListItemColors r33, float r34, float r35, androidx.compose.runtime.Composer r36, final int r37, final int r38) {
        /*
            Method dump skipped, instruction units count: 645
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.ListItemKt.IsEnabledMessageCompanion(kotlin.jvm.functions.Function2, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, androidx.compose.material3.ListItemColors, float, float, androidx.compose.runtime.Composer, int, int):void");
    }

    public static final /* synthetic */ void IsEnabledMessageCompanion(final Function2 function2, final Function2 function22, final Function2 function23, final Function2 function24, final Function2 function25, Composer composer, final int i) {
        int i2;
        Function2 function2IsEnabledMessage;
        Function2 function2ColorUtilsCompanion;
        Function2 function2FlutterError;
        Function2 function2ColorUtils;
        Composer composerFlutterError = composer.FlutterError(2052297037);
        if ((i & 6) == 0) {
            i2 = (composerFlutterError.IsEnabledMessage(function2) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerFlutterError.IsEnabledMessage(function22) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerFlutterError.IsEnabledMessage(function23) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerFlutterError.IsEnabledMessage(function24) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= composerFlutterError.IsEnabledMessage(function25) ? 16384 : 8192;
        }
        if ((i2 & 9363) != 9362 || !composerFlutterError.ICustomTabsServiceDefault()) {
            final LayoutDirection layoutDirection = (LayoutDirection) composerFlutterError.IsEnabledMessage((CompositionLocal) CompositionLocalsKt.WakelockPlusApi());
            Function2[] function2Arr = new Function2[5];
            function2Arr[0] = function23;
            if (function24 == null) {
                ComposableSingletons$ListItemKt composableSingletons$ListItemKt = ComposableSingletons$ListItemKt.IsEnabledMessageCompanion;
                function2IsEnabledMessage = ComposableSingletons$ListItemKt.IsEnabledMessage();
            } else {
                function2IsEnabledMessage = function24;
            }
            function2Arr[1] = function2IsEnabledMessage;
            if (function25 == null) {
                ComposableSingletons$ListItemKt composableSingletons$ListItemKt2 = ComposableSingletons$ListItemKt.IsEnabledMessageCompanion;
                function2ColorUtilsCompanion = ComposableSingletons$ListItemKt.ColorUtilsCompanion();
            } else {
                function2ColorUtilsCompanion = function25;
            }
            function2Arr[2] = function2ColorUtilsCompanion;
            if (function2 == null) {
                ComposableSingletons$ListItemKt composableSingletons$ListItemKt3 = ComposableSingletons$ListItemKt.IsEnabledMessageCompanion;
                function2FlutterError = ComposableSingletons$ListItemKt.FlutterError();
            } else {
                function2FlutterError = function2;
            }
            function2Arr[3] = function2FlutterError;
            if (function22 == null) {
                ComposableSingletons$ListItemKt composableSingletons$ListItemKt4 = ComposableSingletons$ListItemKt.IsEnabledMessageCompanion;
                function2ColorUtils = ComposableSingletons$ListItemKt.ColorUtils();
            } else {
                function2ColorUtils = function22;
            }
            function2Arr[4] = function2ColorUtils;
            List listListOf = CollectionsKt.listOf((Object[]) function2Arr);
            composerFlutterError.IsEnabledMessage(1361340338);
            boolean zIsEnabledMessageCompanion = composerFlutterError.IsEnabledMessageCompanion(layoutDirection);
            MultiContentMeasurePolicy multiContentMeasurePolicyICustomTabsCallback_Parcel = composerFlutterError.ICustomTabsCallback_Parcel();
            if (zIsEnabledMessageCompanion || multiContentMeasurePolicyICustomTabsCallback_Parcel == Composer.Companion.ColorUtils) {
                multiContentMeasurePolicyICustomTabsCallback_Parcel = new MultiContentMeasurePolicy() { // from class: androidx.compose.material3.ListItemKt$ListItemLayout$1$1
                    @Override // androidx.compose.ui.layout.MultiContentMeasurePolicy
                    public final MeasureResult FlutterError(MeasureScope measureScope, List<? extends List<? extends Measurable>> list, long j) {
                        Placeable placeable;
                        Placeable placeableColorUtilsCompanion;
                        int iIsEnabledMessageCompanion;
                        List<? extends Measurable> list2 = list.get(0);
                        List<? extends Measurable> list3 = list.get(1);
                        List<? extends Measurable> list4 = list.get(2);
                        List<? extends Measurable> list5 = list.get(3);
                        List<? extends Measurable> list6 = list.get(4);
                        long jFlutterError = ConstraintsKt.FlutterError(Constraints.IsEnabledMessageCompanion(j, 0, 0, 0, 0, 10), -measureScope.ColorUtils(Dp.FlutterError(ListItemKt.IsEnabledMessageCompanion() + ListItemKt.ColorUtilsCompanion())), -measureScope.ColorUtils(Dp.FlutterError(ListItemKt.IsEnabledMessage() * 2.0f)));
                        Measurable measurable = (Measurable) CollectionsKt.firstOrNull((List) list5);
                        Placeable placeableColorUtilsCompanion2 = measurable != null ? measurable.ColorUtilsCompanion(jFlutterError) : null;
                        int iColorUtils = TextFieldImplKt.ColorUtils(placeableColorUtilsCompanion2);
                        Measurable measurable2 = (Measurable) CollectionsKt.firstOrNull((List) list6);
                        Placeable placeableColorUtilsCompanion3 = measurable2 != null ? measurable2.ColorUtilsCompanion(ConstraintsKt.IsEnabledMessageCompanion(jFlutterError, -iColorUtils, 0, 2)) : null;
                        int iColorUtils2 = iColorUtils + TextFieldImplKt.ColorUtils(placeableColorUtilsCompanion3);
                        Measurable measurable3 = (Measurable) CollectionsKt.firstOrNull((List) list2);
                        if (measurable3 != null) {
                            placeable = placeableColorUtilsCompanion2;
                            placeableColorUtilsCompanion = measurable3.ColorUtilsCompanion(ConstraintsKt.IsEnabledMessageCompanion(jFlutterError, -iColorUtils2, 0, 2));
                        } else {
                            placeable = placeableColorUtilsCompanion2;
                            placeableColorUtilsCompanion = null;
                        }
                        int iColorUtilsCompanion = TextFieldImplKt.ColorUtilsCompanion(placeableColorUtilsCompanion);
                        Measurable measurable4 = (Measurable) CollectionsKt.firstOrNull((List) list4);
                        Placeable placeableColorUtilsCompanion4 = measurable4 != null ? measurable4.ColorUtilsCompanion(ConstraintsKt.FlutterError(jFlutterError, -iColorUtils2, -iColorUtilsCompanion)) : null;
                        int iColorUtilsCompanion2 = TextFieldImplKt.ColorUtilsCompanion(placeableColorUtilsCompanion4);
                        boolean z = (placeableColorUtilsCompanion4 == null || placeableColorUtilsCompanion4.IsEnabledMessageCompanion(AlignmentLineKt.IsEnabledMessage()) == placeableColorUtilsCompanion4.IsEnabledMessageCompanion(AlignmentLineKt.ColorUtilsCompanion())) ? false : true;
                        Measurable measurable5 = (Measurable) CollectionsKt.firstOrNull((List) list3);
                        Placeable placeableColorUtilsCompanion5 = measurable5 != null ? measurable5.ColorUtilsCompanion(ConstraintsKt.FlutterError(jFlutterError, -iColorUtils2, -(iColorUtilsCompanion + iColorUtilsCompanion2))) : null;
                        ListItemType.Companion companion = ListItemType.INSTANCE;
                        boolean z2 = placeableColorUtilsCompanion5 != null;
                        boolean z3 = placeableColorUtilsCompanion4 != null;
                        if ((z2 && z3) || z) {
                            iIsEnabledMessageCompanion = ListItemType.Companion.ColorUtilsCompanion();
                        } else if (z2 || z3) {
                            iIsEnabledMessageCompanion = ListItemType.Companion.IsEnabledMessageCompanion();
                        } else {
                            iIsEnabledMessageCompanion = ListItemType.Companion.IsEnabledMessage();
                        }
                        int i3 = iIsEnabledMessageCompanion;
                        ListItemType.Companion companion2 = ListItemType.INSTANCE;
                        boolean zIsEnabledMessage = ListItemType.IsEnabledMessage(i3, ListItemType.Companion.ColorUtilsCompanion());
                        PaddingValues paddingValuesIsEnabledMessageCompanion = PaddingKt.IsEnabledMessageCompanion(ListItemKt.IsEnabledMessageCompanion(), zIsEnabledMessage ? ListItemKt.FlutterError() : ListItemKt.IsEnabledMessage(), ListItemKt.ColorUtilsCompanion(), zIsEnabledMessage ? ListItemKt.FlutterError() : ListItemKt.IsEnabledMessage());
                        Placeable placeable2 = placeable;
                        Placeable placeable3 = placeableColorUtilsCompanion3;
                        Placeable placeable4 = placeableColorUtilsCompanion;
                        Placeable placeable5 = placeableColorUtilsCompanion5;
                        Placeable placeable6 = placeableColorUtilsCompanion4;
                        int iIsEnabledMessage = ListItemKt.IsEnabledMessage(measureScope, placeable2, placeable3, placeable4, placeable5, placeable6, layoutDirection, paddingValuesIsEnabledMessageCompanion, j);
                        int iIsEnabledMessage2 = ListItemKt.IsEnabledMessage(measureScope, placeable2, placeable3, placeable4, placeable5, placeable6, i3, paddingValuesIsEnabledMessageCompanion, j);
                        return measureScope.IsEnabledMessage(iIsEnabledMessage, iIsEnabledMessage2, MapsKt.emptyMap(), new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.material3.ListItemKt$place$1
                            @Override // kotlin.jvm.functions.Function1
                            public final /* synthetic */ Unit invoke(Placeable.PlacementScope placementScope) {
                                FlutterError(placementScope);
                                return Unit.INSTANCE;
                            }

                            public final void FlutterError(Placeable.PlacementScope placementScope) {
                                int iFlutterError;
                                int iFlutterError2;
                                int iColorUtils3 = measureScope.ColorUtils(PaddingKt.FlutterError(paddingValuesIsEnabledMessageCompanion, layoutDirection));
                                int iColorUtils4 = measureScope.ColorUtils(PaddingKt.IsEnabledMessage(paddingValuesIsEnabledMessageCompanion, layoutDirection));
                                int iColorUtils5 = measureScope.ColorUtils(paddingValuesIsEnabledMessageCompanion.getFlutterError());
                                Placeable placeable7 = placeable;
                                if (placeable7 != null) {
                                    boolean z4 = zIsEnabledMessage;
                                    int i4 = iIsEnabledMessage2;
                                    if (z4) {
                                        iFlutterError2 = iColorUtils5;
                                    } else {
                                        Alignment.Companion companion3 = Alignment.INSTANCE;
                                        iFlutterError2 = Alignment.Companion.ToggleMessage().FlutterError(placeable7.IsEnabledMessage, i4);
                                    }
                                    Placeable.PlacementScope.IsEnabledMessage(placementScope, placeable7, iColorUtils3, iFlutterError2);
                                }
                                Placeable placeable8 = placeableColorUtilsCompanion3;
                                if (placeable8 != null) {
                                    int i5 = iIsEnabledMessage;
                                    boolean z5 = zIsEnabledMessage;
                                    int i6 = iIsEnabledMessage2;
                                    int i7 = placeable8.Messages_gKt;
                                    if (z5) {
                                        iFlutterError = iColorUtils5;
                                    } else {
                                        Alignment.Companion companion4 = Alignment.INSTANCE;
                                        iFlutterError = Alignment.Companion.ToggleMessage().FlutterError(placeable8.IsEnabledMessage, i6);
                                    }
                                    Placeable.PlacementScope.IsEnabledMessage(placementScope, placeable8, (i5 - iColorUtils4) - i7, iFlutterError);
                                }
                                int iColorUtils6 = iColorUtils3 + TextFieldImplKt.ColorUtils(placeable);
                                if (!zIsEnabledMessage) {
                                    int iColorUtilsCompanion3 = TextFieldImplKt.ColorUtilsCompanion(placeableColorUtilsCompanion);
                                    int iColorUtilsCompanion4 = TextFieldImplKt.ColorUtilsCompanion(placeableColorUtilsCompanion5);
                                    int iColorUtilsCompanion5 = TextFieldImplKt.ColorUtilsCompanion(placeableColorUtilsCompanion4);
                                    Alignment.Companion companion5 = Alignment.INSTANCE;
                                    iColorUtils5 = Alignment.Companion.ToggleMessage().FlutterError(iColorUtilsCompanion3 + iColorUtilsCompanion4 + iColorUtilsCompanion5, iIsEnabledMessage2);
                                }
                                Placeable placeable9 = placeableColorUtilsCompanion5;
                                if (placeable9 != null) {
                                    Placeable.PlacementScope.IsEnabledMessage(placementScope, placeable9, iColorUtils6, iColorUtils5);
                                }
                                int iColorUtilsCompanion6 = iColorUtils5 + TextFieldImplKt.ColorUtilsCompanion(placeableColorUtilsCompanion5);
                                Placeable placeable10 = placeableColorUtilsCompanion;
                                if (placeable10 != null) {
                                    Placeable.PlacementScope.IsEnabledMessage(placementScope, placeable10, iColorUtils6, iColorUtilsCompanion6);
                                }
                                int iColorUtilsCompanion7 = TextFieldImplKt.ColorUtilsCompanion(placeableColorUtilsCompanion);
                                Placeable placeable11 = placeableColorUtilsCompanion4;
                                if (placeable11 != null) {
                                    Placeable.PlacementScope.IsEnabledMessage(placementScope, placeable11, iColorUtils6, iColorUtilsCompanion6 + iColorUtilsCompanion7);
                                }
                            }

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }
                        });
                    }

                    @Override // androidx.compose.ui.layout.MultiContentMeasurePolicy
                    public final /* synthetic */ int ColorUtilsCompanion(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i3) {
                        return MultiContentMeasurePolicy.CC.IsEnabledMessageCompanion(this, intrinsicMeasureScope, list, i3);
                    }

                    @Override // androidx.compose.ui.layout.MultiContentMeasurePolicy
                    public final /* synthetic */ int IsEnabledMessageCompanion(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i3) {
                        return MultiContentMeasurePolicy.CC.ColorUtils(this, intrinsicMeasureScope, list, i3);
                    }

                    @Override // androidx.compose.ui.layout.MultiContentMeasurePolicy
                    public final /* synthetic */ int FlutterError(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i3) {
                        return MultiContentMeasurePolicy.CC.FlutterError(this, intrinsicMeasureScope, list, i3);
                    }

                    @Override // androidx.compose.ui.layout.MultiContentMeasurePolicy
                    public final /* synthetic */ int IsEnabledMessage(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i3) {
                        return MultiContentMeasurePolicy.CC.ColorUtilsCompanion(this, intrinsicMeasureScope, list, i3);
                    }
                };
                composerFlutterError.FlutterError(multiContentMeasurePolicyICustomTabsCallback_Parcel);
            }
            MultiContentMeasurePolicy multiContentMeasurePolicy = (MultiContentMeasurePolicy) multiContentMeasurePolicyICustomTabsCallback_Parcel;
            composerFlutterError.Messages_gKt();
            composerFlutterError.IsEnabledMessage(1399185516);
            Modifier.Companion companion = Modifier.INSTANCE;
            Function2<Composer, Integer, Unit> function2FlutterError2 = LayoutKt.FlutterError(listListOf);
            composerFlutterError.IsEnabledMessage(1157296644);
            boolean zIsEnabledMessageCompanion2 = composerFlutterError.IsEnabledMessageCompanion(multiContentMeasurePolicy);
            Object objICustomTabsCallback_Parcel = composerFlutterError.ICustomTabsCallback_Parcel();
            if (zIsEnabledMessageCompanion2 || objICustomTabsCallback_Parcel == Composer.Companion.ColorUtils) {
                objICustomTabsCallback_Parcel = MultiContentMeasurePolicyKt.IsEnabledMessageCompanion(multiContentMeasurePolicy);
                composerFlutterError.FlutterError(objICustomTabsCallback_Parcel);
            }
            composerFlutterError.Messages_gKt();
            MeasurePolicy measurePolicy = (MeasurePolicy) objICustomTabsCallback_Parcel;
            composerFlutterError.IsEnabledMessage(-1323940314);
            int iFlutterError = ComposablesKt.FlutterError(composerFlutterError);
            CompositionLocalMap compositionLocalMapCoroutineDebuggingKt = composerFlutterError.CoroutineDebuggingKt();
            ComposeUiNode.Companion companion2 = ComposeUiNode.IsEnabledMessage;
            Function0<ComposeUiNode> function0IsEnabledMessageCompanion = ComposeUiNode.Companion.IsEnabledMessageCompanion();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ColorUtils = LayoutKt.ColorUtils(companion);
            if (!(composerFlutterError.WakelockPlusApiCompanionExternalSyntheticLambda0() instanceof Applier)) {
                ComposablesKt.IsEnabledMessageCompanion();
            }
            composerFlutterError.ICustomTabsServiceStubProxy();
            if (composerFlutterError.getICustomTabsCallbackStub()) {
                composerFlutterError.IsEnabledMessage((Function0) function0IsEnabledMessageCompanion);
            } else {
                composerFlutterError.IEngagementSignalsCallback();
            }
            Composer composerColorUtils = Updater.ColorUtils(composerFlutterError);
            ComposeUiNode.Companion companion3 = ComposeUiNode.IsEnabledMessage;
            Updater.ColorUtilsCompanion(composerColorUtils, measurePolicy, ComposeUiNode.Companion.ColorUtilsCompanion());
            ComposeUiNode.Companion companion4 = ComposeUiNode.IsEnabledMessage;
            Updater.ColorUtilsCompanion(composerColorUtils, compositionLocalMapCoroutineDebuggingKt, ComposeUiNode.Companion.ToggleMessageCompanion());
            ComposeUiNode.Companion companion5 = ComposeUiNode.IsEnabledMessage;
            Function2<ComposeUiNode, Integer, Unit> function2FlutterError3 = ComposeUiNode.Companion.FlutterError();
            if (composerColorUtils.getICustomTabsCallbackStub() || !Intrinsics.areEqual(composerColorUtils.ICustomTabsCallback_Parcel(), Integer.valueOf(iFlutterError))) {
                composerColorUtils.FlutterError(Integer.valueOf(iFlutterError));
                composerColorUtils.ColorUtilsCompanion(Integer.valueOf(iFlutterError), function2FlutterError3);
            }
            function3ColorUtils.invoke(SkippableUpdater.FlutterError(SkippableUpdater.ColorUtilsCompanion(composerFlutterError)), composerFlutterError, 0);
            composerFlutterError.IsEnabledMessage(2058660585);
            function2FlutterError2.invoke(composerFlutterError, 0);
            composerFlutterError.Messages_gKt();
            composerFlutterError.ToggleMessageCompanion();
            composerFlutterError.Messages_gKt();
            composerFlutterError.Messages_gKt();
        } else {
            composerFlutterError.ICustomTabsCallbackStub();
        }
        ScopeUpdateScope scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1 = composerFlutterError.WakelockPlusApiCompanionExternalSyntheticLambda1();
        if (scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1 != null) {
            scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1.ColorUtils(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ListItemKt$ListItemLayout$2
                @Override // kotlin.jvm.functions.Function2
                public final /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                    ListItemKt.IsEnabledMessageCompanion(function2, function22, function23, function24, function25, composer2, RecomposeScopeImplKt.IsEnabledMessageCompanion(i | 1));
                    return Unit.INSTANCE;
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(2);
                }
            });
        }
    }

    public static final /* synthetic */ void IsEnabledMessageCompanion(final long j, final TypographyKeyTokens typographyKeyTokens, final Function2 function2, Composer composer, final int i) {
        int i2;
        Composer composerFlutterError = composer.FlutterError(1133967795);
        if ((i & 6) == 0) {
            i2 = (composerFlutterError.IsEnabledMessageCompanion(j) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerFlutterError.IsEnabledMessageCompanion(typographyKeyTokens) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerFlutterError.IsEnabledMessage(function2) ? 256 : 128;
        }
        if ((i2 & 147) != 146 || !composerFlutterError.ICustomTabsServiceDefault()) {
            MaterialTheme materialTheme = MaterialTheme.INSTANCE;
            ProvideContentColorTextStyleKt.IsEnabledMessage(j, TypographyKt.IsEnabledMessage(MaterialTheme.IsEnabledMessageCompanion(composerFlutterError), typographyKeyTokens), function2, composerFlutterError, (i2 & 14) | (i2 & 896));
        } else {
            composerFlutterError.ICustomTabsCallbackStub();
        }
        ScopeUpdateScope scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1 = composerFlutterError.WakelockPlusApiCompanionExternalSyntheticLambda1();
        if (scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1 != null) {
            scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1.ColorUtils(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ListItemKt$ProvideTextStyleFromToken$1
                @Override // kotlin.jvm.functions.Function2
                public final /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                    ListItemKt.IsEnabledMessageCompanion(j, typographyKeyTokens, function2, composer2, RecomposeScopeImplKt.IsEnabledMessageCompanion(i | 1));
                    return Unit.INSTANCE;
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(2);
                }
            });
        }
    }

    public static final /* synthetic */ int IsEnabledMessage(MeasureScope measureScope, Placeable placeable, Placeable placeable2, Placeable placeable3, Placeable placeable4, Placeable placeable5, int i, PaddingValues paddingValues, long j) {
        float fICustomTabsCallbackDefault;
        ListItemType.Companion companion = ListItemType.INSTANCE;
        if (ListItemType.IsEnabledMessage(i, ListItemType.Companion.IsEnabledMessage())) {
            ListTokens listTokens = ListTokens.INSTANCE;
            fICustomTabsCallbackDefault = ListTokens.WakelockPlusApiCompanioncodec2();
        } else {
            ListItemType.Companion companion2 = ListItemType.INSTANCE;
            if (ListItemType.IsEnabledMessage(i, ListItemType.Companion.IsEnabledMessageCompanion())) {
                ListTokens listTokens2 = ListTokens.INSTANCE;
                fICustomTabsCallbackDefault = ListTokens.ICustomTabsService();
            } else {
                ListTokens listTokens3 = ListTokens.INSTANCE;
                fICustomTabsCallbackDefault = ListTokens.ICustomTabsCallbackDefault();
            }
        }
        int iMax = Math.max(Constraints.ToggleMessage(j), measureScope.ColorUtils(fICustomTabsCallbackDefault));
        float fFlutterError = Dp.FlutterError(paddingValues.getFlutterError() + paddingValues.getColorUtils());
        int iColorUtilsCompanion = TextFieldImplKt.ColorUtilsCompanion(placeable3);
        int iColorUtilsCompanion2 = TextFieldImplKt.ColorUtilsCompanion(placeable4);
        return RangesKt.coerceAtMost(Math.max(iMax, measureScope.ColorUtils(fFlutterError) + Math.max(TextFieldImplKt.ColorUtilsCompanion(placeable), Math.max(iColorUtilsCompanion + iColorUtilsCompanion2 + TextFieldImplKt.ColorUtilsCompanion(placeable5), TextFieldImplKt.ColorUtilsCompanion(placeable2)))), Constraints.Messages_gKt(j));
    }

    public static final /* synthetic */ int IsEnabledMessage(MeasureScope measureScope, Placeable placeable, Placeable placeable2, Placeable placeable3, Placeable placeable4, Placeable placeable5, LayoutDirection layoutDirection, PaddingValues paddingValues, long j) {
        if (Constraints.ColorUtils(j)) {
            return Constraints.WakelockPlusApiCompanion(j);
        }
        int iColorUtils = measureScope.ColorUtils(Dp.FlutterError(paddingValues.ColorUtilsCompanion(layoutDirection) + paddingValues.IsEnabledMessageCompanion(layoutDirection)));
        return iColorUtils + TextFieldImplKt.ColorUtils(placeable) + Math.max(TextFieldImplKt.ColorUtils(placeable3), Math.max(TextFieldImplKt.ColorUtils(placeable4), TextFieldImplKt.ColorUtils(placeable5))) + TextFieldImplKt.ColorUtils(placeable2);
    }

    public static final float ToggleMessage() {
        return ToggleMessage;
    }

    public static final float IsEnabledMessage() {
        return IsEnabledMessage;
    }

    public static final float FlutterError() {
        return IsEnabledMessageCompanion;
    }

    public static final float IsEnabledMessageCompanion() {
        return ColorUtilsCompanion;
    }

    public static final float ColorUtilsCompanion() {
        return FlutterError;
    }

    public static final float ColorUtils() {
        return ColorUtils;
    }
}

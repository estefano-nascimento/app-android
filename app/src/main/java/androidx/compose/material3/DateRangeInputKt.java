package androidx.compose.material3;

import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.material3.InputIdentifier;
import androidx.compose.material3.Strings;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SkippableUpdater;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.semantics.AppendedSemanticsElement;
import androidx.compose.ui.semantics.SemanticsModifierKt;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.ui.unit.Dp;
import com.adobe.marketing.mobile.internal.CoreConstants;
import com.appsamurai.storyly.exoplayer2.common.C;
import com.tencent.youtu.sdkkitframework.common.ErrorCode;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u001as\u0010\u0011\u001a\u00020\u00052\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u00002&\u0010\u0006\u001a\"\u0012\u000b\u0012\t\u0018\u00010\u0000¢\u0006\u0002\b\u0004\u0012\u000b\u0012\t\u0018\u00010\u0000¢\u0006\u0002\b\u0004\u0012\u0004\u0012\u00020\u00050\u00032\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0000¢\u0006\u0004\b\u0011\u0010\u0012\"\u0014\u0010\u0014\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015"}, d2 = {"", "p0", "p1", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "", "p2", "Landroidx/compose/material3/CalendarModel;", "p3", "Lkotlin/ranges/IntRange;", "p4", "Landroidx/compose/material3/DatePickerFormatter;", "p5", "Landroidx/compose/material3/SelectableDates;", "p6", "Landroidx/compose/material3/DatePickerColors;", "p7", "FlutterError", "(Ljava/lang/Long;Ljava/lang/Long;Lkotlin/jvm/functions/Function2;Landroidx/compose/material3/CalendarModel;Lkotlin/ranges/IntRange;Landroidx/compose/material3/DatePickerFormatter;Landroidx/compose/material3/SelectableDates;Landroidx/compose/material3/DatePickerColors;Landroidx/compose/runtime/Composer;I)V", "Landroidx/compose/ui/unit/Dp;", "IsEnabledMessage", CoreConstants.Wrapper.Type.FLUTTER}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class DateRangeInputKt {
    private static final float IsEnabledMessage = Dp.FlutterError(8.0f);

    public static final void FlutterError(final Long l, final Long l2, final Function2<? super Long, ? super Long, Unit> function2, final CalendarModel calendarModel, final IntRange intRange, final DatePickerFormatter datePickerFormatter, final SelectableDates selectableDates, final DatePickerColors datePickerColors, Composer composer, final int i) {
        int i2;
        int i3;
        Object obj;
        Composer composer2;
        Composer composerFlutterError = composer.FlutterError(-607499086);
        if ((i & 6) == 0) {
            i2 = (composerFlutterError.IsEnabledMessageCompanion(l) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerFlutterError.IsEnabledMessageCompanion(l2) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerFlutterError.IsEnabledMessage(function2) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerFlutterError.IsEnabledMessage(calendarModel) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= composerFlutterError.IsEnabledMessage(intRange) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= (i & 262144) == 0 ? composerFlutterError.IsEnabledMessageCompanion(datePickerFormatter) : composerFlutterError.IsEnabledMessage(datePickerFormatter) ? 131072 : C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        if ((1572864 & i) == 0) {
            i2 |= composerFlutterError.IsEnabledMessageCompanion(selectableDates) ? 1048576 : 524288;
        }
        if ((12582912 & i) == 0) {
            i2 |= composerFlutterError.IsEnabledMessageCompanion(datePickerColors) ? 8388608 : ErrorCode.YT_SDK_VERIFY_ERROR;
        }
        if ((i2 & 4793491) != 4793490 || !composerFlutterError.ICustomTabsServiceDefault()) {
            Locale localeIsEnabledMessageCompanion = ActualAndroid_androidKt.IsEnabledMessageCompanion(composerFlutterError);
            composerFlutterError.IsEnabledMessage(1694771901);
            boolean zIsEnabledMessageCompanion = composerFlutterError.IsEnabledMessageCompanion(localeIsEnabledMessageCompanion);
            Object objICustomTabsCallback_Parcel = composerFlutterError.ICustomTabsCallback_Parcel();
            if (zIsEnabledMessageCompanion || objICustomTabsCallback_Parcel == Composer.Companion.ColorUtils) {
                objICustomTabsCallback_Parcel = calendarModel.ColorUtils(localeIsEnabledMessageCompanion);
                composerFlutterError.FlutterError(objICustomTabsCallback_Parcel);
            }
            DateInputFormat dateInputFormat = (DateInputFormat) objICustomTabsCallback_Parcel;
            composerFlutterError.Messages_gKt();
            Strings.Companion companion = Strings.INSTANCE;
            String strIsEnabledMessage = Strings_androidKt.IsEnabledMessage(Strings.ColorUtilsCompanion(R.string.WakelockPlusApi), composerFlutterError);
            Strings.Companion companion2 = Strings.INSTANCE;
            String strIsEnabledMessage2 = Strings_androidKt.IsEnabledMessage(Strings.ColorUtilsCompanion(R.string.Messages_gKt), composerFlutterError);
            Strings.Companion companion3 = Strings.INSTANCE;
            String strIsEnabledMessage3 = Strings_androidKt.IsEnabledMessage(Strings.ColorUtilsCompanion(R.string.WakelockPlusApiCompanion), composerFlutterError);
            Strings.Companion companion4 = Strings.INSTANCE;
            String strIsEnabledMessage4 = Strings_androidKt.IsEnabledMessage(Strings.ColorUtilsCompanion(R.string.IEngagementSignalsCallbackDefault), composerFlutterError);
            composerFlutterError.IsEnabledMessage(1694772328);
            boolean zIsEnabledMessageCompanion2 = composerFlutterError.IsEnabledMessageCompanion(dateInputFormat);
            boolean z = (i2 & 458752) == 131072 || ((262144 & i2) != 0 && composerFlutterError.IsEnabledMessageCompanion(datePickerFormatter));
            Object objICustomTabsCallback_Parcel2 = composerFlutterError.ICustomTabsCallback_Parcel();
            if ((zIsEnabledMessageCompanion2 | z) || objICustomTabsCallback_Parcel2 == Composer.Companion.ColorUtils) {
                objICustomTabsCallback_Parcel2 = new DateInputValidator(intRange, selectableDates, dateInputFormat, datePickerFormatter, strIsEnabledMessage, strIsEnabledMessage2, strIsEnabledMessage3, strIsEnabledMessage4, null, null, 768, null);
                composerFlutterError.FlutterError(objICustomTabsCallback_Parcel2);
            }
            DateInputValidator dateInputValidator = (DateInputValidator) objICustomTabsCallback_Parcel2;
            composerFlutterError.Messages_gKt();
            dateInputValidator.FlutterError = l;
            dateInputValidator.ColorUtilsCompanion = l2;
            Modifier modifierIsEnabledMessage = PaddingKt.IsEnabledMessage(Modifier.INSTANCE, DateInputKt.IsEnabledMessage());
            Arrangement arrangement = Arrangement.INSTANCE;
            Arrangement.HorizontalOrVertical horizontalOrVerticalColorUtilsCompanion = Arrangement.ColorUtilsCompanion(IsEnabledMessage);
            composerFlutterError.IsEnabledMessage(693286680);
            Alignment.Companion companion5 = Alignment.INSTANCE;
            MeasurePolicy measurePolicyColorUtils = RowKt.ColorUtils(horizontalOrVerticalColorUtilsCompanion, Alignment.Companion.WakelockPlusApiCompanionExternalSyntheticLambda1(), composerFlutterError);
            composerFlutterError.IsEnabledMessage(-1323940314);
            int iFlutterError = ComposablesKt.FlutterError(composerFlutterError);
            CompositionLocalMap compositionLocalMapCoroutineDebuggingKt = composerFlutterError.CoroutineDebuggingKt();
            ComposeUiNode.Companion companion6 = ComposeUiNode.IsEnabledMessage;
            Function0<ComposeUiNode> function0IsEnabledMessageCompanion = ComposeUiNode.Companion.IsEnabledMessageCompanion();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ColorUtils = LayoutKt.ColorUtils(modifierIsEnabledMessage);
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
            ComposeUiNode.Companion companion7 = ComposeUiNode.IsEnabledMessage;
            Updater.ColorUtilsCompanion(composerColorUtils, measurePolicyColorUtils, ComposeUiNode.Companion.ColorUtilsCompanion());
            ComposeUiNode.Companion companion8 = ComposeUiNode.IsEnabledMessage;
            Updater.ColorUtilsCompanion(composerColorUtils, compositionLocalMapCoroutineDebuggingKt, ComposeUiNode.Companion.ToggleMessageCompanion());
            ComposeUiNode.Companion companion9 = ComposeUiNode.IsEnabledMessage;
            Function2<ComposeUiNode, Integer, Unit> function2FlutterError = ComposeUiNode.Companion.FlutterError();
            if (composerColorUtils.getICustomTabsCallbackStub() || !Intrinsics.areEqual(composerColorUtils.ICustomTabsCallback_Parcel(), Integer.valueOf(iFlutterError))) {
                composerColorUtils.FlutterError(Integer.valueOf(iFlutterError));
                composerColorUtils.ColorUtilsCompanion(Integer.valueOf(iFlutterError), function2FlutterError);
            }
            function3ColorUtils.invoke(SkippableUpdater.FlutterError(SkippableUpdater.ColorUtilsCompanion(composerFlutterError)), composerFlutterError, 0);
            composerFlutterError.IsEnabledMessage(2058660585);
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            final String upperCase = dateInputFormat.getColorUtilsCompanion().toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(upperCase, "");
            Strings.Companion companion10 = Strings.INSTANCE;
            final String strIsEnabledMessage5 = Strings_androidKt.IsEnabledMessage(Strings.ColorUtilsCompanion(R.string.IPostMessageService), composerFlutterError);
            Modifier modifierIsEnabledMessage2 = rowScopeInstance.IsEnabledMessage(Modifier.INSTANCE, 0.5f, true);
            InputIdentifier.Companion companion11 = InputIdentifier.INSTANCE;
            int iFlutterError2 = InputIdentifier.Companion.FlutterError();
            composerFlutterError.IsEnabledMessage(1849029901);
            int i4 = i2 & 896;
            boolean z2 = i4 == 256;
            int i5 = i2 & 112;
            boolean z3 = i5 == 32;
            Object objICustomTabsCallback_Parcel3 = composerFlutterError.ICustomTabsCallback_Parcel();
            if ((z2 | z3) || objICustomTabsCallback_Parcel3 == Composer.Companion.ColorUtils) {
                objICustomTabsCallback_Parcel3 = (Function1) new Function1<Long, Unit>() { // from class: androidx.compose.material3.DateRangeInputKt$DateRangeInputContent$2$1$1
                    @Override // kotlin.jvm.functions.Function1
                    public final /* synthetic */ Unit invoke(Long l3) {
                        IsEnabledMessage(l3);
                        return Unit.INSTANCE;
                    }

                    public final void IsEnabledMessage(Long l3) {
                        function2.invoke(l3, l2);
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(1);
                    }
                };
                composerFlutterError.FlutterError(objICustomTabsCallback_Parcel3);
            }
            composerFlutterError.Messages_gKt();
            int i6 = i2 & 7168;
            int i7 = (i2 >> 21) & 14;
            int i8 = i2;
            DateInputKt.ColorUtils(modifierIsEnabledMessage2, l, (Function1) objICustomTabsCallback_Parcel3, calendarModel, ComposableLambdaKt.ColorUtilsCompanion(composerFlutterError, 801434508, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DateRangeInputKt$DateRangeInputContent$2$2
                @Override // kotlin.jvm.functions.Function2
                public final /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                    IsEnabledMessage(composer3, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void IsEnabledMessage(Composer composer3, int i9) {
                    if ((i9 & 3) != 2 || !composer3.ICustomTabsServiceDefault()) {
                        String str = strIsEnabledMessage5;
                        Modifier.Companion companion12 = Modifier.INSTANCE;
                        composer3.IsEnabledMessage(-2126787323);
                        boolean zIsEnabledMessageCompanion3 = composer3.IsEnabledMessageCompanion((Object) strIsEnabledMessage5);
                        boolean zIsEnabledMessageCompanion4 = composer3.IsEnabledMessageCompanion((Object) upperCase);
                        final String str2 = strIsEnabledMessage5;
                        final String str3 = upperCase;
                        Object objICustomTabsCallback_Parcel4 = composer3.ICustomTabsCallback_Parcel();
                        if ((zIsEnabledMessageCompanion3 | zIsEnabledMessageCompanion4) || objICustomTabsCallback_Parcel4 == Composer.Companion.ColorUtils) {
                            objICustomTabsCallback_Parcel4 = (Function1) new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.DateRangeInputKt$DateRangeInputContent$2$2$1$1
                                @Override // kotlin.jvm.functions.Function1
                                public final /* synthetic */ Unit invoke(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                    ColorUtilsCompanion(semanticsPropertyReceiver);
                                    return Unit.INSTANCE;
                                }

                                public final void ColorUtilsCompanion(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                    StringBuilder sb = new StringBuilder();
                                    sb.append(str2);
                                    sb.append(", ");
                                    sb.append(str3);
                                    SemanticsPropertiesKt.ColorUtils(semanticsPropertyReceiver, sb.toString());
                                }

                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }
                            };
                            composer3.FlutterError(objICustomTabsCallback_Parcel4);
                        }
                        composer3.Messages_gKt();
                        TextKt.IsEnabledMessage(str, companion12.FlutterError(new AppendedSemanticsElement(false, (Function1) objICustomTabsCallback_Parcel4)), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer3, 0, 0, 131068);
                        return;
                    }
                    composer3.ICustomTabsCallbackStub();
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }
            }), ComposableLambdaKt.ColorUtilsCompanion(composerFlutterError, 665407211, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DateRangeInputKt$DateRangeInputContent$2$3
                public final void IsEnabledMessage(Composer composer3, int i9) {
                    if ((i9 & 3) == 2 && composer3.ICustomTabsServiceDefault()) {
                        composer3.ICustomTabsCallbackStub();
                    } else {
                        TextKt.IsEnabledMessage(upperCase, SemanticsModifierKt.IsEnabledMessage(Modifier.INSTANCE, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.DateRangeInputKt$DateRangeInputContent$2$3.1
                            public final void ColorUtils(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public final /* synthetic */ Unit invoke(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                ColorUtils(semanticsPropertyReceiver);
                                return Unit.INSTANCE;
                            }
                        }), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer3, 0, 0, 131068);
                    }
                }

                @Override // kotlin.jvm.functions.Function2
                public final /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                    IsEnabledMessage(composer3, num.intValue());
                    return Unit.INSTANCE;
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }
            }), iFlutterError2, dateInputValidator, dateInputFormat, localeIsEnabledMessageCompanion, datePickerColors, composerFlutterError, ((i2 << 3) & 112) | 1794048 | i6, i7);
            Strings.Companion companion12 = Strings.INSTANCE;
            final String strIsEnabledMessage6 = Strings_androidKt.IsEnabledMessage(Strings.ColorUtilsCompanion(R.string.IEngagementSignalsCallback_Parcel), composerFlutterError);
            Modifier modifierIsEnabledMessage3 = rowScopeInstance.IsEnabledMessage(Modifier.INSTANCE, 0.5f, true);
            InputIdentifier.Companion companion13 = InputIdentifier.INSTANCE;
            int iColorUtils = InputIdentifier.Companion.ColorUtils();
            composerFlutterError.IsEnabledMessage(1849030941);
            boolean z4 = i4 == 256;
            boolean z5 = (i8 & 14) == 4;
            Object objICustomTabsCallback_Parcel4 = composerFlutterError.ICustomTabsCallback_Parcel();
            if ((z4 || z5) || objICustomTabsCallback_Parcel4 == Composer.Companion.ColorUtils) {
                i3 = i5;
                obj = (Function1) new Function1<Long, Unit>() { // from class: androidx.compose.material3.DateRangeInputKt$DateRangeInputContent$2$4$1
                    @Override // kotlin.jvm.functions.Function1
                    public final /* synthetic */ Unit invoke(Long l3) {
                        ColorUtilsCompanion(l3);
                        return Unit.INSTANCE;
                    }

                    public final void ColorUtilsCompanion(Long l3) {
                        function2.invoke(l, l3);
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(1);
                    }
                };
                composerFlutterError.FlutterError(obj);
            } else {
                obj = objICustomTabsCallback_Parcel4;
                i3 = i5;
            }
            composerFlutterError.Messages_gKt();
            composer2 = composerFlutterError;
            DateInputKt.ColorUtils(modifierIsEnabledMessage3, l2, (Function1) obj, calendarModel, ComposableLambdaKt.ColorUtilsCompanion(composerFlutterError, 911487285, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DateRangeInputKt$DateRangeInputContent$2$5
                @Override // kotlin.jvm.functions.Function2
                public final /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                    IsEnabledMessage(composer3, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void IsEnabledMessage(Composer composer3, int i9) {
                    if ((i9 & 3) != 2 || !composer3.ICustomTabsServiceDefault()) {
                        String str = strIsEnabledMessage6;
                        Modifier.Companion companion14 = Modifier.INSTANCE;
                        composer3.IsEnabledMessage(-2126786279);
                        boolean zIsEnabledMessageCompanion3 = composer3.IsEnabledMessageCompanion((Object) strIsEnabledMessage6);
                        boolean zIsEnabledMessageCompanion4 = composer3.IsEnabledMessageCompanion((Object) upperCase);
                        final String str2 = strIsEnabledMessage6;
                        final String str3 = upperCase;
                        Object objICustomTabsCallback_Parcel5 = composer3.ICustomTabsCallback_Parcel();
                        if ((zIsEnabledMessageCompanion3 | zIsEnabledMessageCompanion4) || objICustomTabsCallback_Parcel5 == Composer.Companion.ColorUtils) {
                            objICustomTabsCallback_Parcel5 = (Function1) new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.DateRangeInputKt$DateRangeInputContent$2$5$1$1
                                @Override // kotlin.jvm.functions.Function1
                                public final /* synthetic */ Unit invoke(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                    IsEnabledMessage(semanticsPropertyReceiver);
                                    return Unit.INSTANCE;
                                }

                                public final void IsEnabledMessage(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                    StringBuilder sb = new StringBuilder();
                                    sb.append(str2);
                                    sb.append(", ");
                                    sb.append(str3);
                                    SemanticsPropertiesKt.ColorUtils(semanticsPropertyReceiver, sb.toString());
                                }

                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }
                            };
                            composer3.FlutterError(objICustomTabsCallback_Parcel5);
                        }
                        composer3.Messages_gKt();
                        TextKt.IsEnabledMessage(str, companion14.FlutterError(new AppendedSemanticsElement(false, (Function1) objICustomTabsCallback_Parcel5)), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer3, 0, 0, 131068);
                        return;
                    }
                    composer3.ICustomTabsCallbackStub();
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }
            }), ComposableLambdaKt.ColorUtilsCompanion(composerFlutterError, -961726252, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DateRangeInputKt$DateRangeInputContent$2$6
                public final void ColorUtils(Composer composer3, int i9) {
                    if ((i9 & 3) == 2 && composer3.ICustomTabsServiceDefault()) {
                        composer3.ICustomTabsCallbackStub();
                    } else {
                        TextKt.IsEnabledMessage(upperCase, SemanticsModifierKt.IsEnabledMessage(Modifier.INSTANCE, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.DateRangeInputKt$DateRangeInputContent$2$6.1
                            public final void ColorUtilsCompanion(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public final /* synthetic */ Unit invoke(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                ColorUtilsCompanion(semanticsPropertyReceiver);
                                return Unit.INSTANCE;
                            }
                        }), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer3, 0, 0, 131068);
                    }
                }

                @Override // kotlin.jvm.functions.Function2
                public final /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                    ColorUtils(composer3, num.intValue());
                    return Unit.INSTANCE;
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }
            }), iColorUtils, dateInputValidator, dateInputFormat, localeIsEnabledMessageCompanion, datePickerColors, composerFlutterError, i3 | 1794048 | i6, i7);
            composer2.Messages_gKt();
            composer2.ToggleMessageCompanion();
            composer2.Messages_gKt();
            composer2.Messages_gKt();
        } else {
            composerFlutterError.ICustomTabsCallbackStub();
            composer2 = composerFlutterError;
        }
        ScopeUpdateScope scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1 = composer2.WakelockPlusApiCompanionExternalSyntheticLambda1();
        if (scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1 != null) {
            scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1.ColorUtils(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DateRangeInputKt$DateRangeInputContent$3
                @Override // kotlin.jvm.functions.Function2
                public final /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                    DateRangeInputKt.FlutterError(l, l2, function2, calendarModel, intRange, datePickerFormatter, selectableDates, datePickerColors, composer3, RecomposeScopeImplKt.IsEnabledMessageCompanion(i | 1));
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
}

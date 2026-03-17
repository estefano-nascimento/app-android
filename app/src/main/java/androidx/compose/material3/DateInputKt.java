package androidx.compose.material3;

import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.text.KeyboardOptions;
import androidx.compose.material3.InputIdentifier;
import androidx.compose.material3.Strings;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionTracer;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.internal.ComposableLambda;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.saveable.RememberSaveableKt;
import androidx.compose.runtime.saveable.Saver;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.semantics.AppendedSemanticsElement;
import androidx.compose.ui.semantics.SemanticsModifierKt;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.ui.text.input.ImeAction;
import androidx.compose.ui.text.input.KeyboardType;
import androidx.compose.ui.text.input.TextFieldValue;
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
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0080\u0001\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\u001ad\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\n2#\u0010\u000b\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u00010\n¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00020\b0\f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0019H\u0001¢\u0006\u0002\u0010\u001a\u001a\u0098\u0001\u0010\u001b\u001a\u00020\b2\u0006\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\n2\u0014\u0010\u000b\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\n\u0012\u0004\u0012\u00020\b0\f2\u0006\u0010\u0010\u001a\u00020\u00112\u0013\u0010\u001f\u001a\u000f\u0012\u0004\u0012\u00020\b\u0018\u00010 ¢\u0006\u0002\b!2\u0013\u0010\"\u001a\u000f\u0012\u0004\u0012\u00020\b\u0018\u00010 ¢\u0006\u0002\b!2\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020(2\n\u0010)\u001a\u00060*j\u0002`+2\u0006\u0010\u0018\u001a\u00020\u0019H\u0001ø\u0001\u0000¢\u0006\u0004\b,\u0010-\"\u0014\u0010\u0000\u001a\u00020\u0001X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0003\"\u0010\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0006\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006.²\u0006\n\u0010/\u001a\u000200X\u008a\u008e\u0002"}, d2 = {"InputTextFieldPadding", "Landroidx/compose/foundation/layout/PaddingValues;", "getInputTextFieldPadding", "()Landroidx/compose/foundation/layout/PaddingValues;", "InputTextNonErroneousBottomPadding", "Landroidx/compose/ui/unit/Dp;", CoreConstants.Wrapper.Type.FLUTTER, "DateInputContent", "", "selectedDateMillis", "", "onDateSelectionChange", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "dateInMillis", "calendarModel", "Landroidx/compose/material3/CalendarModel;", "yearRange", "Lkotlin/ranges/IntRange;", "dateFormatter", "Landroidx/compose/material3/DatePickerFormatter;", "selectableDates", "Landroidx/compose/material3/SelectableDates;", "colors", "Landroidx/compose/material3/DatePickerColors;", "(Ljava/lang/Long;Lkotlin/jvm/functions/Function1;Landroidx/compose/material3/CalendarModel;Lkotlin/ranges/IntRange;Landroidx/compose/material3/DatePickerFormatter;Landroidx/compose/material3/SelectableDates;Landroidx/compose/material3/DatePickerColors;Landroidx/compose/runtime/Composer;I)V", "DateInputTextField", "modifier", "Landroidx/compose/ui/Modifier;", "initialDateMillis", "label", "Lkotlin/Function0;", "Landroidx/compose/runtime/Composable;", "placeholder", "inputIdentifier", "Landroidx/compose/material3/InputIdentifier;", "dateInputValidator", "Landroidx/compose/material3/DateInputValidator;", "dateInputFormat", "Landroidx/compose/material3/DateInputFormat;", "locale", "Ljava/util/Locale;", "Landroidx/compose/material3/CalendarLocale;", "DateInputTextField-tQNruF0", "(Landroidx/compose/ui/Modifier;Ljava/lang/Long;Lkotlin/jvm/functions/Function1;Landroidx/compose/material3/CalendarModel;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ILandroidx/compose/material3/DateInputValidator;Landroidx/compose/material3/DateInputFormat;Ljava/util/Locale;Landroidx/compose/material3/DatePickerColors;Landroidx/compose/runtime/Composer;II)V", "material3_release", "text", "Landroidx/compose/ui/text/input/TextFieldValue;"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class DateInputKt {
    private static final PaddingValues ColorUtils = PaddingKt.ColorUtils(Dp.FlutterError(24.0f), Dp.FlutterError(10.0f), Dp.FlutterError(24.0f), 0.0f, 8);
    private static final float IsEnabledMessage = Dp.FlutterError(16.0f);

    public static final void ColorUtils(final Long l, final Function1<? super Long, Unit> function1, final CalendarModel calendarModel, final IntRange intRange, final DatePickerFormatter datePickerFormatter, final SelectableDates selectableDates, final DatePickerColors datePickerColors, Composer composer, final int i) {
        int i2;
        DateInputFormat dateInputFormat;
        Locale locale;
        Composer composer2;
        Composer composer3;
        Composer composerFlutterError = composer.FlutterError(643325609);
        if ((i & 6) == 0) {
            i2 = (composerFlutterError.IsEnabledMessageCompanion(l) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerFlutterError.IsEnabledMessage(function1) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerFlutterError.IsEnabledMessage(calendarModel) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerFlutterError.IsEnabledMessage(intRange) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= (i & 32768) == 0 ? composerFlutterError.IsEnabledMessageCompanion(datePickerFormatter) : composerFlutterError.IsEnabledMessage(datePickerFormatter) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= composerFlutterError.IsEnabledMessageCompanion(selectableDates) ? 131072 : C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        if ((1572864 & i) == 0) {
            i2 |= composerFlutterError.IsEnabledMessageCompanion(datePickerColors) ? 1048576 : 524288;
        }
        int i3 = i2;
        if ((i3 & 599187) != 599186 || !composerFlutterError.ICustomTabsServiceDefault()) {
            Locale localeIsEnabledMessageCompanion = ActualAndroid_androidKt.IsEnabledMessageCompanion(composerFlutterError);
            composerFlutterError.IsEnabledMessage(-356766397);
            boolean zIsEnabledMessageCompanion = composerFlutterError.IsEnabledMessageCompanion(localeIsEnabledMessageCompanion);
            Object objICustomTabsCallback_Parcel = composerFlutterError.ICustomTabsCallback_Parcel();
            if (zIsEnabledMessageCompanion || objICustomTabsCallback_Parcel == Composer.Companion.ColorUtils) {
                objICustomTabsCallback_Parcel = calendarModel.ColorUtils(localeIsEnabledMessageCompanion);
                composerFlutterError.FlutterError(objICustomTabsCallback_Parcel);
            }
            DateInputFormat dateInputFormat2 = (DateInputFormat) objICustomTabsCallback_Parcel;
            composerFlutterError.Messages_gKt();
            Strings.Companion companion = Strings.INSTANCE;
            String strIsEnabledMessage = Strings_androidKt.IsEnabledMessage(Strings.ColorUtilsCompanion(R.string.WakelockPlusApi), composerFlutterError);
            Strings.Companion companion2 = Strings.INSTANCE;
            String strIsEnabledMessage2 = Strings_androidKt.IsEnabledMessage(Strings.ColorUtilsCompanion(R.string.Messages_gKt), composerFlutterError);
            Strings.Companion companion3 = Strings.INSTANCE;
            String strIsEnabledMessage3 = Strings_androidKt.IsEnabledMessage(Strings.ColorUtilsCompanion(R.string.WakelockPlusApiCompanion), composerFlutterError);
            composerFlutterError.IsEnabledMessage(-356766049);
            boolean zIsEnabledMessageCompanion2 = composerFlutterError.IsEnabledMessageCompanion(dateInputFormat2);
            boolean z = (i3 & 57344) == 16384 || ((i3 & 32768) != 0 && composerFlutterError.IsEnabledMessageCompanion(datePickerFormatter));
            Object objICustomTabsCallback_Parcel2 = composerFlutterError.ICustomTabsCallback_Parcel();
            if ((zIsEnabledMessageCompanion2 || z) || objICustomTabsCallback_Parcel2 == Composer.Companion.ColorUtils) {
                dateInputFormat = dateInputFormat2;
                locale = localeIsEnabledMessageCompanion;
                DateInputValidator dateInputValidator = new DateInputValidator(intRange, selectableDates, dateInputFormat2, datePickerFormatter, strIsEnabledMessage, strIsEnabledMessage2, strIsEnabledMessage3, "", null, null, 768, null);
                composer2 = composerFlutterError;
                composer2.FlutterError(dateInputValidator);
                objICustomTabsCallback_Parcel2 = dateInputValidator;
            } else {
                dateInputFormat = dateInputFormat2;
                locale = localeIsEnabledMessageCompanion;
                composer2 = composerFlutterError;
            }
            DateInputValidator dateInputValidator2 = (DateInputValidator) objICustomTabsCallback_Parcel2;
            composer2.Messages_gKt();
            final String upperCase = dateInputFormat.getColorUtilsCompanion().toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(upperCase, "");
            Strings.Companion companion4 = Strings.INSTANCE;
            final String strIsEnabledMessage4 = Strings_androidKt.IsEnabledMessage(Strings.ColorUtilsCompanion(R.string.WakelockPlusApiCompanioncodec2), composer2);
            Modifier modifierIsEnabledMessage = PaddingKt.IsEnabledMessage(Modifier.INSTANCE.FlutterError(SizeKt.ColorUtils), ColorUtils);
            InputIdentifier.Companion companion5 = InputIdentifier.INSTANCE;
            int iIsEnabledMessageCompanion = InputIdentifier.Companion.IsEnabledMessageCompanion();
            dateInputValidator2.FlutterError = l;
            ComposableLambda composableLambdaColorUtilsCompanion = ComposableLambdaKt.ColorUtilsCompanion(composer2, -1819015125, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DateInputKt$DateInputContent$2
                @Override // kotlin.jvm.functions.Function2
                public final /* synthetic */ Unit invoke(Composer composer4, Integer num) {
                    FlutterError(composer4, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void FlutterError(Composer composer4, int i4) {
                    if ((i4 & 3) == 2 && composer4.ICustomTabsServiceDefault()) {
                        composer4.ICustomTabsCallbackStub();
                        return;
                    }
                    String str = strIsEnabledMessage4;
                    Modifier.Companion companion6 = Modifier.INSTANCE;
                    composer4.IsEnabledMessage(-694340528);
                    boolean zIsEnabledMessageCompanion3 = composer4.IsEnabledMessageCompanion((Object) strIsEnabledMessage4);
                    boolean zIsEnabledMessageCompanion4 = composer4.IsEnabledMessageCompanion((Object) upperCase);
                    final String str2 = strIsEnabledMessage4;
                    final String str3 = upperCase;
                    Object objICustomTabsCallback_Parcel3 = composer4.ICustomTabsCallback_Parcel();
                    if ((zIsEnabledMessageCompanion3 | zIsEnabledMessageCompanion4) || objICustomTabsCallback_Parcel3 == Composer.Companion.ColorUtils) {
                        objICustomTabsCallback_Parcel3 = (Function1) new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.DateInputKt$DateInputContent$2$1$1
                            public final void ColorUtilsCompanion(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                StringBuilder sb = new StringBuilder();
                                sb.append(str2);
                                sb.append(", ");
                                sb.append(str3);
                                SemanticsPropertiesKt.ColorUtils(semanticsPropertyReceiver, sb.toString());
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public final /* synthetic */ Unit invoke(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                ColorUtilsCompanion(semanticsPropertyReceiver);
                                return Unit.INSTANCE;
                            }

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }
                        };
                        composer4.FlutterError(objICustomTabsCallback_Parcel3);
                    }
                    composer4.Messages_gKt();
                    TextKt.IsEnabledMessage(str, companion6.FlutterError(new AppendedSemanticsElement(false, (Function1) objICustomTabsCallback_Parcel3)), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer4, 0, 0, 131068);
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }
            });
            ComposableLambda composableLambdaColorUtilsCompanion2 = ComposableLambdaKt.ColorUtilsCompanion(composer2, -564233108, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DateInputKt$DateInputContent$3
                public final void ColorUtils(Composer composer4, int i4) {
                    if ((i4 & 3) == 2 && composer4.ICustomTabsServiceDefault()) {
                        composer4.ICustomTabsCallbackStub();
                    } else {
                        TextKt.IsEnabledMessage(upperCase, SemanticsModifierKt.IsEnabledMessage(Modifier.INSTANCE, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.DateInputKt$DateInputContent$3.1
                            public final void ColorUtilsCompanion(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public final /* synthetic */ Unit invoke(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                ColorUtilsCompanion(semanticsPropertyReceiver);
                                return Unit.INSTANCE;
                            }
                        }), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer4, 0, 0, 131068);
                    }
                }

                @Override // kotlin.jvm.functions.Function2
                public final /* synthetic */ Unit invoke(Composer composer4, Integer num) {
                    ColorUtils(composer4, num.intValue());
                    return Unit.INSTANCE;
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }
            });
            int i4 = i3 << 3;
            composer3 = composer2;
            ColorUtils(modifierIsEnabledMessage, l, function1, calendarModel, composableLambdaColorUtilsCompanion, composableLambdaColorUtilsCompanion2, iIsEnabledMessageCompanion, dateInputValidator2, dateInputFormat, locale, datePickerColors, composer2, (i4 & 112) | 1794054 | (i4 & 896) | (i4 & 7168), (i3 >> 18) & 14);
            CompositionTracer compositionTracer = ComposerKt.FlutterError;
            if (compositionTracer != null) {
                compositionTracer.ColorUtilsCompanion();
            }
        } else {
            composerFlutterError.ICustomTabsCallbackStub();
            composer3 = composerFlutterError;
        }
        ScopeUpdateScope scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1 = composer3.WakelockPlusApiCompanionExternalSyntheticLambda1();
        if (scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1 != null) {
            scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1.ColorUtils(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DateInputKt$DateInputContent$4
                @Override // kotlin.jvm.functions.Function2
                public final /* synthetic */ Unit invoke(Composer composer4, Integer num) {
                    DateInputKt.ColorUtils(l, function1, calendarModel, intRange, datePickerFormatter, selectableDates, datePickerColors, composer4, RecomposeScopeImplKt.IsEnabledMessageCompanion(i | 1));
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

    /* JADX WARN: Multi-variable type inference failed */
    public static final void ColorUtils(final Modifier modifier, final Long l, final Function1<? super Long, Unit> function1, final CalendarModel calendarModel, final Function2<? super Composer, ? super Integer, Unit> function2, final Function2<? super Composer, ? super Integer, Unit> function22, final int i, final DateInputValidator dateInputValidator, final DateInputFormat dateInputFormat, final Locale locale, final DatePickerColors datePickerColors, Composer composer, final int i2, final int i3) {
        int i4;
        int i5;
        int i6;
        MutableState mutableState;
        Composer composerFlutterError = composer.FlutterError(-857008589);
        if ((i2 & 6) == 0) {
            i4 = (composerFlutterError.IsEnabledMessageCompanion(modifier) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= composerFlutterError.IsEnabledMessageCompanion(l) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= composerFlutterError.IsEnabledMessage(function1) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i4 |= composerFlutterError.IsEnabledMessage(calendarModel) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i4 |= composerFlutterError.IsEnabledMessage(function2) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i4 |= composerFlutterError.IsEnabledMessage(function22) ? 131072 : C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        if ((1572864 & i2) == 0) {
            i4 |= composerFlutterError.IsEnabledMessageCompanion(i) ? 1048576 : 524288;
        }
        if ((i2 & 12582912) == 0) {
            i4 |= composerFlutterError.IsEnabledMessageCompanion(dateInputValidator) ? 8388608 : ErrorCode.YT_SDK_VERIFY_ERROR;
        }
        if ((i2 & 100663296) == 0) {
            i4 |= composerFlutterError.IsEnabledMessageCompanion(dateInputFormat) ? 67108864 : 33554432;
        }
        if ((i2 & C.ENCODING_PCM_32BIT) == 0) {
            i4 |= composerFlutterError.IsEnabledMessage(locale) ? 536870912 : 268435456;
        }
        if ((i3 & 6) == 0) {
            i5 = i3 | (composerFlutterError.IsEnabledMessageCompanion(datePickerColors) ? 4 : 2);
        } else {
            i5 = i3;
        }
        if ((i4 & 306783379) != 306783378 || (i5 & 3) != 2 || !composerFlutterError.ICustomTabsServiceDefault()) {
            int i7 = i4;
            final MutableState mutableState2 = (MutableState) RememberSaveableKt.ColorUtilsCompanion(new Object[0], null, null, new Function0<MutableState<String>>() { // from class: androidx.compose.material3.DateInputKt$DateInputTextField$errorText$1
                @Override // kotlin.jvm.functions.Function0
                /* JADX INFO: renamed from: ColorUtils, reason: merged with bridge method [inline-methods] */
                public final MutableState<String> invoke() {
                    return SnapshotStateKt__SnapshotStateKt.IsEnabledMessageCompanion$default("", null, 2, null);
                }
            }, composerFlutterError, 6);
            Object[] objArr = new Object[0];
            TextFieldValue.Companion companion = TextFieldValue.INSTANCE;
            Saver<TextFieldValue, Object> saverIsEnabledMessageCompanion = TextFieldValue.Companion.IsEnabledMessageCompanion();
            composerFlutterError.IsEnabledMessage(1947288557);
            boolean z = (i7 & 112) == 32;
            boolean zIsEnabledMessage = composerFlutterError.IsEnabledMessage(calendarModel);
            int i8 = i7 & 234881024;
            boolean z2 = i8 == 67108864;
            boolean zIsEnabledMessage2 = composerFlutterError.IsEnabledMessage(locale);
            Object objICustomTabsCallback_Parcel = composerFlutterError.ICustomTabsCallback_Parcel();
            if ((z | zIsEnabledMessage | z2 | zIsEnabledMessage2) || objICustomTabsCallback_Parcel == Composer.Companion.ColorUtils) {
                objICustomTabsCallback_Parcel = (Function0) new Function0<MutableState<TextFieldValue>>() { // from class: androidx.compose.material3.DateInputKt$DateInputTextField$text$2$1
                    /* JADX WARN: Removed duplicated region for block: B:6:0x001a  */
                    @Override // kotlin.jvm.functions.Function0
                    /* JADX INFO: renamed from: FlutterError, reason: merged with bridge method [inline-methods] */
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct code enable 'Show inconsistent code' option in preferences
                    */
                    public final androidx.compose.runtime.MutableState<androidx.compose.ui.text.input.TextFieldValue> invoke() {
                        /*
                            r8 = this;
                            java.lang.Long r0 = r1
                            if (r0 == 0) goto L1a
                            androidx.compose.material3.CalendarModel r1 = r2
                            androidx.compose.material3.DateInputFormat r2 = r3
                            java.util.Locale r3 = r4
                            java.lang.Number r0 = (java.lang.Number) r0
                            long r4 = r0.longValue()
                            java.lang.String r0 = r2.getFlutterError()
                            java.lang.String r0 = r1.IsEnabledMessageCompanion(r4, r0, r3)
                            if (r0 != 0) goto L1c
                        L1a:
                            java.lang.String r0 = ""
                        L1c:
                            r2 = r0
                            r0 = 0
                            long r3 = androidx.compose.ui.text.TextRangeKt.FlutterError(r0, r0)
                            androidx.compose.ui.text.input.TextFieldValue r0 = new androidx.compose.ui.text.input.TextFieldValue
                            r5 = 0
                            r6 = 4
                            r7 = 0
                            r1 = r0
                            r1.<init>(r2, r3, r5, r6, r7)
                            r1 = 2
                            r2 = 0
                            androidx.compose.runtime.MutableState r0 = androidx.compose.runtime.SnapshotStateKt.IsEnabledMessageCompanion$default(r0, r2, r1, r2)
                            return r0
                        */
                        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.DateInputKt$DateInputTextField$text$2$1.invoke():androidx.compose.runtime.MutableState");
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }
                };
                composerFlutterError.FlutterError(objICustomTabsCallback_Parcel);
            }
            composerFlutterError.Messages_gKt();
            final MutableState mutableStateIsEnabledMessage = RememberSaveableKt.IsEnabledMessage(objArr, saverIsEnabledMessageCompanion, (Function0) objICustomTabsCallback_Parcel, composerFlutterError);
            TextFieldValue textFieldValue = (TextFieldValue) mutableStateIsEnabledMessage.getIsEnabledMessage();
            composerFlutterError.IsEnabledMessage(1947289016);
            boolean z3 = i8 == 67108864;
            boolean zIsEnabledMessageCompanion = composerFlutterError.IsEnabledMessageCompanion(mutableStateIsEnabledMessage);
            boolean zIsEnabledMessageCompanion2 = composerFlutterError.IsEnabledMessageCompanion(mutableState2);
            boolean z4 = (i7 & 896) == 256;
            boolean zIsEnabledMessage3 = composerFlutterError.IsEnabledMessage(calendarModel);
            boolean z5 = (i7 & 29360128) == 8388608;
            boolean z6 = (i7 & 3670016) == 1048576;
            boolean zIsEnabledMessage4 = composerFlutterError.IsEnabledMessage(locale);
            Object objICustomTabsCallback_Parcel2 = composerFlutterError.ICustomTabsCallback_Parcel();
            if (((z3 | zIsEnabledMessageCompanion | zIsEnabledMessageCompanion2 | z4 | zIsEnabledMessage3 | z5 | z6) || zIsEnabledMessage4) || objICustomTabsCallback_Parcel2 == Composer.Companion.ColorUtils) {
                i6 = i7;
                mutableState = mutableState2;
                objICustomTabsCallback_Parcel2 = (Function1) new Function1<TextFieldValue, Unit>() { // from class: androidx.compose.material3.DateInputKt$DateInputTextField$1$1
                    @Override // kotlin.jvm.functions.Function1
                    public final /* synthetic */ Unit invoke(TextFieldValue textFieldValue2) {
                        IsEnabledMessage(textFieldValue2);
                        return Unit.INSTANCE;
                    }

                    /* JADX WARN: Removed duplicated region for block: B:34:0x010c  */
                    /* JADX WARN: Removed duplicated region for block: B:42:0x012b  */
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct code enable 'Show inconsistent code' option in preferences
                    */
                    public final void IsEnabledMessage(androidx.compose.ui.text.input.TextFieldValue r11) {
                        /*
                            Method dump skipped, instruction units count: 379
                            To view this dump change 'Code comments level' option to 'DEBUG'
                        */
                        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.DateInputKt$DateInputTextField$1$1.IsEnabledMessage(androidx.compose.ui.text.input.TextFieldValue):void");
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(1);
                    }
                };
                composerFlutterError.FlutterError(objICustomTabsCallback_Parcel2);
            } else {
                mutableState = mutableState2;
                i6 = i7;
            }
            Function1 function12 = (Function1) objICustomTabsCallback_Parcel2;
            composerFlutterError.Messages_gKt();
            Modifier modifierIsEnabledMessage = PaddingKt.IsEnabledMessage(modifier, 0.0f, 0.0f, 0.0f, StringsKt.isBlank((CharSequence) mutableState.getIsEnabledMessage()) ^ true ? Dp.FlutterError(0.0f) : IsEnabledMessage, 7);
            composerFlutterError.IsEnabledMessage(1947290848);
            final MutableState mutableState3 = mutableState;
            boolean zIsEnabledMessageCompanion3 = composerFlutterError.IsEnabledMessageCompanion(mutableState3);
            Object objICustomTabsCallback_Parcel3 = composerFlutterError.ICustomTabsCallback_Parcel();
            if (zIsEnabledMessageCompanion3 || objICustomTabsCallback_Parcel3 == Composer.Companion.ColorUtils) {
                objICustomTabsCallback_Parcel3 = (Function1) new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.DateInputKt$DateInputTextField$2$1
                    @Override // kotlin.jvm.functions.Function1
                    public final /* synthetic */ Unit invoke(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                        IsEnabledMessageCompanion(semanticsPropertyReceiver);
                        return Unit.INSTANCE;
                    }

                    public final void IsEnabledMessageCompanion(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                        if (!StringsKt.isBlank(mutableState3.getIsEnabledMessage())) {
                            SemanticsPropertiesKt.FlutterError(semanticsPropertyReceiver, mutableState3.getIsEnabledMessage());
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }
                };
                composerFlutterError.FlutterError(objICustomTabsCallback_Parcel3);
            }
            composerFlutterError.Messages_gKt();
            Modifier modifierFlutterError = modifierIsEnabledMessage.FlutterError(new AppendedSemanticsElement(false, (Function1) objICustomTabsCallback_Parcel3));
            ComposableLambda composableLambdaColorUtilsCompanion = ComposableLambdaKt.ColorUtilsCompanion(composerFlutterError, -591991974, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DateInputKt$DateInputTextField$3
                public final void ColorUtils(Composer composer2, int i9) {
                    if ((i9 & 3) == 2 && composer2.ICustomTabsServiceDefault()) {
                        composer2.ICustomTabsCallbackStub();
                    } else if (!StringsKt.isBlank(mutableState3.getIsEnabledMessage())) {
                        TextKt.IsEnabledMessage(mutableState3.getIsEnabledMessage(), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer2, 0, 0, 131070);
                    }
                }

                @Override // kotlin.jvm.functions.Function2
                public final /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                    ColorUtils(composer2, num.intValue());
                    return Unit.INSTANCE;
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }
            });
            boolean zIsBlank = StringsKt.isBlank((CharSequence) mutableState3.getIsEnabledMessage());
            DateVisualTransformation dateVisualTransformation = new DateVisualTransformation(dateInputFormat);
            KeyboardType.Companion companion2 = KeyboardType.INSTANCE;
            int iColorUtils = KeyboardType.Companion.ColorUtils();
            ImeAction.Companion companion3 = ImeAction.INSTANCE;
            int i9 = i6 << 6;
            OutlinedTextFieldKt.ColorUtils(textFieldValue, function12, modifierFlutterError, false, false, null, function2, function22, null, null, null, null, composableLambdaColorUtilsCompanion, !zIsBlank, dateVisualTransformation, new KeyboardOptions(0, false, iColorUtils, ImeAction.Companion.ColorUtilsCompanion(), null, 17, null), null, true, 0, 0, null, null, datePickerColors.getIsEnabledMessageCompanion(), composerFlutterError, (i9 & 3670016) | (i9 & 29360128), 12779904, 0, 4001592);
        } else {
            composerFlutterError.ICustomTabsCallbackStub();
        }
        ScopeUpdateScope scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1 = composerFlutterError.WakelockPlusApiCompanionExternalSyntheticLambda1();
        if (scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1 != null) {
            scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1.ColorUtils(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DateInputKt$DateInputTextField$4
                @Override // kotlin.jvm.functions.Function2
                public final /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                    DateInputKt.ColorUtils(modifier, l, function1, calendarModel, function2, function22, i, dateInputValidator, dateInputFormat, locale, datePickerColors, composer2, RecomposeScopeImplKt.IsEnabledMessageCompanion(i2 | 1), RecomposeScopeImplKt.IsEnabledMessageCompanion(i3));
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

    public static final PaddingValues IsEnabledMessage() {
        return ColorUtils;
    }
}

package br.com.xp.shared.extensions;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Transformation;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.adobe.marketing.mobile.internal.CoreConstants;
import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import com.dynatrace.android.agent.Global;
import com.google.firebase.dynamiclinks.DynamicLink;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.microsoft.appcenter.utils.HandlerUtils;
import io.reactivex.Completable;
import io.reactivex.Scheduler;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Action;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.text.NumberFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorTypeConstructor;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000À\u0001\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a*\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u00062\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b\u001a\u0011\u0010\n\u001a\u00020\u000b*\u0004\u0018\u00010\f¢\u0006\u0002\u0010\r\u001a\u0012\u0010\u000e\u001a\u00020\f*\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000b\u001a\u0012\u0010\u0011\u001a\u00020\f*\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000b\u001a\n\u0010\u0012\u001a\u00020\f*\u00020\u000b\u001a\n\u0010\u0013\u001a\u00020\f*\u00020\u000b\u001a\n\u0010\u0014\u001a\u00020\f*\u00020\u000b\u001a\u0011\u0010\u0015\u001a\u00020\f*\u0004\u0018\u00010\u000b¢\u0006\u0002\u0010\u0016\u001a\n\u0010\u0017\u001a\u00020\f*\u00020\u000b\u001a\n\u0010\u0018\u001a\u00020\f*\u00020\u000b\u001a\n\u0010\u0019\u001a\u00020\f*\u00020\u000b\u001a\n\u0010\u001a\u001a\u00020\f*\u00020\u000b\u001a\n\u0010\u001b\u001a\u00020\f*\u00020\u000b\u001a\n\u0010\u001c\u001a\u00020\f*\u00020\u000b\u001a\n\u0010\u001d\u001a\u00020\f*\u00020\u000b\u001a\n\u0010\u001e\u001a\u00020\f*\u00020\u000b\u001a\n\u0010\u001f\u001a\u00020\f*\u00020\u000b\u001a\n\u0010 \u001a\u00020\f*\u00020\u000b\u001a\n\u0010!\u001a\u00020\f*\u00020\u000b\u001a\n\u0010\"\u001a\u00020\t*\u00020#\u001a\n\u0010$\u001a\u00020\t*\u00020#\u001a\n\u0010%\u001a\u00020\t*\u00020#\u001a\n\u0010&\u001a\u00020\u000b*\u00020'\u001a\f\u0010(\u001a\u00020\f*\u0004\u0018\u00010'\u001a\u0014\u0010)\u001a\u00020\t*\u00020*2\u0006\u0010+\u001a\u00020'H\u0007\u001a\u001a\u0010,\u001a\u00020\t*\u00020*2\u0006\u0010-\u001a\u00020.2\u0006\u0010/\u001a\u00020\u000b\u001a\u001a\u00100\u001a\u00020\t*\u00020*2\u0006\u00101\u001a\u00020\u000b2\u0006\u00102\u001a\u00020\u000b\u001a\n\u00103\u001a\u00020'*\u00020'\u001a\n\u00104\u001a\u00020'*\u00020'\u001a\n\u00105\u001a\u00020'*\u00020'\u001a\u0012\u00106\u001a\u00020'*\u00020'2\u0006\u00107\u001a\u00020'\u001a\n\u00108\u001a\u00020'*\u00020'\u001a\n\u00109\u001a\u00020:*\u00020#\u001a\n\u0010;\u001a\u00020**\u00020#\u001a\n\u0010<\u001a\u00020=*\u00020#\u001a\n\u0010>\u001a\u00020\f*\u00020'\u001a\n\u0010?\u001a\u00020\t*\u00020#\u001a\u0011\u0010@\u001a\u00020'*\u0004\u0018\u00010A¢\u0006\u0002\u0010B\u001a\u0013\u0010C\u001a\u0004\u0018\u00010'*\u0004\u0018\u00010D¢\u0006\u0002\u0010E\u001a\n\u0010F\u001a\u00020\t*\u00020#\u001a\n\u0010G\u001a\u00020'*\u00020'\u001a\n\u0010G\u001a\u00020'*\u00020\u0002\u001a\f\u0010H\u001a\u00020'*\u0004\u0018\u00010\u0002\u001a\u0011\u0010I\u001a\u00020'*\u0004\u0018\u00010D¢\u0006\u0002\u0010E\u001a\u0011\u0010J\u001a\u00020'*\u0004\u0018\u00010D¢\u0006\u0002\u0010E\u001a\u0011\u0010K\u001a\u00020'*\u0004\u0018\u00010D¢\u0006\u0002\u0010E\u001a\u0017\u0010L\u001a\n M*\u0004\u0018\u00010'0'*\u00020D¢\u0006\u0002\u0010N\u001a\u0017\u0010O\u001a\n M*\u0004\u0018\u00010'0'*\u00020D¢\u0006\u0002\u0010N\u001a\u001e\u0010P\u001a\u00020Q*\u00020D2\b\b\u0002\u0010R\u001a\u00020'2\b\b\u0002\u0010S\u001a\u00020'\u001a\u0019\u0010T\u001a\u00020'*\u0004\u0018\u00010D2\u0006\u0010U\u001a\u00020V¢\u0006\u0002\u0010W\u001a\f\u0010X\u001a\u00020'*\u0004\u0018\u00010\u0002\u001a\u0019\u0010Y\u001a\n M*\u0004\u0018\u00010'0'*\u0004\u0018\u00010D¢\u0006\u0002\u0010E\u001a\n\u0010Z\u001a\u00020D*\u00020D\u001a\n\u0010I\u001a\u00020'*\u00020'\u001a\n\u0010[\u001a\u00020'*\u00020'\u001a\n\u0010\\\u001a\u00020'*\u00020'\u001a\n\u0010]\u001a\u00020'*\u00020'\u001a\u0012\u0010^\u001a\u00020'*\u00020'2\u0006\u0010U\u001a\u00020V\u001a\u0016\u0010_\u001a\u000e\u0012\u0004\u0012\u00020'\u0012\u0004\u0012\u00020'0`*\u00020'\u001a\n\u0010a\u001a\u00020'*\u00020'\u001a\n\u0010b\u001a\u00020'*\u00020'\u001a\n\u0010c\u001a\u00020'*\u00020d\u001a\n\u0010e\u001a\u00020'*\u00020f\u001a\n\u0010g\u001a\u00020'*\u00020f\u001a\n\u0010h\u001a\u00020'*\u00020f\u001a\n\u0010i\u001a\u00020'*\u00020f\u001a\n\u0010j\u001a\u00020f*\u00020'\u001a\u0012\u0010k\u001a\u00020f*\u00020f2\u0006\u0010l\u001a\u00020\u000b\u001a\u0012\u0010m\u001a\u00020f*\u00020f2\u0006\u0010l\u001a\u00020\u000b\u001a\u001a\u0010n\u001a\u00020\f*\u00020f2\u0006\u0010o\u001a\u00020\u000b2\u0006\u0010p\u001a\u00020'\u001a\n\u0010q\u001a\u00020A*\u00020A\u001a\n\u0010r\u001a\u00020'*\u00020'\u001a\u0014\u0010s\u001a\u00020'*\u00020'2\b\b\u0002\u0010t\u001a\u00020\u000b\u001a\n\u0010u\u001a\u00020'*\u00020'\u001a\n\u0010v\u001a\u00020\f*\u00020'\u001a\n\u0010w\u001a\u00020\f*\u00020'\u001a\u0011\u0010x\u001a\u00020'*\u0004\u0018\u00010\u000b¢\u0006\u0002\u0010y\u001a\n\u0010z\u001a\u00020\u000b*\u00020'\u001a\n\u0010{\u001a\u00020'*\u00020'\u001a\u0012\u0010|\u001a\u00020'*\u00020'2\u0006\u0010}\u001a\u00020'\u001a\n\u0010~\u001a\u00020'*\u00020'\u001a\n\u0010\u007f\u001a\u00020'*\u00020'\u001a\u000b\u0010\u0080\u0001\u001a\u00020'*\u00020'\u001a\u000b\u0010\u0081\u0001\u001a\u00020'*\u00020'\u001a\u000b\u0010\u0082\u0001\u001a\u00020'*\u00020'\u001a\u000b\u0010\u0083\u0001\u001a\u00020'*\u00020'\u001a\u000b\u0010\u0084\u0001\u001a\u00020\f*\u00020'\u001a\u000b\u0010\u0085\u0001\u001a\u00020\f*\u00020'\u001a\u000b\u0010\u0086\u0001\u001a\u00020'*\u00020'\u001a\f\u0010\u0087\u0001\u001a\u00020\t*\u00030\u0088\u0001\u001a\f\u0010\u0089\u0001\u001a\u00030\u008a\u0001*\u00020#\u001a\u000b\u0010\u008b\u0001\u001a\u00020\t*\u00020#\u001a\u000b\u0010\u008c\u0001\u001a\u00020\t*\u00020#\u001a\u0014\u0010\u008d\u0001\u001a\u00020D*\u00020D2\u0007\u0010\u008e\u0001\u001a\u00020\u000b\u001a\u0014\u0010\u008f\u0001\u001a\u00020D*\u00020D2\u0007\u0010\u008e\u0001\u001a\u00020\u000b\u001a\u0014\u0010\u0090\u0001\u001a\u00020D*\u00020D2\u0007\u0010\u0091\u0001\u001a\u00020\u000b\u001a\u000b\u0010\u0092\u0001\u001a\u00020D*\u00020D\u001a\u0014\u0010\u0093\u0001\u001a\u00020\f*\u00020D2\u0007\u0010\u0094\u0001\u001a\u00020D\u001a\u0014\u0010\u0095\u0001\u001a\u00020\f*\u00020D2\u0007\u0010\u0094\u0001\u001a\u00020D\u001a\u0013\u0010\u0096\u0001\u001a\u00020\f*\u00020D2\u0006\u0010l\u001a\u00020D\u001a\u0013\u0010\u0097\u0001\u001a\u00020\f*\u00020D2\u0006\u0010l\u001a\u00020D\u001a\u0013\u0010\u0098\u0001\u001a\u00020\f*\u00020D2\u0006\u0010l\u001a\u00020D\u001a\u000b\u0010\u0099\u0001\u001a\u00020\t*\u00020#\u001a\u0013\u0010\u009a\u0001\u001a\u00020\f*\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u000b\u001a\u000b\u0010\u009b\u0001\u001a\u00020\f*\u00020\u000b\u001a'\u0010\u009c\u0001\u001a\u00020\u000b*\u00030\u009d\u00012\u0006\u00107\u001a\u00020\u000b2\u0011\b\u0002\u0010\u009e\u0001\u001a\n\u0018\u00010\u009f\u0001R\u00030\u009d\u0001\u001a_\u0010 \u0001\u001a\u00020\t\"\u0005\b\u0000\u0010¡\u0001\"\u0005\b\u0001\u0010¢\u0001\"\u0005\b\u0002\u0010£\u00012\n\u0010¤\u0001\u001a\u0005\u0018\u0001H¡\u00012\n\u0010¥\u0001\u001a\u0005\u0018\u0001H¢\u00012\u001d\u0010¦\u0001\u001a\u0018\u0012\u0005\u0012\u0003H¡\u0001\u0012\u0005\u0012\u0003H¢\u0001\u0012\u0005\u0012\u0003H£\u00010§\u0001H\u0086\bø\u0001\u0000¢\u0006\u0003\u0010¨\u0001\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006©\u0001"}, d2 = {"runWithDelay", "Lio/reactivex/disposables/Disposable;", "", "delay", "", "scheduler", "Lio/reactivex/Scheduler;", "function", "Lkotlin/Function0;", "", "toInt", "", "", "(Ljava/lang/Boolean;)I", "lengthIsBiggerThan", "", "i", "withoutSpaceslengthIsBiggerThan", "isSuccessCode", "isNoContentCode", "isSuccessRange", "isNullOrZero", "(Ljava/lang/Integer;)Z", "isPreconditionFailed", "isCreateOrSuccessCode", "isNotContentSuccessCode", "isNonAuthoritativeCode", "isForbiddenError", "isBadRequestError", "isNotAuthorized", "isNotFound", "isPartialSuccess", "isErrorForbidden", "isInternalError", "hide", "Landroid/view/View;", "showWithAnimation", "show", "toDrawIcon", "", "isNotNullOrEmpty", "textEditable", "Landroid/widget/TextView;", "content", "setAppearence", "context", "Landroid/content/Context;", "resId", "increaseText", "startValue", "endValue", "toBold", "toItalic", "toUnder", "toColored", TtmlNode.ATTR_TTS_COLOR, "breakLine", "toEditText", "Landroid/widget/EditText;", "toTextView", "toButton", "Landroid/widget/Button;", "isEmptyObject", "hideHeight", "toPercentageWithSinal", "", "(Ljava/lang/Float;)Ljava/lang/String;", "toPercentageWithSignal", "", "(Ljava/lang/Double;)Ljava/lang/String;", "showHeight", "toRoundPercentageFormat", "toPercentageFormat", "toMoneyFormat", "toMoneyFormatPositiveOrNegative", "toMoneyFormatWithoutPrefix", "toPositiveMoneyFormat", "kotlin.jvm.PlatformType", "(D)Ljava/lang/String;", "toNegativeMoneyFormat", "formatNumberWithLocale", "Ljava/text/NumberFormat;", "positivePrefix", "negativePrefix", "toNumberFormatOrEmpty", "locale", "Ljava/util/Locale;", "(Ljava/lang/Double;Ljava/util/Locale;)Ljava/lang/String;", "toValueStringOrEmpty", "toNumberFormat", "roundWith2Places", "toSelectableValueFormat", "dateTimeToDateFormat", "toDateFormat", "toTimeFormat", "toDateFormatWithUTC", "Lkotlin/Pair;", "toDateFormatRequest", "toDateFormatRequestUTC", "getFormattedDateTime", "Ljava/util/Date;", "getFormatedDate", "Ljava/util/Calendar;", "getFormatedDateForRequest", "getFormatedDateForFirebase", "getFormatedDateForAnalytics", "toCalendar", "getDaysBefore", "value", "getMinutesAfter", "isAfterThan", "hours", "date", "to80Percent", "toAccountType", "toAgencyFormat", "padCount", "toDocumentFormat", "isDouble", "isInt", "toStringOrEmpty", "(Ljava/lang/Integer;)Ljava/lang/String;", "mixWithBlack", "maskAccount", "maskIt", "mask", "maskDocument", "clearNonDigits", "maskToCPF", "maskToCNPJ", "maskToDate", "maskPhone", "validateCPF", "validateDate", "maskEmail", "collapse", "Landroid/widget/LinearLayout;", "getRectOnScreen", "Landroid/graphics/RectF;", "setUnselectedItems", "setSelectedItems", "roundUp", "decimalCase", "roundDown", "truncate", "decimal", "roundHundred", "isValueBiggerThanOrEquals", "minimalInitialInvestment", "isValueBiggerThan", "isValueSmallThanOrEquals", "isValueSmallThan", "isValueIsEquals", "expand", "isBiggerOrEqualsThan", "isBiggerThanMaxRatingCount", "getXPColor", "Landroid/content/res/Resources;", "theme", "Landroid/content/res/Resources$Theme;", "ifNotNull", "A", "B", CoreConstants.Wrapper.Type.REACT_NATIVE, "a", "b", "code", "Lkotlin/Function2;", "(Ljava/lang/Object;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V", "shared_ricoRelease"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class KotlinExtensionsKt {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;

    public static /* synthetic */ Object ColorUtilsCompanion(int i, int i2, int i3, int i4, int i5, int i6, Object[] objArr) {
        int i7 = ~i;
        int i8 = ~i2;
        int i9 = (~(i7 | i8)) | (~(i7 | i6)) | (~(i8 | i6));
        int i10 = ~(i2 | i7);
        int i11 = i6 | i10 | (~(i8 | i));
        int i12 = i6 + i + i5 + ((-393945980) * i3) + (1728320405 * i4);
        int i13 = i12 * i12;
        int i14 = ((-1552544754) * i6) + 1566572544 + ((-1100352524) * i) + (i9 * (-226096115)) + ((-226096115) * i10) + (226096115 * i11) + ((-1326448640) * i5) + (2076180480 * i3) + ((-877658112) * i4) + (214302720 * i13);
        int i15 = ((i6 * (-252835662)) - 192251156) + (i * (-252834676)) + (i9 * (-493)) + (i10 * (-493)) + (i11 * 493) + (i5 * (-252835169)) + (i3 * 1574575612) + (i4 * 147979147) + (i13 * (-1426456576));
        boolean z = false;
        switch (i14 + (i15 * i15 * 2075787264)) {
            case 1:
                return FlutterError(objArr);
            case 2:
                return ColorUtilsCompanion(objArr);
            case 3:
                return IsEnabledMessage(objArr);
            case 4:
                return IsEnabledMessageCompanion(objArr);
            case 5:
                return ColorUtils(objArr);
            case 6:
                return WakelockPlusApiCompanion(objArr);
            case 7:
                int iIntValue = ((Number) objArr[0]).intValue();
                int i16 = 2 % 2;
                int i17 = IsEnabledMessage + 87;
                int i18 = i17 % 128;
                FlutterError = i18;
                if (i17 % 2 == 0 ? iIntValue == 204 : iIntValue == 5846) {
                    int i19 = i18 + 93;
                    IsEnabledMessage = i19 % 128;
                    if (i19 % 2 == 0) {
                        int i20 = 3 / 4;
                    }
                    z = true;
                }
                return Boolean.valueOf(z);
            case 8:
                return ToggleMessageCompanion(objArr);
            default:
                Function0 function0 = (Function0) objArr[0];
                int i21 = 2 % 2;
                int i22 = IsEnabledMessage + 15;
                FlutterError = i22 % 128;
                int i23 = i22 % 2;
                Intrinsics.checkNotNullParameter(function0, "");
                function0.invoke();
                int i24 = IsEnabledMessage + 59;
                FlutterError = i24 % 128;
                int i25 = i24 % 2;
                return null;
        }
    }

    public static /* synthetic */ Disposable runWithDelay$default(Object obj, long j, Scheduler scheduler, Function0 function0, int i, Object obj2) {
        int i2 = 2 % 2;
        if ((i & 2) != 0) {
            int i3 = FlutterError + 29;
            IsEnabledMessage = i3 % 128;
            if (i3 % 2 == 0) {
                Schedulers.ColorUtilsCompanion();
                throw null;
            }
            scheduler = Schedulers.ColorUtilsCompanion();
        }
        Disposable disposableIsEnabledMessage = IsEnabledMessage(obj, j, scheduler, function0);
        int i4 = IsEnabledMessage + 101;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return disposableIsEnabledMessage;
        }
        throw null;
    }

    private static final void IsEnabledMessage(final Function0 function0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(function0, "");
        HandlerUtils.ColorUtils(new Runnable() { // from class: br.com.xp.shared.extensions.KotlinExtensionsKt$$ExternalSyntheticLambda1
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // java.lang.Runnable
            public final void run() {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 55;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                KotlinExtensionsKt.m410$r8$lambda$bg05NqcOkeqXreD_Ixzm1itFj0(function0);
                int i5 = ColorUtils + 5;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
            }
        });
        int i2 = IsEnabledMessage + 17;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 111;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            int i3 = 91 / 0;
        } else {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
        }
        int i4 = FlutterError + 59;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 97 / 0;
        }
        return null;
    }

    public static final Disposable IsEnabledMessage(Object obj, long j, Scheduler scheduler, final Function0<Unit> function0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(obj, "");
        Intrinsics.checkNotNullParameter(scheduler, "");
        Intrinsics.checkNotNullParameter(function0, "");
        Completable completableDoOnComplete = Completable.complete().delay(j, TimeUnit.MILLISECONDS, scheduler).doOnComplete(new Action() { // from class: br.com.xp.shared.extensions.KotlinExtensionsKt$$ExternalSyntheticLambda2
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Action
            public final void run() {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 59;
                ColorUtilsCompanion = i3 % 128;
                if (i3 % 2 == 0) {
                    KotlinExtensionsKt.$r8$lambda$_iATqamzwzGqvP39IgMEVtd9AU4(function0);
                    int i4 = 25 / 0;
                } else {
                    KotlinExtensionsKt.$r8$lambda$_iATqamzwzGqvP39IgMEVtd9AU4(function0);
                }
                int i5 = IsEnabledMessageCompanion + 99;
                ColorUtilsCompanion = i5 % 128;
                if (i5 % 2 == 0) {
                    int i6 = 23 / 0;
                }
            }
        });
        Action action = new Action() { // from class: br.com.xp.shared.extensions.KotlinExtensionsKt$$ExternalSyntheticLambda3
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Action
            public final void run() {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 95;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                Object obj2 = null;
                KotlinExtensionsKt.$r8$lambda$LH2zkuqozx4w3UTb9ue039PLqYo();
                if (i4 != 0) {
                    obj2.hashCode();
                    throw null;
                }
                int i5 = ColorUtilsCompanion + 97;
                IsEnabledMessageCompanion = i5 % 128;
                if (i5 % 2 == 0) {
                    return;
                }
                obj2.hashCode();
                throw null;
            }
        };
        final Function1 function1 = new Function1() { // from class: br.com.xp.shared.extensions.KotlinExtensionsKt$$ExternalSyntheticLambda4
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 5;
                ColorUtilsCompanion = i3 % 128;
                Throwable th = (Throwable) obj2;
                if (i3 % 2 == 0) {
                    return KotlinExtensionsKt.$r8$lambda$d8HvR387s8XruwaQi19kkO16BJo(th);
                }
                KotlinExtensionsKt.$r8$lambda$d8HvR387s8XruwaQi19kkO16BJo(th);
                throw null;
            }
        };
        Disposable disposableSubscribe = completableDoOnComplete.subscribe(action, new Consumer() { // from class: br.com.xp.shared.extensions.KotlinExtensionsKt$$ExternalSyntheticLambda5
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj2) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 21;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                KotlinExtensionsKt.$r8$lambda$_JQ_esBoRMbFLXABeuhUT5eomjk(function1, obj2);
                int i5 = IsEnabledMessage + 21;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
            }
        });
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "");
        int i2 = FlutterError + 125;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return disposableSubscribe;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    private static final Unit IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = FlutterError + 81;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            Unit unit = Unit.INSTANCE;
            throw null;
        }
        Unit unit2 = Unit.INSTANCE;
        int i3 = FlutterError + 115;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        return unit2;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0042  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final boolean FlutterError(java.lang.CharSequence r10) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xp.shared.extensions.KotlinExtensionsKt.IsEnabledMessage
            int r1 = r1 + 101
            int r2 = r1 % 128
            br.com.xp.shared.extensions.KotlinExtensionsKt.FlutterError = r2
            int r1 = r1 % r0
            r2 = 5
            java.lang.String r3 = ""
            if (r1 == 0) goto L2a
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r3)
            java.lang.String r4 = r10.toString()
            java.lang.String r5 = " "
            java.lang.String r6 = ""
            r7 = 0
            r8 = 2
            r9 = 0
            java.lang.String r10 = kotlin.text.StringsKt.replace$default(r4, r5, r6, r7, r8, r9)
            int r10 = r10.length()
            if (r10 <= r2) goto L4d
            goto L42
        L2a:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r3)
            java.lang.String r3 = r10.toString()
            java.lang.String r4 = " "
            java.lang.String r5 = ""
            r6 = 0
            r7 = 4
            r8 = 0
            java.lang.String r10 = kotlin.text.StringsKt.replace$default(r3, r4, r5, r6, r7, r8)
            int r10 = r10.length()
            if (r10 <= r2) goto L4d
        L42:
            int r10 = br.com.xp.shared.extensions.KotlinExtensionsKt.IsEnabledMessage
            int r10 = r10 + 125
            int r1 = r10 % 128
            br.com.xp.shared.extensions.KotlinExtensionsKt.FlutterError = r1
            int r10 = r10 % r0
            r10 = 1
            goto L4e
        L4d:
            r10 = 0
        L4e:
            int r1 = br.com.xp.shared.extensions.KotlinExtensionsKt.FlutterError
            int r1 = r1 + 119
            int r2 = r1 % 128
            br.com.xp.shared.extensions.KotlinExtensionsKt.IsEnabledMessage = r2
            int r1 = r1 % r0
            if (r1 == 0) goto L5a
            return r10
        L5a:
            r10 = 0
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.shared.extensions.KotlinExtensionsKt.FlutterError(java.lang.CharSequence):boolean");
    }

    public static final void ColorUtils(View view) {
        int i = 2 % 2;
        int i2 = FlutterError + 47;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(view, "");
        view.setVisibility(8);
        int i4 = FlutterError + 117;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    public static final void ToggleMessageCompanion(View view) {
        int i;
        int i2 = 2 % 2;
        int i3 = FlutterError + 93;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 == 0) {
            Intrinsics.checkNotNullParameter(view, "");
            i = 1;
        } else {
            Intrinsics.checkNotNullParameter(view, "");
            i = 0;
        }
        view.setVisibility(i);
        int i4 = FlutterError + 105;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    public static final boolean ColorUtilsCompanion(String str) {
        int i = 2 % 2;
        if (str == null) {
            return false;
        }
        int i2 = IsEnabledMessage + 5;
        FlutterError = i2 % 128;
        String str2 = str;
        if (i2 % 2 != 0) {
            str2.length();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        if (str2.length() <= 0) {
            return false;
        }
        int i3 = IsEnabledMessage + 79;
        FlutterError = i3 % 128;
        return !(i3 % 2 != 0);
    }

    public static final void ColorUtilsCompanion(TextView textView, Context context, int i) {
        int i2 = 2 % 2;
        int i3 = FlutterError + 27;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 == 0) {
            Intrinsics.checkNotNullParameter(textView, "");
            Intrinsics.checkNotNullParameter(context, "");
            textView.setTextAppearance(i);
            int i4 = 61 / 0;
        } else {
            Intrinsics.checkNotNullParameter(textView, "");
            Intrinsics.checkNotNullParameter(context, "");
            textView.setTextAppearance(i);
        }
        int i5 = FlutterError + 73;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 16 / 0;
        }
    }

    private static final void ColorUtilsCompanion(TextView textView, ValueAnimator valueAnimator) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 123;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(textView, "");
            Intrinsics.checkNotNullParameter(valueAnimator, "");
            textView.setText(valueAnimator.getAnimatedValue().toString());
        } else {
            Intrinsics.checkNotNullParameter(textView, "");
            Intrinsics.checkNotNullParameter(valueAnimator, "");
            textView.setText(valueAnimator.getAnimatedValue().toString());
            int i3 = 27 / 0;
        }
    }

    public static final String ColorUtils(Float f) {
        String string;
        String strIsEnabledMessageCompanion;
        String str;
        String str2;
        boolean z;
        int i;
        int i2 = 2 % 2;
        if (f == null) {
            return "";
        }
        float fFloatValue = f.floatValue();
        if (fFloatValue < 0.0f) {
            int i3 = IsEnabledMessage + 105;
            FlutterError = i3 % 128;
            if (i3 % 2 != 0) {
                strIsEnabledMessageCompanion = IsEnabledMessageCompanion(Float.valueOf(fFloatValue));
                str = Global.HYPHEN;
                str2 = "– ";
                z = false;
                i = 5;
            } else {
                strIsEnabledMessageCompanion = IsEnabledMessageCompanion(Float.valueOf(fFloatValue));
                str = Global.HYPHEN;
                str2 = "– ";
                z = false;
                i = 4;
            }
            string = StringsKt.replace$default(StringsKt.replace$default(strIsEnabledMessageCompanion, str, str2, z, i, (Object) null), ".", ",", false, 4, (Object) null);
        } else {
            String strReplace$default = StringsKt.replace$default(IsEnabledMessageCompanion(Float.valueOf(fFloatValue)), ".", ",", false, 4, (Object) null);
            StringBuilder sb = new StringBuilder("+ ");
            sb.append(strReplace$default);
            string = sb.toString();
        }
        int i4 = IsEnabledMessage + 11;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return string;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.String ToggleMessageCompanion(java.lang.String r9) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xp.shared.extensions.KotlinExtensionsKt.IsEnabledMessage
            int r1 = r1 + 111
            int r2 = r1 % 128
            br.com.xp.shared.extensions.KotlinExtensionsKt.FlutterError = r2
            int r1 = r1 % r0
            r2 = 0
            r4 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            java.lang.String r6 = ""
            if (r1 == 0) goto L20
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r6)
            double r7 = java.lang.Double.parseDouble(r9)
            int r1 = (r7 > r2 ? 1 : (r7 == r2 ? 0 : -1))
            if (r1 >= 0) goto L37
            goto L2b
        L20:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r6)
            double r7 = java.lang.Double.parseDouble(r9)
            int r1 = (r7 > r4 ? 1 : (r7 == r4 ? 0 : -1))
            if (r1 >= 0) goto L37
        L2b:
            int r9 = br.com.xp.shared.extensions.KotlinExtensionsKt.IsEnabledMessage
            int r9 = r9 + 35
            int r1 = r9 % 128
            br.com.xp.shared.extensions.KotlinExtensionsKt.FlutterError = r1
            int r9 = r9 % r0
            java.lang.String r9 = "<1%"
            goto L99
        L37:
            double r7 = java.lang.Double.parseDouble(r9)
            double r7 = r7 % r4
            int r1 = (r7 > r2 ? 1 : (r7 == r2 ? 0 : -1))
            java.lang.String r2 = "%"
            r3 = 0
            r4 = 1
            if (r1 != 0) goto L6f
            kotlin.jvm.internal.StringCompanionObject r1 = kotlin.jvm.internal.StringCompanionObject.INSTANCE
            double r7 = java.lang.Double.parseDouble(r9)
            java.lang.Double r9 = java.lang.Double.valueOf(r7)
            java.lang.Object[] r1 = new java.lang.Object[r4]
            r1[r3] = r9
            java.lang.String r9 = "%.0f"
            java.lang.Object[] r1 = java.util.Arrays.copyOf(r1, r4)
            java.lang.String r9 = java.lang.String.format(r9, r1)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r9, r6)
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r9)
            r1.append(r2)
            java.lang.String r9 = r1.toString()
            goto L99
        L6f:
            kotlin.jvm.internal.StringCompanionObject r1 = kotlin.jvm.internal.StringCompanionObject.INSTANCE
            double r7 = java.lang.Double.parseDouble(r9)
            java.lang.Double r9 = java.lang.Double.valueOf(r7)
            java.lang.Object[] r1 = new java.lang.Object[r4]
            r1[r3] = r9
            java.lang.String r9 = "%.1f"
            java.lang.Object[] r1 = java.util.Arrays.copyOf(r1, r4)
            java.lang.String r9 = java.lang.String.format(r9, r1)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r9, r6)
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r9)
            r1.append(r2)
            java.lang.String r9 = r1.toString()
        L99:
            int r1 = br.com.xp.shared.extensions.KotlinExtensionsKt.IsEnabledMessage
            int r1 = r1 + 19
            int r2 = r1 % 128
            br.com.xp.shared.extensions.KotlinExtensionsKt.FlutterError = r2
            int r1 = r1 % r0
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.shared.extensions.KotlinExtensionsKt.ToggleMessageCompanion(java.lang.String):java.lang.String");
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String IsEnabledMessageCompanion(java.lang.Object r3) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xp.shared.extensions.KotlinExtensionsKt.FlutterError
            int r1 = r1 + 31
            int r2 = r1 % 128
            br.com.xp.shared.extensions.KotlinExtensionsKt.IsEnabledMessage = r2
            int r1 = r1 % r0
            if (r1 != 0) goto L15
            r1 = 89
            int r1 = r1 / 0
            if (r3 == 0) goto L2a
            goto L17
        L15:
            if (r3 == 0) goto L2a
        L17:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r3)
            java.lang.String r3 = "%"
            r1.append(r3)
            java.lang.String r3 = r1.toString()
            if (r3 != 0) goto L2c
        L2a:
            java.lang.String r3 = "-"
        L2c:
            int r1 = br.com.xp.shared.extensions.KotlinExtensionsKt.FlutterError
            int r1 = r1 + 97
            int r2 = r1 % 128
            br.com.xp.shared.extensions.KotlinExtensionsKt.IsEnabledMessage = r2
            int r1 = r1 % r0
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.shared.extensions.KotlinExtensionsKt.IsEnabledMessageCompanion(java.lang.Object):java.lang.String");
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x002e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.String ColorUtilsCompanion(java.lang.Double r8) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xp.shared.extensions.KotlinExtensionsKt.IsEnabledMessage
            int r2 = r1 + 61
            int r3 = r2 % 128
            br.com.xp.shared.extensions.KotlinExtensionsKt.FlutterError = r3
            int r2 = r2 % r0
            if (r8 == 0) goto L2e
            int r1 = r1 + 63
            int r2 = r1 % 128
            br.com.xp.shared.extensions.KotlinExtensionsKt.FlutterError = r2
            int r1 = r1 % r0
            r1 = r8
            java.lang.Number r1 = (java.lang.Number) r1
            double r2 = r8.doubleValue()
            r4 = 0
            r5 = 0
            r6 = 3
            r7 = 0
            java.text.NumberFormat r1 = formatNumberWithLocale$default(r2, r4, r5, r6, r7)
            double r2 = r8.doubleValue()
            java.lang.String r8 = r1.format(r2)
            if (r8 != 0) goto L30
        L2e:
            java.lang.String r8 = "-"
        L30:
            int r1 = br.com.xp.shared.extensions.KotlinExtensionsKt.FlutterError
            int r1 = r1 + 21
            int r2 = r1 % 128
            br.com.xp.shared.extensions.KotlinExtensionsKt.IsEnabledMessage = r2
            int r1 = r1 % r0
            if (r1 == 0) goto L3c
            return r8
        L3c:
            r8 = 0
            r8.hashCode()
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.shared.extensions.KotlinExtensionsKt.ColorUtilsCompanion(java.lang.Double):java.lang.String");
    }

    public static final String IsEnabledMessageCompanion(double d) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 89;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        String str = formatNumberWithLocale$default(d, "+ R$ ", null, 2, null).format(d);
        int i4 = FlutterError + 27;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 38 / 0;
        }
        return str;
    }

    public static /* synthetic */ NumberFormat formatNumberWithLocale$default(double d, String str, String str2, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage + 79;
        int i4 = i3 % 128;
        FlutterError = i4;
        if (i3 % 2 == 0 && (i & 1) != 0) {
            int i5 = i4 + 87;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            str = "R$ ";
            int i7 = i4 + 19;
            IsEnabledMessage = i7 % 128;
            int i8 = i7 % 2;
        }
        if ((i & 2) != 0) {
            int i9 = IsEnabledMessage + 31;
            FlutterError = i9 % 128;
            int i10 = i9 % 2;
            str2 = "- R$ ";
        }
        return FlutterError(str, str2);
    }

    private static NumberFormat FlutterError(String str, String str2) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        NumberFormat currencyInstance = NumberFormat.getCurrencyInstance(new Locale(DynamicLink.ItunesConnectAnalyticsParameters.KEY_ITUNES_CONNECT_PT, "BR"));
        Intrinsics.checkNotNull(currencyInstance, "");
        DecimalFormat decimalFormat = (DecimalFormat) currencyInstance;
        decimalFormat.setPositivePrefix(str);
        decimalFormat.setNegativePrefix(str2);
        Intrinsics.checkNotNullExpressionValue(currencyInstance, "");
        int i2 = IsEnabledMessage + 27;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return currencyInstance;
    }

    public static final double ColorUtilsCompanion(double d) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 29;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        double dFlutterError = FlutterError(d);
        int i4 = IsEnabledMessage + 109;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return dFlutterError;
    }

    public static final String ColorUtils(String str) {
        int i = 2 % 2;
        String string = "";
        Intrinsics.checkNotNullParameter(str, "");
        try {
            string = new SimpleDateFormat("dd/MM/yyyy").format(new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss").parse(str)).toString();
            int i2 = IsEnabledMessage + 35;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
        } catch (Exception unused) {
        }
        return string;
    }

    public static final String ToggleMessage(String str) {
        int i = 2 % 2;
        String string = "";
        Intrinsics.checkNotNullParameter(str, "");
        try {
            string = new SimpleDateFormat("yyyy-MM-dd").format(new SimpleDateFormat("dd/MM/yyyy").parse(str)).toString();
        } catch (Exception unused) {
        }
        int i2 = IsEnabledMessage + 91;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 46 / 0;
        }
        return string;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        Calendar calendar = (Calendar) objArr[0];
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(calendar, "");
        String str = new SimpleDateFormat("dd/MM/yyyy").format(calendar.getTime());
        Intrinsics.checkNotNullExpressionValue(str, "");
        int i2 = FlutterError + 11;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static final String ColorUtilsCompanion(Calendar calendar) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(calendar, "");
        String str = new SimpleDateFormat("yyyy-MM-dd").format(calendar.getTime());
        Intrinsics.checkNotNullExpressionValue(str, "");
        int i2 = FlutterError + 99;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return str;
    }

    public static final Calendar FlutterError(String str) throws ParseException {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        Date date = new SimpleDateFormat("dd/MM/yyyy").parse(str);
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        Intrinsics.checkNotNull(calendar);
        int i2 = FlutterError + 113;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return calendar;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        Calendar calendar = (Calendar) objArr[0];
        int iIntValue = ((Number) objArr[1]).intValue();
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 41;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(calendar, "");
        calendar.add(5, -iIntValue);
        int i4 = IsEnabledMessage + 75;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 98 / 0;
        }
        return calendar;
    }

    private static /* synthetic */ Object ToggleMessageCompanion(Object[] objArr) {
        String str = (String) objArr[0];
        int i = 2 % 2;
        String string = "";
        Intrinsics.checkNotNullParameter(str, "");
        try {
            String string2 = str.subSequence(0, str.length() - 1).toString();
            CharSequence charSequenceSubSequence = str.subSequence(str.length() - 1, str.length());
            StringBuilder sb = new StringBuilder();
            sb.append(string2);
            sb.append(Global.HYPHEN);
            sb.append((Object) charSequenceSubSequence);
            string = sb.toString();
            int i2 = FlutterError + 33;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
        } catch (Exception unused) {
        }
        int i4 = FlutterError + 63;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return string;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        String str = (String) objArr[0];
        int iIntValue = ((Number) objArr[1]).intValue();
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 23;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        String strPadStart = StringsKt.padStart(str, iIntValue, '0');
        int i4 = FlutterError + 49;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return strPadStart;
    }

    public static /* synthetic */ String toAgencyFormat$default(String str, int i, int i2, Object obj) {
        int i3 = 2 % 2;
        int i4 = FlutterError;
        int i5 = i4 + 41;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        if ((i2 & 1) != 0) {
            int i7 = i4 + 39;
            IsEnabledMessage = i7 % 128;
            int i8 = i7 % 2;
            i = 4;
        }
        String str2 = (String) ColorUtilsCompanion(-1460650560, ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils(), 1460650564, new Object[]{str, Integer.valueOf(i)});
        int i9 = IsEnabledMessage + 109;
        FlutterError = i9 % 128;
        int i10 = i9 % 2;
        return str2;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        boolean z = false;
        String str = (String) objArr[0];
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 51;
        FlutterError = i2 % 128;
        try {
            if (i2 % 2 != 0) {
                Intrinsics.checkNotNullParameter(str, "");
                Integer.parseInt(str);
            } else {
                Intrinsics.checkNotNullParameter(str, "");
                Integer.parseInt(str);
                z = true;
            }
            return Boolean.valueOf(z);
        } catch (Exception unused) {
            return Boolean.valueOf(z);
        }
    }

    public static final String ColorUtils(Integer num) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 117;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        if (num != null) {
            int i5 = i2 + 3;
            FlutterError = i5 % 128;
            if (i5 % 2 != 0) {
                num.toString();
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            String string = num.toString();
            if (string != null) {
                return string;
            }
        }
        return "";
    }

    public static final void FlutterError(final LinearLayout linearLayout) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(linearLayout, "");
        final int measuredHeight = linearLayout.getMeasuredHeight();
        Animation animation = new Animation() { // from class: br.com.xp.shared.extensions.KotlinExtensionsKt$collapse$a$1
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            @Override // android.view.animation.Animation
            protected final void applyTransformation(float p0, Transformation p1) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 63;
                ColorUtils = i3 % 128;
                if (i3 % 2 != 0) {
                    Intrinsics.checkNotNullParameter(p1, "");
                    if (p0 == 2.0f) {
                        return;
                    }
                } else {
                    Intrinsics.checkNotNullParameter(p1, "");
                    if (p0 == 1.0f) {
                        return;
                    }
                }
                ViewGroup.LayoutParams layoutParams = linearLayout.getLayoutParams();
                int i4 = measuredHeight;
                layoutParams.height = i4 - ((int) (i4 * p0));
                linearLayout.requestLayout();
                int i5 = IsEnabledMessage + 35;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
            }

            @Override // android.view.animation.Animation
            public final boolean willChangeBounds() {
                int i2 = 2 % 2;
                int i3 = ColorUtils;
                int i4 = i3 + 1;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
                int i6 = i3 + 115;
                IsEnabledMessage = i6 % 128;
                int i7 = i6 % 2;
                return true;
            }
        };
        animation.setDuration(200L);
        linearLayout.startAnimation(animation);
        int i2 = FlutterError + 113;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
    }

    public static final RectF IsEnabledMessageCompanion(View view) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(view, "");
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        float f = iArr[0];
        RectF rectF = new RectF(f, iArr[1], view.getMeasuredWidth() + f, iArr[1] + view.getMeasuredHeight());
        int i2 = IsEnabledMessage + 89;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return rectF;
        }
        throw null;
    }

    public static final void IsEnabledMessage(View view) {
        ViewGroup viewGroup;
        int childCount;
        int i;
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage + 21;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        Intrinsics.checkNotNullParameter(view, "");
        if (!(view instanceof ViewGroup)) {
            return;
        }
        int i5 = IsEnabledMessage + 47;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            viewGroup = (ViewGroup) view;
            childCount = viewGroup.getChildCount();
            i = 1;
        } else {
            viewGroup = (ViewGroup) view;
            childCount = viewGroup.getChildCount();
            i = 0;
        }
        int i6 = IsEnabledMessage + 73;
        while (true) {
            FlutterError = i6 % 128;
            int i7 = i6 % 2;
            if (i >= childCount) {
                return;
            }
            View childAt = viewGroup.getChildAt(i);
            if (childAt instanceof ViewGroup) {
                IsEnabledMessage(childAt);
            }
            if (childAt instanceof TextView) {
                ((TextView) childAt).setTypeface(null, 0);
            } else if (childAt instanceof ImageView) {
                int i8 = IsEnabledMessage + 9;
                FlutterError = i8 % 128;
                int i9 = i8 % 2;
                ((ImageView) childAt).setVisibility(4);
            }
            i++;
            i6 = IsEnabledMessage + 91;
        }
    }

    public static final void ColorUtilsCompanion(View view) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(view, "");
        if (view instanceof ViewGroup) {
            int i2 = FlutterError + 89;
            IsEnabledMessage = i2 % 128;
            ViewGroup viewGroup = i2 % 2 == 0 ? (ViewGroup) view : (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i3 = 0; i3 < childCount; i3++) {
                View childAt = viewGroup.getChildAt(i3);
                if (childAt instanceof ViewGroup) {
                    ColorUtilsCompanion(childAt);
                    int i4 = FlutterError + 33;
                    IsEnabledMessage = i4 % 128;
                    int i5 = i4 % 2;
                } else if (childAt instanceof TextView) {
                    ((TextView) childAt).setTypeface(null, 1);
                } else if (childAt instanceof ImageView) {
                    int i6 = IsEnabledMessage + 25;
                    FlutterError = i6 % 128;
                    ImageView imageView = (ImageView) childAt;
                    if (i6 % 2 != 0) {
                        imageView.setVisibility(1);
                    } else {
                        imageView.setVisibility(0);
                    }
                }
            }
        }
    }

    public static final double ColorUtils(double d, int i) {
        double dDoubleValue;
        int i2 = 2 % 2;
        int i3 = FlutterError + 45;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        BigDecimal bigDecimalValueOf = BigDecimal.valueOf(d);
        RoundingMode roundingMode = RoundingMode.UP;
        if (i4 == 0) {
            dDoubleValue = bigDecimalValueOf.setScale(i, roundingMode).doubleValue();
            int i5 = 37 / 0;
        } else {
            dDoubleValue = bigDecimalValueOf.setScale(i, roundingMode).doubleValue();
        }
        int i6 = IsEnabledMessage + 15;
        FlutterError = i6 % 128;
        if (i6 % 2 == 0) {
            return dDoubleValue;
        }
        throw null;
    }

    public static final double FlutterError(double d) {
        int i = 2 % 2;
        int i2 = FlutterError + 53;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        double dDoubleValue = BigDecimal.valueOf(d).setScale(2, RoundingMode.DOWN).doubleValue();
        int i4 = IsEnabledMessage + 41;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return dDoubleValue;
    }

    public static final double IsEnabledMessage(double d) {
        int i = 2 % 2;
        double dDoubleValue = new BigDecimal(d).setScale(2, RoundingMode.DOWN).doubleValue();
        int i2 = IsEnabledMessage + 41;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return dDoubleValue;
    }

    private static final void ColorUtilsCompanion(View view, ValueAnimator valueAnimator) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 123;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(view, "");
        Intrinsics.checkNotNullParameter(valueAnimator, "");
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        Object animatedValue = valueAnimator.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "");
        layoutParams.height = ((Integer) animatedValue).intValue();
        view.requestLayout();
        int i4 = FlutterError + 17;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    public static final void FlutterError(final View view) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(view, "");
        view.measure(-1, -2);
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(view.getHeight(), view.getMeasuredHeight());
        valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: br.com.xp.shared.extensions.KotlinExtensionsKt$$ExternalSyntheticLambda6
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 121;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                KotlinExtensionsKt.$r8$lambda$IWUhZEw9e5mCQt5ipRofIj2E50M(view, valueAnimator);
                if (i4 != 0) {
                    return;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        });
        valueAnimatorOfInt.setInterpolator(new DecelerateInterpolator());
        valueAnimatorOfInt.setDuration(200L);
        valueAnimatorOfInt.start();
        int i2 = FlutterError + 19;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
    }

    public static /* synthetic */ int getXPColor$default(Resources resources, int i, Resources.Theme theme, int i2, Object obj) {
        int i3 = 2 % 2;
        if ((i2 & 2) != 0) {
            int i4 = FlutterError + 75;
            int i5 = i4 % 128;
            IsEnabledMessage = i5;
            if (i4 % 2 == 0) {
                int i6 = 6 / 0;
            }
            int i7 = i5 + 91;
            FlutterError = i7 % 128;
            int i8 = i7 % 2;
            theme = null;
        }
        return IsEnabledMessageCompanion(resources, i, theme);
    }

    public static final int IsEnabledMessageCompanion(Resources resources, int i, Resources.Theme theme) {
        int i2 = 2 % 2;
        int i3 = FlutterError + 71;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            Intrinsics.checkNotNullParameter(resources, "");
            return resources.getColor(i, theme);
        }
        Intrinsics.checkNotNullParameter(resources, "");
        resources.getColor(i, theme);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object WakelockPlusApiCompanion(Object[] objArr) {
        int iIntValue = ((Number) objArr[0]).intValue();
        int i = 2 % 2;
        int i2 = FlutterError + 23;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        boolean z = true;
        if (iIntValue != 201 && iIntValue != 200) {
            int i5 = i3 + 15;
            FlutterError = i5 % 128;
            z = i5 % 2 != 0;
        }
        return Boolean.valueOf(z);
    }

    private static String ColorUtils(String str, int i) {
        return (String) ColorUtilsCompanion(-1460650560, ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils(), 1460650564, new Object[]{str, Integer.valueOf(i)});
    }

    public static final String IsEnabledMessage(String str) {
        return (String) ColorUtilsCompanion(-1828871310, ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils(), 1828871318, new Object[]{str});
    }

    private static final void IsEnabledMessageCompanion(Function1 function1, Object obj) {
        ColorUtilsCompanion(2093015228, ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils(), -2093015227, new Object[]{function1, obj});
    }

    private static final void ColorUtils(Function0 function0) {
        ColorUtilsCompanion(113212483, ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils(), -113212483, new Object[]{function0});
    }

    public static final boolean ColorUtils(double d) {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 29;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0 ? d > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE : d > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
            return false;
        }
        int i4 = i2 + 43;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return true;
    }

    public static final boolean ColorUtilsCompanion(double d, double d2) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 61;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        if (d >= d2) {
            return false;
        }
        int i4 = i3 + 63;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return true;
    }

    public static final boolean IsEnabledMessageCompanion(double d, double d2) {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 27;
        int i4 = i3 % 128;
        IsEnabledMessage = i4;
        int i5 = i3 % 2;
        if (d > d2) {
            int i6 = i4 + 97;
            FlutterError = i6 % 128;
            return i6 % 2 == 0;
        }
        int i7 = i2 + 123;
        IsEnabledMessage = i7 % 128;
        int i8 = i7 % 2;
        return false;
    }

    public static final boolean ToggleMessageCompanion(int i) {
        int i2 = 2 % 2;
        if (200 > i) {
            return false;
        }
        int i3 = FlutterError;
        int i4 = i3 + 77;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            if (i >= 6055) {
                return false;
            }
        } else if (i >= 300) {
            return false;
        }
        int i5 = i3 + 5;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return true;
    }

    public static final boolean IsEnabledMessage(int i) {
        int i2 = 2 % 2;
        if (i == 200) {
            int i3 = FlutterError + 117;
            IsEnabledMessage = i3 % 128;
            return i3 % 2 != 0;
        }
        int i4 = IsEnabledMessage + 69;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return false;
    }

    public static final boolean ColorUtilsCompanion(int i) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage;
        int i4 = i3 + 21;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        if (i != 206) {
            return false;
        }
        int i6 = i3 + 99;
        FlutterError = i6 % 128;
        return !(i6 % 2 != 0);
    }

    public static final boolean FlutterError(int i) {
        return ((Boolean) ColorUtilsCompanion(-960492833, ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils(), 960492840, new Object[]{Integer.valueOf(i)})).booleanValue();
    }

    public static final boolean IsEnabledMessageCompanion(int i) {
        int i2 = 2 % 2;
        int i3 = FlutterError + 15;
        int i4 = i3 % 128;
        IsEnabledMessage = i4;
        int i5 = i3 % 2;
        boolean z = i == 401;
        int i6 = i4 + 83;
        FlutterError = i6 % 128;
        if (i6 % 2 == 0) {
            return z;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static final boolean IsEnabledMessageCompanion(String str) {
        return ((Boolean) ColorUtilsCompanion(-1694750469, ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils(), 1694750474, new Object[]{str})).booleanValue();
    }

    public static final boolean ColorUtils(int i) {
        return ((Boolean) ColorUtilsCompanion(1904921356, ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils(), -1904921350, new Object[]{Integer.valueOf(i)})).booleanValue();
    }

    public static final String FlutterError(Calendar calendar) {
        return (String) ColorUtilsCompanion(446579001, ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils(), -446578999, new Object[]{calendar});
    }

    public static final Calendar FlutterError(Calendar calendar, int i) {
        return (Calendar) ColorUtilsCompanion(1746819896, ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils(), -1746819893, new Object[]{calendar, Integer.valueOf(i)});
    }

    public static /* synthetic */ Unit $r8$lambda$d8HvR387s8XruwaQi19kkO16BJo(Throwable th) {
        Unit unitIsEnabledMessageCompanion;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 39;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            unitIsEnabledMessageCompanion = IsEnabledMessageCompanion();
            int i3 = 67 / 0;
        } else {
            unitIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        }
        int i4 = IsEnabledMessage + 95;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return unitIsEnabledMessageCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX INFO: renamed from: $r8$lambda$bg05NqcOkeqX-reD_Ixzm1itFj0, reason: not valid java name */
    public static /* synthetic */ void m410$r8$lambda$bg05NqcOkeqXreD_Ixzm1itFj0(Function0 function0) {
        int i = 2 % 2;
        int i2 = FlutterError + 57;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            ColorUtilsCompanion(113212483, ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils(), -113212483, new Object[]{function0});
            int i3 = 27 / 0;
        } else {
            ColorUtilsCompanion(113212483, ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils(), -113212483, new Object[]{function0});
        }
        int i4 = FlutterError + 27;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ void $r8$lambda$_iATqamzwzGqvP39IgMEVtd9AU4(Function0 function0) {
        int i = 2 % 2;
        int i2 = FlutterError + 75;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessage(function0);
        int i4 = IsEnabledMessage + 33;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 19 / 0;
        }
    }

    public static /* synthetic */ void $r8$lambda$_JQ_esBoRMbFLXABeuhUT5eomjk(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 81;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        ColorUtilsCompanion(2093015228, ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils(), -2093015227, new Object[]{function1, obj});
        int i4 = IsEnabledMessage + 57;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    public static /* synthetic */ void $r8$lambda$LH2zkuqozx4w3UTb9ue039PLqYo() {
        int i = 2 % 2;
        int i2 = FlutterError + 85;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
    }

    public static /* synthetic */ void $r8$lambda$IWUhZEw9e5mCQt5ipRofIj2E50M(View view, ValueAnimator valueAnimator) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 67;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        ColorUtilsCompanion(view, valueAnimator);
        int i4 = IsEnabledMessage + 49;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 22 / 0;
        }
    }

    /* JADX INFO: renamed from: $r8$lambda$-AXpb9UIoNaQqJrRBNKd0R2apSc, reason: not valid java name */
    public static /* synthetic */ void m409$r8$lambda$AXpb9UIoNaQqJrRBNKd0R2apSc(TextView textView, ValueAnimator valueAnimator) {
        int i = 2 % 2;
        int i2 = FlutterError + 1;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        ColorUtilsCompanion(textView, valueAnimator);
        int i4 = FlutterError + 111;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}

package br.com.xp.shared.legacy.extensions;

import android.animation.ValueAnimator;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.adobe.marketing.mobile.internal.CoreConstants;
import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import com.google.android.material.internal.NavigationMenuPresenter;
import com.google.firebase.dynamiclinks.DynamicLink;
import com.microsoft.appcenter.utils.HandlerUtils;
import com.tencent.youtu.sdkkitframework.common.WeJson;
import io.reactivex.Completable;
import io.reactivex.Scheduler;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Action;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.text.DecimalFormat;
import java.text.NumberFormat;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000À\u0001\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a*\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u00062\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b\u001a\u0011\u0010\n\u001a\u00020\u000b*\u0004\u0018\u00010\f¢\u0006\u0002\u0010\r\u001a\u0012\u0010\u000e\u001a\u00020\f*\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000b\u001a\u0012\u0010\u0011\u001a\u00020\f*\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000b\u001a\n\u0010\u0012\u001a\u00020\f*\u00020\u000b\u001a\n\u0010\u0013\u001a\u00020\f*\u00020\u000b\u001a\n\u0010\u0014\u001a\u00020\f*\u00020\u000b\u001a\u0011\u0010\u0015\u001a\u00020\f*\u0004\u0018\u00010\u000b¢\u0006\u0002\u0010\u0016\u001a\n\u0010\u0017\u001a\u00020\f*\u00020\u000b\u001a\n\u0010\u0018\u001a\u00020\f*\u00020\u000b\u001a\n\u0010\u0019\u001a\u00020\f*\u00020\u000b\u001a\n\u0010\u001a\u001a\u00020\f*\u00020\u000b\u001a\n\u0010\u001b\u001a\u00020\f*\u00020\u000b\u001a\n\u0010\u001c\u001a\u00020\f*\u00020\u000b\u001a\n\u0010\u001d\u001a\u00020\f*\u00020\u000b\u001a\n\u0010\u001e\u001a\u00020\f*\u00020\u000b\u001a\n\u0010\u001f\u001a\u00020\f*\u00020\u000b\u001a\n\u0010 \u001a\u00020\f*\u00020\u000b\u001a\n\u0010!\u001a\u00020\f*\u00020\u000b\u001a\n\u0010\"\u001a\u00020\t*\u00020#\u001a\n\u0010$\u001a\u00020\t*\u00020#\u001a\n\u0010%\u001a\u00020\t*\u00020#\u001a\n\u0010&\u001a\u00020\u000b*\u00020'\u001a\f\u0010(\u001a\u00020\f*\u0004\u0018\u00010'\u001a\u0014\u0010)\u001a\u00020\t*\u00020*2\u0006\u0010+\u001a\u00020'H\u0007\u001a\u001a\u0010,\u001a\u00020\t*\u00020*2\u0006\u0010-\u001a\u00020.2\u0006\u0010/\u001a\u00020\u000b\u001a\u001a\u00100\u001a\u00020\t*\u00020*2\u0006\u00101\u001a\u00020\u000b2\u0006\u00102\u001a\u00020\u000b\u001a\n\u00103\u001a\u00020'*\u00020'\u001a\n\u00104\u001a\u00020'*\u00020'\u001a\n\u00105\u001a\u00020'*\u00020'\u001a\u0012\u00106\u001a\u00020'*\u00020'2\u0006\u00107\u001a\u00020'\u001a\n\u00108\u001a\u00020'*\u00020'\u001a\n\u00109\u001a\u00020:*\u00020#\u001a\n\u0010;\u001a\u00020**\u00020#\u001a\n\u0010<\u001a\u00020=*\u00020#\u001a\n\u0010>\u001a\u00020\f*\u00020'\u001a\n\u0010?\u001a\u00020\t*\u00020#\u001a\u0011\u0010@\u001a\u00020'*\u0004\u0018\u00010A¢\u0006\u0002\u0010B\u001a\u0013\u0010C\u001a\u0004\u0018\u00010'*\u0004\u0018\u00010D¢\u0006\u0002\u0010E\u001a\n\u0010F\u001a\u00020\t*\u00020#\u001a\n\u0010G\u001a\u00020'*\u00020'\u001a\n\u0010G\u001a\u00020'*\u00020\u0002\u001a\f\u0010H\u001a\u00020'*\u0004\u0018\u00010\u0002\u001a\u0011\u0010I\u001a\u00020'*\u0004\u0018\u00010D¢\u0006\u0002\u0010E\u001a\u0011\u0010J\u001a\u00020'*\u0004\u0018\u00010D¢\u0006\u0002\u0010E\u001a\u0011\u0010K\u001a\u00020'*\u0004\u0018\u00010D¢\u0006\u0002\u0010E\u001a\u0017\u0010L\u001a\n M*\u0004\u0018\u00010'0'*\u00020D¢\u0006\u0002\u0010N\u001a\u0017\u0010O\u001a\n M*\u0004\u0018\u00010'0'*\u00020D¢\u0006\u0002\u0010N\u001a\u001e\u0010P\u001a\u00020Q*\u00020D2\b\b\u0002\u0010R\u001a\u00020'2\b\b\u0002\u0010S\u001a\u00020'\u001a\u0019\u0010T\u001a\u00020'*\u0004\u0018\u00010D2\u0006\u0010U\u001a\u00020V¢\u0006\u0002\u0010W\u001a\f\u0010X\u001a\u00020'*\u0004\u0018\u00010\u0002\u001a\u0019\u0010Y\u001a\n M*\u0004\u0018\u00010'0'*\u0004\u0018\u00010D¢\u0006\u0002\u0010E\u001a\n\u0010Z\u001a\u00020D*\u00020D\u001a\n\u0010I\u001a\u00020'*\u00020'\u001a\n\u0010[\u001a\u00020'*\u00020'\u001a\n\u0010\\\u001a\u00020'*\u00020'\u001a\n\u0010]\u001a\u00020'*\u00020'\u001a\u0012\u0010^\u001a\u00020'*\u00020'2\u0006\u0010U\u001a\u00020V\u001a\u0016\u0010_\u001a\u000e\u0012\u0004\u0012\u00020'\u0012\u0004\u0012\u00020'0`*\u00020'\u001a\n\u0010a\u001a\u00020'*\u00020'\u001a\n\u0010b\u001a\u00020'*\u00020'\u001a\n\u0010c\u001a\u00020'*\u00020d\u001a\n\u0010e\u001a\u00020'*\u00020f\u001a\n\u0010g\u001a\u00020'*\u00020f\u001a\n\u0010h\u001a\u00020'*\u00020f\u001a\n\u0010i\u001a\u00020'*\u00020f\u001a\n\u0010j\u001a\u00020f*\u00020'\u001a\u0012\u0010k\u001a\u00020f*\u00020f2\u0006\u0010l\u001a\u00020\u000b\u001a\u0012\u0010m\u001a\u00020f*\u00020f2\u0006\u0010l\u001a\u00020\u000b\u001a\u001a\u0010n\u001a\u00020\f*\u00020f2\u0006\u0010o\u001a\u00020\u000b2\u0006\u0010p\u001a\u00020'\u001a\n\u0010q\u001a\u00020A*\u00020A\u001a\n\u0010r\u001a\u00020'*\u00020'\u001a\u0014\u0010s\u001a\u00020'*\u00020'2\b\b\u0002\u0010t\u001a\u00020\u000b\u001a\n\u0010u\u001a\u00020'*\u00020'\u001a\n\u0010v\u001a\u00020\f*\u00020'\u001a\n\u0010w\u001a\u00020\f*\u00020'\u001a\u0011\u0010x\u001a\u00020'*\u0004\u0018\u00010\u000b¢\u0006\u0002\u0010y\u001a\n\u0010z\u001a\u00020\u000b*\u00020'\u001a\n\u0010{\u001a\u00020'*\u00020'\u001a\u0012\u0010|\u001a\u00020'*\u00020'2\u0006\u0010}\u001a\u00020'\u001a\n\u0010~\u001a\u00020'*\u00020'\u001a\n\u0010\u007f\u001a\u00020'*\u00020'\u001a\u000b\u0010\u0080\u0001\u001a\u00020'*\u00020'\u001a\u000b\u0010\u0081\u0001\u001a\u00020'*\u00020'\u001a\u000b\u0010\u0082\u0001\u001a\u00020'*\u00020'\u001a\u000b\u0010\u0083\u0001\u001a\u00020'*\u00020'\u001a\u000b\u0010\u0084\u0001\u001a\u00020\f*\u00020'\u001a\u000b\u0010\u0085\u0001\u001a\u00020\f*\u00020'\u001a\u000b\u0010\u0086\u0001\u001a\u00020'*\u00020'\u001a\f\u0010\u0087\u0001\u001a\u00020\t*\u00030\u0088\u0001\u001a\f\u0010\u0089\u0001\u001a\u00030\u008a\u0001*\u00020#\u001a\u000b\u0010\u008b\u0001\u001a\u00020\t*\u00020#\u001a\u000b\u0010\u008c\u0001\u001a\u00020\t*\u00020#\u001a\u0014\u0010\u008d\u0001\u001a\u00020D*\u00020D2\u0007\u0010\u008e\u0001\u001a\u00020\u000b\u001a\u0014\u0010\u008f\u0001\u001a\u00020D*\u00020D2\u0007\u0010\u008e\u0001\u001a\u00020\u000b\u001a\u0014\u0010\u0090\u0001\u001a\u00020D*\u00020D2\u0007\u0010\u0091\u0001\u001a\u00020\u000b\u001a\u000b\u0010\u0092\u0001\u001a\u00020D*\u00020D\u001a\u0014\u0010\u0093\u0001\u001a\u00020\f*\u00020D2\u0007\u0010\u0094\u0001\u001a\u00020D\u001a\u0014\u0010\u0095\u0001\u001a\u00020\f*\u00020D2\u0007\u0010\u0094\u0001\u001a\u00020D\u001a\u0013\u0010\u0096\u0001\u001a\u00020\f*\u00020D2\u0006\u0010l\u001a\u00020D\u001a\u0013\u0010\u0097\u0001\u001a\u00020\f*\u00020D2\u0006\u0010l\u001a\u00020D\u001a\u0013\u0010\u0098\u0001\u001a\u00020\f*\u00020D2\u0006\u0010l\u001a\u00020D\u001a\u000b\u0010\u0099\u0001\u001a\u00020\t*\u00020#\u001a\u0013\u0010\u009a\u0001\u001a\u00020\f*\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u000b\u001a\u000b\u0010\u009b\u0001\u001a\u00020\f*\u00020\u000b\u001a'\u0010\u009c\u0001\u001a\u00020\u000b*\u00030\u009d\u00012\u0006\u00107\u001a\u00020\u000b2\u0011\b\u0002\u0010\u009e\u0001\u001a\n\u0018\u00010\u009f\u0001R\u00030\u009d\u0001\u001a_\u0010 \u0001\u001a\u00020\t\"\u0005\b\u0000\u0010¡\u0001\"\u0005\b\u0001\u0010¢\u0001\"\u0005\b\u0002\u0010£\u00012\n\u0010¤\u0001\u001a\u0005\u0018\u0001H¡\u00012\n\u0010¥\u0001\u001a\u0005\u0018\u0001H¢\u00012\u001d\u0010¦\u0001\u001a\u0018\u0012\u0005\u0012\u0003H¡\u0001\u0012\u0005\u0012\u0003H¢\u0001\u0012\u0005\u0012\u0003H£\u00010§\u0001H\u0086\bø\u0001\u0000¢\u0006\u0003\u0010¨\u0001\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006©\u0001"}, d2 = {"runWithDelay", "Lio/reactivex/disposables/Disposable;", "", "delay", "", "scheduler", "Lio/reactivex/Scheduler;", "function", "Lkotlin/Function0;", "", "toInt", "", "", "(Ljava/lang/Boolean;)I", "lengthIsBiggerThan", "", "i", "withoutSpaceslengthIsBiggerThan", "isSuccessCode", "isNoContentCode", "isSuccessRange", "isNullOrZero", "(Ljava/lang/Integer;)Z", "isPreconditionFailed", "isCreateOrSuccessCode", "isNotContentSuccessCode", "isNonAuthoritativeCode", "isForbiddenError", "isBadRequestError", "isNotAuthorized", "isNotFound", "isPartialSuccess", "isErrorForbidden", "isInternalError", "hide", "Landroid/view/View;", "showWithAnimation", "show", "toDrawIcon", "", "isNotNullOrEmpty", "textEditable", "Landroid/widget/TextView;", "content", "setAppearence", "context", "Landroid/content/Context;", "resId", "increaseText", "startValue", "endValue", "toBold", "toItalic", "toUnder", "toColored", TtmlNode.ATTR_TTS_COLOR, "breakLine", "toEditText", "Landroid/widget/EditText;", "toTextView", "toButton", "Landroid/widget/Button;", "isEmptyObject", "hideHeight", "toPercentageWithSinal", "", "(Ljava/lang/Float;)Ljava/lang/String;", "toPercentageWithSignal", "", "(Ljava/lang/Double;)Ljava/lang/String;", "showHeight", "toRoundPercentageFormat", "toPercentageFormat", "toMoneyFormat", "toMoneyFormatPositiveOrNegative", "toMoneyFormatWithoutPrefix", "toPositiveMoneyFormat", "kotlin.jvm.PlatformType", "(D)Ljava/lang/String;", "toNegativeMoneyFormat", "formatNumberWithLocale", "Ljava/text/NumberFormat;", "positivePrefix", "negativePrefix", "toNumberFormatOrEmpty", "locale", "Ljava/util/Locale;", "(Ljava/lang/Double;Ljava/util/Locale;)Ljava/lang/String;", "toValueStringOrEmpty", "toNumberFormat", "roundWith2Places", "toSelectableValueFormat", "dateTimetoDateFormat", "toDateFormat", "toTimeFormat", "toDateFormatWithUTC", "Lkotlin/Pair;", "toDateFormatRequest", "toDateFormatRequestUTC", "getFormattedDateTime", "Ljava/util/Date;", "getFormatedDate", "Ljava/util/Calendar;", "getFormatedDateForRequest", "getFormatedDateForFirebase", "getFormatedDateForAnalytics", "toCalendar", "getDaysBefore", "value", "getMinutesAfter", "isAfterThan", "hours", "date", "to80Percent", "toAccountType", "toAgencyFormat", "padCount", "toDocumentFormat", "isDouble", "isInt", "toStringOrEmpty", "(Ljava/lang/Integer;)Ljava/lang/String;", "mixWithBlack", "maskAccount", "maskIt", "mask", "maskDocument", "clearNonDigits", "maskToCPF", "maskToCNPJ", "maskToDate", "maskPhone", "validateCPF", "validateDate", "maskEmail", "collapse", "Landroid/widget/LinearLayout;", "getRectOnScreen", "Landroid/graphics/RectF;", "setUnselectedItems", "setSelectedItems", "roundUp", "decimalCase", "roundDown", "truncate", "decimal", "roundHundred", "isValueBiggerThanOrEquals", "minimalInitialInvestment", "isValueBiggerThan", "isValueSmallThanOrEquals", "isValueSmallThan", "isValueIsEquals", "expand", "isBiggerOrEqualsThan", "isBiggerThanMaxRatingCount", "getXPColor", "Landroid/content/res/Resources;", "theme", "Landroid/content/res/Resources$Theme;", "ifNotNull", "A", "B", CoreConstants.Wrapper.Type.REACT_NATIVE, "a", "b", "code", "Lkotlin/Function2;", "(Ljava/lang/Object;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V", "shared_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class KotlinExtensionsKt {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessageCompanion = 1;

    public static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr, int i, int i2, int i3, int i4, int i5, int i6) {
        int i7 = ~((~i4) | i3);
        int i8 = (~((~i3) | (~i))) | i7;
        int i9 = i3 | i;
        int i10 = i3 + i + i2 + ((-39394691) * i5) + ((-2104995841) * i6);
        int i11 = i10 * i10;
        int i12 = (i3 * (-1880913482)) + 198443008 + ((-1880913482) * i) + ((-1126725195) * i7) + (i8 * 1126725195) + (1126725195 * i9) + ((-754188288) * i2) + ((-1529085952) * i5) + ((-319553536) * i6) + ((-289079296) * i11);
        int i13 = ((i3 * 1773844906) - 1404835566) + (i * 1773844906) + (i7 * (-613)) + (i8 * 613) + (i9 * 613) + (i2 * 1773845519) + (i5 * 1055723859) + (i6 * 1996616689) + (i11 * (-1450508288));
        return i12 + ((i13 * i13) * (-778371072)) != 1 ? IsEnabledMessage(objArr) : FlutterError(objArr);
    }

    public static /* synthetic */ Disposable runWithDelay$default(Object obj, long j, Scheduler scheduler, Function0 function0, int i, Object obj2) {
        int i2 = 2 % 2;
        if ((i & 2) != 0) {
            int i3 = ColorUtilsCompanion + 49;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            scheduler = Schedulers.ColorUtilsCompanion();
        }
        Disposable disposableColorUtilsCompanion = ColorUtilsCompanion(obj, j, scheduler, function0);
        int i5 = ColorUtilsCompanion + 97;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 15 / 0;
        }
        return disposableColorUtilsCompanion;
    }

    private static final void FlutterError(final Function0 function0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(function0, "");
        HandlerUtils.ColorUtils(new Runnable() { // from class: br.com.xp.shared.legacy.extensions.KotlinExtensionsKt$$ExternalSyntheticLambda2
            private static int ColorUtils = 1;
            private static int FlutterError;

            @Override // java.lang.Runnable
            public final void run() {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 59;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                KotlinExtensionsKt.$r8$lambda$armtY2EWwaatHFu8gZxthrAvyCw(function0);
                int i5 = FlutterError + 49;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
            }
        });
        int i2 = IsEnabledMessageCompanion + 101;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        Function0 function0 = (Function0) objArr[0];
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 3;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function0, "");
        function0.invoke();
        int i4 = ColorUtilsCompanion + 115;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return null;
        }
        throw null;
    }

    public static final Disposable ColorUtilsCompanion(Object obj, long j, Scheduler scheduler, final Function0<Unit> function0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(obj, "");
        Intrinsics.checkNotNullParameter(scheduler, "");
        Intrinsics.checkNotNullParameter(function0, "");
        Completable completableDoOnComplete = Completable.complete().delay(j, TimeUnit.MILLISECONDS, scheduler).doOnComplete(new Action() { // from class: br.com.xp.shared.legacy.extensions.KotlinExtensionsKt$$ExternalSyntheticLambda3
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            @Override // io.reactivex.functions.Action
            public final void run() {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 121;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                KotlinExtensionsKt.$r8$lambda$HbIWhQZfrAnJlrOCfGL7VIfboNE(function0);
                int i5 = ColorUtilsCompanion + 121;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
            }
        });
        Action action = new Action() { // from class: br.com.xp.shared.legacy.extensions.KotlinExtensionsKt$$ExternalSyntheticLambda4
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Action
            public final void run() {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 43;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                KotlinExtensionsKt.m418$r8$lambda$urbUoVFW_RCWk5hpvU0rTPChMk();
                if (i4 == 0) {
                    int i5 = 5 / 0;
                }
            }
        };
        final Function1 function1 = new Function1() { // from class: br.com.xp.shared.legacy.extensions.KotlinExtensionsKt$$ExternalSyntheticLambda5
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 91;
                ColorUtilsCompanion = i3 % 128;
                Object obj3 = null;
                Throwable th = (Throwable) obj2;
                if (i3 % 2 != 0) {
                    KotlinExtensionsKt.$r8$lambda$LiMOFDPl7MPIPhoqEzIjUDFxF6c(th);
                    throw null;
                }
                Unit unit$r8$lambda$LiMOFDPl7MPIPhoqEzIjUDFxF6c = KotlinExtensionsKt.$r8$lambda$LiMOFDPl7MPIPhoqEzIjUDFxF6c(th);
                int i4 = ColorUtilsCompanion + 65;
                IsEnabledMessageCompanion = i4 % 128;
                if (i4 % 2 != 0) {
                    return unit$r8$lambda$LiMOFDPl7MPIPhoqEzIjUDFxF6c;
                }
                obj3.hashCode();
                throw null;
            }
        };
        Disposable disposableSubscribe = completableDoOnComplete.subscribe(action, new Consumer() { // from class: br.com.xp.shared.legacy.extensions.KotlinExtensionsKt$$ExternalSyntheticLambda6
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj2) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 89;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                KotlinExtensionsKt.$r8$lambda$qHzk1Iqw4nLG2msBIJjsq0Hy7hI(function1, obj2);
                int i5 = ColorUtils + 81;
                IsEnabledMessageCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    int i6 = 9 / 0;
                }
            }
        });
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "");
        int i2 = ColorUtilsCompanion + 33;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return disposableSubscribe;
    }

    private static final Unit FlutterError() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 95;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Unit unit = Unit.INSTANCE;
            throw null;
        }
        Unit unit2 = Unit.INSTANCE;
        int i3 = ColorUtilsCompanion + 59;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 73 / 0;
        }
        return unit2;
    }

    private static final void FlutterError(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 107;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = ColorUtilsCompanion + 71;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    private static final void IsEnabledMessageCompanion(TextView textView, ValueAnimator valueAnimator) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 63;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(textView, "");
        Intrinsics.checkNotNullParameter(valueAnimator, "");
        textView.setText(valueAnimator.getAnimatedValue().toString());
        int i4 = IsEnabledMessageCompanion + 39;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public static final boolean IsEnabledMessage(String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 5;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        boolean zAreEqual = Intrinsics.areEqual(str, WeJson.EMPTY_MAP);
        int i4 = ColorUtilsCompanion + 61;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return zAreEqual;
    }

    public static /* synthetic */ NumberFormat formatNumberWithLocale$default(double d, String str, String str2, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion + 75;
        int i4 = i3 % 128;
        IsEnabledMessageCompanion = i4;
        if (i3 % 2 != 0 && (i & 1) != 0) {
            str = "R$ ";
        }
        if ((i & 2) != 0) {
            int i5 = i4 + 13;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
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
        int i2 = IsEnabledMessageCompanion + 99;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return currencyInstance;
        }
        throw null;
    }

    private static String IsEnabledMessage(String str, int i) {
        char c;
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion + 13;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            Intrinsics.checkNotNullParameter(str, "");
            c = 1;
        } else {
            Intrinsics.checkNotNullParameter(str, "");
            c = '0';
        }
        String strPadStart = StringsKt.padStart(str, i, c);
        int i4 = ColorUtilsCompanion + 121;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return strPadStart;
        }
        throw null;
    }

    public static /* synthetic */ String toAgencyFormat$default(String str, int i, int i2, Object obj) {
        int i3 = 2 % 2;
        int i4 = ColorUtilsCompanion + 55;
        int i5 = i4 % 128;
        IsEnabledMessageCompanion = i5;
        if (i4 % 2 != 0 && (i2 & 1) != 0) {
            int i6 = i5 + 97;
            ColorUtilsCompanion = i6 % 128;
            i = 4;
            if (i6 % 2 != 0) {
                int i7 = 4 / 5;
            }
        }
        return IsEnabledMessage(str, i);
    }

    private static final void IsEnabledMessageCompanion(View view, ValueAnimator valueAnimator) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 41;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(view, "");
        Intrinsics.checkNotNullParameter(valueAnimator, "");
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        Object animatedValue = valueAnimator.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "");
        layoutParams.height = ((Integer) animatedValue).intValue();
        view.requestLayout();
        int i4 = ColorUtilsCompanion + 55;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 92 / 0;
        }
    }

    public static /* synthetic */ int getXPColor$default(Resources resources, int i, Resources.Theme theme, int i2, Object obj) {
        int i3 = 2 % 2;
        if ((i2 & 2) != 0) {
            int i4 = IsEnabledMessageCompanion + 121;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 40 / 0;
            }
            theme = null;
        }
        int iIntValue = ((Integer) IsEnabledMessageCompanion(new Object[]{resources, Integer.valueOf(i), theme}, -1140999032, NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), 1140999032, NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils())).intValue();
        int i6 = ColorUtilsCompanion + 19;
        IsEnabledMessageCompanion = i6 % 128;
        if (i6 % 2 != 0) {
            return iIntValue;
        }
        throw null;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        Resources resources = (Resources) objArr[0];
        int iIntValue = ((Number) objArr[1]).intValue();
        Resources.Theme theme = (Resources.Theme) objArr[2];
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 25;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(resources, "");
            return Integer.valueOf(resources.getColor(iIntValue, theme));
        }
        Intrinsics.checkNotNullParameter(resources, "");
        resources.getColor(iIntValue, theme);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final void IsEnabledMessageCompanion(Function0 function0) {
        IsEnabledMessageCompanion(new Object[]{function0}, 1227433558, NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), -1227433557, NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils());
    }

    private static int IsEnabledMessage(Resources resources, int i, Resources.Theme theme) {
        return ((Integer) IsEnabledMessageCompanion(new Object[]{resources, Integer.valueOf(i), theme}, -1140999032, NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), 1140999032, NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils())).intValue();
    }

    public static /* synthetic */ void $r8$lambda$wfrSGvZmzrMuhuN68QK1w9XeXCs(TextView textView, ValueAnimator valueAnimator) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 107;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessageCompanion(textView, valueAnimator);
        int i4 = IsEnabledMessageCompanion + 111;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    /* JADX INFO: renamed from: $r8$lambda$urbUoVFW_RCWk5hpvU0rTP-ChMk, reason: not valid java name */
    public static /* synthetic */ void m418$r8$lambda$urbUoVFW_RCWk5hpvU0rTPChMk() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 115;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ void $r8$lambda$qHzk1Iqw4nLG2msBIJjsq0Hy7hI(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 1;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        FlutterError(function1, obj);
        int i4 = ColorUtilsCompanion + 37;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 12 / 0;
        }
    }

    public static /* synthetic */ void $r8$lambda$mDk9xjIlqV7SVMPcSYuxp6YlXBU(View view, ValueAnimator valueAnimator) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 49;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessageCompanion(view, valueAnimator);
        int i4 = ColorUtilsCompanion + 7;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ void $r8$lambda$armtY2EWwaatHFu8gZxthrAvyCw(Function0 function0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 47;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            IsEnabledMessageCompanion(new Object[]{function0}, 1227433558, NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), -1227433557, NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils());
        } else {
            IsEnabledMessageCompanion(new Object[]{function0}, 1227433558, NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), -1227433557, NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils());
            int i3 = 77 / 0;
        }
    }

    public static /* synthetic */ Unit $r8$lambda$LiMOFDPl7MPIPhoqEzIjUDFxF6c(Throwable th) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 69;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitFlutterError = FlutterError();
        int i4 = IsEnabledMessageCompanion + 45;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unitFlutterError;
    }

    public static /* synthetic */ void $r8$lambda$HbIWhQZfrAnJlrOCfGL7VIfboNE(Function0 function0) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 55;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        FlutterError(function0);
        int i4 = IsEnabledMessageCompanion + 69;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
    }
}

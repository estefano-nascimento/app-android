package br.com.xpinc.mobile.commons.analytics.v4.model.samples;

import android.app.Activity;
import androidx.fragment.app.Fragment;
import br.com.xpinc.mobile.commons.analytics.v4.Analytics;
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
import br.com.xpinc.mobile.commons.analytics.v4.builders.ecommerce.params.ItemAnalyticsParamsBuilder;
import br.com.xpinc.mobile.commons.analytics.v4.builders.ecommerce.params.ItemAnalyticsParamsWithIndexBuilder;
import br.com.xpinc.mobile.commons.analytics.v4.builders.ecommerce.params.ItemAnalyticsParamsWithQuantityBuilder;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.dynamiclinks.DynamicLink;
import io.flutter.plugins.firebase.crashlytics.Constants;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0003J\r\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0003J\r\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\u0003J\r\u0010\b\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\u0003J\r\u0010\t\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\u0003J\r\u0010\n\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\u0003J\r\u0010\u000b\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\u0003J\r\u0010\f\u001a\u00020\u0004¢\u0006\u0004\b\f\u0010\u0003J\r\u0010\r\u001a\u00020\u0004¢\u0006\u0004\b\r\u0010\u0003J\r\u0010\u000e\u001a\u00020\u0004¢\u0006\u0004\b\u000e\u0010\u0003J\r\u0010\u000f\u001a\u00020\u0004¢\u0006\u0004\b\u000f\u0010\u0003J\r\u0010\u0010\u001a\u00020\u0004¢\u0006\u0004\b\u0010\u0010\u0003J\r\u0010\u0011\u001a\u00020\u0004¢\u0006\u0004\b\u0011\u0010\u0003J\r\u0010\u0012\u001a\u00020\u0004¢\u0006\u0004\b\u0012\u0010\u0003J\r\u0010\u0013\u001a\u00020\u0004¢\u0006\u0004\b\u0013\u0010\u0003J\r\u0010\u0014\u001a\u00020\u0004¢\u0006\u0004\b\u0014\u0010\u0003J\r\u0010\u0015\u001a\u00020\u0004¢\u0006\u0004\b\u0015\u0010\u0003J\r\u0010\u0016\u001a\u00020\u0004¢\u0006\u0004\b\u0016\u0010\u0003J\r\u0010\u0017\u001a\u00020\u0004¢\u0006\u0004\b\u0017\u0010\u0003J\r\u0010\u0018\u001a\u00020\u0004¢\u0006\u0004\b\u0018\u0010\u0003J\r\u0010\u0019\u001a\u00020\u0004¢\u0006\u0004\b\u0019\u0010\u0003R\u0016\u0010\u001b\u001a\u00020\u001a8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0016\u0010\u001e\u001a\u00020\u001d8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0016\u0010!\u001a\u00020 8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b!\u0010\"R\u0016\u0010$\u001a\u00020#8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b$\u0010%R\u0016\u0010'\u001a\u00020&8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b'\u0010("}, d2 = {"Lbr/com/xpinc/mobile/commons/analytics/v4/model/samples/AnalyticsSamples;", "", "<init>", "()V", "", "screenViewEventSample", "screenViewEventSampleFragment", "screenViewEventSampleActivity", "selectContentEventSample", "loginEventSample", "errorEventSample", "viewItemListEventSample", "selectItemEventSample", "viewItemEventSample", "addToCartEventSample", "removeFromCartEventSample", "beginCheckoutEventSample", "refundEventSample", "purchaseEventSample", "viewPromotionEventSample", "selectPromotionEventSample", "customEventSample", "eventFromRemoteSample", "screenViewEventFromRemoteSample", "screenViewEventFromRemoteActivitySample", "screenViewEventFromRemoteFragmentSample", "Lbr/com/xpinc/mobile/commons/analytics/v4/Analytics;", "analytics", "Lbr/com/xpinc/mobile/commons/analytics/v4/Analytics;", "Landroid/app/Activity;", "activity", "Landroid/app/Activity;", "Landroidx/fragment/app/Fragment;", "fragment", "Landroidx/fragment/app/Fragment;", "Lbr/com/xpinc/mobile/commons/analytics/v4/builders/CustomAnalyticsEventBuilder;", "customEventBuilder", "Lbr/com/xpinc/mobile/commons/analytics/v4/builders/CustomAnalyticsEventBuilder;", "Lbr/com/xpinc/mobile/commons/analytics/v4/builders/SelectContentAnalyticsEventBuilder;", "userInteractionEventBuilder", "Lbr/com/xpinc/mobile/commons/analytics/v4/builders/SelectContentAnalyticsEventBuilder;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AnalyticsSamples {
    private static int ColorUtils = 1;
    private static int IsEnabledMessage;
    private Activity activity;
    private Analytics analytics;
    private CustomAnalyticsEventBuilder customEventBuilder;
    private Fragment fragment;
    private SelectContentAnalyticsEventBuilder userInteractionEventBuilder;

    private AnalyticsSamples() {
    }

    public final void screenViewEventSample() {
        int i = 2 % 2;
        Analytics analytics = this.analytics;
        if (analytics == null) {
            int i2 = ColorUtils + 91;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            if (i3 != 0) {
                int i4 = 62 / 0;
            }
            int i5 = IsEnabledMessage + 101;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            analytics = null;
        }
        analytics.WakelockPlusApiCompanionExternalSyntheticLambda1(new Function1() { // from class: br.com.xpinc.mobile.commons.analytics.v4.model.samples.AnalyticsSamples$$ExternalSyntheticLambda11
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                AnalyticsEventBuilder analyticsEventBuilder$r8$lambda$GEM42lNhnEB4mS_RfGG5_GgDYQ8;
                int i7 = 2 % 2;
                int i8 = IsEnabledMessage + 41;
                ColorUtilsCompanion = i8 % 128;
                if (i8 % 2 != 0) {
                    analyticsEventBuilder$r8$lambda$GEM42lNhnEB4mS_RfGG5_GgDYQ8 = AnalyticsSamples.$r8$lambda$GEM42lNhnEB4mS_RfGG5_GgDYQ8(this.f$0, (ScreenViewAnalyticsEventBuilder) obj);
                    int i9 = 62 / 0;
                } else {
                    analyticsEventBuilder$r8$lambda$GEM42lNhnEB4mS_RfGG5_GgDYQ8 = AnalyticsSamples.$r8$lambda$GEM42lNhnEB4mS_RfGG5_GgDYQ8(this.f$0, (ScreenViewAnalyticsEventBuilder) obj);
                }
                int i10 = ColorUtilsCompanion + 7;
                IsEnabledMessage = i10 % 128;
                int i11 = i10 % 2;
                return analyticsEventBuilder$r8$lambda$GEM42lNhnEB4mS_RfGG5_GgDYQ8;
            }
        });
        int i7 = IsEnabledMessage + 19;
        ColorUtils = i7 % 128;
        if (i7 % 2 == 0) {
            throw null;
        }
    }

    private static final AnalyticsEventBuilder screenViewEventSample$lambda$0(AnalyticsSamples analyticsSamples, ScreenViewAnalyticsEventBuilder screenViewAnalyticsEventBuilder) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 125;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(analyticsSamples, "");
        Intrinsics.checkNotNullParameter(screenViewAnalyticsEventBuilder, "");
        screenViewAnalyticsEventBuilder.WakelockPlusApi("v2");
        screenViewAnalyticsEventBuilder.FlutterError("HomeActivity");
        screenViewAnalyticsEventBuilder.IsEnabledMessage("Rico - App - NL - Home");
        screenViewAnalyticsEventBuilder.WakelockPlusApiCompanion("cripto");
        screenViewAnalyticsEventBuilder.ToggleMessage("home");
        screenViewAnalyticsEventBuilder.IsEnabledMessageCompanion("name1", "value1");
        screenViewAnalyticsEventBuilder.ColorUtilsCompanion("name2", 2L);
        screenViewAnalyticsEventBuilder.ColorUtilsCompanion("name3", 3.0d);
        AnalyticsEventBuilder[] analyticsEventBuilderArr = new AnalyticsEventBuilder[2];
        CustomAnalyticsEventBuilder customAnalyticsEventBuilder = analyticsSamples.customEventBuilder;
        SelectContentAnalyticsEventBuilder selectContentAnalyticsEventBuilder = null;
        if (customAnalyticsEventBuilder == null) {
            int i4 = IsEnabledMessage + 75;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            if (i5 == 0) {
                selectContentAnalyticsEventBuilder.hashCode();
                throw null;
            }
            customAnalyticsEventBuilder = null;
        }
        analyticsEventBuilderArr[0] = customAnalyticsEventBuilder;
        SelectContentAnalyticsEventBuilder selectContentAnalyticsEventBuilder2 = analyticsSamples.userInteractionEventBuilder;
        if (selectContentAnalyticsEventBuilder2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i6 = IsEnabledMessage + 19;
            ColorUtils = i6 % 128;
            int i7 = i6 % 2;
        } else {
            selectContentAnalyticsEventBuilder = selectContentAnalyticsEventBuilder2;
        }
        analyticsEventBuilderArr[1] = selectContentAnalyticsEventBuilder;
        return screenViewAnalyticsEventBuilder.IsEnabledMessageCompanion("name4", CollectionsKt.arrayListOf(analyticsEventBuilderArr));
    }

    public final void screenViewEventSampleFragment() {
        int i = 2 % 2;
        Analytics analytics = this.analytics;
        if (analytics == null) {
            int i2 = IsEnabledMessage + 99;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i4 = IsEnabledMessage + 13;
            ColorUtils = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 5 / 4;
            }
            analytics = null;
        }
        analytics.WakelockPlusApiCompanionExternalSyntheticLambda1(new Function1() { // from class: br.com.xpinc.mobile.commons.analytics.v4.model.samples.AnalyticsSamples$$ExternalSyntheticLambda2
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i6 = 2 % 2;
                int i7 = IsEnabledMessage + 71;
                IsEnabledMessageCompanion = i7 % 128;
                int i8 = i7 % 2;
                AnalyticsEventBuilder analyticsEventBuilderM455$r8$lambda$U6kvs5TQ9St9HMlmeyzNw0f6xo = AnalyticsSamples.m455$r8$lambda$U6kvs5TQ9St9HMlmeyzNw0f6xo(this.f$0, (ScreenViewAnalyticsEventBuilder) obj);
                if (i8 == 0) {
                    int i9 = 85 / 0;
                }
                return analyticsEventBuilderM455$r8$lambda$U6kvs5TQ9St9HMlmeyzNw0f6xo;
            }
        });
        int i6 = IsEnabledMessage + 109;
        ColorUtils = i6 % 128;
        if (i6 % 2 == 0) {
            int i7 = 0 / 0;
        }
    }

    private static final AnalyticsEventBuilder screenViewEventSampleFragment$lambda$1(AnalyticsSamples analyticsSamples, ScreenViewAnalyticsEventBuilder screenViewAnalyticsEventBuilder) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 117;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(analyticsSamples, "");
        Intrinsics.checkNotNullParameter(screenViewAnalyticsEventBuilder, "");
        screenViewAnalyticsEventBuilder.WakelockPlusApi("v2");
        Fragment fragment = analyticsSamples.fragment;
        SelectContentAnalyticsEventBuilder selectContentAnalyticsEventBuilder = null;
        if (fragment == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            fragment = null;
        }
        screenViewAnalyticsEventBuilder.FlutterError(fragment);
        screenViewAnalyticsEventBuilder.IsEnabledMessage("Rico - App - NL - Home");
        screenViewAnalyticsEventBuilder.WakelockPlusApiCompanion("cripto");
        screenViewAnalyticsEventBuilder.ToggleMessage("home");
        screenViewAnalyticsEventBuilder.IsEnabledMessageCompanion("name1", "value1");
        screenViewAnalyticsEventBuilder.ColorUtilsCompanion("name2", 2L);
        screenViewAnalyticsEventBuilder.ColorUtilsCompanion("name3", 3.0d);
        AnalyticsEventBuilder[] analyticsEventBuilderArr = new AnalyticsEventBuilder[2];
        CustomAnalyticsEventBuilder customAnalyticsEventBuilder = analyticsSamples.customEventBuilder;
        if (customAnalyticsEventBuilder == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            customAnalyticsEventBuilder = null;
        }
        analyticsEventBuilderArr[0] = customAnalyticsEventBuilder;
        SelectContentAnalyticsEventBuilder selectContentAnalyticsEventBuilder2 = analyticsSamples.userInteractionEventBuilder;
        if (selectContentAnalyticsEventBuilder2 == null) {
            int i4 = ColorUtils + 31;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
        } else {
            selectContentAnalyticsEventBuilder = selectContentAnalyticsEventBuilder2;
        }
        analyticsEventBuilderArr[1] = selectContentAnalyticsEventBuilder;
        return screenViewAnalyticsEventBuilder.IsEnabledMessageCompanion("name4", CollectionsKt.arrayListOf(analyticsEventBuilderArr));
    }

    public final void screenViewEventSampleActivity() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 67;
        IsEnabledMessage = i3 % 128;
        Analytics analytics = null;
        if (i3 % 2 != 0) {
            throw null;
        }
        Analytics analytics2 = this.analytics;
        if (analytics2 == null) {
            int i4 = i2 + 65;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i6 = IsEnabledMessage + 5;
            ColorUtils = i6 % 128;
            int i7 = i6 % 2;
        } else {
            analytics = analytics2;
        }
        analytics.WakelockPlusApiCompanionExternalSyntheticLambda1(new Function1() { // from class: br.com.xpinc.mobile.commons.analytics.v4.model.samples.AnalyticsSamples$$ExternalSyntheticLambda1
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i8 = 2 % 2;
                int i9 = ColorUtilsCompanion + 17;
                IsEnabledMessageCompanion = i9 % 128;
                int i10 = i9 % 2;
                AnalyticsEventBuilder analyticsEventBuilder$r8$lambda$LD0feiyK0hu7PV7uI0hq84C4UEc = AnalyticsSamples.$r8$lambda$LD0feiyK0hu7PV7uI0hq84C4UEc(this.f$0, (ScreenViewAnalyticsEventBuilder) obj);
                int i11 = IsEnabledMessageCompanion + 11;
                ColorUtilsCompanion = i11 % 128;
                if (i11 % 2 != 0) {
                    return analyticsEventBuilder$r8$lambda$LD0feiyK0hu7PV7uI0hq84C4UEc;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        });
    }

    private static final AnalyticsEventBuilder screenViewEventSampleActivity$lambda$2(AnalyticsSamples analyticsSamples, ScreenViewAnalyticsEventBuilder screenViewAnalyticsEventBuilder) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(analyticsSamples, "");
        Intrinsics.checkNotNullParameter(screenViewAnalyticsEventBuilder, "");
        screenViewAnalyticsEventBuilder.WakelockPlusApi("v2");
        Activity activity = analyticsSamples.activity;
        if (activity == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            activity = null;
        }
        screenViewAnalyticsEventBuilder.FlutterError(activity);
        screenViewAnalyticsEventBuilder.IsEnabledMessage("Rico - App - NL - Home");
        screenViewAnalyticsEventBuilder.WakelockPlusApiCompanion("cripto");
        screenViewAnalyticsEventBuilder.ToggleMessage("home");
        screenViewAnalyticsEventBuilder.IsEnabledMessageCompanion("name1", "value1");
        screenViewAnalyticsEventBuilder.ColorUtilsCompanion("name2", 2L);
        screenViewAnalyticsEventBuilder.ColorUtilsCompanion("name3", 3.0d);
        AnalyticsEventBuilder[] analyticsEventBuilderArr = new AnalyticsEventBuilder[2];
        CustomAnalyticsEventBuilder customAnalyticsEventBuilder = analyticsSamples.customEventBuilder;
        if (customAnalyticsEventBuilder == null) {
            int i2 = ColorUtils + 11;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i4 = ColorUtils + 61;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 2 / 5;
            }
            customAnalyticsEventBuilder = null;
        }
        analyticsEventBuilderArr[0] = customAnalyticsEventBuilder;
        SelectContentAnalyticsEventBuilder selectContentAnalyticsEventBuilder = analyticsSamples.userInteractionEventBuilder;
        if (selectContentAnalyticsEventBuilder == null) {
            int i6 = ColorUtils + 15;
            IsEnabledMessage = i6 % 128;
            int i7 = i6 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            selectContentAnalyticsEventBuilder = null;
        }
        analyticsEventBuilderArr[1] = selectContentAnalyticsEventBuilder;
        AnalyticsEventBuilder analyticsEventBuilderIsEnabledMessageCompanion = screenViewAnalyticsEventBuilder.IsEnabledMessageCompanion("name4", CollectionsKt.arrayListOf(analyticsEventBuilderArr));
        int i8 = IsEnabledMessage + 1;
        ColorUtils = i8 % 128;
        if (i8 % 2 != 0) {
            return analyticsEventBuilderIsEnabledMessageCompanion;
        }
        throw null;
    }

    public final void selectContentEventSample() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 85;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        Analytics analytics = this.analytics;
        Object obj = null;
        if (analytics == null) {
            int i5 = i2 + 75;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            analytics = null;
        }
        analytics.ToggleMessage(new Function1() { // from class: br.com.xpinc.mobile.commons.analytics.v4.model.samples.AnalyticsSamples$$ExternalSyntheticLambda15
            private static int FlutterError = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                int i7 = 2 % 2;
                int i8 = FlutterError + 41;
                IsEnabledMessageCompanion = i8 % 128;
                Object obj3 = null;
                if (i8 % 2 == 0) {
                    AnalyticsSamples.$r8$lambda$sAKimQdgs_ZRuwIKPaBdxcgL3Lc(this.f$0, (SelectContentAnalyticsEventBuilder) obj2);
                    obj3.hashCode();
                    throw null;
                }
                AnalyticsEventBuilder analyticsEventBuilder$r8$lambda$sAKimQdgs_ZRuwIKPaBdxcgL3Lc = AnalyticsSamples.$r8$lambda$sAKimQdgs_ZRuwIKPaBdxcgL3Lc(this.f$0, (SelectContentAnalyticsEventBuilder) obj2);
                int i9 = FlutterError + 25;
                IsEnabledMessageCompanion = i9 % 128;
                if (i9 % 2 != 0) {
                    return analyticsEventBuilder$r8$lambda$sAKimQdgs_ZRuwIKPaBdxcgL3Lc;
                }
                obj3.hashCode();
                throw null;
            }
        });
        int i7 = IsEnabledMessage + 121;
        ColorUtils = i7 % 128;
        if (i7 % 2 != 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    private static final AnalyticsEventBuilder selectContentEventSample$lambda$3(AnalyticsSamples analyticsSamples, SelectContentAnalyticsEventBuilder selectContentAnalyticsEventBuilder) {
        int i = 2 % 2;
        int i2 = ColorUtils + 41;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(analyticsSamples, "");
        Intrinsics.checkNotNullParameter(selectContentAnalyticsEventBuilder, "");
        selectContentAnalyticsEventBuilder.WakelockPlusApi("v2");
        selectContentAnalyticsEventBuilder.ColorUtilsCompanion("botao");
        selectContentAnalyticsEventBuilder.IsEnabledMessageCompanion("app_cadastro-inicio_click_continuar");
        selectContentAnalyticsEventBuilder.IsEnabledMessage("continuar");
        selectContentAnalyticsEventBuilder.IsEnabledMessageCompanion("name1", "value1");
        selectContentAnalyticsEventBuilder.ColorUtilsCompanion("name2", 2L);
        selectContentAnalyticsEventBuilder.ColorUtilsCompanion("name3", 3.0d);
        AnalyticsEventBuilder[] analyticsEventBuilderArr = new AnalyticsEventBuilder[2];
        CustomAnalyticsEventBuilder customAnalyticsEventBuilder = analyticsSamples.customEventBuilder;
        SelectContentAnalyticsEventBuilder selectContentAnalyticsEventBuilder2 = null;
        if (customAnalyticsEventBuilder == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            customAnalyticsEventBuilder = null;
        }
        analyticsEventBuilderArr[0] = customAnalyticsEventBuilder;
        SelectContentAnalyticsEventBuilder selectContentAnalyticsEventBuilder3 = analyticsSamples.userInteractionEventBuilder;
        if (selectContentAnalyticsEventBuilder3 == null) {
            int i4 = ColorUtils + 15;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            if (i5 != 0) {
                selectContentAnalyticsEventBuilder2.hashCode();
                throw null;
            }
        } else {
            selectContentAnalyticsEventBuilder2 = selectContentAnalyticsEventBuilder3;
        }
        analyticsEventBuilderArr[1] = selectContentAnalyticsEventBuilder2;
        AnalyticsEventBuilder analyticsEventBuilderIsEnabledMessageCompanion = selectContentAnalyticsEventBuilder.IsEnabledMessageCompanion("name4", CollectionsKt.arrayListOf(analyticsEventBuilderArr));
        int i6 = ColorUtils + 17;
        IsEnabledMessage = i6 % 128;
        int i7 = i6 % 2;
        return analyticsEventBuilderIsEnabledMessageCompanion;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x001c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void loginEventSample() {
        /*
            r4 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.mobile.commons.analytics.v4.model.samples.AnalyticsSamples.IsEnabledMessage
            int r1 = r1 + 15
            int r2 = r1 % 128
            br.com.xpinc.mobile.commons.analytics.v4.model.samples.AnalyticsSamples.ColorUtils = r2
            int r1 = r1 % r0
            r2 = 0
            if (r1 != 0) goto L18
            br.com.xpinc.mobile.commons.analytics.v4.Analytics r1 = r4.analytics
            r3 = 32
            int r3 = r3 / 0
            if (r1 != 0) goto L2b
            goto L1c
        L18:
            br.com.xpinc.mobile.commons.analytics.v4.Analytics r1 = r4.analytics
            if (r1 != 0) goto L2b
        L1c:
            java.lang.String r1 = ""
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r1)
            int r1 = br.com.xpinc.mobile.commons.analytics.v4.model.samples.AnalyticsSamples.IsEnabledMessage
            int r1 = r1 + 111
            int r3 = r1 % 128
            br.com.xpinc.mobile.commons.analytics.v4.model.samples.AnalyticsSamples.ColorUtils = r3
            int r1 = r1 % r0
            r1 = r2
        L2b:
            br.com.xpinc.mobile.commons.analytics.v4.model.samples.AnalyticsSamples$$ExternalSyntheticLambda9 r3 = new br.com.xpinc.mobile.commons.analytics.v4.model.samples.AnalyticsSamples$$ExternalSyntheticLambda9
            r3.<init>()
            r1.ColorUtils(r3)
            int r1 = br.com.xpinc.mobile.commons.analytics.v4.model.samples.AnalyticsSamples.IsEnabledMessage
            int r1 = r1 + 21
            int r3 = r1 % 128
            br.com.xpinc.mobile.commons.analytics.v4.model.samples.AnalyticsSamples.ColorUtils = r3
            int r1 = r1 % r0
            if (r1 == 0) goto L3f
            return
        L3f:
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.mobile.commons.analytics.v4.model.samples.AnalyticsSamples.loginEventSample():void");
    }

    private static final AnalyticsEventBuilder loginEventSample$lambda$4(AnalyticsSamples analyticsSamples, LoginAnalyticsEventBuilder loginAnalyticsEventBuilder) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(analyticsSamples, "");
        Intrinsics.checkNotNullParameter(loginAnalyticsEventBuilder, "");
        loginAnalyticsEventBuilder.WakelockPlusApi("v2");
        loginAnalyticsEventBuilder.IsEnabledMessageCompanion("biometria");
        loginAnalyticsEventBuilder.ColorUtilsCompanion("7850591");
        loginAnalyticsEventBuilder.FlutterError("2f506be6e750d1f16291ab6eee2f3511a67e");
        loginAnalyticsEventBuilder.IsEnabledMessageCompanion("name1", "value1");
        loginAnalyticsEventBuilder.ColorUtilsCompanion("name2", 2L);
        loginAnalyticsEventBuilder.ColorUtilsCompanion("name3", 3.0d);
        AnalyticsEventBuilder[] analyticsEventBuilderArr = new AnalyticsEventBuilder[2];
        CustomAnalyticsEventBuilder customAnalyticsEventBuilder = analyticsSamples.customEventBuilder;
        SelectContentAnalyticsEventBuilder selectContentAnalyticsEventBuilder = null;
        if (customAnalyticsEventBuilder == null) {
            int i2 = IsEnabledMessage + 59;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            customAnalyticsEventBuilder = null;
        }
        analyticsEventBuilderArr[0] = customAnalyticsEventBuilder;
        SelectContentAnalyticsEventBuilder selectContentAnalyticsEventBuilder2 = analyticsSamples.userInteractionEventBuilder;
        if (selectContentAnalyticsEventBuilder2 == null) {
            int i4 = ColorUtils + 77;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
        } else {
            selectContentAnalyticsEventBuilder = selectContentAnalyticsEventBuilder2;
        }
        analyticsEventBuilderArr[1] = selectContentAnalyticsEventBuilder;
        AnalyticsEventBuilder analyticsEventBuilderIsEnabledMessageCompanion = loginAnalyticsEventBuilder.IsEnabledMessageCompanion("name4", CollectionsKt.arrayListOf(analyticsEventBuilderArr));
        int i6 = IsEnabledMessage + 81;
        ColorUtils = i6 % 128;
        int i7 = i6 % 2;
        return analyticsEventBuilderIsEnabledMessageCompanion;
    }

    public final void errorEventSample() {
        int i = 2 % 2;
        int i2 = ColorUtils + 17;
        IsEnabledMessage = i2 % 128;
        Analytics analytics = null;
        if (i2 % 2 != 0) {
            analytics.hashCode();
            throw null;
        }
        Analytics analytics2 = this.analytics;
        if (analytics2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
        } else {
            analytics = analytics2;
        }
        analytics.IsEnabledMessageCompanion(new Function1() { // from class: br.com.xpinc.mobile.commons.analytics.v4.model.samples.AnalyticsSamples$$ExternalSyntheticLambda5
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i3 = 2 % 2;
                int i4 = IsEnabledMessageCompanion + 1;
                ColorUtilsCompanion = i4 % 128;
                int i5 = i4 % 2;
                AnalyticsEventBuilder analyticsEventBuilder$r8$lambda$OGWQU6flnKpDn0bpGjap8evGMwM = AnalyticsSamples.$r8$lambda$OGWQU6flnKpDn0bpGjap8evGMwM(this.f$0, (ErrorAnalyticsEventBuilder) obj);
                int i6 = ColorUtilsCompanion + 59;
                IsEnabledMessageCompanion = i6 % 128;
                if (i6 % 2 != 0) {
                    return analyticsEventBuilder$r8$lambda$OGWQU6flnKpDn0bpGjap8evGMwM;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        });
        int i3 = ColorUtils + 7;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
    }

    private static final AnalyticsEventBuilder errorEventSample$lambda$5(AnalyticsSamples analyticsSamples, ErrorAnalyticsEventBuilder errorAnalyticsEventBuilder) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 23;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(analyticsSamples, "");
        Intrinsics.checkNotNullParameter(errorAnalyticsEventBuilder, "");
        errorAnalyticsEventBuilder.WakelockPlusApi("v2");
        errorAnalyticsEventBuilder.ColorUtils("codigo-invalido-ou-inexistente");
        errorAnalyticsEventBuilder.FlutterError("api");
        errorAnalyticsEventBuilder.ColorUtilsCompanion("rico - app - nl - home");
        errorAnalyticsEventBuilder.IsEnabledMessageCompanion("name1", "value1");
        errorAnalyticsEventBuilder.ColorUtilsCompanion("name2", 2L);
        errorAnalyticsEventBuilder.ColorUtilsCompanion("name3", 3.0d);
        AnalyticsEventBuilder[] analyticsEventBuilderArr = new AnalyticsEventBuilder[2];
        CustomAnalyticsEventBuilder customAnalyticsEventBuilder = analyticsSamples.customEventBuilder;
        SelectContentAnalyticsEventBuilder selectContentAnalyticsEventBuilder = null;
        if (customAnalyticsEventBuilder == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            customAnalyticsEventBuilder = null;
        }
        analyticsEventBuilderArr[0] = customAnalyticsEventBuilder;
        SelectContentAnalyticsEventBuilder selectContentAnalyticsEventBuilder2 = analyticsSamples.userInteractionEventBuilder;
        if (selectContentAnalyticsEventBuilder2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
        } else {
            selectContentAnalyticsEventBuilder = selectContentAnalyticsEventBuilder2;
        }
        analyticsEventBuilderArr[1] = selectContentAnalyticsEventBuilder;
        AnalyticsEventBuilder analyticsEventBuilderIsEnabledMessageCompanion = errorAnalyticsEventBuilder.IsEnabledMessageCompanion("name4", CollectionsKt.arrayListOf(analyticsEventBuilderArr));
        int i4 = IsEnabledMessage + 95;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return analyticsEventBuilderIsEnabledMessageCompanion;
    }

    public final void viewItemListEventSample() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 87;
        ColorUtils = i3 % 128;
        Analytics analytics = null;
        if (i3 % 2 == 0) {
            analytics.hashCode();
            throw null;
        }
        Analytics analytics2 = this.analytics;
        if (analytics2 == null) {
            int i4 = i2 + 69;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i6 = IsEnabledMessage + 95;
            ColorUtils = i6 % 128;
            int i7 = i6 % 2;
        } else {
            analytics = analytics2;
        }
        analytics.WakelockPlusApiCompanionExternalSyntheticLambda0(new Function1() { // from class: br.com.xpinc.mobile.commons.analytics.v4.model.samples.AnalyticsSamples$$ExternalSyntheticLambda10
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i8 = 2 % 2;
                int i9 = ColorUtilsCompanion + 63;
                IsEnabledMessageCompanion = i9 % 128;
                int i10 = i9 % 2;
                AnalyticsSamples analyticsSamples = this.f$0;
                ItemAnalyticsEventBuilder itemAnalyticsEventBuilder = (ItemAnalyticsEventBuilder) obj;
                if (i10 != 0) {
                    return AnalyticsSamples.$r8$lambda$hZTgJLhcVIG_SymnBBejHWwSNtw(analyticsSamples, itemAnalyticsEventBuilder);
                }
                AnalyticsSamples.$r8$lambda$hZTgJLhcVIG_SymnBBejHWwSNtw(analyticsSamples, itemAnalyticsEventBuilder);
                throw null;
            }
        });
    }

    private static final AnalyticsEventBuilder viewItemListEventSample$lambda$9(AnalyticsSamples analyticsSamples, ItemAnalyticsEventBuilder itemAnalyticsEventBuilder) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(analyticsSamples, "");
        Intrinsics.checkNotNullParameter(itemAnalyticsEventBuilder, "");
        itemAnalyticsEventBuilder.WakelockPlusApi("v2");
        itemAnalyticsEventBuilder.IsEnabledMessageCompanion("posicao_posicao-detalhada_acoes-bdrs-etfs");
        itemAnalyticsEventBuilder.ColorUtilsCompanion("posicao - posicao detalhada - acoes bdrs e etfs");
        ItemAnalyticsParamsWithIndexBuilder itemAnalyticsParamsWithIndexBuilder = new ItemAnalyticsParamsWithIndexBuilder();
        itemAnalyticsParamsWithIndexBuilder.ColorUtilsCompanion("000001234");
        itemAnalyticsParamsWithIndexBuilder.IsEnabledMessageCompanion("petr4f");
        itemAnalyticsParamsWithIndexBuilder.IsEnabledMessage("acoes-bdrs-e-etfs");
        itemAnalyticsParamsWithIndexBuilder.ColorUtils("petrobras-sa");
        itemAnalyticsParamsWithIndexBuilder.ColorUtilsCompanion(9.99d);
        itemAnalyticsParamsWithIndexBuilder.IsEnabledMessage(0L);
        itemAnalyticsParamsWithIndexBuilder.Messages_gKt("investir");
        Unit unit = Unit.INSTANCE;
        ItemAnalyticsParamsWithIndexBuilder itemAnalyticsParamsWithIndexBuilder2 = new ItemAnalyticsParamsWithIndexBuilder();
        itemAnalyticsParamsWithIndexBuilder2.ColorUtilsCompanion("000005678");
        itemAnalyticsParamsWithIndexBuilder2.IsEnabledMessageCompanion("vale3f");
        itemAnalyticsParamsWithIndexBuilder2.IsEnabledMessage("acoes-bdrs-e-etfs");
        itemAnalyticsParamsWithIndexBuilder2.ColorUtils("vale-sa");
        itemAnalyticsParamsWithIndexBuilder2.ColorUtilsCompanion(14.99d);
        itemAnalyticsParamsWithIndexBuilder2.IsEnabledMessage(1L);
        itemAnalyticsParamsWithIndexBuilder2.Messages_gKt("investir");
        Unit unit2 = Unit.INSTANCE;
        ItemAnalyticsParamsWithIndexBuilder itemAnalyticsParamsWithIndexBuilder3 = new ItemAnalyticsParamsWithIndexBuilder();
        itemAnalyticsParamsWithIndexBuilder3.ColorUtilsCompanion("000009101");
        itemAnalyticsParamsWithIndexBuilder3.IsEnabledMessageCompanion("bova11");
        itemAnalyticsParamsWithIndexBuilder3.IsEnabledMessage("acoes-bdrs-e-etfs");
        itemAnalyticsParamsWithIndexBuilder3.ColorUtils("ishares-ibovespa-fundo-de-indice");
        itemAnalyticsParamsWithIndexBuilder3.ColorUtilsCompanion(107.11d);
        itemAnalyticsParamsWithIndexBuilder3.IsEnabledMessage(2L);
        itemAnalyticsParamsWithIndexBuilder3.Messages_gKt("investir");
        Unit unit3 = Unit.INSTANCE;
        itemAnalyticsEventBuilder.ColorUtilsCompanion(CollectionsKt.listOf((Object[]) new ItemAnalyticsParamsWithIndexBuilder[]{itemAnalyticsParamsWithIndexBuilder, itemAnalyticsParamsWithIndexBuilder2, itemAnalyticsParamsWithIndexBuilder3}));
        itemAnalyticsEventBuilder.IsEnabledMessageCompanion("name1", "value1");
        itemAnalyticsEventBuilder.ColorUtilsCompanion("name2", 2L);
        itemAnalyticsEventBuilder.ColorUtilsCompanion("name3", 3.0d);
        AnalyticsEventBuilder[] analyticsEventBuilderArr = new AnalyticsEventBuilder[2];
        CustomAnalyticsEventBuilder customAnalyticsEventBuilder = analyticsSamples.customEventBuilder;
        SelectContentAnalyticsEventBuilder selectContentAnalyticsEventBuilder = null;
        if (customAnalyticsEventBuilder == null) {
            int i2 = ColorUtils + 53;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i4 = ColorUtils + 21;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            customAnalyticsEventBuilder = null;
        }
        analyticsEventBuilderArr[0] = customAnalyticsEventBuilder;
        SelectContentAnalyticsEventBuilder selectContentAnalyticsEventBuilder2 = analyticsSamples.userInteractionEventBuilder;
        if (selectContentAnalyticsEventBuilder2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i6 = IsEnabledMessage + 45;
            ColorUtils = i6 % 128;
            int i7 = i6 % 2;
        } else {
            selectContentAnalyticsEventBuilder = selectContentAnalyticsEventBuilder2;
        }
        analyticsEventBuilderArr[1] = selectContentAnalyticsEventBuilder;
        return itemAnalyticsEventBuilder.IsEnabledMessageCompanion("name4", CollectionsKt.arrayListOf(analyticsEventBuilderArr));
    }

    public final void selectItemEventSample() {
        int i = 2 % 2;
        Analytics analytics = this.analytics;
        if (analytics == null) {
            int i2 = IsEnabledMessage + 109;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            if (i3 == 0) {
                int i4 = 20 / 0;
            }
            int i5 = IsEnabledMessage + 87;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            analytics = null;
        }
        analytics.ToggleMessageCompanion(new Function1() { // from class: br.com.xpinc.mobile.commons.analytics.v4.model.samples.AnalyticsSamples$$ExternalSyntheticLambda12
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                AnalyticsEventBuilder analyticsEventBuilderM458$r8$lambda$wlmtxoYEYoqAbGvKnhgRetWDxU;
                int i7 = 2 % 2;
                int i8 = IsEnabledMessageCompanion + 125;
                ColorUtilsCompanion = i8 % 128;
                if (i8 % 2 == 0) {
                    analyticsEventBuilderM458$r8$lambda$wlmtxoYEYoqAbGvKnhgRetWDxU = AnalyticsSamples.m458$r8$lambda$wlmtxoYEYoqAbGvKnhgRetWDxU(this.f$0, (ItemAnalyticsEventBuilder) obj);
                    int i9 = 52 / 0;
                } else {
                    analyticsEventBuilderM458$r8$lambda$wlmtxoYEYoqAbGvKnhgRetWDxU = AnalyticsSamples.m458$r8$lambda$wlmtxoYEYoqAbGvKnhgRetWDxU(this.f$0, (ItemAnalyticsEventBuilder) obj);
                }
                int i10 = ColorUtilsCompanion + 29;
                IsEnabledMessageCompanion = i10 % 128;
                int i11 = i10 % 2;
                return analyticsEventBuilderM458$r8$lambda$wlmtxoYEYoqAbGvKnhgRetWDxU;
            }
        });
    }

    private static final AnalyticsEventBuilder selectItemEventSample$lambda$11(AnalyticsSamples analyticsSamples, ItemAnalyticsEventBuilder itemAnalyticsEventBuilder) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(analyticsSamples, "");
        Intrinsics.checkNotNullParameter(itemAnalyticsEventBuilder, "");
        itemAnalyticsEventBuilder.WakelockPlusApi("v2");
        itemAnalyticsEventBuilder.IsEnabledMessageCompanion("posicao_posicao_detalhada_acoes-bdrs-etfs");
        itemAnalyticsEventBuilder.ColorUtilsCompanion("posicao - posicao detalhada - acoes bdrs e etfs");
        ItemAnalyticsParamsWithIndexBuilder itemAnalyticsParamsWithIndexBuilder = new ItemAnalyticsParamsWithIndexBuilder();
        itemAnalyticsParamsWithIndexBuilder.ColorUtilsCompanion("000001234");
        itemAnalyticsParamsWithIndexBuilder.IsEnabledMessageCompanion("petr4f");
        itemAnalyticsParamsWithIndexBuilder.IsEnabledMessage("acoes-bdrs-e-etfs");
        itemAnalyticsParamsWithIndexBuilder.ColorUtils("petrobras-sa");
        itemAnalyticsParamsWithIndexBuilder.ColorUtilsCompanion(9.99d);
        itemAnalyticsParamsWithIndexBuilder.IsEnabledMessage(0L);
        itemAnalyticsParamsWithIndexBuilder.Messages_gKt("investir");
        itemAnalyticsEventBuilder.IsEnabledMessage(itemAnalyticsParamsWithIndexBuilder);
        itemAnalyticsEventBuilder.IsEnabledMessageCompanion("name1", "value1");
        itemAnalyticsEventBuilder.ColorUtilsCompanion("name2", 2L);
        itemAnalyticsEventBuilder.ColorUtilsCompanion("name3", 3.0d);
        AnalyticsEventBuilder[] analyticsEventBuilderArr = new AnalyticsEventBuilder[2];
        CustomAnalyticsEventBuilder customAnalyticsEventBuilder = analyticsSamples.customEventBuilder;
        SelectContentAnalyticsEventBuilder selectContentAnalyticsEventBuilder = null;
        if (customAnalyticsEventBuilder == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i2 = ColorUtils + 17;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            customAnalyticsEventBuilder = null;
        }
        analyticsEventBuilderArr[0] = customAnalyticsEventBuilder;
        SelectContentAnalyticsEventBuilder selectContentAnalyticsEventBuilder2 = analyticsSamples.userInteractionEventBuilder;
        if (selectContentAnalyticsEventBuilder2 == null) {
            int i4 = ColorUtils + 41;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            if (i5 != 0) {
                int i6 = 23 / 0;
            }
        } else {
            selectContentAnalyticsEventBuilder = selectContentAnalyticsEventBuilder2;
        }
        analyticsEventBuilderArr[1] = selectContentAnalyticsEventBuilder;
        return itemAnalyticsEventBuilder.IsEnabledMessageCompanion("name4", CollectionsKt.arrayListOf(analyticsEventBuilderArr));
    }

    public final void viewItemEventSample() {
        int i = 2 % 2;
        Analytics analytics = this.analytics;
        if (analytics == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i2 = IsEnabledMessage + 73;
            ColorUtils = i2 % 128;
            if (i2 % 2 == 0) {
                int i3 = 4 / 4;
            }
            analytics = null;
        }
        analytics.ArtificialStackFrames(new Function1() { // from class: br.com.xpinc.mobile.commons.analytics.v4.model.samples.AnalyticsSamples$$ExternalSyntheticLambda6
            private static int FlutterError = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i4 = 2 % 2;
                int i5 = IsEnabledMessageCompanion + 43;
                FlutterError = i5 % 128;
                if (i5 % 2 != 0) {
                    AnalyticsSamples.$r8$lambda$2uWzNoLJDDl2XJfIDp0I6mh0PFI(this.f$0, (ItemAnalyticsEventBuilder) obj);
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                AnalyticsEventBuilder analyticsEventBuilder$r8$lambda$2uWzNoLJDDl2XJfIDp0I6mh0PFI = AnalyticsSamples.$r8$lambda$2uWzNoLJDDl2XJfIDp0I6mh0PFI(this.f$0, (ItemAnalyticsEventBuilder) obj);
                int i6 = IsEnabledMessageCompanion + 75;
                FlutterError = i6 % 128;
                int i7 = i6 % 2;
                return analyticsEventBuilder$r8$lambda$2uWzNoLJDDl2XJfIDp0I6mh0PFI;
            }
        });
        int i4 = ColorUtils + 83;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    private static final AnalyticsEventBuilder viewItemEventSample$lambda$13(AnalyticsSamples analyticsSamples, ItemAnalyticsEventBuilder itemAnalyticsEventBuilder) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(analyticsSamples, "");
        Intrinsics.checkNotNullParameter(itemAnalyticsEventBuilder, "");
        itemAnalyticsEventBuilder.WakelockPlusApi("v2");
        itemAnalyticsEventBuilder.IsEnabledMessageCompanion("posicao_posicao_detalhada_acoes-bdrs-etfs");
        itemAnalyticsEventBuilder.ColorUtilsCompanion("posicao - posicao detalhada - acoes bdrs e etfs");
        ItemAnalyticsParamsWithIndexBuilder itemAnalyticsParamsWithIndexBuilder = new ItemAnalyticsParamsWithIndexBuilder();
        itemAnalyticsParamsWithIndexBuilder.ColorUtilsCompanion("000001234");
        itemAnalyticsParamsWithIndexBuilder.IsEnabledMessageCompanion("petr4f");
        itemAnalyticsParamsWithIndexBuilder.IsEnabledMessage("acoes-bdrs-e-etfs");
        itemAnalyticsParamsWithIndexBuilder.ColorUtils("petrobras-sa");
        itemAnalyticsParamsWithIndexBuilder.ColorUtilsCompanion(9.99d);
        itemAnalyticsParamsWithIndexBuilder.IsEnabledMessage(0L);
        itemAnalyticsParamsWithIndexBuilder.Messages_gKt("investir");
        itemAnalyticsEventBuilder.IsEnabledMessage(itemAnalyticsParamsWithIndexBuilder);
        itemAnalyticsEventBuilder.IsEnabledMessageCompanion("name1", "value1");
        itemAnalyticsEventBuilder.ColorUtilsCompanion("name2", 2L);
        itemAnalyticsEventBuilder.ColorUtilsCompanion("name3", 3.0d);
        AnalyticsEventBuilder[] analyticsEventBuilderArr = new AnalyticsEventBuilder[2];
        CustomAnalyticsEventBuilder customAnalyticsEventBuilder = analyticsSamples.customEventBuilder;
        SelectContentAnalyticsEventBuilder selectContentAnalyticsEventBuilder = null;
        if (customAnalyticsEventBuilder == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            customAnalyticsEventBuilder = null;
        }
        analyticsEventBuilderArr[0] = customAnalyticsEventBuilder;
        SelectContentAnalyticsEventBuilder selectContentAnalyticsEventBuilder2 = analyticsSamples.userInteractionEventBuilder;
        if (selectContentAnalyticsEventBuilder2 == null) {
            int i2 = ColorUtils + 15;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i4 = IsEnabledMessage + 3;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
        } else {
            selectContentAnalyticsEventBuilder = selectContentAnalyticsEventBuilder2;
        }
        analyticsEventBuilderArr[1] = selectContentAnalyticsEventBuilder;
        return itemAnalyticsEventBuilder.IsEnabledMessageCompanion("name4", CollectionsKt.arrayListOf(analyticsEventBuilderArr));
    }

    public final void addToCartEventSample() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 17;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        Analytics analytics = this.analytics;
        if (analytics == null) {
            int i5 = i2 + 47;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            analytics = null;
            Intrinsics.throwUninitializedPropertyAccessException("");
            if (i6 != 0) {
                int i7 = 52 / 0;
            }
        }
        analytics.IsEnabledMessage(new Function1() { // from class: br.com.xpinc.mobile.commons.analytics.v4.model.samples.AnalyticsSamples$$ExternalSyntheticLambda4
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i8 = 2 % 2;
                int i9 = ColorUtils + 25;
                IsEnabledMessage = i9 % 128;
                int i10 = i9 % 2;
                AnalyticsEventBuilder analyticsEventBuilderM456$r8$lambda$WpnHlsN_NJElvgVreZFqbZhpH8 = AnalyticsSamples.m456$r8$lambda$WpnHlsN_NJElvgVreZFqbZhpH8(this.f$0, (ProductCartAnalyticsEventBuilder) obj);
                int i11 = IsEnabledMessage + 111;
                ColorUtils = i11 % 128;
                if (i11 % 2 != 0) {
                    return analyticsEventBuilderM456$r8$lambda$WpnHlsN_NJElvgVreZFqbZhpH8;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        });
    }

    private static final AnalyticsEventBuilder addToCartEventSample$lambda$15(AnalyticsSamples analyticsSamples, ProductCartAnalyticsEventBuilder productCartAnalyticsEventBuilder) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(analyticsSamples, "");
        Intrinsics.checkNotNullParameter(productCartAnalyticsEventBuilder, "");
        productCartAnalyticsEventBuilder.WakelockPlusApi("v2");
        productCartAnalyticsEventBuilder.ColorUtilsCompanion("BRL");
        productCartAnalyticsEventBuilder.IsEnabledMessageCompanion(1.98d);
        ItemAnalyticsParamsWithQuantityBuilder itemAnalyticsParamsWithQuantityBuilder = new ItemAnalyticsParamsWithQuantityBuilder();
        itemAnalyticsParamsWithQuantityBuilder.ColorUtilsCompanion("000001234");
        itemAnalyticsParamsWithQuantityBuilder.IsEnabledMessageCompanion("petr4f");
        itemAnalyticsParamsWithQuantityBuilder.IsEnabledMessage("acoes-bdrs-e-etfs");
        itemAnalyticsParamsWithQuantityBuilder.ColorUtils("petrobras-sa");
        itemAnalyticsParamsWithQuantityBuilder.ColorUtilsCompanion(9.99d);
        itemAnalyticsParamsWithQuantityBuilder.FlutterError(1L);
        itemAnalyticsParamsWithQuantityBuilder.Messages_gKt("investir");
        itemAnalyticsParamsWithQuantityBuilder.IsEnabledMessage();
        productCartAnalyticsEventBuilder.FlutterError(itemAnalyticsParamsWithQuantityBuilder);
        productCartAnalyticsEventBuilder.IsEnabledMessageCompanion("name1", "value1");
        productCartAnalyticsEventBuilder.ColorUtilsCompanion("name2", 2L);
        productCartAnalyticsEventBuilder.ColorUtilsCompanion("name3", 3.0d);
        AnalyticsEventBuilder[] analyticsEventBuilderArr = new AnalyticsEventBuilder[2];
        CustomAnalyticsEventBuilder customAnalyticsEventBuilder = analyticsSamples.customEventBuilder;
        SelectContentAnalyticsEventBuilder selectContentAnalyticsEventBuilder = null;
        if (customAnalyticsEventBuilder == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            customAnalyticsEventBuilder = null;
        }
        analyticsEventBuilderArr[0] = customAnalyticsEventBuilder;
        SelectContentAnalyticsEventBuilder selectContentAnalyticsEventBuilder2 = analyticsSamples.userInteractionEventBuilder;
        if (selectContentAnalyticsEventBuilder2 == null) {
            int i2 = IsEnabledMessage + 57;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i4 = IsEnabledMessage + 39;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
        } else {
            selectContentAnalyticsEventBuilder = selectContentAnalyticsEventBuilder2;
        }
        analyticsEventBuilderArr[1] = selectContentAnalyticsEventBuilder;
        return productCartAnalyticsEventBuilder.IsEnabledMessageCompanion("name4", CollectionsKt.arrayListOf(analyticsEventBuilderArr));
    }

    public final void removeFromCartEventSample() {
        int i = 2 % 2;
        int i2 = ColorUtils + 65;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        Analytics analytics = this.analytics;
        if (analytics == null) {
            int i5 = i3 + 75;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            analytics = null;
        }
        analytics.Messages_gKt(new Function1() { // from class: br.com.xpinc.mobile.commons.analytics.v4.model.samples.AnalyticsSamples$$ExternalSyntheticLambda0
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i7 = 2 % 2;
                int i8 = ColorUtilsCompanion + 29;
                ColorUtils = i8 % 128;
                int i9 = i8 % 2;
                AnalyticsSamples analyticsSamples = this.f$0;
                ProductCartAnalyticsEventBuilder productCartAnalyticsEventBuilder = (ProductCartAnalyticsEventBuilder) obj;
                if (i9 != 0) {
                    return AnalyticsSamples.$r8$lambda$KXnOiR7i3P16WFmauXqUMsb1EO8(analyticsSamples, productCartAnalyticsEventBuilder);
                }
                AnalyticsEventBuilder analyticsEventBuilder$r8$lambda$KXnOiR7i3P16WFmauXqUMsb1EO8 = AnalyticsSamples.$r8$lambda$KXnOiR7i3P16WFmauXqUMsb1EO8(analyticsSamples, productCartAnalyticsEventBuilder);
                int i10 = 76 / 0;
                return analyticsEventBuilder$r8$lambda$KXnOiR7i3P16WFmauXqUMsb1EO8;
            }
        });
        int i7 = IsEnabledMessage + 19;
        ColorUtils = i7 % 128;
        int i8 = i7 % 2;
    }

    private static final AnalyticsEventBuilder removeFromCartEventSample$lambda$17(AnalyticsSamples analyticsSamples, ProductCartAnalyticsEventBuilder productCartAnalyticsEventBuilder) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(analyticsSamples, "");
        Intrinsics.checkNotNullParameter(productCartAnalyticsEventBuilder, "");
        productCartAnalyticsEventBuilder.WakelockPlusApi("v2");
        productCartAnalyticsEventBuilder.ColorUtilsCompanion("BRL");
        productCartAnalyticsEventBuilder.IsEnabledMessageCompanion(1.98d);
        ItemAnalyticsParamsWithQuantityBuilder itemAnalyticsParamsWithQuantityBuilder = new ItemAnalyticsParamsWithQuantityBuilder();
        itemAnalyticsParamsWithQuantityBuilder.ColorUtilsCompanion("000001234");
        itemAnalyticsParamsWithQuantityBuilder.IsEnabledMessageCompanion("petr4f");
        itemAnalyticsParamsWithQuantityBuilder.IsEnabledMessage("acoes-bdrs-e-etfs");
        itemAnalyticsParamsWithQuantityBuilder.ColorUtils("petrobras-sa");
        itemAnalyticsParamsWithQuantityBuilder.ColorUtilsCompanion(9.99d);
        itemAnalyticsParamsWithQuantityBuilder.FlutterError(1L);
        itemAnalyticsParamsWithQuantityBuilder.Messages_gKt("investir");
        itemAnalyticsParamsWithQuantityBuilder.IsEnabledMessage();
        productCartAnalyticsEventBuilder.FlutterError(itemAnalyticsParamsWithQuantityBuilder);
        productCartAnalyticsEventBuilder.IsEnabledMessageCompanion("name1", "value1");
        productCartAnalyticsEventBuilder.ColorUtilsCompanion("name2", 2L);
        productCartAnalyticsEventBuilder.ColorUtilsCompanion("name3", 3.0d);
        AnalyticsEventBuilder[] analyticsEventBuilderArr = new AnalyticsEventBuilder[2];
        CustomAnalyticsEventBuilder customAnalyticsEventBuilder = analyticsSamples.customEventBuilder;
        SelectContentAnalyticsEventBuilder selectContentAnalyticsEventBuilder = null;
        if (customAnalyticsEventBuilder == null) {
            int i2 = IsEnabledMessage + 3;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            customAnalyticsEventBuilder = null;
        }
        analyticsEventBuilderArr[0] = customAnalyticsEventBuilder;
        SelectContentAnalyticsEventBuilder selectContentAnalyticsEventBuilder2 = analyticsSamples.userInteractionEventBuilder;
        if (selectContentAnalyticsEventBuilder2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
        } else {
            selectContentAnalyticsEventBuilder = selectContentAnalyticsEventBuilder2;
        }
        analyticsEventBuilderArr[1] = selectContentAnalyticsEventBuilder;
        AnalyticsEventBuilder analyticsEventBuilderIsEnabledMessageCompanion = productCartAnalyticsEventBuilder.IsEnabledMessageCompanion("name4", CollectionsKt.arrayListOf(analyticsEventBuilderArr));
        int i4 = IsEnabledMessage + 31;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 1 / 0;
        }
        return analyticsEventBuilderIsEnabledMessageCompanion;
    }

    public final void beginCheckoutEventSample() {
        int i = 2 % 2;
        Analytics analytics = this.analytics;
        if (analytics == null) {
            int i2 = IsEnabledMessage + 31;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            if (i3 == 0) {
                int i4 = 90 / 0;
            }
            analytics = null;
        }
        analytics.FlutterError(new Function1() { // from class: br.com.xpinc.mobile.commons.analytics.v4.model.samples.AnalyticsSamples$$ExternalSyntheticLambda8
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i5 = 2 % 2;
                int i6 = ColorUtilsCompanion + 115;
                IsEnabledMessageCompanion = i6 % 128;
                int i7 = i6 % 2;
                AnalyticsEventBuilder analyticsEventBuilderM457$r8$lambda$jI5GucuIMs_stgYksu4zNTwSmA = AnalyticsSamples.m457$r8$lambda$jI5GucuIMs_stgYksu4zNTwSmA(this.f$0, (BeginCheckoutAnalyticsEventBuilder) obj);
                int i8 = IsEnabledMessageCompanion + 109;
                ColorUtilsCompanion = i8 % 128;
                int i9 = i8 % 2;
                return analyticsEventBuilderM457$r8$lambda$jI5GucuIMs_stgYksu4zNTwSmA;
            }
        });
        int i5 = ColorUtils + 115;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
    }

    private static final AnalyticsEventBuilder beginCheckoutEventSample$lambda$19(AnalyticsSamples analyticsSamples, BeginCheckoutAnalyticsEventBuilder beginCheckoutAnalyticsEventBuilder) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(analyticsSamples, "");
        Intrinsics.checkNotNullParameter(beginCheckoutAnalyticsEventBuilder, "");
        beginCheckoutAnalyticsEventBuilder.WakelockPlusApi("v2");
        beginCheckoutAnalyticsEventBuilder.ColorUtilsCompanion("BRL");
        beginCheckoutAnalyticsEventBuilder.IsEnabledMessageCompanion(1.98d);
        ItemAnalyticsParamsWithQuantityBuilder itemAnalyticsParamsWithQuantityBuilder = new ItemAnalyticsParamsWithQuantityBuilder();
        itemAnalyticsParamsWithQuantityBuilder.ColorUtilsCompanion("000001234");
        itemAnalyticsParamsWithQuantityBuilder.IsEnabledMessageCompanion("petr4f");
        itemAnalyticsParamsWithQuantityBuilder.IsEnabledMessage("acoes-bdrs-e-etfs");
        itemAnalyticsParamsWithQuantityBuilder.ColorUtils("petrobras-sa");
        itemAnalyticsParamsWithQuantityBuilder.ColorUtilsCompanion(9.99d);
        itemAnalyticsParamsWithQuantityBuilder.FlutterError(1L);
        itemAnalyticsParamsWithQuantityBuilder.Messages_gKt("investir");
        itemAnalyticsParamsWithQuantityBuilder.IsEnabledMessage();
        beginCheckoutAnalyticsEventBuilder.FlutterError(itemAnalyticsParamsWithQuantityBuilder);
        beginCheckoutAnalyticsEventBuilder.IsEnabledMessageCompanion("compre-1-leve-2");
        beginCheckoutAnalyticsEventBuilder.ColorUtilsCompanion();
        beginCheckoutAnalyticsEventBuilder.IsEnabledMessageCompanion("name1", "value1");
        beginCheckoutAnalyticsEventBuilder.ColorUtilsCompanion("name2", 2L);
        beginCheckoutAnalyticsEventBuilder.ColorUtilsCompanion("name3", 3.0d);
        AnalyticsEventBuilder[] analyticsEventBuilderArr = new AnalyticsEventBuilder[2];
        CustomAnalyticsEventBuilder customAnalyticsEventBuilder = analyticsSamples.customEventBuilder;
        SelectContentAnalyticsEventBuilder selectContentAnalyticsEventBuilder = null;
        if (customAnalyticsEventBuilder == null) {
            int i2 = IsEnabledMessage + 27;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            if (i3 == 0) {
                selectContentAnalyticsEventBuilder.hashCode();
                throw null;
            }
            int i4 = IsEnabledMessage + 109;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            customAnalyticsEventBuilder = null;
        }
        analyticsEventBuilderArr[0] = customAnalyticsEventBuilder;
        SelectContentAnalyticsEventBuilder selectContentAnalyticsEventBuilder2 = analyticsSamples.userInteractionEventBuilder;
        if (selectContentAnalyticsEventBuilder2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
        } else {
            selectContentAnalyticsEventBuilder = selectContentAnalyticsEventBuilder2;
        }
        analyticsEventBuilderArr[1] = selectContentAnalyticsEventBuilder;
        return beginCheckoutAnalyticsEventBuilder.IsEnabledMessageCompanion("name4", CollectionsKt.arrayListOf(analyticsEventBuilderArr));
    }

    public final void refundEventSample() {
        int i = 2 % 2;
        int i2 = ColorUtils + 73;
        IsEnabledMessage = i2 % 128;
        Analytics analytics = null;
        if (i2 % 2 != 0) {
            throw null;
        }
        Analytics analytics2 = this.analytics;
        if (analytics2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
        } else {
            analytics = analytics2;
        }
        analytics.WakelockPlusApi(new Function1() { // from class: br.com.xpinc.mobile.commons.analytics.v4.model.samples.AnalyticsSamples$$ExternalSyntheticLambda13
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i3 = 2 % 2;
                int i4 = ColorUtilsCompanion + 95;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
                AnalyticsEventBuilder analyticsEventBuilder$r8$lambda$rK2JxKOBfcmlPEbBLAif91gLFf4 = AnalyticsSamples.$r8$lambda$rK2JxKOBfcmlPEbBLAif91gLFf4(this.f$0, (OperationPerformedAnalyticsEventBuilder) obj);
                if (i5 != 0) {
                    int i6 = 98 / 0;
                }
                return analyticsEventBuilder$r8$lambda$rK2JxKOBfcmlPEbBLAif91gLFf4;
            }
        });
        int i3 = IsEnabledMessage + 71;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
    }

    private static final AnalyticsEventBuilder refundEventSample$lambda$21(AnalyticsSamples analyticsSamples, OperationPerformedAnalyticsEventBuilder operationPerformedAnalyticsEventBuilder) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(analyticsSamples, "");
        Intrinsics.checkNotNullParameter(operationPerformedAnalyticsEventBuilder, "");
        operationPerformedAnalyticsEventBuilder.WakelockPlusApi("v2");
        operationPerformedAnalyticsEventBuilder.ColorUtilsCompanion("BRL");
        operationPerformedAnalyticsEventBuilder.IsEnabledMessageCompanion(1.98d);
        operationPerformedAnalyticsEventBuilder.FlutterError("T12345");
        operationPerformedAnalyticsEventBuilder.ColorUtils("rico-web");
        ItemAnalyticsParamsWithQuantityBuilder itemAnalyticsParamsWithQuantityBuilder = new ItemAnalyticsParamsWithQuantityBuilder();
        itemAnalyticsParamsWithQuantityBuilder.ColorUtilsCompanion("000001234");
        itemAnalyticsParamsWithQuantityBuilder.IsEnabledMessageCompanion("petr4f");
        itemAnalyticsParamsWithQuantityBuilder.IsEnabledMessage("acoes-bdrs-e-etfs");
        itemAnalyticsParamsWithQuantityBuilder.ColorUtils("petrobras-sa");
        itemAnalyticsParamsWithQuantityBuilder.ColorUtilsCompanion(9.99d);
        itemAnalyticsParamsWithQuantityBuilder.FlutterError(1L);
        itemAnalyticsParamsWithQuantityBuilder.Messages_gKt("investir");
        itemAnalyticsParamsWithQuantityBuilder.IsEnabledMessage();
        operationPerformedAnalyticsEventBuilder.FlutterError(itemAnalyticsParamsWithQuantityBuilder);
        operationPerformedAnalyticsEventBuilder.IsEnabledMessageCompanion("compre-1-leve-2");
        operationPerformedAnalyticsEventBuilder.ColorUtilsCompanion();
        operationPerformedAnalyticsEventBuilder.IsEnabledMessageCompanion("name1", "value1");
        operationPerformedAnalyticsEventBuilder.ColorUtilsCompanion("name2", 2L);
        operationPerformedAnalyticsEventBuilder.ColorUtilsCompanion("name3", 3.0d);
        AnalyticsEventBuilder[] analyticsEventBuilderArr = new AnalyticsEventBuilder[2];
        CustomAnalyticsEventBuilder customAnalyticsEventBuilder = analyticsSamples.customEventBuilder;
        SelectContentAnalyticsEventBuilder selectContentAnalyticsEventBuilder = null;
        if (customAnalyticsEventBuilder == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            customAnalyticsEventBuilder = null;
        }
        analyticsEventBuilderArr[0] = customAnalyticsEventBuilder;
        SelectContentAnalyticsEventBuilder selectContentAnalyticsEventBuilder2 = analyticsSamples.userInteractionEventBuilder;
        if (selectContentAnalyticsEventBuilder2 == null) {
            int i2 = IsEnabledMessage + 121;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i4 = IsEnabledMessage + 53;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
        } else {
            selectContentAnalyticsEventBuilder = selectContentAnalyticsEventBuilder2;
        }
        analyticsEventBuilderArr[1] = selectContentAnalyticsEventBuilder;
        return operationPerformedAnalyticsEventBuilder.IsEnabledMessageCompanion("name4", CollectionsKt.arrayListOf(analyticsEventBuilderArr));
    }

    public final void purchaseEventSample() {
        int i = 2 % 2;
        Analytics analytics = this.analytics;
        if (analytics == null) {
            int i2 = IsEnabledMessage + 111;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            Object obj = null;
            Intrinsics.throwUninitializedPropertyAccessException("");
            if (i3 == 0) {
                obj.hashCode();
                throw null;
            }
            analytics = null;
        }
        analytics.ColorUtilsCompanion(new Function1() { // from class: br.com.xpinc.mobile.commons.analytics.v4.model.samples.AnalyticsSamples$$ExternalSyntheticLambda14
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                int i4 = 2 % 2;
                int i5 = ColorUtilsCompanion + 3;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
                AnalyticsEventBuilder analyticsEventBuilder$r8$lambda$hEjKCOI8EvEt6Gg1O0ifeOctUZ8 = AnalyticsSamples.$r8$lambda$hEjKCOI8EvEt6Gg1O0ifeOctUZ8(this.f$0, (OperationPerformedAnalyticsEventBuilder) obj2);
                int i7 = IsEnabledMessage + 101;
                ColorUtilsCompanion = i7 % 128;
                int i8 = i7 % 2;
                return analyticsEventBuilder$r8$lambda$hEjKCOI8EvEt6Gg1O0ifeOctUZ8;
            }
        });
        int i4 = IsEnabledMessage + 71;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
    }

    private static final AnalyticsEventBuilder purchaseEventSample$lambda$23(AnalyticsSamples analyticsSamples, OperationPerformedAnalyticsEventBuilder operationPerformedAnalyticsEventBuilder) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(analyticsSamples, "");
        Intrinsics.checkNotNullParameter(operationPerformedAnalyticsEventBuilder, "");
        operationPerformedAnalyticsEventBuilder.WakelockPlusApi("v2");
        operationPerformedAnalyticsEventBuilder.ColorUtilsCompanion("BRL");
        operationPerformedAnalyticsEventBuilder.IsEnabledMessageCompanion(1.98d);
        operationPerformedAnalyticsEventBuilder.FlutterError("T12345");
        operationPerformedAnalyticsEventBuilder.ColorUtils("rico-web");
        ItemAnalyticsParamsWithQuantityBuilder itemAnalyticsParamsWithQuantityBuilder = new ItemAnalyticsParamsWithQuantityBuilder();
        itemAnalyticsParamsWithQuantityBuilder.ColorUtilsCompanion("000001234");
        itemAnalyticsParamsWithQuantityBuilder.IsEnabledMessageCompanion("petr4f");
        itemAnalyticsParamsWithQuantityBuilder.IsEnabledMessage("acoes-bdrs-e-etfs");
        itemAnalyticsParamsWithQuantityBuilder.ColorUtils("petrobras-sa");
        itemAnalyticsParamsWithQuantityBuilder.ColorUtilsCompanion(9.99d);
        itemAnalyticsParamsWithQuantityBuilder.FlutterError(1L);
        itemAnalyticsParamsWithQuantityBuilder.Messages_gKt("investir");
        itemAnalyticsParamsWithQuantityBuilder.IsEnabledMessage();
        operationPerformedAnalyticsEventBuilder.FlutterError(itemAnalyticsParamsWithQuantityBuilder);
        operationPerformedAnalyticsEventBuilder.IsEnabledMessageCompanion("compre-1-leve-2");
        operationPerformedAnalyticsEventBuilder.ColorUtilsCompanion();
        operationPerformedAnalyticsEventBuilder.IsEnabledMessageCompanion("name1", "value1");
        operationPerformedAnalyticsEventBuilder.ColorUtilsCompanion("name2", 2L);
        operationPerformedAnalyticsEventBuilder.ColorUtilsCompanion("name3", 3.0d);
        AnalyticsEventBuilder[] analyticsEventBuilderArr = new AnalyticsEventBuilder[2];
        CustomAnalyticsEventBuilder customAnalyticsEventBuilder = analyticsSamples.customEventBuilder;
        SelectContentAnalyticsEventBuilder selectContentAnalyticsEventBuilder = null;
        if (customAnalyticsEventBuilder == null) {
            int i2 = ColorUtils + 61;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            if (i3 != 0) {
                int i4 = 75 / 0;
            }
            customAnalyticsEventBuilder = null;
        }
        analyticsEventBuilderArr[0] = customAnalyticsEventBuilder;
        SelectContentAnalyticsEventBuilder selectContentAnalyticsEventBuilder2 = analyticsSamples.userInteractionEventBuilder;
        if (selectContentAnalyticsEventBuilder2 == null) {
            int i5 = ColorUtils + 3;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
        } else {
            selectContentAnalyticsEventBuilder = selectContentAnalyticsEventBuilder2;
        }
        analyticsEventBuilderArr[1] = selectContentAnalyticsEventBuilder;
        AnalyticsEventBuilder analyticsEventBuilderIsEnabledMessageCompanion = operationPerformedAnalyticsEventBuilder.IsEnabledMessageCompanion("name4", CollectionsKt.arrayListOf(analyticsEventBuilderArr));
        int i7 = IsEnabledMessage + 93;
        ColorUtils = i7 % 128;
        int i8 = i7 % 2;
        return analyticsEventBuilderIsEnabledMessageCompanion;
    }

    public final void viewPromotionEventSample() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 23;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Analytics analytics = this.analytics;
        if (analytics == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i4 = IsEnabledMessage + 63;
            ColorUtils = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 2 % 4;
            }
            analytics = null;
        }
        analytics.WakelockPlusApiCodec(new Function1() { // from class: br.com.xpinc.mobile.commons.analytics.v4.model.samples.AnalyticsSamples$$ExternalSyntheticLambda3
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i6 = 2 % 2;
                int i7 = ColorUtils + 93;
                IsEnabledMessage = i7 % 128;
                int i8 = i7 % 2;
                AnalyticsEventBuilder analyticsEventBuilder$r8$lambda$VZuKWw22SBvwsDfG9mBuaepCSHY = AnalyticsSamples.$r8$lambda$VZuKWw22SBvwsDfG9mBuaepCSHY(this.f$0, (PromotionAnalyticsEventBuilder) obj);
                int i9 = ColorUtils + 103;
                IsEnabledMessage = i9 % 128;
                int i10 = i9 % 2;
                return analyticsEventBuilder$r8$lambda$VZuKWw22SBvwsDfG9mBuaepCSHY;
            }
        });
        int i6 = ColorUtils + 47;
        IsEnabledMessage = i6 % 128;
        if (i6 % 2 != 0) {
            throw null;
        }
    }

    private static final AnalyticsEventBuilder viewPromotionEventSample$lambda$25(AnalyticsSamples analyticsSamples, PromotionAnalyticsEventBuilder promotionAnalyticsEventBuilder) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(analyticsSamples, "");
        Intrinsics.checkNotNullParameter(promotionAnalyticsEventBuilder, "");
        promotionAnalyticsEventBuilder.WakelockPlusApi("v2");
        promotionAnalyticsEventBuilder.ColorUtils("web_rico_banner-home-logada_cdb-200-novos-usuarios");
        promotionAnalyticsEventBuilder.ColorUtilsCompanion("rico banner - cdb 200 para novos usuarios");
        promotionAnalyticsEventBuilder.FlutterError("rico_home-logada");
        promotionAnalyticsEventBuilder.IsEnabledMessage("hero-banner");
        ItemAnalyticsParamsBuilder itemAnalyticsParamsBuilder = new ItemAnalyticsParamsBuilder();
        itemAnalyticsParamsBuilder.ColorUtilsCompanion("000001234");
        itemAnalyticsParamsBuilder.IsEnabledMessageCompanion("petr4f");
        itemAnalyticsParamsBuilder.IsEnabledMessage("acoes-bdrs-e-etfs");
        itemAnalyticsParamsBuilder.ColorUtils("petrobras-sa");
        itemAnalyticsParamsBuilder.ColorUtilsCompanion(9.99d);
        itemAnalyticsParamsBuilder.Messages_gKt("investir");
        promotionAnalyticsEventBuilder.FlutterError(itemAnalyticsParamsBuilder);
        promotionAnalyticsEventBuilder.IsEnabledMessageCompanion("name1", "value1");
        promotionAnalyticsEventBuilder.ColorUtilsCompanion("name2", 2L);
        promotionAnalyticsEventBuilder.ColorUtilsCompanion("name3", 3.0d);
        AnalyticsEventBuilder[] analyticsEventBuilderArr = new AnalyticsEventBuilder[2];
        CustomAnalyticsEventBuilder customAnalyticsEventBuilder = analyticsSamples.customEventBuilder;
        SelectContentAnalyticsEventBuilder selectContentAnalyticsEventBuilder = null;
        if (customAnalyticsEventBuilder == null) {
            int i2 = IsEnabledMessage + 63;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            customAnalyticsEventBuilder = null;
        }
        analyticsEventBuilderArr[0] = customAnalyticsEventBuilder;
        SelectContentAnalyticsEventBuilder selectContentAnalyticsEventBuilder2 = analyticsSamples.userInteractionEventBuilder;
        if (selectContentAnalyticsEventBuilder2 == null) {
            int i4 = ColorUtils + 105;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            if (i5 != 0) {
                int i6 = 44 / 0;
            }
        } else {
            selectContentAnalyticsEventBuilder = selectContentAnalyticsEventBuilder2;
        }
        analyticsEventBuilderArr[1] = selectContentAnalyticsEventBuilder;
        return promotionAnalyticsEventBuilder.IsEnabledMessageCompanion("name4", CollectionsKt.arrayListOf(analyticsEventBuilderArr));
    }

    public final void selectPromotionEventSample() {
        int i = 2 % 2;
        Analytics analytics = this.analytics;
        if (analytics == null) {
            int i2 = ColorUtils + 67;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i4 = IsEnabledMessage + 59;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            analytics = null;
        }
        analytics.WakelockPlusApiCompanion(new Function1() { // from class: br.com.xpinc.mobile.commons.analytics.v4.model.samples.AnalyticsSamples$$ExternalSyntheticLambda7
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i6 = 2 % 2;
                int i7 = IsEnabledMessageCompanion + 105;
                IsEnabledMessage = i7 % 128;
                int i8 = i7 % 2;
                AnalyticsEventBuilder analyticsEventBuilder$r8$lambda$sm01uaEtgP6ffiWMofh3bgMzAEs = AnalyticsSamples.$r8$lambda$sm01uaEtgP6ffiWMofh3bgMzAEs(this.f$0, (PromotionAnalyticsEventBuilder) obj);
                int i9 = IsEnabledMessage + 55;
                IsEnabledMessageCompanion = i9 % 128;
                int i10 = i9 % 2;
                return analyticsEventBuilder$r8$lambda$sm01uaEtgP6ffiWMofh3bgMzAEs;
            }
        });
    }

    private static final AnalyticsEventBuilder selectPromotionEventSample$lambda$27(AnalyticsSamples analyticsSamples, PromotionAnalyticsEventBuilder promotionAnalyticsEventBuilder) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(analyticsSamples, "");
        Intrinsics.checkNotNullParameter(promotionAnalyticsEventBuilder, "");
        promotionAnalyticsEventBuilder.WakelockPlusApi("v2");
        promotionAnalyticsEventBuilder.ColorUtils("web_rico_banner-home-logada_cdb-200-novos-usuarios");
        promotionAnalyticsEventBuilder.ColorUtilsCompanion("rico banner - cdb 200 para novos usuarios");
        promotionAnalyticsEventBuilder.FlutterError("rico_home-logada");
        promotionAnalyticsEventBuilder.IsEnabledMessage("hero-banner");
        ItemAnalyticsParamsBuilder itemAnalyticsParamsBuilder = new ItemAnalyticsParamsBuilder();
        itemAnalyticsParamsBuilder.ColorUtilsCompanion("000001234");
        itemAnalyticsParamsBuilder.IsEnabledMessageCompanion("petr4f");
        itemAnalyticsParamsBuilder.IsEnabledMessage("acoes-bdrs-e-etfs");
        itemAnalyticsParamsBuilder.ColorUtils("petrobras-sa");
        itemAnalyticsParamsBuilder.ColorUtilsCompanion(9.99d);
        itemAnalyticsParamsBuilder.Messages_gKt("investir");
        promotionAnalyticsEventBuilder.FlutterError(itemAnalyticsParamsBuilder);
        promotionAnalyticsEventBuilder.IsEnabledMessageCompanion("name1", "value1");
        promotionAnalyticsEventBuilder.ColorUtilsCompanion("name2", 2L);
        promotionAnalyticsEventBuilder.ColorUtilsCompanion("name3", 3.0d);
        AnalyticsEventBuilder[] analyticsEventBuilderArr = new AnalyticsEventBuilder[2];
        CustomAnalyticsEventBuilder customAnalyticsEventBuilder = analyticsSamples.customEventBuilder;
        SelectContentAnalyticsEventBuilder selectContentAnalyticsEventBuilder = null;
        if (customAnalyticsEventBuilder == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i2 = IsEnabledMessage + 111;
            ColorUtils = i2 % 128;
            if (i2 % 2 == 0) {
                int i3 = 2 / 3;
            }
            customAnalyticsEventBuilder = null;
        }
        analyticsEventBuilderArr[0] = customAnalyticsEventBuilder;
        SelectContentAnalyticsEventBuilder selectContentAnalyticsEventBuilder2 = analyticsSamples.userInteractionEventBuilder;
        if (selectContentAnalyticsEventBuilder2 == null) {
            int i4 = ColorUtils + 83;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            if (i5 != 0) {
                int i6 = 95 / 0;
            }
            int i7 = ColorUtils + 93;
            IsEnabledMessage = i7 % 128;
            int i8 = i7 % 2;
        } else {
            selectContentAnalyticsEventBuilder = selectContentAnalyticsEventBuilder2;
        }
        analyticsEventBuilderArr[1] = selectContentAnalyticsEventBuilder;
        return promotionAnalyticsEventBuilder.IsEnabledMessageCompanion("name4", CollectionsKt.arrayListOf(analyticsEventBuilderArr));
    }

    public final void customEventSample() {
        int i = 2 % 2;
        Analytics analytics = this.analytics;
        if (analytics == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i2 = ColorUtils + 25;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            analytics = null;
        }
        analytics.IsEnabledMessage("logout", new Function1() { // from class: br.com.xpinc.mobile.commons.analytics.v4.model.samples.AnalyticsSamples$$ExternalSyntheticLambda16
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i4 = 2 % 2;
                int i5 = IsEnabledMessageCompanion + 109;
                ColorUtils = i5 % 128;
                Object obj2 = null;
                if (i5 % 2 != 0) {
                    AnalyticsSamples.$r8$lambda$Y8lR2xsGMsp622Dl0Gq8kIJDPyo(this.f$0, (CustomAnalyticsEventBuilder) obj);
                    obj2.hashCode();
                    throw null;
                }
                AnalyticsEventBuilder analyticsEventBuilder$r8$lambda$Y8lR2xsGMsp622Dl0Gq8kIJDPyo = AnalyticsSamples.$r8$lambda$Y8lR2xsGMsp622Dl0Gq8kIJDPyo(this.f$0, (CustomAnalyticsEventBuilder) obj);
                int i6 = ColorUtils + 119;
                IsEnabledMessageCompanion = i6 % 128;
                if (i6 % 2 != 0) {
                    return analyticsEventBuilder$r8$lambda$Y8lR2xsGMsp622Dl0Gq8kIJDPyo;
                }
                obj2.hashCode();
                throw null;
            }
        });
        int i4 = IsEnabledMessage + 3;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
    }

    private static final AnalyticsEventBuilder customEventSample$lambda$28(AnalyticsSamples analyticsSamples, CustomAnalyticsEventBuilder customAnalyticsEventBuilder) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(analyticsSamples, "");
        Intrinsics.checkNotNullParameter(customAnalyticsEventBuilder, "");
        customAnalyticsEventBuilder.WakelockPlusApi("v2");
        customAnalyticsEventBuilder.IsEnabledMessageCompanion("name1", "value1");
        customAnalyticsEventBuilder.ColorUtilsCompanion("name2", 2L);
        customAnalyticsEventBuilder.ColorUtilsCompanion("name3", 3.0d);
        AnalyticsEventBuilder[] analyticsEventBuilderArr = new AnalyticsEventBuilder[2];
        CustomAnalyticsEventBuilder customAnalyticsEventBuilder2 = analyticsSamples.customEventBuilder;
        if (customAnalyticsEventBuilder2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            customAnalyticsEventBuilder2 = null;
        }
        analyticsEventBuilderArr[0] = customAnalyticsEventBuilder2;
        SelectContentAnalyticsEventBuilder selectContentAnalyticsEventBuilder = analyticsSamples.userInteractionEventBuilder;
        if (selectContentAnalyticsEventBuilder == null) {
            int i2 = IsEnabledMessage + 23;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            selectContentAnalyticsEventBuilder = null;
        }
        analyticsEventBuilderArr[1] = selectContentAnalyticsEventBuilder;
        AnalyticsEventBuilder analyticsEventBuilderIsEnabledMessageCompanion = customAnalyticsEventBuilder.IsEnabledMessageCompanion("name4", CollectionsKt.arrayListOf(analyticsEventBuilderArr));
        int i4 = IsEnabledMessage + 41;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return analyticsEventBuilderIsEnabledMessageCompanion;
        }
        throw null;
    }

    public final void eventFromRemoteSample() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 57;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        Analytics analytics = this.analytics;
        if (analytics == null) {
            int i5 = i2 + 29;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            if (i6 != 0) {
                int i7 = 34 / 0;
            }
            int i8 = ColorUtils + 3;
            IsEnabledMessage = i8 % 128;
            int i9 = i8 % 2;
            analytics = null;
        }
        analytics.ColorUtilsCompanion("remote_config_name", FirebaseAnalytics.Param.ITEM_NAME, TuplesKt.to(Constants.KEY, "value"));
        int i10 = IsEnabledMessage + 27;
        ColorUtils = i10 % 128;
        if (i10 % 2 == 0) {
            int i11 = 90 / 0;
        }
    }

    public final void screenViewEventFromRemoteSample() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 93;
        int i3 = i2 % 128;
        ColorUtils = i3;
        Analytics analytics = null;
        if (i2 % 2 == 0) {
            throw null;
        }
        Analytics analytics2 = this.analytics;
        if (analytics2 == null) {
            int i4 = i3 + 27;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
        } else {
            analytics = analytics2;
        }
        analytics.ColorUtils("HomeActivity", FirebaseAnalytics.Param.ITEM_NAME, DynamicLink.Builder.KEY_SUFFIX);
    }

    public final void screenViewEventFromRemoteActivitySample() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 43;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Analytics analytics = this.analytics;
        Activity activity = null;
        if (analytics == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i4 = ColorUtils + 121;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            analytics = null;
        }
        Activity activity2 = this.activity;
        if (activity2 == null) {
            int i6 = ColorUtils + 67;
            IsEnabledMessage = i6 % 128;
            if (i6 % 2 != 0) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                int i7 = 52 / 0;
            } else {
                Intrinsics.throwUninitializedPropertyAccessException("");
            }
        } else {
            activity = activity2;
        }
        analytics.IsEnabledMessage(activity, FirebaseAnalytics.Param.ITEM_NAME, DynamicLink.Builder.KEY_SUFFIX);
    }

    public final void screenViewEventFromRemoteFragmentSample() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 25;
        ColorUtils = i3 % 128;
        Fragment fragment = null;
        if (i3 % 2 == 0) {
            fragment.hashCode();
            throw null;
        }
        Analytics analytics = this.analytics;
        if (analytics == null) {
            int i4 = i2 + 9;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            if (i5 == 0) {
                fragment.hashCode();
                throw null;
            }
            analytics = null;
        }
        Fragment fragment2 = this.fragment;
        if (fragment2 == null) {
            int i6 = IsEnabledMessage + 23;
            ColorUtils = i6 % 128;
            int i7 = i6 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
        } else {
            fragment = fragment2;
        }
        analytics.ColorUtils(fragment, FirebaseAnalytics.Param.ITEM_NAME, DynamicLink.Builder.KEY_SUFFIX);
        int i8 = ColorUtils + 123;
        IsEnabledMessage = i8 % 128;
        int i9 = i8 % 2;
    }

    /* JADX INFO: renamed from: $r8$lambda$w-lmtxoYEYoqAbGvKnhgRetWDxU, reason: not valid java name */
    public static /* synthetic */ AnalyticsEventBuilder m458$r8$lambda$wlmtxoYEYoqAbGvKnhgRetWDxU(AnalyticsSamples analyticsSamples, ItemAnalyticsEventBuilder itemAnalyticsEventBuilder) {
        int i = 2 % 2;
        int i2 = ColorUtils + 65;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        AnalyticsEventBuilder analyticsEventBuilderSelectItemEventSample$lambda$11 = selectItemEventSample$lambda$11(analyticsSamples, itemAnalyticsEventBuilder);
        int i4 = IsEnabledMessage + 107;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return analyticsEventBuilderSelectItemEventSample$lambda$11;
        }
        throw null;
    }

    public static /* synthetic */ AnalyticsEventBuilder $r8$lambda$sm01uaEtgP6ffiWMofh3bgMzAEs(AnalyticsSamples analyticsSamples, PromotionAnalyticsEventBuilder promotionAnalyticsEventBuilder) {
        int i = 2 % 2;
        int i2 = ColorUtils + 71;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        AnalyticsEventBuilder analyticsEventBuilderSelectPromotionEventSample$lambda$27 = selectPromotionEventSample$lambda$27(analyticsSamples, promotionAnalyticsEventBuilder);
        int i4 = ColorUtils + 67;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return analyticsEventBuilderSelectPromotionEventSample$lambda$27;
    }

    public static /* synthetic */ AnalyticsEventBuilder $r8$lambda$sAKimQdgs_ZRuwIKPaBdxcgL3Lc(AnalyticsSamples analyticsSamples, SelectContentAnalyticsEventBuilder selectContentAnalyticsEventBuilder) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 49;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        AnalyticsEventBuilder analyticsEventBuilderSelectContentEventSample$lambda$3 = selectContentEventSample$lambda$3(analyticsSamples, selectContentAnalyticsEventBuilder);
        int i4 = ColorUtils + 63;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return analyticsEventBuilderSelectContentEventSample$lambda$3;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ AnalyticsEventBuilder $r8$lambda$rK2JxKOBfcmlPEbBLAif91gLFf4(AnalyticsSamples analyticsSamples, OperationPerformedAnalyticsEventBuilder operationPerformedAnalyticsEventBuilder) {
        int i = 2 % 2;
        int i2 = ColorUtils + 51;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        AnalyticsEventBuilder analyticsEventBuilderRefundEventSample$lambda$21 = refundEventSample$lambda$21(analyticsSamples, operationPerformedAnalyticsEventBuilder);
        int i4 = IsEnabledMessage + 83;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 29 / 0;
        }
        return analyticsEventBuilderRefundEventSample$lambda$21;
    }

    /* JADX INFO: renamed from: $r8$lambda$jI5GucuIMs_stgYk-su4zNTwSmA, reason: not valid java name */
    public static /* synthetic */ AnalyticsEventBuilder m457$r8$lambda$jI5GucuIMs_stgYksu4zNTwSmA(AnalyticsSamples analyticsSamples, BeginCheckoutAnalyticsEventBuilder beginCheckoutAnalyticsEventBuilder) {
        int i = 2 % 2;
        int i2 = ColorUtils + 57;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        AnalyticsEventBuilder analyticsEventBuilderBeginCheckoutEventSample$lambda$19 = beginCheckoutEventSample$lambda$19(analyticsSamples, beginCheckoutAnalyticsEventBuilder);
        if (i3 != 0) {
            int i4 = 33 / 0;
        }
        return analyticsEventBuilderBeginCheckoutEventSample$lambda$19;
    }

    public static /* synthetic */ AnalyticsEventBuilder $r8$lambda$hZTgJLhcVIG_SymnBBejHWwSNtw(AnalyticsSamples analyticsSamples, ItemAnalyticsEventBuilder itemAnalyticsEventBuilder) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 87;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        AnalyticsEventBuilder analyticsEventBuilderViewItemListEventSample$lambda$9 = viewItemListEventSample$lambda$9(analyticsSamples, itemAnalyticsEventBuilder);
        int i4 = ColorUtils + 91;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return analyticsEventBuilderViewItemListEventSample$lambda$9;
    }

    public static /* synthetic */ AnalyticsEventBuilder $r8$lambda$hEjKCOI8EvEt6Gg1O0ifeOctUZ8(AnalyticsSamples analyticsSamples, OperationPerformedAnalyticsEventBuilder operationPerformedAnalyticsEventBuilder) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 83;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return purchaseEventSample$lambda$23(analyticsSamples, operationPerformedAnalyticsEventBuilder);
        }
        purchaseEventSample$lambda$23(analyticsSamples, operationPerformedAnalyticsEventBuilder);
        throw null;
    }

    public static /* synthetic */ AnalyticsEventBuilder $r8$lambda$Y8lR2xsGMsp622Dl0Gq8kIJDPyo(AnalyticsSamples analyticsSamples, CustomAnalyticsEventBuilder customAnalyticsEventBuilder) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 49;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        AnalyticsEventBuilder analyticsEventBuilderCustomEventSample$lambda$28 = customEventSample$lambda$28(analyticsSamples, customAnalyticsEventBuilder);
        int i4 = IsEnabledMessage + 69;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return analyticsEventBuilderCustomEventSample$lambda$28;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX INFO: renamed from: $r8$lambda$WpnHlsN_N-JElvgVreZFqbZhpH8, reason: not valid java name */
    public static /* synthetic */ AnalyticsEventBuilder m456$r8$lambda$WpnHlsN_NJElvgVreZFqbZhpH8(AnalyticsSamples analyticsSamples, ProductCartAnalyticsEventBuilder productCartAnalyticsEventBuilder) {
        int i = 2 % 2;
        int i2 = ColorUtils + 109;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        AnalyticsEventBuilder analyticsEventBuilderAddToCartEventSample$lambda$15 = addToCartEventSample$lambda$15(analyticsSamples, productCartAnalyticsEventBuilder);
        int i4 = ColorUtils + 71;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return analyticsEventBuilderAddToCartEventSample$lambda$15;
    }

    public static /* synthetic */ AnalyticsEventBuilder $r8$lambda$VZuKWw22SBvwsDfG9mBuaepCSHY(AnalyticsSamples analyticsSamples, PromotionAnalyticsEventBuilder promotionAnalyticsEventBuilder) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 9;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        AnalyticsEventBuilder analyticsEventBuilderViewPromotionEventSample$lambda$25 = viewPromotionEventSample$lambda$25(analyticsSamples, promotionAnalyticsEventBuilder);
        int i4 = ColorUtils + 13;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 99 / 0;
        }
        return analyticsEventBuilderViewPromotionEventSample$lambda$25;
    }

    /* JADX INFO: renamed from: $r8$lambda$U6kvs5TQ9St9HMlmeyzN-w0f6xo, reason: not valid java name */
    public static /* synthetic */ AnalyticsEventBuilder m455$r8$lambda$U6kvs5TQ9St9HMlmeyzNw0f6xo(AnalyticsSamples analyticsSamples, ScreenViewAnalyticsEventBuilder screenViewAnalyticsEventBuilder) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 21;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        AnalyticsEventBuilder analyticsEventBuilderScreenViewEventSampleFragment$lambda$1 = screenViewEventSampleFragment$lambda$1(analyticsSamples, screenViewAnalyticsEventBuilder);
        int i4 = IsEnabledMessage + 21;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return analyticsEventBuilderScreenViewEventSampleFragment$lambda$1;
    }

    public static /* synthetic */ AnalyticsEventBuilder $r8$lambda$TnuFmxsrTG2EjxptXSqmhCJ7xxA(AnalyticsSamples analyticsSamples, LoginAnalyticsEventBuilder loginAnalyticsEventBuilder) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 79;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return loginEventSample$lambda$4(analyticsSamples, loginAnalyticsEventBuilder);
        }
        loginEventSample$lambda$4(analyticsSamples, loginAnalyticsEventBuilder);
        throw null;
    }

    public static /* synthetic */ AnalyticsEventBuilder $r8$lambda$OGWQU6flnKpDn0bpGjap8evGMwM(AnalyticsSamples analyticsSamples, ErrorAnalyticsEventBuilder errorAnalyticsEventBuilder) {
        int i = 2 % 2;
        int i2 = ColorUtils + 1;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        AnalyticsEventBuilder analyticsEventBuilderErrorEventSample$lambda$5 = errorEventSample$lambda$5(analyticsSamples, errorAnalyticsEventBuilder);
        int i4 = IsEnabledMessage + 119;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return analyticsEventBuilderErrorEventSample$lambda$5;
    }

    public static /* synthetic */ AnalyticsEventBuilder $r8$lambda$LD0feiyK0hu7PV7uI0hq84C4UEc(AnalyticsSamples analyticsSamples, ScreenViewAnalyticsEventBuilder screenViewAnalyticsEventBuilder) {
        int i = 2 % 2;
        int i2 = ColorUtils + 109;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            screenViewEventSampleActivity$lambda$2(analyticsSamples, screenViewAnalyticsEventBuilder);
            throw null;
        }
        AnalyticsEventBuilder analyticsEventBuilderScreenViewEventSampleActivity$lambda$2 = screenViewEventSampleActivity$lambda$2(analyticsSamples, screenViewAnalyticsEventBuilder);
        int i3 = IsEnabledMessage + 21;
        ColorUtils = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 5 / 0;
        }
        return analyticsEventBuilderScreenViewEventSampleActivity$lambda$2;
    }

    public static /* synthetic */ AnalyticsEventBuilder $r8$lambda$KXnOiR7i3P16WFmauXqUMsb1EO8(AnalyticsSamples analyticsSamples, ProductCartAnalyticsEventBuilder productCartAnalyticsEventBuilder) {
        int i = 2 % 2;
        int i2 = ColorUtils + 101;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        AnalyticsEventBuilder analyticsEventBuilderRemoveFromCartEventSample$lambda$17 = removeFromCartEventSample$lambda$17(analyticsSamples, productCartAnalyticsEventBuilder);
        int i4 = ColorUtils + 31;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return analyticsEventBuilderRemoveFromCartEventSample$lambda$17;
    }

    public static /* synthetic */ AnalyticsEventBuilder $r8$lambda$GEM42lNhnEB4mS_RfGG5_GgDYQ8(AnalyticsSamples analyticsSamples, ScreenViewAnalyticsEventBuilder screenViewAnalyticsEventBuilder) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 57;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        AnalyticsEventBuilder analyticsEventBuilderScreenViewEventSample$lambda$0 = screenViewEventSample$lambda$0(analyticsSamples, screenViewAnalyticsEventBuilder);
        int i4 = IsEnabledMessage + 33;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return analyticsEventBuilderScreenViewEventSample$lambda$0;
        }
        throw null;
    }

    public static /* synthetic */ AnalyticsEventBuilder $r8$lambda$2uWzNoLJDDl2XJfIDp0I6mh0PFI(AnalyticsSamples analyticsSamples, ItemAnalyticsEventBuilder itemAnalyticsEventBuilder) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 13;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        AnalyticsEventBuilder analyticsEventBuilderViewItemEventSample$lambda$13 = viewItemEventSample$lambda$13(analyticsSamples, itemAnalyticsEventBuilder);
        if (i3 == 0) {
            int i4 = 17 / 0;
        }
        return analyticsEventBuilderViewItemEventSample$lambda$13;
    }
}

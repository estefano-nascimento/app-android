package br.com.xpinc.stock.management.position.positiontab.domain;

import br.com.xp.signature.screen.presentation.ElectronicSignaturePresenter$$ExternalSyntheticLambda7;
import br.com.xpinc.brands.repository.XpIncBrandsRepository;
import br.com.xpinc.mobile.commons.analytics.v4.Analytics;
import br.com.xpinc.mobile.commons.analytics.v4.builders.CustomAnalyticsEventBuilder;
import br.com.xpinc.mobile.commons.analytics.v4.builders.SelectContentAnalyticsEventBuilder;
import br.com.xpinc.mobile.commons.analytics.v4.builders.base.AnalyticsEventBuilder;
import br.com.xpinc.stock.commons.extensions.KotlinExtensionsKt;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.Arrays;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt;
import org.bouncycastle.jcajce.provider.asymmetric.rsa.DigestSignatureSpi;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\f\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J+\u0010\u000b\u001a\u00020\n2\b\u0010\u0003\u001a\u0004\u0018\u00010\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ#\u0010\r\u001a\u00020\n2\b\u0010\u0003\u001a\u0004\u0018\u00010\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\r\u0010\u000fJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\u0010J\u0017\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0011\u0010\u0010R\u0014\u0010\r\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0012R\u0014\u0010\u0015\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014"}, d2 = {"Lbr/com/xpinc/stock/management/position/positiontab/domain/StockPositionAnalyticsImpl;", "Lbr/com/xpinc/stock/management/position/positiontab/domain/StockPositionAnalytics;", "Lbr/com/xpinc/mobile/commons/analytics/v4/Analytics;", "p0", "Lbr/com/xpinc/brands/repository/XpIncBrandsRepository;", "p1", "<init>", "(Lbr/com/xpinc/mobile/commons/analytics/v4/Analytics;Lbr/com/xpinc/brands/repository/XpIncBrandsRepository;)V", "", "p2", "", "ColorUtilsCompanion", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "FlutterError", "()V", "(Ljava/lang/String;Ljava/lang/String;)V", "(Ljava/lang/String;)V", "ColorUtils", "Lbr/com/xpinc/mobile/commons/analytics/v4/Analytics;", "IsEnabledMessageCompanion", "Lbr/com/xpinc/brands/repository/XpIncBrandsRepository;", "IsEnabledMessage", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class StockPositionAnalyticsImpl implements StockPositionAnalytics {
    private static int ColorUtils = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private static int ToggleMessage = 1;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final Analytics FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final XpIncBrandsRepository IsEnabledMessage;

    public static /* synthetic */ Object ColorUtilsCompanion(int i, int i2, int i3, int i4, int i5, Object[] objArr, int i6) {
        int i7 = i | i4 | i6;
        int i8 = (~((~i6) | i4)) | i;
        int i9 = ~((~i) | i4);
        int i10 = i + i4 + i3 + (1132004924 * i5) + ((-2047965933) * i2);
        int i11 = i10 * i10;
        int i12 = ((1650805025 * i) - 289800192) + ((-1513965855) * i4) + ((-565098208) * i7) + (i8 * 565098208) + (565098208 * i9) + ((-2079064064) * i3) + (1823473664 * i5) + (830210048 * i2) + ((-1143341056) * i11);
        int i13 = ((i * (-767560105)) - 1188649921) + (i4 * (-767559017)) + (i7 * (-544)) + (i8 * 544) + (i9 * 544) + (i3 * (-767559561)) + (i5 * 1544553956) + (i2 * (-1468578859)) + (i11 * (-2108293120));
        int i14 = i12 + (i13 * i13 * (-2075787264));
        if (i14 == 1) {
            return IsEnabledMessageCompanion(objArr);
        }
        if (i14 == 2) {
            return ColorUtilsCompanion(objArr);
        }
        StockPositionAnalyticsImpl stockPositionAnalyticsImpl = (StockPositionAnalyticsImpl) objArr[0];
        String str = (String) objArr[1];
        CustomAnalyticsEventBuilder customAnalyticsEventBuilder = (CustomAnalyticsEventBuilder) objArr[2];
        int i15 = 2 % 2;
        Intrinsics.checkNotNullParameter(stockPositionAnalyticsImpl, "");
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(customAnalyticsEventBuilder, "");
        String strColorUtils = stockPositionAnalyticsImpl.IsEnabledMessage.ColorUtils();
        StringBuilder sb = new StringBuilder();
        sb.append(strColorUtils);
        sb.append(" - app - lg - posicoes");
        customAnalyticsEventBuilder.IsEnabledMessageCompanion(FirebaseAnalytics.Param.SCREEN_NAME, sb.toString());
        customAnalyticsEventBuilder.IsEnabledMessageCompanion(FirebaseAnalytics.Param.SCREEN_CLASS, "StockPositionFragment");
        customAnalyticsEventBuilder.WakelockPlusApi("v2");
        AnalyticsEventBuilder analyticsEventBuilderIsEnabledMessageCompanion = customAnalyticsEventBuilder.IsEnabledMessageCompanion("Bolsa_Posicoes", str);
        int i16 = ColorUtils + 17;
        IsEnabledMessage = i16 % 128;
        int i17 = i16 % 2;
        return analyticsEventBuilderIsEnabledMessageCompanion;
    }

    @Inject
    public StockPositionAnalyticsImpl(Analytics analytics, XpIncBrandsRepository xpIncBrandsRepository) {
        Intrinsics.checkNotNullParameter(analytics, "");
        Intrinsics.checkNotNullParameter(xpIncBrandsRepository, "");
        this.FlutterError = analytics;
        this.IsEnabledMessage = xpIncBrandsRepository;
    }

    @Override // br.com.xpinc.stock.management.position.positiontab.domain.StockPositionAnalytics
    public final void ColorUtilsCompanion(final String p0, final String p1, final String p2) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p2, "");
        this.FlutterError.IsEnabledMessage(FirebaseAnalytics.Event.SCREEN_VIEW, new Function1() { // from class: br.com.xpinc.stock.management.position.positiontab.domain.StockPositionAnalyticsImpl$$ExternalSyntheticLambda2
            private static int IsEnabledMessageCompanion = 0;
            private static int WakelockPlusApi = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 125;
                WakelockPlusApi = i3 % 128;
                int i4 = i3 % 2;
                AnalyticsEventBuilder analyticsEventBuilder = (AnalyticsEventBuilder) StockPositionAnalyticsImpl.ColorUtilsCompanion(617270917, DigestSignatureSpi.SHA512_256.ColorUtils(), DigestSignatureSpi.SHA512_256.ColorUtils(), -617270916, DigestSignatureSpi.SHA512_256.ColorUtils(), new Object[]{this.ColorUtilsCompanion, p1, p0, p2, (CustomAnalyticsEventBuilder) obj}, DigestSignatureSpi.SHA512_256.ColorUtils());
                int i5 = IsEnabledMessageCompanion + 35;
                WakelockPlusApi = i5 % 128;
                if (i5 % 2 != 0) {
                    return analyticsEventBuilder;
                }
                throw null;
            }
        });
        int i2 = ColorUtils + 99;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final AnalyticsEventBuilder ColorUtils(StockPositionAnalyticsImpl stockPositionAnalyticsImpl, String str, String str2, String str3, CustomAnalyticsEventBuilder customAnalyticsEventBuilder) {
        String strReplace;
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(stockPositionAnalyticsImpl, "");
        Intrinsics.checkNotNullParameter(str3, "");
        Intrinsics.checkNotNullParameter(customAnalyticsEventBuilder, "");
        String strColorUtils = stockPositionAnalyticsImpl.IsEnabledMessage.ColorUtils();
        StringBuilder sb = new StringBuilder();
        sb.append(strColorUtils);
        sb.append(" - app - lg - posicoes");
        customAnalyticsEventBuilder.IsEnabledMessageCompanion(FirebaseAnalytics.Param.SCREEN_NAME, sb.toString());
        customAnalyticsEventBuilder.IsEnabledMessageCompanion(FirebaseAnalytics.Param.SCREEN_CLASS, "StockPositionFragment");
        customAnalyticsEventBuilder.WakelockPlusApi("v2");
        if (str != null) {
            int i2 = IsEnabledMessage + 95;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            strReplace = StringsKt.replace(str, "á", "a", true);
            int i4 = IsEnabledMessage + 53;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
        } else {
            strReplace = null;
        }
        String str4 = strReplace;
        if (str4 != null && str4.length() != 0) {
            customAnalyticsEventBuilder.IsEnabledMessageCompanion("view_options", strReplace);
        }
        if (str2 != null) {
            int i6 = IsEnabledMessage + 67;
            ColorUtils = i6 % 128;
            int i7 = i6 % 2;
            customAnalyticsEventBuilder.IsEnabledMessageCompanion("Bolsa_Posicoes", str2);
        }
        return customAnalyticsEventBuilder.IsEnabledMessageCompanion("posicao_usuario", str3);
    }

    @Override // br.com.xpinc.stock.management.position.positiontab.domain.StockPositionAnalytics
    public final void FlutterError() {
        int i = 2 % 2;
        this.FlutterError.IsEnabledMessage(FirebaseAnalytics.Event.SCREEN_VIEW, new Function1() { // from class: br.com.xpinc.stock.management.position.positiontab.domain.StockPositionAnalyticsImpl$$ExternalSyntheticLambda3
            private static int ColorUtilsCompanion = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 91;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                AnalyticsEventBuilder analyticsEventBuilderColorUtils = StockPositionAnalyticsImpl.ColorUtils(this.IsEnabledMessage, (CustomAnalyticsEventBuilder) obj);
                int i5 = ColorUtilsCompanion + 91;
                FlutterError = i5 % 128;
                if (i5 % 2 != 0) {
                    return analyticsEventBuilderColorUtils;
                }
                throw null;
            }
        });
        int i2 = ColorUtils + 119;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final AnalyticsEventBuilder IsEnabledMessage(StockPositionAnalyticsImpl stockPositionAnalyticsImpl, CustomAnalyticsEventBuilder customAnalyticsEventBuilder) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(stockPositionAnalyticsImpl, "");
        Intrinsics.checkNotNullParameter(customAnalyticsEventBuilder, "");
        String strColorUtils = stockPositionAnalyticsImpl.IsEnabledMessage.ColorUtils();
        StringBuilder sb = new StringBuilder();
        sb.append(strColorUtils);
        sb.append(" - app - lg - posicoes");
        customAnalyticsEventBuilder.IsEnabledMessageCompanion(FirebaseAnalytics.Param.SCREEN_NAME, sb.toString());
        customAnalyticsEventBuilder.IsEnabledMessageCompanion(FirebaseAnalytics.Param.SCREEN_CLASS, "StockPositionFragment");
        customAnalyticsEventBuilder.WakelockPlusApi("v2");
        AnalyticsEventBuilder analyticsEventBuilderIsEnabledMessageCompanion = customAnalyticsEventBuilder.IsEnabledMessageCompanion("Bolsa_Posicoes", "Menu Visualizacoes Posicoes");
        int i2 = ColorUtils + 75;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return analyticsEventBuilderIsEnabledMessageCompanion;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // br.com.xpinc.stock.management.position.positiontab.domain.StockPositionAnalytics
    public final void FlutterError(String p0, String p1) {
        String strReplace;
        int i = 2 % 2;
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        if (p1 != null) {
            int i2 = ColorUtils + 65;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            strReplace = StringsKt.replace(p1, "á", "a", true);
        } else {
            strReplace = null;
        }
        if (p0 != null) {
            Object[] objArr = {strReplace};
            T string = p0;
            if (((Boolean) KotlinExtensionsKt.ColorUtils(-391017433, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), 391017434, objArr, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion())).booleanValue()) {
                StringBuilder sb = new StringBuilder();
                sb.append(p0);
                sb.append(" ");
                sb.append(strReplace);
                string = sb.toString();
            }
            objectRef.element = string;
            int i4 = ColorUtils + 1;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 4 % 2;
            }
        }
        this.FlutterError.IsEnabledMessage(FirebaseAnalytics.Event.SELECT_CONTENT, new Function1() { // from class: br.com.xpinc.stock.management.position.positiontab.domain.StockPositionAnalyticsImpl$$ExternalSyntheticLambda0
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i6 = 2 % 2;
                int i7 = ColorUtilsCompanion + 101;
                IsEnabledMessage = i7 % 128;
                int i8 = i7 % 2;
                Ref.ObjectRef objectRef2 = objectRef;
                CustomAnalyticsEventBuilder customAnalyticsEventBuilder = (CustomAnalyticsEventBuilder) obj;
                if (i8 != 0) {
                    return StockPositionAnalyticsImpl.IsEnabledMessage(objectRef2, customAnalyticsEventBuilder);
                }
                StockPositionAnalyticsImpl.IsEnabledMessage(objectRef2, customAnalyticsEventBuilder);
                throw null;
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static final AnalyticsEventBuilder FlutterError(Ref.ObjectRef objectRef, CustomAnalyticsEventBuilder customAnalyticsEventBuilder) {
        int i = 2 % 2;
        int i2 = ColorUtils + 29;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        String str = "";
        Intrinsics.checkNotNullParameter(objectRef, "");
        Intrinsics.checkNotNullParameter(customAnalyticsEventBuilder, "");
        customAnalyticsEventBuilder.IsEnabledMessageCompanion(FirebaseAnalytics.Param.CONTENT_TYPE, SelectContentAnalyticsEventBuilder.ContentType.IsEnabledMessageCompanion.IsEnabledMessageCompanion());
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        Object[] objArr = new Object[1];
        String str2 = (String) objectRef.element;
        if (str2 == null) {
            str2 = "";
        }
        objArr[0] = str2;
        String str3 = String.format("app_renda-variavel-_click_%1$s", Arrays.copyOf(objArr, 1));
        Intrinsics.checkNotNullExpressionValue(str3, "");
        customAnalyticsEventBuilder.IsEnabledMessageCompanion(FirebaseAnalytics.Param.ITEM_ID, str3);
        String str4 = (String) objectRef.element;
        if (str4 == null) {
            int i4 = ColorUtils + 81;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 == 0) {
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        } else {
            str = str4;
        }
        customAnalyticsEventBuilder.IsEnabledMessageCompanion("item_label", str);
        customAnalyticsEventBuilder.WakelockPlusApi("v2");
        String str5 = (String) objectRef.element;
        if (str5 != null) {
            customAnalyticsEventBuilder.IsEnabledMessageCompanion("editar_visualizacao", str5);
        }
        return customAnalyticsEventBuilder.IsEnabledMessageCompanion("Bolsa_Posicoes", "Menu Visualizacoes Posicoes");
    }

    @Override // br.com.xpinc.stock.management.position.positiontab.domain.StockPositionAnalytics
    public final void ColorUtilsCompanion(final String p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        this.FlutterError.IsEnabledMessage(FirebaseAnalytics.Event.SCREEN_VIEW, new Function1() { // from class: br.com.xpinc.stock.management.position.positiontab.domain.StockPositionAnalyticsImpl$$ExternalSyntheticLambda1
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 113;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                AnalyticsEventBuilder analyticsEventBuilderColorUtilsCompanion = StockPositionAnalyticsImpl.ColorUtilsCompanion(this.IsEnabledMessage, p0, (CustomAnalyticsEventBuilder) obj);
                int i5 = IsEnabledMessageCompanion + 109;
                ColorUtils = i5 % 128;
                if (i5 % 2 == 0) {
                    return analyticsEventBuilderColorUtilsCompanion;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        });
        int i2 = ColorUtils + 41;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        StockPositionAnalyticsImpl stockPositionAnalyticsImpl = (StockPositionAnalyticsImpl) objArr[0];
        final String str = (String) objArr[1];
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        stockPositionAnalyticsImpl.FlutterError.IsEnabledMessage(FirebaseAnalytics.Event.SELECT_CONTENT, new Function1() { // from class: br.com.xpinc.stock.management.position.positiontab.domain.StockPositionAnalyticsImpl$$ExternalSyntheticLambda4
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 117;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                AnalyticsEventBuilder analyticsEventBuilderIsEnabledMessage = StockPositionAnalyticsImpl.IsEnabledMessage(str, (CustomAnalyticsEventBuilder) obj);
                if (i4 == 0) {
                    int i5 = 52 / 0;
                }
                return analyticsEventBuilderIsEnabledMessage;
            }
        });
        int i2 = IsEnabledMessage + 43;
        ColorUtils = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            return null;
        }
        obj.hashCode();
        throw null;
    }

    private static final AnalyticsEventBuilder ColorUtilsCompanion(String str, CustomAnalyticsEventBuilder customAnalyticsEventBuilder) {
        int i = 2 % 2;
        int i2 = ColorUtils + 35;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(customAnalyticsEventBuilder, "");
        customAnalyticsEventBuilder.IsEnabledMessageCompanion(FirebaseAnalytics.Param.CONTENT_TYPE, SelectContentAnalyticsEventBuilder.ContentType.IsEnabledMessageCompanion.IsEnabledMessageCompanion());
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str2 = String.format("app_renda-variavel-_click_%1$s", Arrays.copyOf(new Object[]{str}, 1));
        Intrinsics.checkNotNullExpressionValue(str2, "");
        customAnalyticsEventBuilder.IsEnabledMessageCompanion(FirebaseAnalytics.Param.ITEM_ID, str2);
        customAnalyticsEventBuilder.IsEnabledMessageCompanion("item_label", str);
        customAnalyticsEventBuilder.WakelockPlusApi("v2");
        customAnalyticsEventBuilder.IsEnabledMessageCompanion("screen", "Bolsa_Posicoes");
        AnalyticsEventBuilder analyticsEventBuilderIsEnabledMessageCompanion = customAnalyticsEventBuilder.IsEnabledMessageCompanion("refresh", str);
        int i4 = ColorUtils + 63;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 83 / 0;
        }
        return analyticsEventBuilderIsEnabledMessageCompanion;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/management/position/positiontab/domain/StockPositionAnalyticsImpl$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        StockPositionAnalyticsImpl stockPositionAnalyticsImpl = (StockPositionAnalyticsImpl) objArr[0];
        String str = (String) objArr[1];
        String str2 = (String) objArr[2];
        String str3 = (String) objArr[3];
        CustomAnalyticsEventBuilder customAnalyticsEventBuilder = (CustomAnalyticsEventBuilder) objArr[4];
        int i = 2 % 2;
        int i2 = ColorUtils + 17;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        AnalyticsEventBuilder analyticsEventBuilderColorUtils = ColorUtils(stockPositionAnalyticsImpl, str, str2, str3, customAnalyticsEventBuilder);
        int i4 = IsEnabledMessage + 53;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return analyticsEventBuilderColorUtils;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.stock.management.position.positiontab.domain.StockPositionAnalytics
    public final void ColorUtils(String p0) {
        int iColorUtils = DigestSignatureSpi.SHA512_256.ColorUtils();
        ColorUtilsCompanion(-405402037, DigestSignatureSpi.SHA512_256.ColorUtils(), DigestSignatureSpi.SHA512_256.ColorUtils(), 405402039, DigestSignatureSpi.SHA512_256.ColorUtils(), new Object[]{this, p0}, iColorUtils);
    }

    private static final AnalyticsEventBuilder ColorUtils(StockPositionAnalyticsImpl stockPositionAnalyticsImpl, String str, CustomAnalyticsEventBuilder customAnalyticsEventBuilder) {
        return (AnalyticsEventBuilder) ColorUtilsCompanion(730320063, DigestSignatureSpi.SHA512_256.ColorUtils(), DigestSignatureSpi.SHA512_256.ColorUtils(), -730320063, DigestSignatureSpi.SHA512_256.ColorUtils(), new Object[]{stockPositionAnalyticsImpl, str, customAnalyticsEventBuilder}, DigestSignatureSpi.SHA512_256.ColorUtils());
    }

    static {
        int i = ToggleMessage + 43;
        FlutterError = i % 128;
        int i2 = i % 2;
    }

    public static /* synthetic */ AnalyticsEventBuilder IsEnabledMessage(String str, CustomAnalyticsEventBuilder customAnalyticsEventBuilder) {
        int i = 2 % 2;
        int i2 = ColorUtils + 31;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        AnalyticsEventBuilder analyticsEventBuilderColorUtilsCompanion = ColorUtilsCompanion(str, customAnalyticsEventBuilder);
        if (i3 == 0) {
            int i4 = 91 / 0;
        }
        int i5 = IsEnabledMessage + 81;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return analyticsEventBuilderColorUtilsCompanion;
    }

    public static /* synthetic */ AnalyticsEventBuilder IsEnabledMessage(Ref.ObjectRef objectRef, CustomAnalyticsEventBuilder customAnalyticsEventBuilder) {
        int i = 2 % 2;
        int i2 = ColorUtils + 11;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        AnalyticsEventBuilder analyticsEventBuilderFlutterError = FlutterError(objectRef, customAnalyticsEventBuilder);
        int i4 = IsEnabledMessage + 105;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return analyticsEventBuilderFlutterError;
        }
        throw null;
    }

    public static /* synthetic */ AnalyticsEventBuilder ColorUtilsCompanion(StockPositionAnalyticsImpl stockPositionAnalyticsImpl, String str, CustomAnalyticsEventBuilder customAnalyticsEventBuilder) {
        AnalyticsEventBuilder analyticsEventBuilder;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 9;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            int iColorUtils = DigestSignatureSpi.SHA512_256.ColorUtils();
            analyticsEventBuilder = (AnalyticsEventBuilder) ColorUtilsCompanion(730320063, DigestSignatureSpi.SHA512_256.ColorUtils(), DigestSignatureSpi.SHA512_256.ColorUtils(), -730320063, DigestSignatureSpi.SHA512_256.ColorUtils(), new Object[]{stockPositionAnalyticsImpl, str, customAnalyticsEventBuilder}, iColorUtils);
            int i3 = 67 / 0;
        } else {
            int iColorUtils2 = DigestSignatureSpi.SHA512_256.ColorUtils();
            analyticsEventBuilder = (AnalyticsEventBuilder) ColorUtilsCompanion(730320063, DigestSignatureSpi.SHA512_256.ColorUtils(), DigestSignatureSpi.SHA512_256.ColorUtils(), -730320063, DigestSignatureSpi.SHA512_256.ColorUtils(), new Object[]{stockPositionAnalyticsImpl, str, customAnalyticsEventBuilder}, iColorUtils2);
        }
        int i4 = ColorUtils + 1;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return analyticsEventBuilder;
    }

    public static /* synthetic */ AnalyticsEventBuilder IsEnabledMessage(StockPositionAnalyticsImpl stockPositionAnalyticsImpl, String str, String str2, String str3, CustomAnalyticsEventBuilder customAnalyticsEventBuilder) {
        return (AnalyticsEventBuilder) ColorUtilsCompanion(617270917, DigestSignatureSpi.SHA512_256.ColorUtils(), DigestSignatureSpi.SHA512_256.ColorUtils(), -617270916, DigestSignatureSpi.SHA512_256.ColorUtils(), new Object[]{stockPositionAnalyticsImpl, str, str2, str3, customAnalyticsEventBuilder}, DigestSignatureSpi.SHA512_256.ColorUtils());
    }

    public static /* synthetic */ AnalyticsEventBuilder ColorUtils(StockPositionAnalyticsImpl stockPositionAnalyticsImpl, CustomAnalyticsEventBuilder customAnalyticsEventBuilder) {
        int i = 2 % 2;
        int i2 = ColorUtils + 95;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        AnalyticsEventBuilder analyticsEventBuilderIsEnabledMessage = IsEnabledMessage(stockPositionAnalyticsImpl, customAnalyticsEventBuilder);
        int i4 = ColorUtils + 17;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return analyticsEventBuilderIsEnabledMessage;
        }
        throw null;
    }
}

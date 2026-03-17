package br.com.xpinc.stock.services.list.domain;

import br.com.xpinc.brands.repository.XpIncBrandsRepository;
import br.com.xpinc.mobile.commons.analytics.v4.Analytics;
import br.com.xpinc.mobile.commons.analytics.v4.builders.CustomAnalyticsEventBuilder;
import br.com.xpinc.mobile.commons.analytics.v4.builders.SelectContentAnalyticsEventBuilder;
import br.com.xpinc.mobile.commons.analytics.v4.builders.base.AnalyticsEventBuilder;
import br.com.xpinc.stock.management.position.ordertable.data.StockPositionOrderTableTableRepositoryImpl$$ExternalSyntheticLambda3;
import br.com.xpinc.stock.services.list.data.model.Item;
import br.com.xpinc.stock.services.list.data.model.NewServicesTabAnalyticsItem;
import br.com.xpinc.stock.services.list.data.model.TagAnalyticsItem;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u0011\u001a\u00020\t2\b\u0010\u0003\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u0011\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u000f\u0010\u0013R\u0014\u0010\u000f\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0014R\u0014\u0010\u0011\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0015"}, d2 = {"Lbr/com/xpinc/stock/services/list/domain/NewServicesTabAnalyticsImpl;", "Lbr/com/xpinc/stock/services/list/domain/NewServicesTabAnalytics;", "Lbr/com/xpinc/mobile/commons/analytics/v4/Analytics;", "p0", "Lbr/com/xpinc/brands/repository/XpIncBrandsRepository;", "p1", "<init>", "(Lbr/com/xpinc/mobile/commons/analytics/v4/Analytics;Lbr/com/xpinc/brands/repository/XpIncBrandsRepository;)V", "Lbr/com/xpinc/stock/services/list/data/model/NewServicesTabAnalyticsItem;", "", "ColorUtilsCompanion", "(Lbr/com/xpinc/stock/services/list/data/model/NewServicesTabAnalyticsItem;)V", "ColorUtils", "()V", "", "FlutterError", "(Lbr/com/xpinc/stock/services/list/data/model/NewServicesTabAnalyticsItem;Ljava/lang/String;)V", "IsEnabledMessageCompanion", "", "(Z)V", "Lbr/com/xpinc/mobile/commons/analytics/v4/Analytics;", "Lbr/com/xpinc/brands/repository/XpIncBrandsRepository;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class NewServicesTabAnalyticsImpl implements NewServicesTabAnalytics {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int IsEnabledMessage = 0;
    private static int Messages_gKt = 1;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final XpIncBrandsRepository IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final Analytics FlutterError;

    public static /* synthetic */ Object IsEnabledMessageCompanion(int i, int i2, int i3, int i4, Object[] objArr, int i5, int i6) {
        int i7 = ~(i2 | i);
        int i8 = ~i2;
        int i9 = ~i;
        int i10 = i8 | i9;
        int i11 = i7 | (~(i10 | i4));
        int i12 = i9 | i2;
        int i13 = (~i10) | i4;
        int i14 = i4 + i2 + i6 + ((-1587644119) * i5) + (1302866265 * i3);
        int i15 = i14 * i14;
        int i16 = (i4 * (-1579585154)) + 1163788288 + ((-1579585154) * i2) + ((-914001539) * i11) + (i12 * 914001539) + (914001539 * i13) + ((-665583616) * i6) + (1500774400 * i5) + ((-1456209920) * i3) + ((-2144468992) * i15);
        int i17 = ((i4 * (-855313886)) - 1253577507) + (i2 * (-855313886)) + (i11 * (-13)) + (i12 * 13) + (i13 * 13) + (i6 * (-855313873)) + (i5 * (-1467678585)) + (i3 * 593082711) + (i15 * 74579968);
        int i18 = i16 + (i17 * i17 * (-1668153344));
        return i18 != 1 ? i18 != 2 ? FlutterError(objArr) : IsEnabledMessage(objArr) : IsEnabledMessageCompanion(objArr);
    }

    @Inject
    public NewServicesTabAnalyticsImpl(Analytics analytics, XpIncBrandsRepository xpIncBrandsRepository) {
        Intrinsics.checkNotNullParameter(analytics, "");
        Intrinsics.checkNotNullParameter(xpIncBrandsRepository, "");
        this.FlutterError = analytics;
        this.IsEnabledMessageCompanion = xpIncBrandsRepository;
    }

    @Override // br.com.xpinc.stock.services.list.domain.NewServicesTabAnalytics
    public final void ColorUtilsCompanion(final NewServicesTabAnalyticsItem p0) {
        int i = 2 % 2;
        int i2 = ColorUtils + 25;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            p0.getTagAnalytics();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(p0, "");
        if (p0.getTagAnalytics() != null) {
            this.FlutterError.IsEnabledMessage(FirebaseAnalytics.Event.SCREEN_VIEW, new Function1() { // from class: br.com.xpinc.stock.services.list.domain.NewServicesTabAnalyticsImpl$$ExternalSyntheticLambda0
                private static int ColorUtils = 1;
                private static int ColorUtilsCompanion;

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    int i3 = 2 % 2;
                    int i4 = ColorUtilsCompanion + 15;
                    ColorUtils = i4 % 128;
                    int i5 = i4 % 2;
                    AnalyticsEventBuilder analyticsEventBuilderColorUtils = NewServicesTabAnalyticsImpl.ColorUtils(this.IsEnabledMessage, p0, (CustomAnalyticsEventBuilder) obj2);
                    int i6 = ColorUtils + 37;
                    ColorUtilsCompanion = i6 % 128;
                    int i7 = i6 % 2;
                    return analyticsEventBuilderColorUtils;
                }
            });
            return;
        }
        int i3 = ColorUtils + 45;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 15 / 0;
        }
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        NewServicesTabAnalyticsImpl newServicesTabAnalyticsImpl = (NewServicesTabAnalyticsImpl) objArr[0];
        NewServicesTabAnalyticsItem newServicesTabAnalyticsItem = (NewServicesTabAnalyticsItem) objArr[1];
        CustomAnalyticsEventBuilder customAnalyticsEventBuilder = (CustomAnalyticsEventBuilder) objArr[2];
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(newServicesTabAnalyticsImpl, "");
        Intrinsics.checkNotNullParameter(newServicesTabAnalyticsItem, "");
        Intrinsics.checkNotNullParameter(customAnalyticsEventBuilder, "");
        String strColorUtils = newServicesTabAnalyticsImpl.IsEnabledMessageCompanion.ColorUtils();
        StringBuilder sb = new StringBuilder();
        sb.append(strColorUtils);
        sb.append(" - app - lg - aba servicos");
        customAnalyticsEventBuilder.IsEnabledMessageCompanion(FirebaseAnalytics.Param.SCREEN_NAME, sb.toString());
        customAnalyticsEventBuilder.IsEnabledMessageCompanion(FirebaseAnalytics.Param.SCREEN_CLASS, "NewServicesTabFragment");
        customAnalyticsEventBuilder.WakelockPlusApi("v2");
        List<Item> items = newServicesTabAnalyticsItem.getItems();
        if (items != null) {
            int i2 = IsEnabledMessage + 115;
            ColorUtils = i2 % 128;
            Object obj = null;
            if (i2 % 2 == 0) {
                items.iterator();
                throw null;
            }
            Iterator<T> it = items.iterator();
            while (it.hasNext()) {
                int i3 = IsEnabledMessage + 17;
                ColorUtils = i3 % 128;
                if (i3 % 2 == 0) {
                    ((Item) it.next()).getTagAnalytics();
                    obj.hashCode();
                    throw null;
                }
                Item item = (Item) it.next();
                if (item.getTagAnalytics() != null) {
                    customAnalyticsEventBuilder.IsEnabledMessageCompanion(((TagAnalyticsItem) CollectionsKt.first((List) item.getTagAnalytics())).getKey(), ((TagAnalyticsItem) CollectionsKt.first((List) item.getTagAnalytics())).getValue());
                    int i4 = IsEnabledMessage + 33;
                    ColorUtils = i4 % 128;
                    int i5 = i4 % 2;
                }
            }
        }
        return customAnalyticsEventBuilder.IsEnabledMessageCompanion(((TagAnalyticsItem) CollectionsKt.first((List) newServicesTabAnalyticsItem.getTagAnalytics())).getKey(), ((TagAnalyticsItem) CollectionsKt.first((List) newServicesTabAnalyticsItem.getTagAnalytics())).getValue());
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        final NewServicesTabAnalyticsImpl newServicesTabAnalyticsImpl = (NewServicesTabAnalyticsImpl) objArr[0];
        int i = 2 % 2;
        newServicesTabAnalyticsImpl.FlutterError.IsEnabledMessage(FirebaseAnalytics.Event.SCREEN_VIEW, new Function1() { // from class: br.com.xpinc.stock.services.list.domain.NewServicesTabAnalyticsImpl$$ExternalSyntheticLambda4
            private static int ColorUtilsCompanion = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 115;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                Object[] objArr2 = {this.IsEnabledMessage, (CustomAnalyticsEventBuilder) obj};
                AnalyticsEventBuilder analyticsEventBuilder = (AnalyticsEventBuilder) NewServicesTabAnalyticsImpl.IsEnabledMessageCompanion(StockPositionOrderTableTableRepositoryImpl$$ExternalSyntheticLambda3.IsEnabledMessage(), 2098595509, StockPositionOrderTableTableRepositoryImpl$$ExternalSyntheticLambda3.IsEnabledMessage(), -2098595509, objArr2, StockPositionOrderTableTableRepositoryImpl$$ExternalSyntheticLambda3.IsEnabledMessage(), StockPositionOrderTableTableRepositoryImpl$$ExternalSyntheticLambda3.IsEnabledMessage());
                int i5 = ColorUtilsCompanion + 79;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
                return analyticsEventBuilder;
            }
        });
        int i2 = IsEnabledMessage + 91;
        ColorUtils = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            return null;
        }
        obj.hashCode();
        throw null;
    }

    private static final AnalyticsEventBuilder IsEnabledMessage(NewServicesTabAnalyticsImpl newServicesTabAnalyticsImpl, CustomAnalyticsEventBuilder customAnalyticsEventBuilder) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(newServicesTabAnalyticsImpl, "");
        Intrinsics.checkNotNullParameter(customAnalyticsEventBuilder, "");
        String strColorUtils = newServicesTabAnalyticsImpl.IsEnabledMessageCompanion.ColorUtils();
        StringBuilder sb = new StringBuilder();
        sb.append(strColorUtils);
        sb.append(" - app - lg - aba servicos");
        customAnalyticsEventBuilder.IsEnabledMessageCompanion(FirebaseAnalytics.Param.SCREEN_NAME, sb.toString());
        customAnalyticsEventBuilder.IsEnabledMessageCompanion(FirebaseAnalytics.Param.SCREEN_CLASS, "NewServicesTabFragment");
        customAnalyticsEventBuilder.WakelockPlusApi("v2");
        AnalyticsEventBuilder analyticsEventBuilderIsEnabledMessageCompanion = customAnalyticsEventBuilder.IsEnabledMessageCompanion("Bolsa_Servicos", "Falha ao carregar Servico");
        int i2 = ColorUtils + 29;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return analyticsEventBuilderIsEnabledMessageCompanion;
    }

    @Override // br.com.xpinc.stock.services.list.domain.NewServicesTabAnalytics
    public final void FlutterError(final NewServicesTabAnalyticsItem p0, final String p1) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        this.FlutterError.IsEnabledMessage(FirebaseAnalytics.Event.SELECT_CONTENT, new Function1() { // from class: br.com.xpinc.stock.services.list.domain.NewServicesTabAnalyticsImpl$$ExternalSyntheticLambda3
            private static int ColorUtilsCompanion = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 83;
                FlutterError = i3 % 128;
                if (i3 % 2 != 0) {
                    NewServicesTabAnalyticsImpl.IsEnabledMessage(p0, p1, (CustomAnalyticsEventBuilder) obj);
                    throw null;
                }
                AnalyticsEventBuilder analyticsEventBuilderIsEnabledMessage = NewServicesTabAnalyticsImpl.IsEnabledMessage(p0, p1, (CustomAnalyticsEventBuilder) obj);
                int i4 = FlutterError + 15;
                ColorUtilsCompanion = i4 % 128;
                int i5 = i4 % 2;
                return analyticsEventBuilderIsEnabledMessage;
            }
        });
        int i2 = ColorUtils + 79;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final AnalyticsEventBuilder ColorUtilsCompanion(NewServicesTabAnalyticsItem newServicesTabAnalyticsItem, String str, CustomAnalyticsEventBuilder customAnalyticsEventBuilder) {
        int i = 2 % 2;
        int i2 = ColorUtils + 19;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(newServicesTabAnalyticsItem, "");
            Intrinsics.checkNotNullParameter(str, "");
            Intrinsics.checkNotNullParameter(customAnalyticsEventBuilder, "");
            newServicesTabAnalyticsItem.getTagAnalytics();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(newServicesTabAnalyticsItem, "");
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(customAnalyticsEventBuilder, "");
        List<TagAnalyticsItem> tagAnalytics = newServicesTabAnalyticsItem.getTagAnalytics();
        if (tagAnalytics != null) {
            Iterator<T> it = tagAnalytics.iterator();
            while (it.hasNext()) {
                int i3 = IsEnabledMessage + 11;
                ColorUtils = i3 % 128;
                if (i3 % 2 == 0) {
                    TagAnalyticsItem tagAnalyticsItem = (TagAnalyticsItem) it.next();
                    customAnalyticsEventBuilder.IsEnabledMessageCompanion(tagAnalyticsItem.getKey(), tagAnalyticsItem.getValue());
                    int i4 = 79 / 0;
                } else {
                    TagAnalyticsItem tagAnalyticsItem2 = (TagAnalyticsItem) it.next();
                    customAnalyticsEventBuilder.IsEnabledMessageCompanion(tagAnalyticsItem2.getKey(), tagAnalyticsItem2.getValue());
                }
            }
        }
        customAnalyticsEventBuilder.IsEnabledMessageCompanion(FirebaseAnalytics.Param.CONTENT_TYPE, SelectContentAnalyticsEventBuilder.ContentType.IsEnabledMessageCompanion.IsEnabledMessageCompanion());
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str2 = String.format("app_home-rv_click_%1$s", Arrays.copyOf(new Object[]{str}, 1));
        Intrinsics.checkNotNullExpressionValue(str2, "");
        customAnalyticsEventBuilder.IsEnabledMessageCompanion(FirebaseAnalytics.Param.ITEM_ID, str2);
        customAnalyticsEventBuilder.IsEnabledMessageCompanion("item_label", str);
        return customAnalyticsEventBuilder.WakelockPlusApi("v2");
    }

    @Override // br.com.xpinc.stock.services.list.domain.NewServicesTabAnalytics
    public final void IsEnabledMessageCompanion(final NewServicesTabAnalyticsItem p0) {
        int i = 2 % 2;
        this.FlutterError.IsEnabledMessage(FirebaseAnalytics.Event.SCREEN_VIEW, new Function1() { // from class: br.com.xpinc.stock.services.list.domain.NewServicesTabAnalyticsImpl$$ExternalSyntheticLambda1
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 69;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                AnalyticsEventBuilder analyticsEventBuilderColorUtilsCompanion = NewServicesTabAnalyticsImpl.ColorUtilsCompanion(p0, this, (CustomAnalyticsEventBuilder) obj);
                int i5 = ColorUtils + 35;
                IsEnabledMessageCompanion = i5 % 128;
                if (i5 % 2 == 0) {
                    return analyticsEventBuilderColorUtilsCompanion;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        });
        int i2 = ColorUtils + 95;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final br.com.xpinc.mobile.commons.analytics.v4.builders.base.AnalyticsEventBuilder IsEnabledMessage(br.com.xpinc.stock.services.list.data.model.NewServicesTabAnalyticsItem r3, br.com.xpinc.stock.services.list.domain.NewServicesTabAnalyticsImpl r4, br.com.xpinc.mobile.commons.analytics.v4.builders.CustomAnalyticsEventBuilder r5) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.stock.services.list.domain.NewServicesTabAnalyticsImpl.ColorUtils
            int r1 = r1 + 97
            int r2 = r1 % 128
            br.com.xpinc.stock.services.list.domain.NewServicesTabAnalyticsImpl.IsEnabledMessage = r2
            int r1 = r1 % r0
            java.lang.String r2 = ""
            if (r1 == 0) goto L1d
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r2)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r2)
            r1 = 50
            int r1 = r1 / 0
            if (r3 == 0) goto L5b
            goto L25
        L1d:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r2)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r2)
            if (r3 == 0) goto L5b
        L25:
            java.util.List r3 = r3.getTagAnalytics()
            if (r3 == 0) goto L5b
            int r1 = br.com.xpinc.stock.services.list.domain.NewServicesTabAnalyticsImpl.IsEnabledMessage
            int r1 = r1 + 85
            int r2 = r1 % 128
            br.com.xpinc.stock.services.list.domain.NewServicesTabAnalyticsImpl.ColorUtils = r2
            int r1 = r1 % r0
            java.lang.Iterable r3 = (java.lang.Iterable) r3
            java.util.Iterator r3 = r3.iterator()
        L3a:
            boolean r1 = r3.hasNext()
            if (r1 == 0) goto L5b
            int r1 = br.com.xpinc.stock.services.list.domain.NewServicesTabAnalyticsImpl.IsEnabledMessage
            int r1 = r1 + 99
            int r2 = r1 % 128
            br.com.xpinc.stock.services.list.domain.NewServicesTabAnalyticsImpl.ColorUtils = r2
            int r1 = r1 % r0
            java.lang.Object r1 = r3.next()
            br.com.xpinc.stock.services.list.data.model.TagAnalyticsItem r1 = (br.com.xpinc.stock.services.list.data.model.TagAnalyticsItem) r1
            java.lang.String r2 = r1.getKey()
            java.lang.String r1 = r1.getValue()
            r5.IsEnabledMessageCompanion(r2, r1)
            goto L3a
        L5b:
            br.com.xpinc.brands.repository.XpIncBrandsRepository r3 = r4.IsEnabledMessageCompanion
            java.lang.String r3 = r3.ColorUtils()
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            r4.append(r3)
            java.lang.String r3 = " - app - lg - aba servicos"
            r4.append(r3)
            java.lang.String r3 = r4.toString()
            java.lang.String r4 = "screen_name"
            r5.IsEnabledMessageCompanion(r4, r3)
            java.lang.String r3 = "screen_class"
            java.lang.String r4 = "NewServicesTabFragment"
            r5.IsEnabledMessageCompanion(r3, r4)
            java.lang.String r3 = "v2"
            br.com.xpinc.mobile.commons.analytics.v4.builders.base.AnalyticsEventBuilder r3 = r5.WakelockPlusApi(r3)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.services.list.domain.NewServicesTabAnalyticsImpl.IsEnabledMessage(br.com.xpinc.stock.services.list.data.model.NewServicesTabAnalyticsItem, br.com.xpinc.stock.services.list.domain.NewServicesTabAnalyticsImpl, br.com.xpinc.mobile.commons.analytics.v4.builders.CustomAnalyticsEventBuilder):br.com.xpinc.mobile.commons.analytics.v4.builders.base.AnalyticsEventBuilder");
    }

    @Override // br.com.xpinc.stock.services.list.domain.NewServicesTabAnalytics
    public final void FlutterError(final boolean p0) {
        int i = 2 % 2;
        this.FlutterError.IsEnabledMessage(FirebaseAnalytics.Event.SELECT_CONTENT, new Function1() { // from class: br.com.xpinc.stock.services.list.domain.NewServicesTabAnalyticsImpl$$ExternalSyntheticLambda2
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 43;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                AnalyticsEventBuilder analyticsEventBuilderColorUtils = NewServicesTabAnalyticsImpl.ColorUtils(p0, (CustomAnalyticsEventBuilder) obj);
                int i5 = IsEnabledMessageCompanion + 57;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
                return analyticsEventBuilderColorUtils;
            }
        });
        int i2 = IsEnabledMessage + 111;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final AnalyticsEventBuilder ColorUtilsCompanion(boolean z, CustomAnalyticsEventBuilder customAnalyticsEventBuilder) {
        AnalyticsEventBuilder analyticsEventBuilderIsEnabledMessageCompanion;
        int i = 2 % 2;
        int i2 = ColorUtils + 3;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(customAnalyticsEventBuilder, "");
        customAnalyticsEventBuilder.IsEnabledMessageCompanion(FirebaseAnalytics.Param.CONTENT_TYPE, SelectContentAnalyticsEventBuilder.ContentType.IsEnabledMessageCompanion.IsEnabledMessageCompanion());
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format("app_home-rv_click_%1$s", Arrays.copyOf(new Object[]{"Investimento Ampliado XP"}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "");
        customAnalyticsEventBuilder.IsEnabledMessageCompanion(FirebaseAnalytics.Param.ITEM_ID, str);
        customAnalyticsEventBuilder.IsEnabledMessageCompanion("item_label", "Investimento Ampliado XP");
        customAnalyticsEventBuilder.WakelockPlusApi("v2");
        customAnalyticsEventBuilder.IsEnabledMessageCompanion("screen", "Bolsa_Servicos");
        customAnalyticsEventBuilder.IsEnabledMessageCompanion("service_id", "Investimento Ampliado");
        Object obj = null;
        if (z) {
            int i4 = ColorUtils + 79;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 != 0) {
                customAnalyticsEventBuilder.IsEnabledMessageCompanion("gerir_servico", "Investimento Ampliado XP");
                obj.hashCode();
                throw null;
            }
            analyticsEventBuilderIsEnabledMessageCompanion = customAnalyticsEventBuilder.IsEnabledMessageCompanion("gerir_servico", "Investimento Ampliado XP");
        } else {
            analyticsEventBuilderIsEnabledMessageCompanion = customAnalyticsEventBuilder.IsEnabledMessageCompanion("ativar_servico", "Investimento Ampliado XP");
        }
        int i5 = IsEnabledMessage + 99;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return analyticsEventBuilderIsEnabledMessageCompanion;
        }
        obj.hashCode();
        throw null;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/services/list/domain/NewServicesTabAnalyticsImpl$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        NewServicesTabAnalyticsImpl newServicesTabAnalyticsImpl = (NewServicesTabAnalyticsImpl) objArr[0];
        CustomAnalyticsEventBuilder customAnalyticsEventBuilder = (CustomAnalyticsEventBuilder) objArr[1];
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 95;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        AnalyticsEventBuilder analyticsEventBuilderIsEnabledMessage = IsEnabledMessage(newServicesTabAnalyticsImpl, customAnalyticsEventBuilder);
        int i4 = ColorUtils + 77;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 37 / 0;
        }
        return analyticsEventBuilderIsEnabledMessage;
    }

    @Override // br.com.xpinc.stock.services.list.domain.NewServicesTabAnalytics
    public final void ColorUtils() {
        IsEnabledMessageCompanion(StockPositionOrderTableTableRepositoryImpl$$ExternalSyntheticLambda3.IsEnabledMessage(), 1233624942, StockPositionOrderTableTableRepositoryImpl$$ExternalSyntheticLambda3.IsEnabledMessage(), -1233624941, new Object[]{this}, StockPositionOrderTableTableRepositoryImpl$$ExternalSyntheticLambda3.IsEnabledMessage(), StockPositionOrderTableTableRepositoryImpl$$ExternalSyntheticLambda3.IsEnabledMessage());
    }

    private static final AnalyticsEventBuilder FlutterError(NewServicesTabAnalyticsImpl newServicesTabAnalyticsImpl, NewServicesTabAnalyticsItem newServicesTabAnalyticsItem, CustomAnalyticsEventBuilder customAnalyticsEventBuilder) {
        Object[] objArr = {newServicesTabAnalyticsImpl, newServicesTabAnalyticsItem, customAnalyticsEventBuilder};
        return (AnalyticsEventBuilder) IsEnabledMessageCompanion(StockPositionOrderTableTableRepositoryImpl$$ExternalSyntheticLambda3.IsEnabledMessage(), -1630654701, StockPositionOrderTableTableRepositoryImpl$$ExternalSyntheticLambda3.IsEnabledMessage(), 1630654703, objArr, StockPositionOrderTableTableRepositoryImpl$$ExternalSyntheticLambda3.IsEnabledMessage(), StockPositionOrderTableTableRepositoryImpl$$ExternalSyntheticLambda3.IsEnabledMessage());
    }

    static {
        int i = ColorUtilsCompanion + 43;
        Messages_gKt = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
    }

    public static /* synthetic */ AnalyticsEventBuilder FlutterError(NewServicesTabAnalyticsImpl newServicesTabAnalyticsImpl, CustomAnalyticsEventBuilder customAnalyticsEventBuilder) {
        Object[] objArr = {newServicesTabAnalyticsImpl, customAnalyticsEventBuilder};
        return (AnalyticsEventBuilder) IsEnabledMessageCompanion(StockPositionOrderTableTableRepositoryImpl$$ExternalSyntheticLambda3.IsEnabledMessage(), 2098595509, StockPositionOrderTableTableRepositoryImpl$$ExternalSyntheticLambda3.IsEnabledMessage(), -2098595509, objArr, StockPositionOrderTableTableRepositoryImpl$$ExternalSyntheticLambda3.IsEnabledMessage(), StockPositionOrderTableTableRepositoryImpl$$ExternalSyntheticLambda3.IsEnabledMessage());
    }

    public static /* synthetic */ AnalyticsEventBuilder ColorUtils(boolean z, CustomAnalyticsEventBuilder customAnalyticsEventBuilder) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 17;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        AnalyticsEventBuilder analyticsEventBuilderColorUtilsCompanion = ColorUtilsCompanion(z, customAnalyticsEventBuilder);
        int i4 = IsEnabledMessage + 31;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return analyticsEventBuilderColorUtilsCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ AnalyticsEventBuilder ColorUtils(NewServicesTabAnalyticsImpl newServicesTabAnalyticsImpl, NewServicesTabAnalyticsItem newServicesTabAnalyticsItem, CustomAnalyticsEventBuilder customAnalyticsEventBuilder) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 59;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        AnalyticsEventBuilder analyticsEventBuilder = (AnalyticsEventBuilder) IsEnabledMessageCompanion(StockPositionOrderTableTableRepositoryImpl$$ExternalSyntheticLambda3.IsEnabledMessage(), -1630654701, StockPositionOrderTableTableRepositoryImpl$$ExternalSyntheticLambda3.IsEnabledMessage(), 1630654703, new Object[]{newServicesTabAnalyticsImpl, newServicesTabAnalyticsItem, customAnalyticsEventBuilder}, StockPositionOrderTableTableRepositoryImpl$$ExternalSyntheticLambda3.IsEnabledMessage(), StockPositionOrderTableTableRepositoryImpl$$ExternalSyntheticLambda3.IsEnabledMessage());
        int i4 = IsEnabledMessage + 93;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return analyticsEventBuilder;
    }

    public static /* synthetic */ AnalyticsEventBuilder ColorUtilsCompanion(NewServicesTabAnalyticsItem newServicesTabAnalyticsItem, NewServicesTabAnalyticsImpl newServicesTabAnalyticsImpl, CustomAnalyticsEventBuilder customAnalyticsEventBuilder) {
        int i = 2 % 2;
        int i2 = ColorUtils + 7;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        AnalyticsEventBuilder analyticsEventBuilderIsEnabledMessage = IsEnabledMessage(newServicesTabAnalyticsItem, newServicesTabAnalyticsImpl, customAnalyticsEventBuilder);
        int i4 = IsEnabledMessage + 1;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return analyticsEventBuilderIsEnabledMessage;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ AnalyticsEventBuilder IsEnabledMessage(NewServicesTabAnalyticsItem newServicesTabAnalyticsItem, String str, CustomAnalyticsEventBuilder customAnalyticsEventBuilder) {
        int i = 2 % 2;
        int i2 = ColorUtils + 111;
        IsEnabledMessage = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            ColorUtilsCompanion(newServicesTabAnalyticsItem, str, customAnalyticsEventBuilder);
            throw null;
        }
        AnalyticsEventBuilder analyticsEventBuilderColorUtilsCompanion = ColorUtilsCompanion(newServicesTabAnalyticsItem, str, customAnalyticsEventBuilder);
        int i3 = ColorUtils + 25;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 == 0) {
            return analyticsEventBuilderColorUtilsCompanion;
        }
        obj.hashCode();
        throw null;
    }
}

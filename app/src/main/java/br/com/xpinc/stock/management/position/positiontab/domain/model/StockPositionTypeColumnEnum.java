package br.com.xpinc.stock.management.position.positiontab.domain.model;

import br.com.xp.signature.screen.presentation.ElectronicSignaturePresenter$$ExternalSyntheticLambda7;
import br.com.xpinc.stock.commons.extensions.KotlinExtensionsKt;
import br.com.xpinc.stock.management.R;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u001c\b\u0086\u0001\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B#\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\u0004\u001a\u00020\u00038\u0007¢\u0006\f\n\u0004\b\u0004\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001a\u0010\u0005\u001a\u00020\u00038\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\n\u001a\u0004\b\r\u0010\fR\u001a\u0010\u0007\u001a\u00020\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!j\u0002\b\""}, d2 = {"Lbr/com/xpinc/stock/management/position/positiontab/domain/model/StockPositionTypeColumnEnum;", "Lbr/com/xpinc/stock/management/position/positiontab/domain/model/StockPositionTypeColumnEnumAction;", "", "", "title", "width", "", "hasChangeColor", "<init>", "(Ljava/lang/String;IIIZ)V", "I", "getTitle", "()I", "getWidth", "Z", "getHasChangeColor", "()Z", "TOTAL_QUANTITY", "CURRENT_PRICE", "TOTAL_AVERAGE_PRICE", "TOTAL_POSITION", "TOTAL_POSITION_VARIATION", "TOTAL_PROFIT_LOSS", "OPENING_QUANTITY", "OPENING_AVERAGE", "OPENING_POSITION", "OPENING_POSITION_VARIATION", "OPENING_PROFIT_LOSS", "DAY_TRADE_QUANTITY", "DAY_TRADE_AVERAGE", "DAY_TRADE_POSITION", "DAY_TRADE_VARIATION", "PROJECTED_PROFIT_LOSS", "DAY_TRADE_REALIZED_PROFIT_LOSS", "DAY_TRADE_PROFIT_LOSS"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class StockPositionTypeColumnEnum implements StockPositionTypeColumnEnumAction {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ StockPositionTypeColumnEnum[] $VALUES;
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;
    private final boolean hasChangeColor;
    private final int title;
    private final int width;
    public static final StockPositionTypeColumnEnum TOTAL_QUANTITY = new StockPositionTypeColumnEnum("TOTAL_QUANTITY") { // from class: br.com.xpinc.stock.management.position.positiontab.domain.model.StockPositionTypeColumnEnum.TOTAL_QUANTITY
        private static int ColorUtilsCompanion = 1;
        private static int IsEnabledMessage;

        {
            int i = 0;
            int i2 = R.string.ITrustedWebActivityCallbackStubProxy;
            int i3 = R.dimen.ICustomTabsCallbackDefault;
            boolean z = false;
            int i4 = 4;
            DefaultConstructorMarker defaultConstructorMarker = null;
        }

        @Override // br.com.xpinc.stock.management.position.positiontab.domain.model.StockPositionTypeColumnEnumAction
        public final String FlutterError(Double p0) {
            int i = 2 % 2;
            int i2 = IsEnabledMessage;
            int i3 = i2 + 119;
            int i4 = i3 % 128;
            ColorUtilsCompanion = i4;
            int i5 = i3 % 2;
            Integer numValueOf = null;
            if (p0 != null) {
                int i6 = i2 + 19;
                ColorUtilsCompanion = i6 % 128;
                if (i6 % 2 == 0) {
                    Integer.valueOf((int) p0.doubleValue());
                    numValueOf.hashCode();
                    throw null;
                }
                numValueOf = Integer.valueOf((int) p0.doubleValue());
            } else {
                int i7 = i4 + 85;
                IsEnabledMessage = i7 % 128;
                int i8 = i7 % 2;
            }
            return KotlinExtensionsKt.ColorUtils(numValueOf);
        }
    };
    public static final StockPositionTypeColumnEnum CURRENT_PRICE = new StockPositionTypeColumnEnum("CURRENT_PRICE") { // from class: br.com.xpinc.stock.management.position.positiontab.domain.model.StockPositionTypeColumnEnum.CURRENT_PRICE
        private static int ColorUtils = 0;
        private static int IsEnabledMessageCompanion = 1;

        {
            int i = 1;
            int i2 = R.string.WakelockPlusApi;
            int i3 = R.dimen.ColorUtils;
            boolean z = false;
            int i4 = 4;
            DefaultConstructorMarker defaultConstructorMarker = null;
        }

        @Override // br.com.xpinc.stock.management.position.positiontab.domain.model.StockPositionTypeColumnEnumAction
        public final String FlutterError(Double p0) {
            int i = 2 % 2;
            int i2 = ColorUtils + 35;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                Object[] objArr = {p0};
                return (String) KotlinExtensionsKt.ColorUtils(-318092115, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), 318092121, objArr, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion());
            }
            Object[] objArr2 = {p0};
            int i3 = 19 / 0;
            return (String) KotlinExtensionsKt.ColorUtils(-318092115, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), 318092121, objArr2, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion());
        }
    };
    public static final StockPositionTypeColumnEnum TOTAL_AVERAGE_PRICE = new StockPositionTypeColumnEnum("TOTAL_AVERAGE_PRICE") { // from class: br.com.xpinc.stock.management.position.positiontab.domain.model.StockPositionTypeColumnEnum.TOTAL_AVERAGE_PRICE
        private static int ColorUtilsCompanion = 0;
        private static int IsEnabledMessage = 1;

        {
            int i = 2;
            int i2 = R.string.ITrustedWebActivityCallback;
            int i3 = R.dimen.WakelockPlusApiCompanionExternalSyntheticLambda1;
            boolean z = false;
            int i4 = 4;
            DefaultConstructorMarker defaultConstructorMarker = null;
        }

        @Override // br.com.xpinc.stock.management.position.positiontab.domain.model.StockPositionTypeColumnEnumAction
        public final String FlutterError(Double p0) {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 107;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                int iColorUtilsCompanion = ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion();
                throw null;
            }
            int iColorUtilsCompanion2 = ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion();
            String str = (String) KotlinExtensionsKt.ColorUtils(-318092115, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), iColorUtilsCompanion2, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), 318092121, new Object[]{p0}, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion());
            int i3 = IsEnabledMessage + 9;
            ColorUtilsCompanion = i3 % 128;
            if (i3 % 2 != 0) {
                int i4 = 66 / 0;
            }
            return str;
        }
    };
    public static final StockPositionTypeColumnEnum TOTAL_POSITION = new StockPositionTypeColumnEnum("TOTAL_POSITION") { // from class: br.com.xpinc.stock.management.position.positiontab.domain.model.StockPositionTypeColumnEnum.TOTAL_POSITION
        private static int ColorUtilsCompanion = 1;
        private static int IsEnabledMessageCompanion;

        {
            int i = 3;
            int i2 = R.string.IPostMessageServiceStub;
            int i3 = R.dimen.ICustomTabsCallback;
            boolean z = false;
            DefaultConstructorMarker defaultConstructorMarker = null;
        }

        @Override // br.com.xpinc.stock.management.position.positiontab.domain.model.StockPositionTypeColumnEnumAction
        public final String FlutterError(Double p0) {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 31;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                int iColorUtilsCompanion = ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion();
                throw null;
            }
            int iColorUtilsCompanion2 = ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion();
            String str = (String) KotlinExtensionsKt.ColorUtils(-1074518110, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), iColorUtilsCompanion2, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), 1074518112, new Object[]{p0}, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion());
            int i3 = ColorUtilsCompanion + 81;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            return str;
        }
    };
    public static final StockPositionTypeColumnEnum TOTAL_POSITION_VARIATION = new StockPositionTypeColumnEnum("TOTAL_POSITION_VARIATION") { // from class: br.com.xpinc.stock.management.position.positiontab.domain.model.StockPositionTypeColumnEnum.TOTAL_POSITION_VARIATION
        private static int FlutterError = 0;
        private static int IsEnabledMessage = 1;

        {
            int i = 4;
            int i2 = R.string.ITrustedWebActivityService;
            int i3 = R.dimen.WakelockPlusApiCodec;
            boolean z = true;
            DefaultConstructorMarker defaultConstructorMarker = null;
        }

        @Override // br.com.xpinc.stock.management.position.positiontab.domain.model.StockPositionTypeColumnEnumAction
        public final String FlutterError(Double p0) {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 43;
            FlutterError = i2 % 128;
            if (i2 % 2 == 0) {
                return StockPositionTypeColumnEnumKt.ColorUtilsCompanion(p0);
            }
            StockPositionTypeColumnEnumKt.ColorUtilsCompanion(p0);
            throw null;
        }
    };
    public static final StockPositionTypeColumnEnum TOTAL_PROFIT_LOSS = new StockPositionTypeColumnEnum("TOTAL_PROFIT_LOSS") { // from class: br.com.xpinc.stock.management.position.positiontab.domain.model.StockPositionTypeColumnEnum.TOTAL_PROFIT_LOSS
        private static int IsEnabledMessage = 0;
        private static int IsEnabledMessageCompanion = 1;

        {
            int i = 5;
            int i2 = R.string.ITrustedWebActivityCallbackStub;
            int i3 = R.dimen.CoroutineDebuggingKt;
            boolean z = true;
            DefaultConstructorMarker defaultConstructorMarker = null;
        }

        @Override // br.com.xpinc.stock.management.position.positiontab.domain.model.StockPositionTypeColumnEnumAction
        public final String FlutterError(Double p0) {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 69;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            int iColorUtilsCompanion = ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion();
            String str = (String) KotlinExtensionsKt.ColorUtils(-1074518110, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), iColorUtilsCompanion, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), 1074518112, new Object[]{p0}, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion());
            int i4 = IsEnabledMessage + 97;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            return str;
        }
    };
    public static final StockPositionTypeColumnEnum OPENING_QUANTITY = new StockPositionTypeColumnEnum("OPENING_QUANTITY") { // from class: br.com.xpinc.stock.management.position.positiontab.domain.model.StockPositionTypeColumnEnum.OPENING_QUANTITY
        private static int ColorUtilsCompanion = 1;
        private static int IsEnabledMessageCompanion;

        {
            int i = 6;
            int i2 = R.string.IEngagementSignalsCallbackStub;
            int i3 = R.dimen.ArtificialStackFrames;
            boolean z = false;
            int i4 = 4;
            DefaultConstructorMarker defaultConstructorMarker = null;
        }

        @Override // br.com.xpinc.stock.management.position.positiontab.domain.model.StockPositionTypeColumnEnumAction
        public final String FlutterError(Double p0) {
            Integer numValueOf;
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 59;
            int i3 = i2 % 128;
            ColorUtilsCompanion = i3;
            int i4 = i2 % 2;
            if (p0 != null) {
                int i5 = i3 + 21;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                numValueOf = Integer.valueOf((int) p0.doubleValue());
            } else {
                int i7 = i3 + 27;
                IsEnabledMessageCompanion = i7 % 128;
                int i8 = i7 % 2;
                numValueOf = null;
            }
            return KotlinExtensionsKt.ColorUtils(numValueOf);
        }
    };
    public static final StockPositionTypeColumnEnum OPENING_AVERAGE = new StockPositionTypeColumnEnum("OPENING_AVERAGE") { // from class: br.com.xpinc.stock.management.position.positiontab.domain.model.StockPositionTypeColumnEnum.OPENING_AVERAGE
        private static int ColorUtilsCompanion = 1;
        private static int FlutterError;

        {
            int i = 7;
            int i2 = R.string.ICustomTabsService_Parcel;
            int i3 = R.dimen.ToggleMessage;
            boolean z = false;
            int i4 = 4;
            DefaultConstructorMarker defaultConstructorMarker = null;
        }

        @Override // br.com.xpinc.stock.management.position.positiontab.domain.model.StockPositionTypeColumnEnumAction
        public final String FlutterError(Double p0) {
            int i = 2 % 2;
            int i2 = FlutterError + 25;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                int iColorUtilsCompanion = ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion();
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            int iColorUtilsCompanion2 = ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion();
            String str = (String) KotlinExtensionsKt.ColorUtils(-318092115, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), iColorUtilsCompanion2, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), 318092121, new Object[]{p0}, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion());
            int i3 = FlutterError + 59;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            return str;
        }
    };
    public static final StockPositionTypeColumnEnum OPENING_POSITION = new StockPositionTypeColumnEnum("OPENING_POSITION") { // from class: br.com.xpinc.stock.management.position.positiontab.domain.model.StockPositionTypeColumnEnum.OPENING_POSITION
        private static int ColorUtils = 0;
        private static int IsEnabledMessageCompanion = 1;

        {
            int i = 8;
            int i2 = R.string.IEngagementSignalsCallback;
            int i3 = R.dimen.Messages_gKt;
            boolean z = false;
            DefaultConstructorMarker defaultConstructorMarker = null;
        }

        @Override // br.com.xpinc.stock.management.position.positiontab.domain.model.StockPositionTypeColumnEnumAction
        public final String FlutterError(Double p0) {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 29;
            ColorUtils = i2 % 128;
            if (i2 % 2 != 0) {
                int iColorUtilsCompanion = ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion();
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            int iColorUtilsCompanion2 = ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion();
            String str = (String) KotlinExtensionsKt.ColorUtils(-1074518110, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), iColorUtilsCompanion2, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), 1074518112, new Object[]{p0}, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion());
            int i3 = ColorUtils + 119;
            IsEnabledMessageCompanion = i3 % 128;
            if (i3 % 2 == 0) {
                int i4 = 41 / 0;
            }
            return str;
        }
    };
    public static final StockPositionTypeColumnEnum OPENING_POSITION_VARIATION = new StockPositionTypeColumnEnum("OPENING_POSITION_VARIATION") { // from class: br.com.xpinc.stock.management.position.positiontab.domain.model.StockPositionTypeColumnEnum.OPENING_POSITION_VARIATION
        private static int ColorUtilsCompanion = 0;
        private static int IsEnabledMessage = 1;

        {
            int i = 9;
            int i2 = R.string.IPostMessageServiceDefault;
            int i3 = R.dimen.WakelockPlusApi;
            boolean z = true;
            DefaultConstructorMarker defaultConstructorMarker = null;
        }

        @Override // br.com.xpinc.stock.management.position.positiontab.domain.model.StockPositionTypeColumnEnumAction
        public final String FlutterError(Double p0) {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 3;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            String strColorUtilsCompanion = StockPositionTypeColumnEnumKt.ColorUtilsCompanion(p0);
            int i4 = IsEnabledMessage + 27;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                return strColorUtilsCompanion;
            }
            throw null;
        }
    };
    public static final StockPositionTypeColumnEnum OPENING_PROFIT_LOSS = new StockPositionTypeColumnEnum("OPENING_PROFIT_LOSS") { // from class: br.com.xpinc.stock.management.position.positiontab.domain.model.StockPositionTypeColumnEnum.OPENING_PROFIT_LOSS
        private static int ColorUtils = 0;
        private static int IsEnabledMessage = 1;

        {
            int i = 10;
            int i2 = R.string.IEngagementSignalsCallbackStubProxy;
            int i3 = R.dimen.WakelockPlusApiCompanioncodec2;
            boolean z = true;
            DefaultConstructorMarker defaultConstructorMarker = null;
        }

        @Override // br.com.xpinc.stock.management.position.positiontab.domain.model.StockPositionTypeColumnEnumAction
        public final String FlutterError(Double p0) {
            int i = 2 % 2;
            int i2 = ColorUtils + 25;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            int iColorUtilsCompanion = ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion();
            String str = (String) KotlinExtensionsKt.ColorUtils(-1074518110, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), iColorUtilsCompanion, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), 1074518112, new Object[]{p0}, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion());
            int i4 = ColorUtils + 45;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 47 / 0;
            }
            return str;
        }
    };
    public static final StockPositionTypeColumnEnum DAY_TRADE_QUANTITY = new StockPositionTypeColumnEnum("DAY_TRADE_QUANTITY") { // from class: br.com.xpinc.stock.management.position.positiontab.domain.model.StockPositionTypeColumnEnum.DAY_TRADE_QUANTITY
        private static int IsEnabledMessage = 0;
        private static int IsEnabledMessageCompanion = 1;

        {
            int i = 11;
            int i2 = R.string.WakelockPlusApiCodec;
            int i3 = R.dimen.IsEnabledMessage;
            boolean z = false;
            int i4 = 4;
            DefaultConstructorMarker defaultConstructorMarker = null;
        }

        @Override // br.com.xpinc.stock.management.position.positiontab.domain.model.StockPositionTypeColumnEnumAction
        public final String FlutterError(Double p0) {
            Integer numValueOf;
            int i = 2 % 2;
            if (p0 != null) {
                numValueOf = Integer.valueOf((int) p0.doubleValue());
            } else {
                int i2 = IsEnabledMessage + 27;
                IsEnabledMessageCompanion = i2 % 128;
                if (i2 % 2 == 0) {
                    int i3 = 3 % 4;
                }
                numValueOf = null;
            }
            String strColorUtils = KotlinExtensionsKt.ColorUtils(numValueOf);
            int i4 = IsEnabledMessageCompanion + 5;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 25 / 0;
            }
            return strColorUtils;
        }
    };
    public static final StockPositionTypeColumnEnum DAY_TRADE_AVERAGE = new StockPositionTypeColumnEnum("DAY_TRADE_AVERAGE") { // from class: br.com.xpinc.stock.management.position.positiontab.domain.model.StockPositionTypeColumnEnum.DAY_TRADE_AVERAGE
        private static int ColorUtils = 1;
        private static int FlutterError;

        {
            int i = 12;
            int i2 = R.string.WakelockPlusApiCompanionExternalSyntheticLambda0;
            int i3 = R.dimen.IsEnabledMessageCompanion;
            boolean z = false;
            int i4 = 4;
            DefaultConstructorMarker defaultConstructorMarker = null;
        }

        @Override // br.com.xpinc.stock.management.position.positiontab.domain.model.StockPositionTypeColumnEnumAction
        public final String FlutterError(Double p0) {
            int i = 2 % 2;
            int i2 = FlutterError + 67;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            int iColorUtilsCompanion = ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion();
            String str = (String) KotlinExtensionsKt.ColorUtils(-318092115, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), iColorUtilsCompanion, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), 318092121, new Object[]{p0}, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion());
            int i4 = ColorUtils + 21;
            FlutterError = i4 % 128;
            if (i4 % 2 == 0) {
                return str;
            }
            throw null;
        }
    };
    public static final StockPositionTypeColumnEnum DAY_TRADE_POSITION = new StockPositionTypeColumnEnum("DAY_TRADE_POSITION") { // from class: br.com.xpinc.stock.management.position.positiontab.domain.model.StockPositionTypeColumnEnum.DAY_TRADE_POSITION
        private static int ColorUtilsCompanion = 0;
        private static int FlutterError = 1;

        {
            int i = 13;
            int i2 = R.string.ArtificialStackFrames;
            int i3 = R.dimen.FlutterError;
            boolean z = false;
            DefaultConstructorMarker defaultConstructorMarker = null;
        }

        @Override // br.com.xpinc.stock.management.position.positiontab.domain.model.StockPositionTypeColumnEnumAction
        public final String FlutterError(Double p0) {
            int i = 2 % 2;
            int i2 = FlutterError + 119;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            int iColorUtilsCompanion = ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion();
            String str = (String) KotlinExtensionsKt.ColorUtils(-1074518110, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), iColorUtilsCompanion, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), 1074518112, new Object[]{p0}, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion());
            int i4 = ColorUtilsCompanion + 69;
            FlutterError = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 19 / 0;
            }
            return str;
        }
    };
    public static final StockPositionTypeColumnEnum DAY_TRADE_VARIATION = new StockPositionTypeColumnEnum("DAY_TRADE_VARIATION") { // from class: br.com.xpinc.stock.management.position.positiontab.domain.model.StockPositionTypeColumnEnum.DAY_TRADE_VARIATION
        private static int ColorUtils = 1;
        private static int IsEnabledMessageCompanion;

        {
            int i = 14;
            int i2 = R.string.CoroutineDebuggingKt;
            int i3 = R.dimen.ToggleMessageCompanion;
            boolean z = true;
            DefaultConstructorMarker defaultConstructorMarker = null;
        }

        @Override // br.com.xpinc.stock.management.position.positiontab.domain.model.StockPositionTypeColumnEnumAction
        public final String FlutterError(Double p0) {
            int i = 2 % 2;
            int i2 = ColorUtils + 95;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                return StockPositionTypeColumnEnumKt.ColorUtilsCompanion(p0);
            }
            StockPositionTypeColumnEnumKt.ColorUtilsCompanion(p0);
            throw null;
        }
    };
    public static final StockPositionTypeColumnEnum PROJECTED_PROFIT_LOSS = new StockPositionTypeColumnEnum("PROJECTED_PROFIT_LOSS") { // from class: br.com.xpinc.stock.management.position.positiontab.domain.model.StockPositionTypeColumnEnum.PROJECTED_PROFIT_LOSS
        private static int IsEnabledMessage = 0;
        private static int IsEnabledMessageCompanion = 1;

        {
            int i = 15;
            int i2 = R.string.IPostMessageService_Parcel;
            int i3 = R.dimen.WakelockPlusApiCompanionExternalSyntheticLambda0;
            boolean z = true;
            DefaultConstructorMarker defaultConstructorMarker = null;
        }

        @Override // br.com.xpinc.stock.management.position.positiontab.domain.model.StockPositionTypeColumnEnumAction
        public final String FlutterError(Double p0) {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 23;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                Object[] objArr = {p0};
                return (String) KotlinExtensionsKt.ColorUtils(-1074518110, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), 1074518112, objArr, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion());
            }
            int iColorUtilsCompanion = ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    };
    public static final StockPositionTypeColumnEnum DAY_TRADE_REALIZED_PROFIT_LOSS = new StockPositionTypeColumnEnum("DAY_TRADE_REALIZED_PROFIT_LOSS") { // from class: br.com.xpinc.stock.management.position.positiontab.domain.model.StockPositionTypeColumnEnum.DAY_TRADE_REALIZED_PROFIT_LOSS
        private static int FlutterError = 1;
        private static int IsEnabledMessage;

        {
            int i = 16;
            int i2 = R.string.ICustomTabsCallbackDefault;
            int i3 = R.dimen.WakelockPlusApiCompanion;
            boolean z = true;
            DefaultConstructorMarker defaultConstructorMarker = null;
        }

        @Override // br.com.xpinc.stock.management.position.positiontab.domain.model.StockPositionTypeColumnEnumAction
        public final String FlutterError(Double p0) {
            int i = 2 % 2;
            int i2 = FlutterError + 19;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            int iColorUtilsCompanion = ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion();
            String str = (String) KotlinExtensionsKt.ColorUtils(-1074518110, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), iColorUtilsCompanion, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), 1074518112, new Object[]{p0}, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion());
            int i4 = IsEnabledMessage + 51;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            return str;
        }
    };
    public static final StockPositionTypeColumnEnum DAY_TRADE_PROFIT_LOSS = new StockPositionTypeColumnEnum("DAY_TRADE_PROFIT_LOSS") { // from class: br.com.xpinc.stock.management.position.positiontab.domain.model.StockPositionTypeColumnEnum.DAY_TRADE_PROFIT_LOSS
        private static int ColorUtils = 0;
        private static int ColorUtilsCompanion = 1;

        {
            int i = 17;
            int i2 = R.string.WakelockPlusApiCompanioncodec2;
            int i3 = R.dimen.ColorUtilsCompanion;
            boolean z = true;
            DefaultConstructorMarker defaultConstructorMarker = null;
        }

        @Override // br.com.xpinc.stock.management.position.positiontab.domain.model.StockPositionTypeColumnEnumAction
        public final String FlutterError(Double p0) {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 59;
            ColorUtils = i2 % 128;
            if (i2 % 2 == 0) {
                Object[] objArr = {p0};
                return (String) KotlinExtensionsKt.ColorUtils(-1074518110, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), 1074518112, objArr, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion());
            }
            int iColorUtilsCompanion = ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    };

    private StockPositionTypeColumnEnum(String str, int i, int i2, int i3, boolean z) {
        this.title = i2;
        this.width = i3;
        this.hasChangeColor = z;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /* synthetic */ StockPositionTypeColumnEnum(String str, int i, int i2, int i3, boolean z, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i4 & 4) != 0) {
            int i5 = ColorUtilsCompanion;
            int i6 = i5 + 117;
            FlutterError = i6 % 128;
            int i7 = i6 % 2;
            int i8 = i5 + 49;
            FlutterError = i8 % 128;
            int i9 = i8 % 2;
            int i10 = 2 % 2;
            z = false;
        }
        this(str, i, i2, i3, z);
    }

    static {
        StockPositionTypeColumnEnum[] stockPositionTypeColumnEnumArr$values = $values();
        $VALUES = stockPositionTypeColumnEnumArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(stockPositionTypeColumnEnumArr$values);
        int i = IsEnabledMessage + 29;
        IsEnabledMessageCompanion = i % 128;
        int i2 = i % 2;
    }

    public static StockPositionTypeColumnEnum valueOf(String str) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 101;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        StockPositionTypeColumnEnum stockPositionTypeColumnEnum = (StockPositionTypeColumnEnum) Enum.valueOf(StockPositionTypeColumnEnum.class, str);
        int i4 = FlutterError + 79;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return stockPositionTypeColumnEnum;
        }
        throw null;
    }

    public static StockPositionTypeColumnEnum[] values() {
        int i = 2 % 2;
        int i2 = FlutterError + 55;
        ColorUtilsCompanion = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            obj.hashCode();
            throw null;
        }
        StockPositionTypeColumnEnum[] stockPositionTypeColumnEnumArr = (StockPositionTypeColumnEnum[]) $VALUES.clone();
        int i3 = FlutterError + 21;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            return stockPositionTypeColumnEnumArr;
        }
        obj.hashCode();
        throw null;
    }

    public final int getWidth() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 9;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i4 = this.width;
        int i5 = i3 + 25;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return i4;
    }

    public final int getTitle() {
        int i = 2 % 2;
        int i2 = FlutterError + 57;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        int i4 = this.title;
        int i5 = i3 + 125;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return i4;
        }
        throw null;
    }

    public final boolean getHasChangeColor() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 25;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        boolean z = this.hasChangeColor;
        int i5 = i2 + 3;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return z;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static EnumEntries<StockPositionTypeColumnEnum> getEntries() {
        int i = 2 % 2;
        int i2 = FlutterError + 89;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        EnumEntries<StockPositionTypeColumnEnum> enumEntries = $ENTRIES;
        int i5 = i3 + 105;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return enumEntries;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public /* synthetic */ StockPositionTypeColumnEnum(String str, int i, int i2, int i3, boolean z, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, i, i2, i3, z);
    }

    private static final /* synthetic */ StockPositionTypeColumnEnum[] $values() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 97;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        StockPositionTypeColumnEnum[] stockPositionTypeColumnEnumArr = {TOTAL_QUANTITY, CURRENT_PRICE, TOTAL_AVERAGE_PRICE, TOTAL_POSITION, TOTAL_POSITION_VARIATION, TOTAL_PROFIT_LOSS, OPENING_QUANTITY, OPENING_AVERAGE, OPENING_POSITION, OPENING_POSITION_VARIATION, OPENING_PROFIT_LOSS, DAY_TRADE_QUANTITY, DAY_TRADE_AVERAGE, DAY_TRADE_POSITION, DAY_TRADE_VARIATION, PROJECTED_PROFIT_LOSS, DAY_TRADE_REALIZED_PROFIT_LOSS, DAY_TRADE_PROFIT_LOSS};
        int i5 = i2 + 11;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return stockPositionTypeColumnEnumArr;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}

package br.com.xp.productoperations.success.presentation;

import br.com.xp.push.summary.domain.model.PendingItemContent;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0086\u0001\u0018\u0000 \u000b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\n\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\r"}, d2 = {"Lbr/com/xp/productoperations/success/presentation/ProductOperationEnum;", "", "", "p0", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "ColorUtils", "Ljava/lang/String;", "IsEnabledMessage", "()Ljava/lang/String;", "ColorUtilsCompanion", "Companion", "IsEnabledMessageCompanion", "FlutterError"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ProductOperationEnum {
    private static final /* synthetic */ ProductOperationEnum[] ColorUtilsCompanion;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static final /* synthetic */ EnumEntries IsEnabledMessage;
    private static int Messages_gKt = 1;
    private static int ToggleMessage = 0;
    private static int WakelockPlusApi = 0;
    private static int WakelockPlusApiCompanion = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final String ColorUtilsCompanion;
    public static final ProductOperationEnum IsEnabledMessageCompanion = new ProductOperationEnum("FUNDS_REDEMPTION", 0, PendingItemContent.TYPE_REDEMPTION);
    public static final ProductOperationEnum FlutterError = new ProductOperationEnum("FUNDS_ACQUISITION", 1, "acquisition");

    private ProductOperationEnum(String str, int i, String str2) {
        this.ColorUtilsCompanion = str2;
    }

    static {
        ProductOperationEnum[] productOperationEnumArrFlutterError = FlutterError();
        ColorUtilsCompanion = productOperationEnumArrFlutterError;
        IsEnabledMessage = EnumEntriesKt.enumEntries(productOperationEnumArrFlutterError);
        DefaultConstructorMarker defaultConstructorMarker = null;
        INSTANCE = new Companion(defaultConstructorMarker);
        int i = WakelockPlusApiCompanion + 37;
        ToggleMessage = i % 128;
        if (i % 2 == 0) {
            return;
        }
        defaultConstructorMarker.hashCode();
        throw null;
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xp/productoperations/success/presentation/ProductOperationEnum$Companion;", "", "<init>", "()V", "", "p0", "Lbr/com/xp/productoperations/success/presentation/ProductOperationEnum;", "ColorUtils", "(Ljava/lang/String;)Lbr/com/xp/productoperations/success/presentation/ProductOperationEnum;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int ColorUtils = 0;
        private static int IsEnabledMessage = 1;

        private Companion() {
        }

        public static ProductOperationEnum ColorUtils(String p0) {
            int i = 2 % 2;
            ProductOperationEnum[] productOperationEnumArrValues = ProductOperationEnum.values();
            int length = productOperationEnumArrValues.length;
            int i2 = ColorUtils + 11;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            int i4 = 0;
            while (i4 < length) {
                ProductOperationEnum productOperationEnum = productOperationEnumArrValues[i4];
                if (Intrinsics.areEqual(productOperationEnum.IsEnabledMessage(), p0)) {
                    int i5 = ColorUtils + 23;
                    IsEnabledMessage = i5 % 128;
                    int i6 = i5 % 2;
                    return productOperationEnum;
                }
                i4++;
                int i7 = ColorUtils + 25;
                IsEnabledMessage = i7 % 128;
                int i8 = i7 % 2;
            }
            return null;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public static ProductOperationEnum valueOf(String str) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 105;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        ProductOperationEnum productOperationEnum = (ProductOperationEnum) Enum.valueOf(ProductOperationEnum.class, str);
        int i4 = WakelockPlusApi + 103;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return productOperationEnum;
    }

    public static ProductOperationEnum[] values() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 35;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            return (ProductOperationEnum[]) ColorUtilsCompanion.clone();
        }
        throw null;
    }

    public final String IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi;
        int i3 = i2 + 7;
        Messages_gKt = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        String str = this.ColorUtilsCompanion;
        int i4 = i2 + 101;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    private static final /* synthetic */ ProductOperationEnum[] FlutterError() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 37;
        Messages_gKt = i2 % 128;
        ProductOperationEnum[] productOperationEnumArr = new ProductOperationEnum[2];
        if (i2 % 2 == 0) {
            productOperationEnumArr[0] = IsEnabledMessageCompanion;
            productOperationEnumArr[0] = FlutterError;
        } else {
            productOperationEnumArr[0] = IsEnabledMessageCompanion;
            productOperationEnumArr[1] = FlutterError;
        }
        return productOperationEnumArr;
    }
}

package br.com.xpinc.financeui.bankcontacts.service.model;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\t\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b"}, d2 = {"Lbr/com/xpinc/financeui/bankcontacts/service/model/ProductFilterEnum;", "", "", "backEndValue", "<init>", "(Ljava/lang/String;II)V", "I", "getBackEndValue", "()I", "TED", "PIX", "ALL"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ProductFilterEnum {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ ProductFilterEnum[] $VALUES;
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final int backEndValue;
    public static final ProductFilterEnum TED = new ProductFilterEnum("TED", 0, 0);
    public static final ProductFilterEnum PIX = new ProductFilterEnum("PIX", 1, 1);
    public static final ProductFilterEnum ALL = new ProductFilterEnum("ALL", 2, 2);

    private ProductFilterEnum(String str, int i, int i2) {
        this.backEndValue = i2;
    }

    static {
        ProductFilterEnum[] productFilterEnumArr$values = $values();
        $VALUES = productFilterEnumArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(productFilterEnumArr$values);
        int i = ColorUtilsCompanion + 25;
        IsEnabledMessage = i % 128;
        if (i % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static ProductFilterEnum valueOf(String str) {
        ProductFilterEnum productFilterEnum;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 5;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            productFilterEnum = (ProductFilterEnum) Enum.valueOf(ProductFilterEnum.class, str);
            int i3 = 77 / 0;
        } else {
            productFilterEnum = (ProductFilterEnum) Enum.valueOf(ProductFilterEnum.class, str);
        }
        int i4 = IsEnabledMessageCompanion + 71;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 79 / 0;
        }
        return productFilterEnum;
    }

    public static ProductFilterEnum[] values() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 99;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return (ProductFilterEnum[]) $VALUES.clone();
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int getBackEndValue() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 19;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        int i4 = this.backEndValue;
        if (i3 != 0) {
            int i5 = 62 / 0;
        }
        return i4;
    }

    public static EnumEntries<ProductFilterEnum> getEntries() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 19;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        EnumEntries<ProductFilterEnum> enumEntries = $ENTRIES;
        int i5 = i3 + 61;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return enumEntries;
    }

    private static final /* synthetic */ ProductFilterEnum[] $values() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 81;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        ProductFilterEnum[] productFilterEnumArr = {TED, PIX, ALL};
        int i5 = i2 + 27;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return productFilterEnumArr;
    }
}

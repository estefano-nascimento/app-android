package br.com.xpinc.finance.transference.ted.presentation.steps.input_data.domain.model;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0016\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ \u0010\t\u001a\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0007¢\u0006\f\n\u0004\b\u0004\u0010\u0015\u001a\u0004\b\u0016\u0010\b"}, d2 = {"Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_data/domain/model/DropdownItems;", "", "", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_data/domain/model/AccountType;", "accountTypesOptions", "<init>", "(Ljava/util/List;)V", "component1", "()Ljava/util/List;", "copy", "(Ljava/util/List;)Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_data/domain/model/DropdownItems;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Ljava/util/List;", "getAccountTypesOptions"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class DropdownItems {
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;
    private final List<AccountType> accountTypesOptions;

    /* JADX WARN: Multi-variable type inference failed */
    public DropdownItems(List<? extends AccountType> list) {
        Intrinsics.checkNotNullParameter(list, "");
        this.accountTypesOptions = list;
    }

    public final String toString() {
        int i = 2 % 2;
        List<AccountType> list = this.accountTypesOptions;
        StringBuilder sb = new StringBuilder("DropdownItems(accountTypesOptions=");
        sb.append(list);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessageCompanion + 5;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return string;
        }
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 51;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = this.accountTypesOptions.hashCode();
        int i4 = IsEnabledMessageCompanion + 79;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return iHashCode;
        }
        throw null;
    }

    public final List<AccountType> getAccountTypesOptions() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 35;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        List<AccountType> list = this.accountTypesOptions;
        int i5 = i3 + 117;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 38 / 0;
        }
        return list;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof DropdownItems)) {
            int i2 = FlutterError + 55;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            return false;
        }
        if (Intrinsics.areEqual(this.accountTypesOptions, ((DropdownItems) other).accountTypesOptions)) {
            int i4 = IsEnabledMessageCompanion + 117;
            FlutterError = i4 % 128;
            if (i4 % 2 != 0) {
                return true;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i5 = IsEnabledMessageCompanion + 105;
        int i6 = i5 % 128;
        FlutterError = i6;
        boolean z = i5 % 2 == 0;
        int i7 = i6 + 13;
        IsEnabledMessageCompanion = i7 % 128;
        int i8 = i7 % 2;
        return z;
    }

    public final DropdownItems copy(List<? extends AccountType> accountTypesOptions) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(accountTypesOptions, "");
        DropdownItems dropdownItems = new DropdownItems(accountTypesOptions);
        int i2 = IsEnabledMessageCompanion + 51;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return dropdownItems;
    }

    public final List<AccountType> component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 83;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        List<AccountType> list = this.accountTypesOptions;
        int i5 = i3 + 51;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return list;
        }
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ DropdownItems copy$default(DropdownItems dropdownItems, List list, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            int i3 = FlutterError + 17;
            int i4 = i3 % 128;
            IsEnabledMessageCompanion = i4;
            int i5 = i3 % 2;
            list = dropdownItems.accountTypesOptions;
            int i6 = i4 + 19;
            FlutterError = i6 % 128;
            int i7 = i6 % 2;
        }
        return dropdownItems.copy(list);
    }
}
